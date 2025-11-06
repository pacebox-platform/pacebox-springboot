package tech.mhuang.pacebox.springboot.autoconfiguration.trace.redis;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

import java.util.Set;

/**
 * redis埋点
 *
 * @author mhuang
 * @since 1.0.0
 */
@ConfigurationProperties(prefix = ConfigConsts.TRACE_REDIS)
public class TraceRedisProperties {

    private boolean enable;

    private Set<String> ignoreCommand;

    private Set<String> defaultIgnoreCommand = Set.of("PING", "HELLO", "INFO");

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public Set<String> getIgnoreCommand() {
        return ignoreCommand;
    }

    public void setIgnoreCommand(Set<String> ignoreCommand) {
        this.ignoreCommand = ignoreCommand;
    }

    public Set<String> getDefaultIgnoreCommand() {
        return defaultIgnoreCommand;
    }

    public void setDefaultIgnoreCommand(Set<String> defaultIgnoreCommand) {
        this.defaultIgnoreCommand = defaultIgnoreCommand;
    }
}
