package tech.mhuang.pacebox.springboot.wechat.wechat.common.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serializable;
import java.util.List;

/**
 * 微信授权应答
 *
 * @author mhuang
 * @since 1.0.0
 */
public class WechatAuthAllReturn implements Serializable {

    @JsonProperty(value = WechatConsts.OPENID)
    private String openid;

    @JsonProperty(value = WechatConsts.NICKNAME)
    private String nickname;

    @JsonProperty(value = WechatConsts.SEX)
    private String sex;

    @JsonProperty(value = WechatConsts.PROVINCE)
    private String province;

    @JsonProperty(value = WechatConsts.CITY)
    private String city;

    @JsonProperty(value = WechatConsts.COUNTRY)
    private String country;

    @JsonProperty(value = WechatConsts.HEADIMGURL)
    private String headimgurl;

    @JsonProperty(value = WechatConsts.PRIVILEGE)
    private List<String> privilege;

    @JsonProperty(value = WechatConsts.UNIONID)
    private String unionid;

    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getHeadimgurl() {
        return headimgurl;
    }

    public void setHeadimgurl(String headimgurl) {
        this.headimgurl = headimgurl;
    }

    public List<String> getPrivilege() {
        return privilege;
    }

    public void setPrivilege(List<String> privilege) {
        this.privilege = privilege;
    }

    public String getUnionid() {
        return unionid;
    }

    public void setUnionid(String unionid) {
        this.unionid = unionid;
    }
}
