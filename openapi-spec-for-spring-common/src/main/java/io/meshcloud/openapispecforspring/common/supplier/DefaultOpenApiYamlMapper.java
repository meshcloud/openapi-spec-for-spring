/*-
 * #%L
 * OpenAPI Spec for Spring :: Common
 * %%
 * Copyright (C) 2020-2023 QAware GmbH
 * Copyright (C) 2026 meshcloud GmbH
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

package io.meshcloud.openapispecforspring.common.supplier;

import static tools.jackson.dataformat.yaml.YAMLWriteFeature.MINIMIZE_QUOTES;
import static tools.jackson.dataformat.yaml.YAMLWriteFeature.WRITE_DOC_START_MARKER;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.meshcloud.openapispecforspring.model.OpenApi;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.dataformat.yaml.YAMLMapper;

public class DefaultOpenApiYamlMapper implements OpenApiYamlMapper {

    private static final ObjectMapper YAML_MAPPER = YAMLMapper.builder()
            .configureForJackson2()
            .enable(MINIMIZE_QUOTES)
            .disable(WRITE_DOC_START_MARKER)
            .changeDefaultPropertyInclusion(inclusion ->
                    JsonInclude.Value.construct(JsonInclude.Include.NON_NULL, JsonInclude.Include.NON_NULL))
            .build();

    @Override
    public String map(OpenApi openApi) {
        return YAML_MAPPER.writeValueAsString(openApi);
    }
}
