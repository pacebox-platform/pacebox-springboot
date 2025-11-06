package tech.mhuang.pacebox.springboot.autoconfiguration.rest;

import org.springframework.boot.context.properties.ConfigurationProperties;
import tech.mhuang.pacebox.springboot.autoconfiguration.ConfigConsts;

/**
 * restClient properties
 *
 * @author mhuang
 */
@ConfigurationProperties(prefix = ConfigConsts.RESTCLIENT)
public class RestClientProperties extends RestProperties {

    /**
     * open restClient enable default false
     */
    private boolean enable;
}
