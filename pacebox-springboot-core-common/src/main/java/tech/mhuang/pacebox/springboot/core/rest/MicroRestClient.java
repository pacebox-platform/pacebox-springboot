package tech.mhuang.pacebox.springboot.core.rest;

import org.springframework.web.client.RestClient;

/**
 * 微服务RestTemplate
 *
 * @author mhuang
 * @since 2025.0.0.0
 */
public class MicroRestClient extends AbstractRestClient {

    /**
     * 构造
     *
     * @param restClient RestClient
     */
    public MicroRestClient(RestClient restClient) {
        super(restClient);
    }
}
