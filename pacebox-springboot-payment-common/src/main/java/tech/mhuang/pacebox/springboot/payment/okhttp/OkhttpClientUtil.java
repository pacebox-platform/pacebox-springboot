package tech.mhuang.pacebox.springboot.payment.okhttp;

import okhttp3.OkHttpClient;
import tech.mhuang.pacebox.core.util.StringUtil;
import tech.mhuang.pacebox.springboot.core.exception.BusinessException;

import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import java.io.File;
import java.io.FileInputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.KeyStore;
import java.security.SecureRandom;

/**
 * okhttp 工具类
 *
 * @author mhuang
 * @since 1.1.0
 */
public class OkhttpClientUtil {
    /**
     * 根据代理生成okHttpClient
     *
     * @param proxyHost 代理主机
     * @param proxyPort 代理端口
     * @return okhttpClient
     */
    public static OkHttpClient genOkHttpClient(String proxyHost, int proxyPort) {
        return genOkHttpClient(proxyHost, proxyPort, null, null);
    }

    /**
     * 根据证书生成okHttpClient
     *
     * @param certPath 证书地址
     * @param certPass 证书密匙
     * @return okhttpClient
     */
    public static OkHttpClient genOkHttpClient(String certPath, String certPass) {
        return genOkHttpClient(null, 0, certPath, certPass);
    }

    /**
     * 根据代理证书生成okHttpClient
     *
     * @param proxyHost 代理主机
     * @param proxyPort 代理端口
     * @param certPath  证书地址
     * @param certPass  证书密匙
     * @return okHttpClient
     */
    public static OkHttpClient genOkHttpClient(String proxyHost, int proxyPort, String certPath, String certPass) {
        OkHttpClient.Builder clientBuilder = new OkHttpClient.Builder();
        if (StringUtil.isNotEmpty(proxyHost)) {
            clientBuilder.proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyHost, proxyPort)));
        }
        if (StringUtil.isNotEmpty(certPath)) {
            clientBuilder.sslSocketFactory(getSSLContext(certPath, certPass).getSocketFactory(), new TrustAnyTrustManager());
        }
        return clientBuilder.build();
    }

    public static SSLContext getSSLContext(String certPath, String certPass) {
        try {
            KeyStore clientStore = KeyStore.getInstance("PKCS12");
            FileInputStream inputStream = new FileInputStream(new File(certPath));
            char[] passArray = certPass.toCharArray();
            clientStore.load(inputStream, passArray);
            KeyManagerFactory kmf = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            kmf.init(clientStore, passArray);
            KeyManager[] kms = kmf.getKeyManagers();
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(kms, new TrustManager[]{new TrustAnyTrustManager()}, new SecureRandom());
            return sslContext;
        } catch (Exception e) {
            throw new BusinessException(500, "证书设置异常", e);
        }
    }
}
