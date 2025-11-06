package tech.mhuang.pacebox.springboot.core.json;

import tech.mhuang.pacebox.core.dict.BasicDict;
import tech.mhuang.pacebox.json.BaseJsonService;

import java.util.List;
import java.util.Map;

/**
 * json tool
 *
 * @author mhuang
 * @since 1.0.0
 */
public class JsonUtil {

    private static BaseJsonService jsonConverter;

    /**
     * 设置转换器
     *
     * @param jsonService json转换器
     */
    public static void setJsonConverter(BaseJsonService jsonService) {
        JsonUtil.jsonConverter = jsonService;
    }

    /**
     * 切换转换
     *
     * @param jsonService json转换器
     */
    public static void changeJson(BaseJsonService jsonService) {
        jsonConverter = jsonService;
    }

    /**
     * 转string
     *
     * @param data 对象
     * @param <T>  对象类型
     * @return string
     */
    public static <T> String toString(T data) {
        return jsonConverter.toString(data);
    }

    /**
     * convert to map
     *
     * @param data data
     * @param <T>  data type
     * @return map
     */
    public static <T> Map toMap(T data) {
        return jsonConverter.toMap(data);
    }

    /**
     * convert to dict
     *
     * @param data data
     * @param <T>  data type
     * @return dict
     */
    public static <T> BasicDict toDict(T data) {
        return jsonConverter.toDict(data);
    }

    public static <T> T toData(String data, Class<T> clazz) {
        return jsonConverter.toData(data, clazz);
    }

    public static <T> List<T> toList(String data, Class<T> clazz) {
        return jsonConverter.toList(data, clazz);
    }

    public static <T> List<Map> toListMap(List<T> data) {
        return jsonConverter.toListMap(data);
    }
}
