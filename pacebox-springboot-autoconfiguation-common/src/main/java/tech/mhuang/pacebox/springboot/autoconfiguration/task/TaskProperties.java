package tech.mhuang.pacebox.springboot.autoconfiguration.task;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.util.ErrorHandler;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * task properties
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.TASK)
public class TaskProperties {

    /**
     * default task enable is <code>FALSE</code>
     */
    private boolean enable;

    /**
     * default name is <code>defaultInterTask</code>
     */
    private String name = "defaultInterTask";

    private Boolean removeOnCancelPolicy = Boolean.FALSE;

    private Boolean continueExistingPeriodicTasksAfterShutdownPolicy = Boolean.FALSE;

    private Boolean executeExistingDelayedTasksAfterShutdownPolicy = Boolean.TRUE;

    private Class<ErrorHandler> errorHandler;
    /**
     * default pool is <code>50</code>
     */
    private int poolSize = 50;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getRemoveOnCancelPolicy() {
        return removeOnCancelPolicy;
    }

    public void setRemoveOnCancelPolicy(Boolean removeOnCancelPolicy) {
        this.removeOnCancelPolicy = removeOnCancelPolicy;
    }

    public Boolean getContinueExistingPeriodicTasksAfterShutdownPolicy() {
        return continueExistingPeriodicTasksAfterShutdownPolicy;
    }

    public void setContinueExistingPeriodicTasksAfterShutdownPolicy(Boolean continueExistingPeriodicTasksAfterShutdownPolicy) {
        this.continueExistingPeriodicTasksAfterShutdownPolicy = continueExistingPeriodicTasksAfterShutdownPolicy;
    }

    public Boolean getExecuteExistingDelayedTasksAfterShutdownPolicy() {
        return executeExistingDelayedTasksAfterShutdownPolicy;
    }

    public void setExecuteExistingDelayedTasksAfterShutdownPolicy(Boolean executeExistingDelayedTasksAfterShutdownPolicy) {
        this.executeExistingDelayedTasksAfterShutdownPolicy = executeExistingDelayedTasksAfterShutdownPolicy;
    }

    public Class<ErrorHandler> getErrorHandler() {
        return errorHandler;
    }

    public void setErrorHandler(Class<ErrorHandler> errorHandler) {
        this.errorHandler = errorHandler;
    }

    public int getPoolSize() {
        return poolSize;
    }

    public void setPoolSize(int poolSize) {
        this.poolSize = poolSize;
    }
}
