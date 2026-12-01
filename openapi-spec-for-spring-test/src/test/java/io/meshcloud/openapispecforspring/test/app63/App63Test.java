package io.meshcloud.openapispecforspring.test.app63;

import io.meshcloud.openapispecforspring.test.AbstractOpenApiSpecWebMvcIntTest;
import org.springframework.test.context.TestPropertySource;

@TestPropertySource(properties = "spring.jackson.use-jackson2-defaults=true")
class App63Test extends AbstractOpenApiSpecWebMvcIntTest {}
