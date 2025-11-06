package tech.mhuang.pacebox.springboot.core.permission.extra;

import tech.mhuang.pacebox.springboot.core.permission.annotation.Permission;

/**
 * 不执行
 *
 * @author mhuang
 * @since 1.0.0
 */
public class NoLoopPermissionManager implements IPermissionManager {


    /**
     * 留空
     */
    public NoLoopPermissionManager() {

    }

    /**
     * 无需执行
     *
     * @param permissionUser 权限参数
     */
    @Override
    public void permission(Permission permissionUser) {

    }
}
