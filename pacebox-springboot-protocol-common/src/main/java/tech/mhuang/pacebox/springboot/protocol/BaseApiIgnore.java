package tech.mhuang.pacebox.springboot.protocol;


/**
 * 通用API忽略
 *
 * @author mhuang
 * @since 1.0.0
 */
public class BaseApiIgnore {

    /**
     * 用户id
     *
     * @hidden
     */
    private String userId;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
