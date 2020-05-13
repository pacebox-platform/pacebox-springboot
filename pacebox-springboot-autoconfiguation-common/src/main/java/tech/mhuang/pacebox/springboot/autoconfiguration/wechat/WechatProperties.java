package tech.mhuang.pacebox.springboot.autoconfiguration.wechat;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * task properties
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
@ConfigurationProperties(prefix = "pacebox.wechat")
public class WechatProperties {

    /**
     * default task enable is <code>true</code>
     */
    private boolean enable = true;
}
