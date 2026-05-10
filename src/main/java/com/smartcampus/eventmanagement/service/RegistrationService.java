package com.smartcampus.eventmanagement.service;

import com.smartcampus.eventmanagement.model.Registration;
import com.smartcampus.eventmanagement.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;

    @Autowired
    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }

    public Registration registerForEvent(Registration registration) {
        // Prevent duplicate registrations
        if (registrationRepository.existsByEventIdAndStudentEmail(
                registration.getEvent().getId(), registration.getStudentEmail())) {
            throw new IllegalArgumentException("Student is already registered for this event.");
        }
        return registrationRepository.save(registration);
    }

    public List<Registration> getStudentRegistrations(String identifier) {
        return registrationRepository.findByStudentEmailOrStudentId(identifier, identifier);
    }

    public List<Map<String, Object>> getRegistrationStats() {
        return registrationRepository.getRegistrationCountPerEvent();
    }
}
