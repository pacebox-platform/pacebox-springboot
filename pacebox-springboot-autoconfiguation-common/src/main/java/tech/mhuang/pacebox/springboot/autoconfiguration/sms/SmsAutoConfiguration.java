package tech.mhuang.pacebox.springboot.autoconfiguration.sms;


import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.sms.BaseSmsHandler;
import tech.mhuang.pacebox.sms.SmsFieldProperties;
import tech.mhuang.pacebox.sms.SmsOperation;
import tech.mhuang.pacebox.sms.SmsTemplate;
import tech.mhuang.pacebox.sms.inteceptor.SmsSendInterceptor;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 短信配置
 *
 * @author mhuang
 * @since 1.0.7
 */
@Configuration
@ConditionalOnClass(SmsOperation.class)
@EnableConfigurationProperties(value = SmsProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.SMS, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
public class SmsAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(SmsAutoConfiguration.class);
    private final SmsProperties properties;

    public SmsAutoConfiguration(SmsProperties properties) {
        this.properties = properties;
    }

    @Bean
    @ConditionalOnMissingBean
    public SmsTemplate smsTemplate() {
        SmsTemplate smsTemplate = new SmsTemplate();
        configure(smsTemplate);
        return smsTemplate;
    }

    /**
     * 配置短信模板
     *
     * @param smsTemplate 短信模板
     */
    private void configure(SmsTemplate smsTemplate) {
        Map<String, SmsFieldProperties> smsHandlerMap = properties.getBeanMap();
        Set<String> keys = smsHandlerMap.keySet();
        for (String key : keys) {
            SmsFieldProperties fieldProperties = smsHandlerMap.get(key);
            try {
                BaseSmsHandler smsHandler = fieldProperties.getDriver().getDeclaredConstructor().newInstance();
                smsHandler.setFieldProperties(fieldProperties);
                smsTemplate.addHandler(key, smsHandler);
            } catch (Exception e) {
                log.error("获取短信处理类失败", e);
            }
        }
    }

    /**
     * 短信模板处理配置
     *
     * @author mhuang
     * @since 1.0.0
     */
    @Configuration
    @ConditionalOnClass(SmsTemplate.class)
    public static class SmsTemplatePostProcessingConfiguration {

        private final SmsTemplate smsTemplate;
        private final List<SmsSendInterceptor> smsSendInterceptors;

        public SmsTemplatePostProcessingConfiguration(SmsTemplate smsTemplate, List<SmsSendInterceptor> smsSendInterceptors) {
            this.smsTemplate = smsTemplate;
            this.smsSendInterceptors = smsSendInterceptors;
        }

        /**
         * 添加拦截器
         */
        @PostConstruct
        public void init() {
            smsTemplate.setInterceptors(this.smsSendInterceptors);
        }
    }
}
