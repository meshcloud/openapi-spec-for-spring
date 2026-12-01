package io.meshcloud.openapispecforspring.test.app57;

import java.util.List;
import org.springframework.context.annotation.Configuration;
import org.springframework.hateoas.config.HypermediaMappingInformation;
import org.springframework.hateoas.mediatype.MessageResolver;
import org.springframework.hateoas.mediatype.hal.CurieProvider;
import org.springframework.hateoas.mediatype.hal.HalJacksonModule;
import org.springframework.hateoas.server.LinkRelationProvider;
import org.springframework.http.MediaType;
import tools.jackson.databind.JacksonModule;
import tools.jackson.databind.json.JsonMapper;

@Configuration
class App57HalMediaTypeConfiguration implements HypermediaMappingInformation {

    private final LinkRelationProvider linkRelationProvider;

    App57HalMediaTypeConfiguration(LinkRelationProvider linkRelationProvider) {
        this.linkRelationProvider = linkRelationProvider;
    }

    @Override
    public List<MediaType> getMediaTypes() {
        return App57MediaTypes.ALL;
    }

    @Override
    public JsonMapper.Builder configureJsonMapper(JsonMapper.Builder builder) {
        return builder.addModule(getJacksonModule())
                .handlerInstantiator(new HalJacksonModule.HalHandlerInstantiator(
                        linkRelationProvider, CurieProvider.NONE, MessageResolver.DEFAULTS_ONLY));
    }

    @Override
    public JacksonModule getJacksonModule() {
        return new HalJacksonModule();
    }
}
