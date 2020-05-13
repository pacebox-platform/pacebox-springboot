package tech.mhuang.pacebox.springboot.autoconfiguration.wechat;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.core.spring.pool.SpringThreadPool;

/**
 * 微信线程池配置
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = "pacebox.wechat.pool")
public class WechatThreadPool extends SpringThreadPool {

    private final String DEFAULT_NAME = "wechatThreadPool";

    public WechatThreadPool() {
        super();
        setBeanName(DEFAULT_NAME);
    }
}