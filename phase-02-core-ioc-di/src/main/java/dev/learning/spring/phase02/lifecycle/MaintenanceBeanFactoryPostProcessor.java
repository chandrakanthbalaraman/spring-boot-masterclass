package dev.learning.spring.phase02.lifecycle;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.stereotype.Component;

/**
 * Runs once, before the container instantiates ordinary beans.
 * Touch bean definitions (metadata) only — never call getBean() here.
 */
@Component
public class MaintenanceBeanFactoryPostProcessor implements BeanFactoryPostProcessor {

    private static final Logger log = LoggerFactory.getLogger(MaintenanceBeanFactoryPostProcessor.class);

    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        String[] names = beanFactory.getBeanDefinitionNames();
        int maintenanceRelated = 0;

        for (String name : names) {
            if (!name.toLowerCase().contains("maintenance")) {
                continue;
            }
            maintenanceRelated++;
            BeanDefinition definition = beanFactory.getBeanDefinition(name);
            log.info("BFPP saw definition | bean={} | lazyInit={}", name, definition.isLazyInit());

            // TODO: optionally mutate the definition (see "Your turn" below).
            // Example direction: definition.setLazyInit(true);
        }

        log.info(
            "BFPP complete | maintenanceRelatedDefinitions={} | totalDefinitions={}",
            maintenanceRelated,
            names.length
        );
    }
}
