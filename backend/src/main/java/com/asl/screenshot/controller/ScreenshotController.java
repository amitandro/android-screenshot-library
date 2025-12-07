package com.asl.screenshot.controller;

import com.asl.screenshot.model.Screenshot;
import com.asl.screenshot.service.ScreenshotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/screenshots")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Screenshot Management", description = "APIs for managing screenshots from Android and iOS devices")
public class ScreenshotController {
    
    private final ScreenshotService screenshotService;
    
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload a screenshot", description = "Upload a screenshot file from Android or iOS device")
    public ResponseEntity<Map<String, Object>> uploadScreenshot(
            @Parameter(description = "Screenshot file to upload") @RequestParam("file") MultipartFile file,
            @Parameter(description = "Device type: ANDROID or IOS") @RequestParam("deviceType") String deviceType,
            @Parameter(description = "Device model") @RequestParam("deviceModel") String deviceModel,
            @Parameter(description = "Optional description") @RequestParam(required = false) String description) {
        
        try {
            log.info("Received screenshot upload from {} device: {}", deviceType, deviceModel);
            
            Screenshot screenshot = screenshotService.saveScreenshot(file, deviceType, deviceModel, description);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Screenshot uploaded successfully");
            response.put("screenshotId", screenshot.getId());
            response.put("filename", screenshot.getFilename());
            
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            log.error("Error uploading screenshot", e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error uploading screenshot: " + e.getMessage());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
    
    @GetMapping
    @Operation(summary = "Get all screenshots", description = "Retrieve all screenshots from database")
    public ResponseEntity<List<Screenshot>> getAllScreenshots() {
        List<Screenshot> screenshots = screenshotService.getAllScreenshots();
        return ResponseEntity.ok(screenshots);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get screenshot by ID", description = "Retrieve a specific screenshot by its ID")
    public ResponseEntity<Screenshot> getScreenshotById(@PathVariable String id) {
        try {
            Screenshot screenshot = screenshotService.getScreenshotById(id);
            return ResponseEntity.ok(screenshot);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/{id}/file")
    @Operation(summary = "Download screenshot file", description = "Download the actual screenshot image file")
    public ResponseEntity<byte[]> downloadScreenshot(@PathVariable String id) {
        try {
            Screenshot screenshot = screenshotService.getScreenshotById(id);
            byte[] fileContent = screenshotService.getScreenshotFile(id);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_PNG);
            headers.setContentDispositionFormData("attachment", screenshot.getFilename());
            
            return new ResponseEntity<>(fileContent, headers, HttpStatus.OK);
            
        } catch (IOException e) {
            log.error("Error downloading screenshot", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/device/{deviceType}")
    @Operation(summary = "Get screenshots by device type", description = "Retrieve screenshots filtered by device type (ANDROID or IOS)")
    public ResponseEntity<List<Screenshot>> getScreenshotsByDeviceType(@PathVariable String deviceType) {
        List<Screenshot> screenshots = screenshotService.getScreenshotsByDeviceType(deviceType);
        return ResponseEntity.ok(screenshots);
    }
    
    @GetMapping("/recent")
    @Operation(summary = "Get recent screenshots", description = "Retrieve the 10 most recent screenshots")
    public ResponseEntity<List<Screenshot>> getRecentScreenshots() {
        List<Screenshot> screenshots = screenshotService.getRecentScreenshots();
        return ResponseEntity.ok(screenshots);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete screenshot", description = "Delete a screenshot by its ID")
    public ResponseEntity<Map<String, Object>> deleteScreenshot(@PathVariable String id) {
        try {
            screenshotService.deleteScreenshot(id);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Screenshot deleted successfully");
            
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            log.error("Error deleting screenshot", e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Error deleting screenshot: " + e.getMessage());
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
