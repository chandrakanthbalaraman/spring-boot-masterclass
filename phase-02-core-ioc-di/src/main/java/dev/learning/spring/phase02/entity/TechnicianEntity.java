package dev.learning.spring.phase02.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * TechnicianEntity
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TechnicianEntity {
    private String id;
    private String name;
}
