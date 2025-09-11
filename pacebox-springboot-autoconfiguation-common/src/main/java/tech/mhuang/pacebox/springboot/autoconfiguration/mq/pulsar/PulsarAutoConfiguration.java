package tech.mhuang.pacebox.springboot.autoconfiguration.mq.pulsar;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.json.BaseJsonService;
import tech.mhuang.pacebox.mq.admin.MqFramework;
import tech.mhuang.pacebox.mq.admin.external.BaseMqExternal;
import tech.mhuang.pacebox.mq.pulsar.global.PulsarGlobal;
import tech.mhuang.pacebox.mq.pulsar.partition.DefaultPulsarPartitionService;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * pulsar配置类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnClass({MqFramework.class, PulsarGlobal.class})
@EnableConfigurationProperties(value = {PulsarProperties.class, PulsarThreadPool.class})
@ConditionalOnProperty(prefix = ConfigConsts.PULSAR, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@Slf4j
public class PulsarAutoConfiguration {

    private final PulsarProperties pulsarProperties;
    private final PulsarThreadPool pulsarThreadPool;

    public PulsarAutoConfiguration(PulsarProperties pulsarProperties,
                                   PulsarThreadPool pulsarThreadPool) {
        this.pulsarProperties = pulsarProperties;
        this.pulsarThreadPool = pulsarThreadPool;
    }

    @Bean
    @ConditionalOnMissingBean
    public BaseMqExternal springPulsarExternal() {
        return new SpringPulsarExternal();
    }

    @Bean
    @ConditionalOnMissingBean
    public MqFramework pulsarFramework(BaseMqExternal pulsarExternal,
                                       SpringContextHolder springContextHolder,
                                       BaseJsonService jsonService) {
        CheckAssert.check(springContextHolder, "SpringContextHolder不存在");
        CheckAssert.check(this.pulsarProperties, "pulsarProperties不存在");
        MqFramework framework = new MqFramework(this.pulsarProperties);
        pulsarThreadPool.initialize();
        framework.executorService(this.pulsarThreadPool);
        framework.mqPartitionGeneratorService(new DefaultPulsarPartitionService());
        framework.mqExternal(pulsarExternal);
        framework.setJsonConverter(jsonService);
        framework.start();
        return framework;
    }
}
