package tech.mhuang.pacebox.springboot.protocol;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局header
 *
 * @author mhuang
 * @since 1.0.0
 */

public class GlobalHeader<Id, V> {

    /**
     * 用户id
     */
    private Id userId;

    /**
     * 用户类型
     */
    private String type;

    /**
     * 语言
     */
    private String lang;
    /**
     * 公司id
     */
    private Id companyId;

    /**
     * 用户token
     */
    private String token;

    /**
     * 用户ip
     */
    private String ip;

    /**
     * 来源
     */
    private String source;

    /**
     * 扩展字段
     */
    private Map<String, Object> extraMap = new HashMap<>();

    /**
     * 租户Id
     */
    private Id tenantId;

    /**
     * 版本号
     */
    private V version;

    /**
     * 状态
     */
    private String stated;

    public Id getUserId() {
        return userId;
    }

    public void setUserId(Id userId) {
        this.userId = userId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public Id getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Id companyId) {
        this.companyId = companyId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Map<String, Object> getExtraMap() {
        return extraMap;
    }

    public void setExtraMap(Map<String, Object> extraMap) {
        this.extraMap = extraMap;
    }

    public Id getTenantId() {
        return tenantId;
    }

    public void setTenantId(Id tenantId) {
        this.tenantId = tenantId;
    }

    public V getVersion() {
        return version;
    }

    public void setVersion(V version) {
        this.version = version;
    }

    public String getStated() {
        return stated;
    }

    public void setStated(String stated) {
        this.stated = stated;
    }
}
