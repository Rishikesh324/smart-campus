package com.smartcampus.eventmanagement.service;

import com.smartcampus.eventmanagement.model.Event;
import com.smartcampus.eventmanagement.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;

    @Autowired
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public Event saveEvent(Event event) {
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }

    public List<Event> searchEvents(String department, String type, LocalDateTime startDate) {
        return eventRepository.findEventsWithFilters(
            (department != null && !department.isEmpty()) ? department : null,
            (type != null && !type.isEmpty()) ? type : null,
            startDate
        );
    }
}
