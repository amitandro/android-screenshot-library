package pl.polidea.asl.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "screenshot.storage")
public class StorageProperties {
    
    private String location = "screenshots";
    
}
