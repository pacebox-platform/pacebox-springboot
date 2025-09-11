package tech.mhuang.pacebox.springboot.protocol.auth;

import java.io.Serial;
import java.io.Serializable;

/**
 * 过滤的URL
 *
 * @author mhuang
 * @since 1.0.0
 */
public class AuthExcludeUrl implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String type;

    /**
     * 可访问地址
     */
    private String url;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}