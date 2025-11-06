package tech.mhuang.pacebox.springboot.core.rest;


import org.springframework.http.client.SimpleClientHttpRequestFactory;

/**
 * 微服务RestTemplate
 *
 * @author mhuang
 * @since 1.0.0
 */
public class MicroRestTemplate extends AbstractRestTemplate {

    /**
     * 留空
     */
    public MicroRestTemplate() {
        super();
    }

    /**
     * 调用
     *
     * @param requestFactory 工厂
     */
    public MicroRestTemplate(SimpleClientHttpRequestFactory requestFactory) {
        super(requestFactory);
    }
}
