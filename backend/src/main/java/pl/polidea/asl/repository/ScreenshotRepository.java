package pl.polidea.asl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pl.polidea.asl.model.Screenshot;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScreenshotRepository extends JpaRepository<Screenshot, Long> {
    
    List<Screenshot> findByDeviceId(String deviceId);
    
    List<Screenshot> findByPlatform(String platform);
    
    List<Screenshot> findByUploadedAtBetween(LocalDateTime start, LocalDateTime end);
    
    List<Screenshot> findByDeviceIdAndPlatform(String deviceId, String platform);
    
    Long countByPlatform(String platform);
    
}
