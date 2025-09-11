package tech.mhuang.pacebox.springboot.wechat.wechat.common.pool;

import tech.mhuang.pacebox.core.exception.BusinessException;
import tech.mhuang.pacebox.core.pool.BaseExecutor;
import tech.mhuang.pacebox.core.reflect.DefaultReflectInvoke;
import tech.mhuang.pacebox.springboot.core.spring.reflect.SpringReflectInvoke;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.pool.service.ExecuteService;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.pool.thread.SubscribeThread;
import tech.mhuang.pacebox.springboot.wechat.wechat.common.pool.thread.TextThread;

import java.lang.reflect.InvocationTargetException;

/**
 * 微信执行事件
 *
 * @author mhuang
 * @since 1.0.0
 */
public class ExecutorEventWechat {

    public ExecutorEventWechat() {

    }

    public BaseExecutor getEventService() {
        return eventService;
    }

    public void setEventService(BaseExecutor eventService) {
        this.eventService = eventService;
    }

    private BaseExecutor eventService;

    public void subscribe(String openId, String status, ExecuteService weChatService) {
        eventService.execute(new SubscribeThread(openId, status, weChatService));
    }

    public void subscribeEventOther(String openId, String status, String eventKey, ExecuteService weChatService) {
        eventService.execute(new SubscribeThread(openId, status, eventKey, weChatService));
    }

    public void textMsg(String openId, String content, ExecuteService weChatService) {
        eventService.execute(new TextThread(openId, content, weChatService));
    }


    /**
     * 其他方式调用线程池处理（异步）
     *
     * @param clazz  需要调用的class（支持直接传class，采用jdk反射调用方式，传入beanName 代表使用spring代码方式）
     *               spring代理方式支持service（dao 自动引入）方式 。 JDK 需要自己做处理
     * @param method 调用的方法
     */
    public void other(final Object clazz, final String method) {
        eventService.execute(() -> localCall(clazz, method));
    }

    /**
     * 其他方式调用线程池处理（异步）
     *
     * @param clazz  需要调用的class（支持直接传class，采用jdk反射调用方式，传入beanName 代表使用spring代码方式）
     *               spring代理方式支持service（dao 自动引入）方式 。 JDK 需要自己做处理
     * @param method 调用的方法
     * @param param  传输的值
     */
    public void other(final Object clazz, final String method, final Object param) {
        eventService.execute(() -> localCall(clazz, method, param));
    }

    private void localCall(Object clazz, String method, Object... param) {
        if (clazz instanceof Class<?> classValue) {
            try {
                new DefaultReflectInvoke().getMethodToValue(classValue, method, param);
            } catch (NoSuchMethodException | SecurityException | IllegalAccessException
                     | IllegalArgumentException | InvocationTargetException | InstantiationException e) {
                throw new BusinessException(e);
            }
        } else {
            try {
                new SpringReflectInvoke().getMethodToValue((String) clazz, method, param);
            } catch (NoSuchMethodException | SecurityException | IllegalAccessException
                     | IllegalArgumentException | InvocationTargetException e) {
                throw new BusinessException(e);
            }
        }
    }

    /**
     * 其他方式调用线程池处理（异步）
     *
     * @param clazz  需要调用的class（支持直接传class，采用jdk反射调用方式，传入beanName 代表使用spring代码方式）
     *               spring代理方式支持service（dao 自动引入）方式 。 JDK 需要自己做处理
     * @param method 调用的方法
     * @param params 传输的值
     */
    public void other(final Object clazz, final String method, final Object... params) {
        eventService.execute(() -> localCall(clazz, method, params));
    }
}
