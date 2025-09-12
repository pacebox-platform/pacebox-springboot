package tech.mhuang.pacebox.springboot.protocol.auth;


import java.io.Serial;
import java.io.Serializable;

/**
 * 可访问的url
 *
 * @author mhuang
 * @since 1.0.0
 */
public class AuthUrl implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 可访问地址
     */
    private String url;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}