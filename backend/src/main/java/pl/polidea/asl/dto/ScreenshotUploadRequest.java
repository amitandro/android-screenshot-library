package pl.polidea.asl.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScreenshotUploadRequest {
    
    @NotBlank(message = "Device ID is required")
    private String deviceId;
    
    @NotBlank(message = "Platform is required")
    private String platform;
    
    @NotNull(message = "Timestamp is required")
    private Long timestamp;
    
    @NotBlank(message = "File path is required")
    private String filePath;
    
    private String notes;
    
    private String deviceModel;
    
    private String osVersion;
    
}
