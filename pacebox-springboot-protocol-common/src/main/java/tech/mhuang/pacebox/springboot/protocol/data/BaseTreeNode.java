package tech.mhuang.pacebox.springboot.protocol.data;

import java.util.List;

/**
 * 通用树形结构
 *
 * @author mhuang
 * @since 1.1.2
 */
public class BaseTreeNode<Id, T extends BaseTreeNode<Id, T>> {

    /**
     * 当前节点id
     */
    private Id id;

    /**
     * 当前节点名称
     */
    private String name;

    /**
     * 父节点id
     */
    private Id parentId;

    /**
     * 父节点名称
     */
    private String parentName;

    /**
     * 子节点列表
     */
    private List<T> children;

    /**
     * 排序值
     */
    private Integer sorted;

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Id getParentId() {
        return parentId;
    }

    public void setParentId(Id parentId) {
        this.parentId = parentId;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public List<T> getChildren() {
        return children;
    }

    public void setChildren(List<T> children) {
        this.children = children;
    }

    public Integer getSorted() {
        return sorted;
    }

    public void setSorted(Integer sorted) {
        this.sorted = sorted;
    }
}
