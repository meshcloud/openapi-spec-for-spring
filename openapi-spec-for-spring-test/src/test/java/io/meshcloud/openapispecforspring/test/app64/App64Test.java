package io.meshcloud.openapispecforspring.test.app64;

import io.meshcloud.openapispecforspring.test.AbstractOpenApiSpecWebMvcIntTest;
import org.springframework.test.context.TestPropertySource;

@TestPropertySource(properties = "spring.jackson.use-jackson2-defaults=true")
class App64Test extends AbstractOpenApiSpecWebMvcIntTest {}
