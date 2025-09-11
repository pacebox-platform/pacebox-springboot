package tech.mhuang.pacebox.springboot.core.task;

import java.util.concurrent.ScheduledFuture;

/**
 * 单机版本的任务实体
 *
 * @author mhuang
 * @since 1.0.0
 */

public class SingleInterjob {

    public SingleInterjob() {

    }

    public SingleInterjob(ScheduledFuture<?> future, Runnable runnable, String cron, Long period) {
        this.future = future;
        this.runnable = runnable;
        this.cron = cron;
        this.period = period;
    }

    /**
     * 回调的信息
     */
    private ScheduledFuture<?> future;

    /**
     * 执行的接口
     */
    private Runnable runnable;

    /**
     * cron表达式
     */
    private String cron;

    /**
     * 间隔秒数
     */
    private Long period;

    public ScheduledFuture<?> getFuture() {
        return future;
    }

    public void setFuture(ScheduledFuture<?> future) {
        this.future = future;
    }

    public Runnable getRunnable() {
        return runnable;
    }

    public void setRunnable(Runnable runnable) {
        this.runnable = runnable;
    }

    public String getCron() {
        return cron;
    }

    public void setCron(String cron) {
        this.cron = cron;
    }

    public Long getPeriod() {
        return period;
    }

    public void setPeriod(Long period) {
        this.period = period;
    }
}
