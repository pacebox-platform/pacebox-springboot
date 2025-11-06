package tech.mhuang.pacebox.springboot.autoconfiguration.oss;


import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tech.mhuang.pacebox.oss.BaseOssHandler;
import tech.mhuang.pacebox.oss.OssFieldProperties;
import tech.mhuang.pacebox.oss.OssOperation;
import tech.mhuang.pacebox.oss.OssTemplate;
import tech.mhuang.pacebox.oss.interceptor.OssDeleteInteceptor;
import tech.mhuang.pacebox.oss.interceptor.OssDownloadInterceptor;
import tech.mhuang.pacebox.oss.interceptor.OssUploadInterceptor;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.List;
import java.util.Map;

/**
 * oss配置
 *
 * @author mhuang
 * @since 1.1.3
 */
@Configuration
@ConditionalOnClass(OssOperation.class)
@EnableConfigurationProperties(value = OssProperties.class)
@ConditionalOnProperty(prefix = ConfigConsts.OSS, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
public class OssAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(OssAutoConfiguration.class);
    private final OssProperties properties;

    public OssAutoConfiguration(OssProperties properties) {
        this.properties = properties;
    }

    @Bean
    @ConditionalOnMissingBean
    public OssTemplate ossTemplate() {
        OssTemplate ossTemplate = new OssTemplate();
        configure(ossTemplate);
        return ossTemplate;
    }

    /**
     * 配置OSS模板
     *
     * @param ossTemplate OSS模板
     */
    private void configure(OssTemplate ossTemplate) {
        Map<String, OssFieldProperties> handlerMap = properties.getBeanMap();
        handlerMap.forEach((key, fieldProperties) -> {
            try {
                BaseOssHandler handler = fieldProperties.getDriver().getDeclaredConstructor().newInstance();
                handler.setProperties(fieldProperties);
                ossTemplate.addHandler(key, handler);
            } catch (Exception e) {
                log.error("获取OSS处理类失败", e);
            }
        });
    }

    /**
     * OSS模板处理配置
     *
     * @author mhuang
     * @since 1.1.2
     */
    @Configuration
    @ConditionalOnClass(OssTemplate.class)
    public static class OssTemplatePostProcessingConfiguration {

        private final OssTemplate ossTemplate;
        private final List<OssUploadInterceptor> ossUploadInterceptorList;
        private final List<OssDownloadInterceptor> ossDownloadInterceptorList;
        private final List<OssDeleteInteceptor> ossDeleteInteceptorList;

        public OssTemplatePostProcessingConfiguration(OssTemplate ossTemplate, List<OssUploadInterceptor> ossUploadInterceptorList, List<OssDownloadInterceptor> ossDownloadInterceptorList, List<OssDeleteInteceptor> ossDeleteInteceptorList) {
            this.ossTemplate = ossTemplate;
            this.ossUploadInterceptorList = ossUploadInterceptorList;
            this.ossDownloadInterceptorList = ossDownloadInterceptorList;
            this.ossDeleteInteceptorList = ossDeleteInteceptorList;
        }


        /**
         * 添加拦截器
         */
        @PostConstruct
        public void init() {
            log.debug("OssTemplatePostProcessingConfiguration 初始化，拦截器已注册");
            ossTemplate.setUploadInterceptors(ossUploadInterceptorList);
            ossTemplate.setDownloadInterceptors(ossDownloadInterceptorList);
            ossTemplate.setDeleteInteceptors(ossDeleteInteceptorList);
        }
    }
}
