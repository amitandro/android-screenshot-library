package pl.polidea.asl.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.polidea.asl.dto.ScreenshotMetadata;
import pl.polidea.asl.dto.ScreenshotUploadRequest;
import pl.polidea.asl.dto.ScreenshotUploadResponse;
import pl.polidea.asl.service.ScreenshotService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/screenshots")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Screenshot API", description = "APIs for managing screenshots from Android and iOS devices")
public class ScreenshotController {
    
    private final ScreenshotService screenshotService;
    
    @PostMapping("/upload")
    @Operation(summary = "Upload a new screenshot", description = "Upload screenshot metadata from mobile devices")
    public ResponseEntity<ScreenshotUploadResponse> uploadScreenshot(
            @Valid @RequestBody ScreenshotUploadRequest request) {
        log.info("Received screenshot upload request from device: {}", request.getDeviceId());
        ScreenshotUploadResponse response = screenshotService.uploadScreenshot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    @Operation(summary = "Get all screenshots", description = "Retrieve all uploaded screenshots")
    public ResponseEntity<List<ScreenshotMetadata>> getAllScreenshots() {
        List<ScreenshotMetadata> screenshots = screenshotService.getAllScreenshots();
        return ResponseEntity.ok(screenshots);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get screenshot by ID", description = "Retrieve a specific screenshot by its ID")
    public ResponseEntity<ScreenshotMetadata> getScreenshotById(@PathVariable Long id) {
        ScreenshotMetadata screenshot = screenshotService.getScreenshotById(id);
        return ResponseEntity.ok(screenshot);
    }
    
    @GetMapping("/device/{deviceId}")
    @Operation(summary = "Get screenshots by device", description = "Retrieve all screenshots from a specific device")
    public ResponseEntity<List<ScreenshotMetadata>> getScreenshotsByDevice(@PathVariable String deviceId) {
        List<ScreenshotMetadata> screenshots = screenshotService.getScreenshotsByDevice(deviceId);
        return ResponseEntity.ok(screenshots);
    }
    
    @GetMapping("/platform/{platform}")
    @Operation(summary = "Get screenshots by platform", description = "Retrieve all screenshots from a specific platform (android or ios)")
    public ResponseEntity<List<ScreenshotMetadata>> getScreenshotsByPlatform(@PathVariable String platform) {
        List<ScreenshotMetadata> screenshots = screenshotService.getScreenshotsByPlatform(platform);
        return ResponseEntity.ok(screenshots);
    }
    
    @GetMapping("/date-range")
    @Operation(summary = "Get screenshots by date range", description = "Retrieve screenshots within a specific date range")
    public ResponseEntity<List<ScreenshotMetadata>> getScreenshotsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        List<ScreenshotMetadata> screenshots = screenshotService.getScreenshotsByDateRange(start, end);
        return ResponseEntity.ok(screenshots);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete screenshot", description = "Delete a screenshot by its ID")
    public ResponseEntity<Void> deleteScreenshot(@PathVariable Long id) {
        screenshotService.deleteScreenshot(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/stats/platform/{platform}")
    @Operation(summary = "Get platform statistics", description = "Get count of screenshots for a specific platform")
    public ResponseEntity<Long> getPlatformStats(@PathVariable String platform) {
        Long count = screenshotService.getCountByPlatform(platform);
        return ResponseEntity.ok(count);
    }
    
}
