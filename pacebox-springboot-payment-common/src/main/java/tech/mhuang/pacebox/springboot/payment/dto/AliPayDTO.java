package tech.mhuang.pacebox.springboot.payment.dto;


/**
 * 支付宝支付
 *
 * @author mhuang
 * @since 1.0.0
 */

public class AliPayDTO extends BasePayDTO {

    /**
     * 请求方式
     */
    private String mode;

    /**
     * 公匙
     */
    private String rsaPublicKey;

    /**
     * 私匙
     */
    private String rsaPrivateKey;

    @Override
    public String getMode() {
        return mode;
    }

    @Override
    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getRsaPublicKey() {
        return rsaPublicKey;
    }

    public void setRsaPublicKey(String rsaPublicKey) {
        this.rsaPublicKey = rsaPublicKey;
    }

    public String getRsaPrivateKey() {
        return rsaPrivateKey;
    }

    public void setRsaPrivateKey(String rsaPrivateKey) {
        this.rsaPrivateKey = rsaPrivateKey;
    }
}