package com.bloom.backend.repository;

import com.bloom.backend.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByDay(String day);
    
    @Query("SELECT e FROM Event e WHERE e.day >= :startDate AND e.day <= :endDate")
    List<Event> findByDateBetween(@Param("startDate") String startDate, @Param("endDate") String endDate);
}
