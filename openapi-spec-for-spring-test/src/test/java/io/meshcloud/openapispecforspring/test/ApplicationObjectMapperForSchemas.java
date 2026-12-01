package io.meshcloud.openapispecforspring.test;

import io.meshcloud.openapispecforspring.common.supplier.DefaultOpenApiObjectMapperSupplier;
import io.meshcloud.openapispecforspring.common.supplier.OpenApiObjectMapperSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.json.JsonMapper;

@Configuration
public class ApplicationObjectMapperForSchemas {

    @Bean
    OpenApiObjectMapperSupplier openApiObjectMapperSupplier(JsonMapper applicationObjectMapper) {
        DefaultOpenApiObjectMapperSupplier defaultSupplier = new DefaultOpenApiObjectMapperSupplier();
        return purpose -> purpose == OpenApiObjectMapperSupplier.Purpose.SCHEMA_BUILDING
                ? applicationObjectMapper
                : defaultSupplier.get(purpose);
    }
}
