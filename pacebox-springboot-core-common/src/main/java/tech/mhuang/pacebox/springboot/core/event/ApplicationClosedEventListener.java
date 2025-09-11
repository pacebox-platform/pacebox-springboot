package tech.mhuang.pacebox.springboot.core.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;

/**
 * spring停止运行
 *
 * @author mhuang
 * @since 2022.0.0.2
 */
public class ApplicationClosedEventListener implements ApplicationListener<ContextClosedEvent> {

    private static final Logger logger = LoggerFactory.getLogger(ApplicationClosedEventListener.class);

    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        logger.debug("{} service stop", event.getApplicationContext().getId());
    }
}
