package dev.ncotic.lrpcs;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories("dev.ncotic.lrpcs.repository")

@ConfigurationProperties("lrpcs")
public class AppConfig {

    public String svHost = "0.0.0.0";
    public int svPort = 8080;

    public String getSvHost() {
        return svHost;
    }

    public void setSvHost(String svHost) {
        this.svHost = svHost;
    }

    public int getSvPort() {
        return svPort;
    }

    public void setSvPort(int svPort) {
        this.svPort = svPort;
    }

}
