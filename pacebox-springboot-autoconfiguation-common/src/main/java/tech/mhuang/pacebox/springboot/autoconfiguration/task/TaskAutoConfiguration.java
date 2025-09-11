package tech.mhuang.pacebox.springboot.autoconfiguration.task;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.util.ErrorHandler;
import tech.mhuang.pacebox.core.sugar.Attempt;
import tech.mhuang.pacebox.core.util.ObjectUtil;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;
import tech.mhuang.pacebox.springboot.core.task.ISingleDymanicTask;
import tech.mhuang.pacebox.springboot.core.task.SingleDymanicTask;
import tech.mhuang.pacebox.springboot.core.task.SingleJobTaskConst;

/**
 * 任务自动注入类
 *
 * @author mhuang
 * @since 1.0.0
 */
@Configuration
@ConditionalOnClass(ISingleDymanicTask.class)
@ConditionalOnProperty(prefix = ConfigConsts.TASK, name = ConfigConsts.ENABLE, havingValue = ConfigConsts.TRUE)
@EnableConfigurationProperties(TaskProperties.class)
public class TaskAutoConfiguration {

    public final TaskProperties properties;

    public TaskAutoConfiguration(TaskProperties properties) {
        this.properties = properties;
    }

    @Bean
    @ConditionalOnMissingBean(name = SingleJobTaskConst.TASK_POOL_BEAN_NAME)
    public ThreadPoolTaskScheduler singlePoolTask() {
        ThreadPoolTaskScheduler scheduler = new ThreadPoolTaskScheduler();
        scheduler.setPoolSize(properties.getPoolSize());
        scheduler.setBeanName(properties.getName());
        scheduler.setRemoveOnCancelPolicy(properties.getRemoveOnCancelPolicy());
        scheduler.setContinueExistingPeriodicTasksAfterShutdownPolicy(properties.getContinueExistingPeriodicTasksAfterShutdownPolicy());
        scheduler.setExecuteExistingDelayedTasksAfterShutdownPolicy(properties.getContinueExistingPeriodicTasksAfterShutdownPolicy());
        if (ObjectUtil.isNotEmpty(properties.getErrorHandler())) {
            ErrorHandler errorHandler = Attempt.supply(() -> properties.getErrorHandler().getDeclaredConstructor().newInstance()).get();
            scheduler.setErrorHandler(errorHandler);
        }
        scheduler.initialize();
        return scheduler;
    }

    @Bean
    @ConditionalOnBean(name = SingleJobTaskConst.TASK_POOL_BEAN_NAME)
    @ConditionalOnMissingBean(name = SingleJobTaskConst.TASK_SINGLE_JOB_NAME)
    public ISingleDymanicTask singleJob(ThreadPoolTaskScheduler singlePoolTask) {
        ISingleDymanicTask singleDymanicTask = new SingleDymanicTask();
        singleDymanicTask.addThreadPoolTaskScheduler(singlePoolTask);
        return singleDymanicTask;
    }
}
