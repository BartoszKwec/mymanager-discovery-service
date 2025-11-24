package pl.kwec.mymanagerdiscoveryservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.netflix.eureka.server.EurekaServerConfigBean;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class MymanagerDiscoveryServiceApplicationTests {

    @Autowired(required = false)
    private EurekaServerConfigBean eurekaServerConfigBean;

    @Test
    void contextLoads() {
        assertThat(eurekaServerConfigBean).isNotNull();
    }

    @Test
    void eurekaServerIsEnabled() {
        assertThat(eurekaServerConfigBean.shouldEnableSelfPreservation()).isFalse();
    }
}
