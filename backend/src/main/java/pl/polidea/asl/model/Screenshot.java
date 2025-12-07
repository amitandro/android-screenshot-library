package pl.polidea.asl.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "screenshots")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Screenshot {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String deviceId;
    
    @Column(nullable = false)
    private String platform; // "android" or "ios"
    
    @Column(nullable = false)
    private Long timestamp; // Unix timestamp from device
    
    @Column(nullable = false, length = 1000)
    private String filePath;
    
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime uploadedAt;
    
    @Column(length = 2000)
    private String notes;
    
    @Column
    private String deviceModel;
    
    @Column
    private String osVersion;
    
}
