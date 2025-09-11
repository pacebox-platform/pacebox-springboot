package tech.mhuang.pacebox.springboot.payment.dto;


/**
 * 基础支付DTO
 *
 * @author mhuang
 * @since 1.0.0
 */
public class BasePayDTO {

    /**
     * 方式
     */
    private String mode;

    /**
     * 商户id
     */
    private String mchId;

    /**
     * 通知url
     */
    private String notifyUrl;

    /**
     * 订单号
     */
    private String tradeNo;

    /**
     * 价钱
     */
    private String amount;

    /**
     * 商品名
     */
    private String subject;

    /**
     * 超时时间
     */
    private String timeout;

    /**
     * 内容
     */
    private String body;

    /**
     * 代理ip
     */
    private String proxyIp;

    /**
     * 代理得端口
     */
    private Integer proxyPort;

    public String getMode() {
        return mode;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getMchId() {
        return mchId;
    }

    public void setMchId(String mchId) {
        this.mchId = mchId;
    }

    public String getNotifyUrl() {
        return notifyUrl;
    }

    public void setNotifyUrl(String notifyUrl) {
        this.notifyUrl = notifyUrl;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getTimeout() {
        return timeout;
    }

    public void setTimeout(String timeout) {
        this.timeout = timeout;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getProxyIp() {
        return proxyIp;
    }

    public void setProxyIp(String proxyIp) {
        this.proxyIp = proxyIp;
    }

    public Integer getProxyPort() {
        return proxyPort;
    }

    public void setProxyPort(Integer proxyPort) {
        this.proxyPort = proxyPort;
    }
}
