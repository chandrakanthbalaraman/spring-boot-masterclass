package dev.learning.spring.phase02.util;

import dev.learning.spring.phase02.dto.TechnicianResponse;
import dev.learning.spring.phase02.entity.TechnicianEntity;

/** 
 * TechnicianResponseWrapper
 */
public final class TechnicianResponseWrapper {

    private TechnicianResponseWrapper() {
    }

    public static TechnicianResponse wrap(TechnicianEntity entity) {
        return new TechnicianResponse(
            entity.getId(),
            entity.getName()
        );
    }
}
