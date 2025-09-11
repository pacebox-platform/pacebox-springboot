package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.qrcode;

import com.fasterxml.jackson.annotation.JsonProperty;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.consts.WechatConsts;

import java.io.Serial;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 二维码
 *
 * @author mhuang
 * @since 1.0.0
 */
public class QRCodeTicket implements Serializable {


    public enum QRCODE_TYPE {
        /**
         * 临时二维码
         */
        QR_SCENE,
        /**
         * 永久二维码
         */
        QR_LIMIT_SCENE,
        /**
         * 永久二维码（字符串）
         */
        QR_LIMIT_STR_SCENE;

        @Override
        public String toString() {
            return QR_LIMIT_STR_SCENE.name();
        }

    }

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 二维码类型
     */
    @JsonProperty(WechatConsts.ACTION_NAME)
    private QRCODE_TYPE actionName;

    /**
     * 只有临时二维码有效。该二维码有效时间，以秒为单位。 最大不超过604800（即7天）。
     */
    @JsonProperty(WechatConsts.EXPRICE_SECONDS)
    private String expireSeconds;

    /**
     * 二维码详细信息
     */
    @JsonProperty(WechatConsts.ACTION_INFO)
    private Map<String, Scene> actionInfo = new HashMap<>();


    public void createTicket(String sceneId, QRCODE_TYPE qrcodeType) {
        setActionName(qrcodeType);
        Scene scene = new Scene();
        scene.setSceneId(sceneId);
        getActionInfo().put(WechatConsts.SCENE, scene);
    }

    public void createTicket(String sceneId, String expireSeconds, QRCODE_TYPE qrcodeType) {
        setActionName(qrcodeType);
        Scene scene = new Scene();
        scene.setSceneId(sceneId);
        setExpireSeconds(expireSeconds);
        getActionInfo().put(WechatConsts.SCENE, scene);
    }

    static class Scene {

        /**
         * 临时/永久二维码采用（数字）
         */
        @JsonProperty(WechatConsts.SCENE_ID)
        private String sceneId;

        /**
         * 永久二维码采用
         */
        @JsonProperty(WechatConsts.SCENE_STR)
        private String sceneStr;

        public String getSceneId() {
            return sceneId;
        }

        public void setSceneId(String sceneId) {
            this.sceneId = sceneId;
        }

        public String getSceneStr() {
            return sceneStr;
        }

        public void setSceneStr(String sceneStr) {
            this.sceneStr = sceneStr;
        }
    }

    public QRCODE_TYPE getActionName() {
        return actionName;
    }

    public void setActionName(QRCODE_TYPE actionName) {
        this.actionName = actionName;
    }

    public String getExpireSeconds() {
        return expireSeconds;
    }

    public void setExpireSeconds(String expireSeconds) {
        this.expireSeconds = expireSeconds;
    }

    public Map<String, Scene> getActionInfo() {
        return actionInfo;
    }

    public void setActionInfo(Map<String, Scene> actionInfo) {
        this.actionInfo = actionInfo;
    }
}
