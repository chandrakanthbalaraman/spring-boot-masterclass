package dev.learning.spring.phase02.lifecycle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

/**
 * Runs around each bean's init callbacks (@PostConstruct / InitializingBean).
 * Operates on bean instances — after construction and dependency injection.
 */
@Component
public class MaintenanceBeanPostProcessor implements BeanPostProcessor {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceBeanPostProcessor.class);

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        if (isMaintenanceRelated(beanName)) {
            log.info("BPP beforeInit | bean={}", beanName);
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (isMaintenanceRelated(beanName)) {
            log.info("BPP afterInit | bean={} | type={}", beanName, bean.getClass().getSimpleName());
        }
        return bean;
    }

    private boolean isMaintenanceRelated(String beanName) {
        return beanName.toLowerCase().contains("maintenance");
    }
}
