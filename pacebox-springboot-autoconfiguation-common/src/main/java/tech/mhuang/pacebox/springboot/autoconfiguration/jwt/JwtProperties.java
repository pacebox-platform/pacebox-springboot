package tech.mhuang.pacebox.springboot.autoconfiguration.jwt;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.jwt.admin.bean.Jwt;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * jwt属性类
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.JWT)
public class JwtProperties extends Jwt {

    /**
     * auto open jwt enable.
     * default enable true
     */
    private boolean enable;

    public JwtProperties() {
        super();
        enable = true;
    }

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}
