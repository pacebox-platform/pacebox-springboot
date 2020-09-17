package tech.mhuang.pacebox.springboot.core.service;

import tech.mhuang.pacebox.springboot.protocol.InsertInto;
import tech.mhuang.pacebox.springboot.protocol.data.Page;

import java.io.Serializable;
import java.util.List;

/**
 * 通用service层
 *
 * @author mhuang
 * @since 1.0.0
 */
public interface BaseService<T extends Serializable, Id> {

    /**
     * 获取单个实例
     *
     * @param t 查询的实例对象
     * @return T 实例
     */
    T get(T t);

    /**
     * 根据Id获取单个实例
     *
     * @param id 查询的主键id
     * @return T 实例
     */
    T getById(Id id);


    /**
     * 插入
     *
     * @param t 插入集合
     * @return 添加个数
     */
    int insert(T t);

    /**
     * 修改单个实例
     *
     * @param t 实例对象
     * @return int 修改成功的个数
     */
    int update(T t);

    /**
     * 修改单个实例所有的字段
     *
     * @param t 修改的实例
     * @return 修改成功的个数
     */
    int updateAll(T t);

    int delete(Id id);

    /**
     * 查询条数
     *
     * @param t 查询的实例
     * @return int 查询的个数
     */
    int count(T t);

    List<T> page(Page<T> page);

    int pageCount(Page<T> page);

    List<T> queryAll();

    List<T> query(T t);

    int insertInto(InsertInto<Id> into);
}
