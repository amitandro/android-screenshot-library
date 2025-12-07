package com.asl.screenshot.service;

import com.asl.screenshot.model.Screenshot;
import com.asl.screenshot.repository.ScreenshotRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScreenshotService {
    
    private final ScreenshotRepository screenshotRepository;
    
    @Value("${app.screenshot.storage-path}")
    private String storagePath;
    
    public Screenshot saveScreenshot(MultipartFile file, String deviceType, String deviceModel, String description) throws IOException {
        // Create storage directory if it doesn't exist
        File storageDir = new File(storagePath);
        if (!storageDir.exists()) {
            storageDir.mkdirs();
        }
        
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename != null ? originalFilename.substring(originalFilename.lastIndexOf(".")) : ".png";
        String filename = UUID.randomUUID().toString() + extension;
        
        // Save file to disk
        Path filePath = Paths.get(storagePath, filename);
        Files.write(filePath, file.getBytes());
        
        // Create database record
        Screenshot screenshot = new Screenshot();
        screenshot.setFilename(filename);
        screenshot.setFilePath(filePath.toString());
        screenshot.setFileSize(file.getSize());
        screenshot.setDeviceType(deviceType);
        screenshot.setDeviceModel(deviceModel);
        screenshot.setDescription(description);
        screenshot.setTimestamp(LocalDateTime.now());
        
        log.info("Saving screenshot: {} from {} device", filename, deviceType);
        
        return screenshotRepository.save(screenshot);
    }
    
    public List<Screenshot> getAllScreenshots() {
        return screenshotRepository.findAll();
    }
    
    public Screenshot getScreenshotById(String id) {
        return screenshotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screenshot not found with id: " + id));
    }
    
    public List<Screenshot> getScreenshotsByDeviceType(String deviceType) {
        return screenshotRepository.findByDeviceType(deviceType);
    }
    
    public List<Screenshot> getRecentScreenshots() {
        return screenshotRepository.findTop10ByOrderByCreatedAtDesc();
    }
    
    public void deleteScreenshot(String id) throws IOException {
        Screenshot screenshot = getScreenshotById(id);
        
        // Delete file from disk
        Path filePath = Paths.get(screenshot.getFilePath());
        Files.deleteIfExists(filePath);
        
        // Delete from database
        screenshotRepository.deleteById(id);
        
        log.info("Deleted screenshot: {}", id);
    }
    
    public byte[] getScreenshotFile(String id) throws IOException {
        Screenshot screenshot = getScreenshotById(id);
        Path filePath = Paths.get(screenshot.getFilePath());
        return Files.readAllBytes(filePath);
    }
}
