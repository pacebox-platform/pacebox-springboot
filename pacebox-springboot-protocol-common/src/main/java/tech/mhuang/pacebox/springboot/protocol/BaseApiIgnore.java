package tech.mhuang.pacebox.springboot.protocol;

import lombok.Data;

/**
 * 通用API忽略
 *
 * @author mhuang
 * @since 1.0.0
 */
@Data
public class BaseApiIgnore {

    /**
     * 用户id
     *
     * @hidden
     */
    private String userId;
}
