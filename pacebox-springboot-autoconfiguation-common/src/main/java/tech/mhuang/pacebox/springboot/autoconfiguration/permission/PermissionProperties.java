package tech.mhuang.pacebox.springboot.autoconfiguration.permission;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Role;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.permission.extra.IPermissionManager;

/**
 * SpringBoot 权限属性
 *
 * @author mhuang
 * @since 2021.0.5.0
 */
@ConfigurationProperties(prefix = ConfigConsts.PERMISSION)
@Role(BeanDefinition.ROLE_INFRASTRUCTURE)
public class PermissionProperties {

    private boolean enable;

    /**
     * 权限表达式（默认是只处理permission注解）
     */
    private String expression = "@annotation(tech.mhuang.pacebox.springboot.core.permission.annotation.Permission)";

    /**
     * 通用执行的bean,如果没有指定则通过该方式获取
     */
    private String beanName;

    /**
     * 通用执行的类
     */
    private Class<? extends IPermissionManager> permissionClass;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public Class<? extends IPermissionManager> getPermissionClass() {
        return permissionClass;
    }

    public void setPermissionClass(Class<? extends IPermissionManager> permissionClass) {
        this.permissionClass = permissionClass;
    }
}