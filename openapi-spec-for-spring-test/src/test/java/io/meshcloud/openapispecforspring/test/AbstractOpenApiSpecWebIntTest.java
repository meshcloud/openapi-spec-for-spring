package io.meshcloud.openapispecforspring.test;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.web.server.autoconfigure.ServerProperties;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureTestRestTemplate
public abstract class AbstractOpenApiSpecWebIntTest {

    @Autowired
    private ServerProperties serverProperties;

    @Autowired
    private TestRestTemplate testRestTemplate;

    @LocalServerPort
    private int serverPort;

    protected String getResponseBody(String path) {
        ResponseEntity<String> entity = getResponseEntity(path);
        assertThat(entity.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(entity.getBody()).isNotNull();
        return entity.getBody();
    }

    protected ResponseEntity<String> getResponseEntity(String path) {
        return getResponseEntity(path, new HttpHeaders());
    }

    protected ResponseEntity<String> getResponseEntity(String path, HttpHeaders requestHeaders) {
        HttpEntity<Void> entity = new HttpEntity<>(null, requestHeaders);
        return testRestTemplate.exchange(buildHost() + path, HttpMethod.GET, entity, String.class);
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
