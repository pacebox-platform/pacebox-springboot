package tech.mhuang.pacebox.springboot.autoconfiguration.auth;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * 权限校验
 *
 * @author mhuang
 * @since 1.0.0
 */

@ConfigurationProperties(prefix = ConfigConsts.AUTH)
public class AuthProperties {

    /**
     * default auth is <code>false</code>
     */
    private boolean enable;

    /**
     * default auth redisdatabase is <code>0</code>
     */
    private Integer redisDataBase = 0;

    /**
     * default not check url
     */
    private boolean checkInterceptorUrl;

    /**
     * interceptor include url
     */
    private List<String> interceptorIncludeUrl = new ArrayList<>();

    /**
     * interceptor exclude url
     */
    private List<String> interceptorExcludeUrl = new ArrayList<>();

    /**
     * filter include url
     */
    private List<String> filterIncludeUrl = Stream.of("/*").toList();

    /**
     * filter default authType
     */
    private String filterDefAuthType;

    /**
     * security include url
     */
    private List<String> securityIncludeUrl = Stream.of("/monitor/**").toList();

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Integer getRedisDataBase() {
        return redisDataBase;
    }

    public void setRedisDataBase(Integer redisDataBase) {
        this.redisDataBase = redisDataBase;
    }

    public boolean isCheckInterceptorUrl() {
        return checkInterceptorUrl;
    }

    public void setCheckInterceptorUrl(boolean checkInterceptorUrl) {
        this.checkInterceptorUrl = checkInterceptorUrl;
    }

    public List<String> getInterceptorIncludeUrl() {
        return interceptorIncludeUrl;
    }

    public void setInterceptorIncludeUrl(List<String> interceptorIncludeUrl) {
        this.interceptorIncludeUrl = interceptorIncludeUrl;
    }

    public List<String> getInterceptorExcludeUrl() {
        return interceptorExcludeUrl;
    }

    public void setInterceptorExcludeUrl(List<String> interceptorExcludeUrl) {
        this.interceptorExcludeUrl = interceptorExcludeUrl;
    }

    public List<String> getFilterIncludeUrl() {
        return filterIncludeUrl;
    }

    public void setFilterIncludeUrl(List<String> filterIncludeUrl) {
        this.filterIncludeUrl = filterIncludeUrl;
    }

    public String getFilterDefAuthType() {
        return filterDefAuthType;
    }

    public void setFilterDefAuthType(String filterDefAuthType) {
        this.filterDefAuthType = filterDefAuthType;
    }

    public List<String> getSecurityIncludeUrl() {
        return securityIncludeUrl;
    }

    public void setSecurityIncludeUrl(List<String> securityIncludeUrl) {
        this.securityIncludeUrl = securityIncludeUrl;
    }
}