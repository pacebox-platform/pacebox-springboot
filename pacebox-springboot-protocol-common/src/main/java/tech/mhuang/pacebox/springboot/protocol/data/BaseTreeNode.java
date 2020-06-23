package tech.mhuang.pacebox.springboot.protocol.data;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 通用树形结构
 *
 * @author mhuang
 * @since 1.1.2
 */
@Data
@EqualsAndHashCode(of = {"id"})
public class BaseTreeNode<T extends BaseTreeNode> {

    /**
     * 当前节点id
     */
    private String id;

    /**
     * 父节点id
     */
    private String parentId;

    /**
     * 子节点列表
     */
    private List<T> children;

}
