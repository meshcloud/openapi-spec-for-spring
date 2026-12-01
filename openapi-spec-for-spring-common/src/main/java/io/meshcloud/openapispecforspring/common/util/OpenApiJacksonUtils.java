/*-
 * #%L
 * OpenAPI Spec for Spring :: Common
 * %%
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

package io.meshcloud.openapispecforspring.common.util;

import io.meshcloud.openapispecforspring.common.schema.resolver.SchemaResolver;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import tools.jackson.databind.BeanDescription;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.cfg.MapperConfig;
import tools.jackson.databind.introspect.AnnotatedClass;
import tools.jackson.databind.introspect.ClassIntrospector;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class OpenApiJacksonUtils {

    public static MapperConfig<?> mapperConfig(ObjectMapper objectMapper, SchemaResolver.Mode mode) {
        if (mode == SchemaResolver.Mode.FOR_DESERIALIZATION) {
            return objectMapper.deserializationConfig();
        } else if (mode == SchemaResolver.Mode.FOR_SERIALIZATION) {
            return objectMapper.serializationConfig();
        }
        throw new IllegalStateException("Cannot find mapper config for schema resolver mode " + mode);
    }

    public static BeanDescription introspect(ObjectMapper objectMapper, SchemaResolver.Mode mode, JavaType javaType) {
        ClassIntrospector classIntrospector = mapperConfig(objectMapper, mode).classIntrospectorInstance();
        AnnotatedClass classInfo = classIntrospector.introspectClassAnnotations(javaType);
        return mode == SchemaResolver.Mode.FOR_DESERIALIZATION
                ? classIntrospector.introspectForDeserialization(javaType, classInfo)
                : classIntrospector.introspectForSerialization(javaType, classInfo);
    }
}
