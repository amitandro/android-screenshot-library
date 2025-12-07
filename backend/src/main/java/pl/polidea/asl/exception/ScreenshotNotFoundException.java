package pl.polidea.asl.exception;

public class ScreenshotNotFoundException extends RuntimeException {
    
    public ScreenshotNotFoundException(String message) {
        super(message);
    }
    
    public ScreenshotNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
}
