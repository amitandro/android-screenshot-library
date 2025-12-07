package pl.polidea.asl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScreenshotMetadata {
    
    private Long id;
    private String deviceId;
    private String platform;
    private Long timestamp;
    private String filePath;
    private LocalDateTime uploadedAt;
    private String notes;
    private String deviceModel;
    private String osVersion;
    
}
