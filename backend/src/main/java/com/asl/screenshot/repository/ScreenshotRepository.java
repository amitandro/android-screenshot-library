package com.asl.screenshot.repository;

import com.asl.screenshot.model.Screenshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScreenshotRepository extends JpaRepository<Screenshot, String> {
    
    List<Screenshot> findByDeviceType(String deviceType);
    
    List<Screenshot> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
    
    List<Screenshot> findByDeviceTypeAndTimestampBetween(String deviceType, LocalDateTime start, LocalDateTime end);
    
    List<Screenshot> findTop10ByOrderByCreatedAtDesc();
}
