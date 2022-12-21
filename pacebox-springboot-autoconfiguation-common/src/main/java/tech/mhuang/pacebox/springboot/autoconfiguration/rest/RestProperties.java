package tech.mhuang.pacebox.springboot.autoconfiguration.rest;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.Proxy;

/**
 * 基础类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class RestProperties {

    /**
     * read time out
     */
    private Integer readTimeOut = 30000;

    /**
     * connect time out
     */
    private Integer connectTimeOut = 5000;

    /**
     * is use proxy.
     * default <p>false</p>
     */
    private boolean useProxy;

    /**
     * proxy host
     */
    private String proxyHost;

    /**
     * proxy port
     */
    private Integer proxyPort;

    /**
     * proxy type
     */
    private Proxy.Type proxyType = Proxy.Type.HTTP;
    /**
     * output streaming
     */
    private Boolean outputStreaming = false;

    /**
     * buffer req Body
     */
    private Boolean bufferRequestBody = true;

    /**
     * trunk size
     */
    private Integer chunkSize = 4096;
}
