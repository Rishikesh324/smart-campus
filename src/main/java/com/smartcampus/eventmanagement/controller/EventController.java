package com.smartcampus.eventmanagement.controller;

import com.smartcampus.eventmanagement.model.Event;
import com.smartcampus.eventmanagement.model.Registration;
import com.smartcampus.eventmanagement.service.EventService;
import com.smartcampus.eventmanagement.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDateTime;
@Controller
public class EventController {

    private final EventService eventService;
    private final RegistrationService registrationService;

    @Autowired
    public EventController(EventService eventService, RegistrationService registrationService) {
        this.eventService = eventService;
        this.registrationService = registrationService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Event> allEvents = eventService.getAllEvents();
        LocalDateTime now = LocalDateTime.now();
        
        List<Event> upcomingEvents = allEvents.stream()
                .filter(e -> e.getEventDate() != null && !e.getEventDate().isBefore(now))
                .collect(Collectors.toList());
                
        List<Event> completedEvents = allEvents.stream()
                .filter(e -> e.getEventDate() != null && e.getEventDate().isBefore(now))
                .collect(Collectors.toList());
                
        model.addAttribute("upcomingEvents", upcomingEvents);
        model.addAttribute("completedEvents", completedEvents);
        return "events";
    }

    @GetMapping("/events/{id}")
    public String viewEvent(@PathVariable Long id, Model model) {
        Optional<Event> event = eventService.getEventById(id);
        if (event.isPresent()) {
            model.addAttribute("event", event.get());
            return "event-details";
        }
        return "redirect:/";
    }

    @GetMapping("/register/{eventId}")
    public String showRegistrationForm(@PathVariable Long eventId, Model model) {
        Optional<Event> event = eventService.getEventById(eventId);
        if (event.isPresent()) {
            Registration registration = new Registration();
            registration.setEvent(event.get());
            model.addAttribute("registration", registration);
            model.addAttribute("event", event.get());
            return "register";
        }
        return "redirect:/";
    }

    @PostMapping("/register")
    public String registerForEvent(@Valid @ModelAttribute("registration") Registration registration,
                                   BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        
        Optional<Event> event = eventService.getEventById(registration.getEvent().getId());
        
        if (result.hasErrors()) {
            event.ifPresent(e -> model.addAttribute("event", e));
            return "register";
        }

        try {
            // Restore actual event reference
            event.ifPresent(registration::setEvent);
            registrationService.registerForEvent(registration);
            redirectAttributes.addFlashAttribute("successMessage", "Successfully registered for the event!");
            return "redirect:/";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            event.ifPresent(ev -> model.addAttribute("event", ev));
            return "register";
        }
    }

    @GetMapping("/my-registrations")
    public String myRegistrationsList(@RequestParam(required = false) String identifier, Model model) {
        if (identifier != null && !identifier.isEmpty()) {
            model.addAttribute("registrations", registrationService.getStudentRegistrations(identifier));
        }
        return "my-registrations";
    }
}
