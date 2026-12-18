package dev.learning.spring.phase02.aspect;

import java.util.Optional;
import java.util.UUID;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;

import dev.learning.spring.phase02.scope.RequestMetadata;

/**
 * Cross-cutting timing/log advice for MaintenanceService.
 * Spring Boot enables AspectJ auto-proxy when spring-boot-starter-aspectj is on the classpath.
 */
@Aspect
@Component
public class MaintenanceLoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceLoggingAspect.class);

    private final RequestMetadata requestMetadata;

    public MaintenanceLoggingAspect(RequestMetadata requestMetadata) {
        this.requestMetadata = requestMetadata;
    }

    // Type.method: service.*.* = any class in the service package (not subpackages).
    // Use service..*.* to also cover service.impl.
    @Around("execution(* dev.learning.spring.phase02.service..*.*(..))")
    public Object logService(ProceedingJoinPoint joinPoint) throws Throwable {
        String method = joinPoint.getSignature().toShortString();
        String requestId = currentRequestId().orElse("n/a");
        long started = System.nanoTime();
        log.info("ASPECT enter | requestId={} | {}", requestId, method);
        try {
            Object result = joinPoint.proceed();
            long elapsedMs = (System.nanoTime() - started) / 1_000_000;
            log.info("ASPECT exit  | requestId={} | {} | {}ms", requestId, method, elapsedMs);
            return result;
        } catch (Throwable ex) {
            long elapsedMs = (System.nanoTime() - started) / 1_000_000;
            log.warn("ASPECT fail  | requestId={} | {} | {}ms | {}", requestId, method, elapsedMs, ex.toString());
            throw ex;
        }
    }

    private Optional<String> currentRequestId() {
        if (RequestContextHolder.getRequestAttributes() == null) {
            return Optional.empty();
        }
        if (requestMetadata.getRequestId() == null) {
            requestMetadata.setRequestId(UUID.randomUUID().toString().substring(0, 8));
        }
        return Optional.of(requestMetadata.getRequestId());
    }
}
