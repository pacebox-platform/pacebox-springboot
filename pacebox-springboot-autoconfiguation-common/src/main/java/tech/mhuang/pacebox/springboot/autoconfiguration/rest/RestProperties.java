package tech.mhuang.pacebox.springboot.autoconfiguration.rest;


import java.net.Proxy;

/**
 * 基础类
 *
 * @author mhuang
 * @since 1.0.0
 */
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
     * trunk size
     */
    private Integer chunkSize = 4096;

    public Integer getReadTimeOut() {
        return readTimeOut;
    }

    public void setReadTimeOut(Integer readTimeOut) {
        this.readTimeOut = readTimeOut;
    }

    public Integer getConnectTimeOut() {
        return connectTimeOut;
    }

    public void setConnectTimeOut(Integer connectTimeOut) {
        this.connectTimeOut = connectTimeOut;
    }

    public boolean isUseProxy() {
        return useProxy;
    }

    public void setUseProxy(boolean useProxy) {
        this.useProxy = useProxy;
    }

    public String getProxyHost() {
        return proxyHost;
    }

    public void setProxyHost(String proxyHost) {
        this.proxyHost = proxyHost;
    }

    public Integer getProxyPort() {
        return proxyPort;
    }

    public void setProxyPort(Integer proxyPort) {
        this.proxyPort = proxyPort;
    }

    public Proxy.Type getProxyType() {
        return proxyType;
    }

    public void setProxyType(Proxy.Type proxyType) {
        this.proxyType = proxyType;
    }

    public Integer getChunkSize() {
        return chunkSize;
    }

    public void setChunkSize(Integer chunkSize) {
        this.chunkSize = chunkSize;
    }
}
