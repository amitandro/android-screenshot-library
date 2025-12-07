package pl.polidea.asl.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.polidea.asl.dto.ScreenshotMetadata;
import pl.polidea.asl.dto.ScreenshotUploadRequest;
import pl.polidea.asl.dto.ScreenshotUploadResponse;
import pl.polidea.asl.exception.ScreenshotNotFoundException;
import pl.polidea.asl.model.Screenshot;
import pl.polidea.asl.repository.ScreenshotRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScreenshotService {
    
    private final ScreenshotRepository screenshotRepository;
    
    @Transactional
    public ScreenshotUploadResponse uploadScreenshot(ScreenshotUploadRequest request) {
        log.info("Uploading screenshot from device: {}, platform: {}", 
                request.getDeviceId(), request.getPlatform());
        
        Screenshot screenshot = new Screenshot();
        screenshot.setDeviceId(request.getDeviceId());
        screenshot.setPlatform(request.getPlatform());
        screenshot.setTimestamp(request.getTimestamp());
        screenshot.setFilePath(request.getFilePath());
        screenshot.setNotes(request.getNotes());
        screenshot.setDeviceModel(request.getDeviceModel());
        screenshot.setOsVersion(request.getOsVersion());
        
        Screenshot saved = screenshotRepository.save(screenshot);
        
        log.info("Screenshot saved with ID: {}", saved.getId());
        
        return new ScreenshotUploadResponse(
                saved.getId(),
                "Screenshot uploaded successfully",
                "/api/screenshots/" + saved.getId()
        );
    }
    
    @Transactional(readOnly = true)
    public List<ScreenshotMetadata> getAllScreenshots() {
        log.info("Fetching all screenshots");
        return screenshotRepository.findAll().stream()
                .map(this::convertToMetadata)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public ScreenshotMetadata getScreenshotById(Long id) {
        log.info("Fetching screenshot with ID: {}", id);
        Screenshot screenshot = screenshotRepository.findById(id)
                .orElseThrow(() -> new ScreenshotNotFoundException("Screenshot not found with ID: " + id));
        return convertToMetadata(screenshot);
    }
    
    @Transactional(readOnly = true)
    public List<ScreenshotMetadata> getScreenshotsByDevice(String deviceId) {
        log.info("Fetching screenshots for device: {}", deviceId);
        return screenshotRepository.findByDeviceId(deviceId).stream()
                .map(this::convertToMetadata)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<ScreenshotMetadata> getScreenshotsByPlatform(String platform) {
        log.info("Fetching screenshots for platform: {}", platform);
        return screenshotRepository.findByPlatform(platform).stream()
                .map(this::convertToMetadata)
                .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<ScreenshotMetadata> getScreenshotsByDateRange(LocalDateTime start, LocalDateTime end) {
        log.info("Fetching screenshots between {} and {}", start, end);
        return screenshotRepository.findByUploadedAtBetween(start, end).stream()
                .map(this::convertToMetadata)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void deleteScreenshot(Long id) {
        log.info("Deleting screenshot with ID: {}", id);
        if (!screenshotRepository.existsById(id)) {
            throw new ScreenshotNotFoundException("Screenshot not found with ID: " + id);
        }
        screenshotRepository.deleteById(id);
    }
    
    @Transactional(readOnly = true)
    public Long getCountByPlatform(String platform) {
        return screenshotRepository.countByPlatform(platform);
    }
    
    private ScreenshotMetadata convertToMetadata(Screenshot screenshot) {
        return new ScreenshotMetadata(
                screenshot.getId(),
                screenshot.getDeviceId(),
                screenshot.getPlatform(),
                screenshot.getTimestamp(),
                screenshot.getFilePath(),
                screenshot.getUploadedAt(),
                screenshot.getNotes(),
                screenshot.getDeviceModel(),
                screenshot.getOsVersion()
        );
    }
    
}
