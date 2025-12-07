package pl.polidea.asl.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScreenshotUploadResponse {
    
    private Long id;
    private String message;
    private String url;
    
    public ScreenshotUploadResponse(Long id, String message) {
        this.id = id;
        this.message = message;
    }
    
}
