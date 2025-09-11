package tech.mhuang.pacebox.springboot.auth.interceptor;


import java.util.List;

/**
 * 拦截器的bean
 *
 * @author mhuang
 * @since 1.0.0
 */
public class InterceptorBean {

    private Integer redisDatabase = 0;

    private boolean checkUrl = true;

    private List<String> includeUrls;

    private List<String> excludeUrls;

    public Integer getRedisDatabase() {
        return redisDatabase;
    }

    public void setRedisDatabase(Integer redisDatabase) {
        this.redisDatabase = redisDatabase;
    }

    public boolean isCheckUrl() {
        return checkUrl;
    }

    public void setCheckUrl(boolean checkUrl) {
        this.checkUrl = checkUrl;
    }

    public List<String> getIncludeUrls() {
        return includeUrls;
    }

    public void setIncludeUrls(List<String> includeUrls) {
        this.includeUrls = includeUrls;
    }

    public List<String> getExcludeUrls() {
        return excludeUrls;
    }

    public void setExcludeUrls(List<String> excludeUrls) {
        this.excludeUrls = excludeUrls;
    }
}
