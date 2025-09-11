package tech.mhuang.pacebox.springboot.payment.dto;


/**
 * 微信支付DTO
 *
 * @author mhuang
 * @since 1.0.0
 */

public class WechatPayDTO extends BasePayDTO {

    /**
     * 公众id
     */
    private String appId;

    /**
     * 支付密匙
     */
    private String apiKey;

    /**
     * 支付得ip地址
     */
    private String ip;

    /**
     * jsapi 支付的时候使用
     */
    private String openId;

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }
}
