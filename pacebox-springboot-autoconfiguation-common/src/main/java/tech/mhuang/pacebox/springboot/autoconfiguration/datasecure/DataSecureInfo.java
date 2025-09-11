package tech.mhuang.pacebox.springboot.autoconfiguration.datasecure;

import tech.mhuang.pacebox.springboot.autoconfiguration.datasecure.impl.AESDataSecureImpl;

/**
 * 加解密配置
 *
 * @author mhuang
 * @since 1.0.0
 */
public class DataSecureInfo {

    /**
     * 是否启动加解密
     */
    private boolean enable;

    /**
     * 公钥（加密时使用）
     */
    private String publicKey;

    /**
     * 私钥（解密时使用）
     */
    private String privateKey;

    /**
     * 加密/解密用到的接口（默认是AES)
     */
    private Class<? extends AbstractDataSecure> encryptDataInterface = AESDataSecureImpl.class;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getPublicKey() {
        return publicKey;
    }

    public void setPublicKey(String publicKey) {
        this.publicKey = publicKey;
    }

    public String getPrivateKey() {
        return privateKey;
    }

    public void setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
    }

    public Class<? extends AbstractDataSecure> getEncryptDataInterface() {
        return encryptDataInterface;
    }

    public void setEncryptDataInterface(Class<? extends AbstractDataSecure> encryptDataInterface) {
        this.encryptDataInterface = encryptDataInterface;
    }
}