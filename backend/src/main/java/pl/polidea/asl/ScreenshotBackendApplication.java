package pl.polidea.asl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import pl.polidea.asl.config.StorageProperties;

@SpringBootApplication
@EnableConfigurationProperties(StorageProperties.class)
public class ScreenshotBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScreenshotBackendApplication.class, args);
    }

}
