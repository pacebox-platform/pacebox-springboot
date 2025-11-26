package tech.mhuang.pacebox.springboot.autoconfiguration.permission;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.aspectj.AspectJExpressionPointcutAdvisor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.autoconfigure.AutoConfigureAfter;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Role;
import tech.mhuang.pacebox.core.check.CheckAssert;
import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.autoconfiguration.SpringBootExtAutoConfiguration;
import tech.mhuang.pacebox.springboot.core.permission.PermissionInteceptor;
import tech.mhuang.pacebox.springboot.core.permission.extra.IPermissionManager;
import tech.mhuang.pacebox.springboot.core.spring.start.SpringContextHolder;

/**
 * springboot 权限通用工具
 *
 * @author mhuang
 * @since 2021.0.5.0
 */
@Configuration
@ConditionalOnClass(IPermissionManager.class)
@ConditionalOnProperty(prefix = ConfigConsts.PERMISSION, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@EnableConfigurationProperties(PermissionProperties.class)
@Role(BeanDefinition.ROLE_INFRASTRUCTURE)
@AutoConfigureAfter(SpringBootExtAutoConfiguration.class)
public class PermissionAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(PermissionAutoConfiguration.class);

    @Bean
    @Lazy
    @Role(BeanDefinition.ROLE_INFRASTRUCTURE)
    public AspectJExpressionPointcutAdvisor permissionAdvisor(ObjectProvider<PermissionProperties> permissionPropertiesProvider,
                                                              ObjectProvider<SpringContextHolder> springContextHolderProvider) {

        PermissionProperties properties = permissionPropertiesProvider.getIfAvailable();
        if (properties == null) {
            throw new BusinessException(-1, "PermissionProperties配置未找到");
        }

        SpringContextHolder springContextHolder = springContextHolderProvider.getIfAvailable();
        CheckAssert.check(springContextHolder, "SpringContextHolder不存在");

        IPermissionManager permissionManager = getPermissionManager(properties);

        AspectJExpressionPointcutAdvisor advisor = new AspectJExpressionPointcutAdvisor();
        advisor.setAdvice(new PermissionInteceptor(permissionManager));
        advisor.setExpression(properties.getExpression());
        return advisor;
    }

    private IPermissionManager getPermissionManager(PermissionProperties properties) {
        IPermissionManager manager = null;

        // 修正图片中的错误：检查permissionClass
        if (properties.getPermissionClass() != null) {
            try {
                manager = properties.getPermissionClass().getDeclaredConstructor().newInstance();
            } catch (Exception e) {
                throw new BusinessException(-1, "系统初始化失败,配置的类无法实例化");
            }
        }

        // 修正图片中的错误：检查beanName
        if (properties.getBeanName() != null) {
            manager = SpringContextHolder.getBean(properties.getBeanName(), IPermissionManager.class);
        }

        if (manager == null) {
            log.warn("permission未配置默认权限处理器,调用权限时会出现异常");
        }
        return manager;
    }
}
