package com.smartcampus.eventmanagement.repository;

import com.smartcampus.eventmanagement.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Map;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByStudentEmailOrStudentId(String email, String studentId);
    
    boolean existsByEventIdAndStudentEmail(Long eventId, String studentEmail);

    @Query("SELECT r.event.title as title, COUNT(r) as count FROM Registration r GROUP BY r.event.title ORDER BY COUNT(r) DESC")
    List<Map<String, Object>> getRegistrationCountPerEvent();
}
