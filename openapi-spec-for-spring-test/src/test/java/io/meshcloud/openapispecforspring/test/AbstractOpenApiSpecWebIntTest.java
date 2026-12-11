package io.meshcloud.openapispecforspring.test;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.web.server.autoconfigure.ServerProperties;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureRestTestClient
public abstract class AbstractOpenApiSpecWebIntTest {

    @Autowired
    private ServerProperties serverProperties;

    @Autowired
    private RestTestClient restTestClient;

    @LocalServerPort
    private int serverPort;

    protected String getResponseBody(String path) {
        String body = restTestClient
                .get()
                .uri(buildHost() + path)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .returnResult()
                .getResponseBody();
        assertThat(body).isNotNull();
        return body;
    }

    protected String buildHost() {
        return buildHost("http://localhost:" + serverPort);
    }

    protected String buildHost(String host) {
        return host + getContextPath();
    }

    private String getContextPath() {
        if (serverProperties.getServlet() == null) {
            return "";
        }
        if (StringUtils.isBlank(serverProperties.getServlet().getContextPath())) {
            return "";
        }
        return serverProperties.getServlet().getContextPath();
    }
}
