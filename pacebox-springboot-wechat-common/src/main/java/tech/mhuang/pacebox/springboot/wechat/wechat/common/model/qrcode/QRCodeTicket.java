package tech.mhuang.pacebox.springboot.wechat.wechat.common.model.qrcode;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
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
    @Setter
    @Getter
    @JSONField(name = WechatConsts.ACTION_NAME)
    private QRCODE_TYPE actionName;

    /**
     * 只有临时二维码有效。该二维码有效时间，以秒为单位。 最大不超过604800（即7天）。
     */
    @Setter
    @Getter
    @JSONField(name = WechatConsts.EXPRICE_SECONDS)
    private String expireSeconds;

    /**
     * 二维码详细信息
     */
    @Setter
    @Getter
    @JSONField(name = WechatConsts.ACTION_INFO)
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
        @Setter
        @Getter
        @JSONField(name = WechatConsts.SCENE_ID)
        private String sceneId;

        /**
         * 永久二维码采用
         */
        @Setter
        @Getter
        @JSONField(name = WechatConsts.SCENE_STR)
        private String sceneStr;
    }
}
