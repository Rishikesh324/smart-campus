package com.smartcampus.eventmanagement.repository;

import com.smartcampus.eventmanagement.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    
    // Custom search filters using JPQL
    @Query("SELECT e FROM Event e WHERE " +
           "(:department IS NULL OR LOWER(e.department) LIKE LOWER(CONCAT('%', :department, '%'))) AND " +
           "(:type IS NULL OR LOWER(e.type) LIKE LOWER(CONCAT('%', :type, '%'))) AND " +
           "(:startDate IS NULL OR e.eventDate >= :startDate)")
    List<Event> findEventsWithFilters(@Param("department") String department, 
                                      @Param("type") String type, 
                                      @Param("startDate") LocalDateTime startDate);
}
