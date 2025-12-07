package pl.polidea.asl.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.polidea.asl.dto.ScreenshotUploadRequest;
import pl.polidea.asl.dto.ScreenshotUploadResponse;
import pl.polidea.asl.model.Screenshot;
import pl.polidea.asl.repository.ScreenshotRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ScreenshotServiceTest {
    
    @Mock
    private ScreenshotRepository screenshotRepository;
    
    @InjectMocks
    private ScreenshotService screenshotService;
    
    private ScreenshotUploadRequest testRequest;
    
    @BeforeEach
    void setUp() {
        testRequest = new ScreenshotUploadRequest(
                "test-device-123",
                "android",
                System.currentTimeMillis(),
                "/path/to/screenshot.png",
                "Test screenshot",
                "Pixel 7",
                "Android 14"
        );
    }
    
    @Test
    void uploadScreenshot_ShouldSaveAndReturnResponse() {
        // Arrange
        Screenshot savedScreenshot = new Screenshot();
        savedScreenshot.setId(1L);
        savedScreenshot.setDeviceId(testRequest.getDeviceId());
        savedScreenshot.setPlatform(testRequest.getPlatform());
        
        when(screenshotRepository.save(any(Screenshot.class))).thenReturn(savedScreenshot);
        
        // Act
        ScreenshotUploadResponse response = screenshotService.uploadScreenshot(testRequest);
        
        // Assert
        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Screenshot uploaded successfully", response.getMessage());
        assertNotNull(response.getUrl());
        
        verify(screenshotRepository, times(1)).save(any(Screenshot.class));
    }
    
    @Test
    void getAllScreenshots_ShouldReturnList() {
        // Act
        screenshotService.getAllScreenshots();
        
        // Assert
        verify(screenshotRepository, times(1)).findAll();
    }
    
}
