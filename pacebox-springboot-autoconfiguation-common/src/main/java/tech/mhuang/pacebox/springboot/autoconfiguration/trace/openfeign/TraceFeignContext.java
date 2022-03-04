package tech.mhuang.pacebox.springboot.autoconfiguration.trace.openfeign;

import feign.Client;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.cloud.openfeign.FeignContext;

/**
 * 埋点逻辑实现
 *
 * @author mhuang
 * @since 2021.0.0.4
 */
public class TraceFeignContext extends FeignContext {

    private FeignContext delegateContext;

    public TraceFeignContext(FeignContext delegateContext) {
        this.delegateContext = delegateContext;
    }

    @Override
    public <T> T getInstance(String name, Class<T> type) {
        T object = this.delegateContext.getInstance(name, type);
        return (T) this.wrapperFeignClient(object);
    }

    private Object wrapperFeignClient(Object bean) {
        if (bean instanceof Client) {
            return newTraceFeignClient((Client) bean);
        }
        return bean;
    }

    private TraceFeignClient newTraceFeignClient(Client delegate) {
        return new TraceFeignClient(delegate);
    }
}
