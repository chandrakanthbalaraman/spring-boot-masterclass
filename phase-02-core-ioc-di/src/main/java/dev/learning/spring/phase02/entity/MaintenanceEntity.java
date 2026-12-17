package dev.learning.spring.phase02.entity;

import java.time.LocalDateTime;

import dev.learning.spring.phase02.enums.MaintenanceCategory;
import dev.learning.spring.phase02.enums.MaintenancePriority;
import dev.learning.spring.phase02.enums.MaintenanceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceEntity {
    private String id;
    private String name;
    private String description;
    private MaintenanceStatus status;
    private String location;
    private MaintenanceCategory category;
    private MaintenancePriority priority;
    private String reportedBy;
    private String technicianId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}