package tech.mhuang.pacebox.springboot.redis.lock;


/**
 * 锁
 *
 * @author mhuang
 * @since 1.0.0
 */

public class Lock {
    private String name;
    private String value;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
