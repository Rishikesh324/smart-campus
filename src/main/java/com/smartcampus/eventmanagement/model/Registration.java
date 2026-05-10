package com.smartcampus.eventmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student Name is required")
    private String studentName;

    @NotNull(message = "Student Email is required")
    @Email(message = "Valid email is required")
    private String studentEmail;

    @NotNull(message = "Student ID or Roll No is required")
    private String studentId;

    private LocalDateTime registrationTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @PrePersist
    protected void onCreate() {
        this.registrationTime = LocalDateTime.now();
    }

    // Constructors
    public Registration() {}

    public Registration(String studentName, String studentEmail, String studentId, Event event) {
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.studentId = studentId;
        this.event = event;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentEmail() { return studentEmail; }
    public void setStudentEmail(String studentEmail) { this.studentEmail = studentEmail; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public LocalDateTime getRegistrationTime() { return registrationTime; }
    public void setRegistrationTime(LocalDateTime registrationTime) { this.registrationTime = registrationTime; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
}
