package io.meshcloud.openapispecforspring.common.paths;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.springframework.web.bind.annotation.RequestMethod;

class SpringWebRequestMethodEnumMapperTest {
    @Test
    void mapsEveryRequestMethodButQuery() {
        assertThat(Stream.of(RequestMethod.values())
                        .filter(method -> method != RequestMethod.QUERY)
                        .map(Enum::name))
                .containsExactlyInAnyOrderElementsOf(
                        Stream.of(io.meshcloud.openapispecforspring.model.path.RequestMethod.values())
                                .map(Enum::name)
                                .toList());
    }

    @Test
    void dropsQuery() {
        assertThat(new SpringWebRequestMethodEnumMapper().map(List.of(RequestMethod.GET, RequestMethod.QUERY)))
                .containsExactly(io.meshcloud.openapispecforspring.model.path.RequestMethod.GET);
    }
}
