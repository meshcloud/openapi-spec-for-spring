# OpenAPI Spec for Spring

[![build](https://github.com/meshcloud/openapi-spec-for-spring/actions/workflows/build.yml/badge.svg?branch=spring-boot-4.x)](https://github.com/meshcloud/openapi-spec-for-spring/actions/workflows/build.yml)
[![Quality Gate Status](https://sonarcloud.io/api/project_badges/measure?project=meshcloud_openapi-spec-for-spring&branch=spring-boot-4.x&metric=alert_status)](https://sonarcloud.io/summary/overall?id=meshcloud_openapi-spec-for-spring&branch=spring-boot-4.x)
[![Coverage](https://sonarcloud.io/api/project_badges/measure?project=meshcloud_openapi-spec-for-spring&branch=spring-boot-4.x&metric=coverage)](https://sonarcloud.io/summary/overall?id=meshcloud_openapi-spec-for-spring&branch=spring-boot-4.x)

This library builds an [OpenAPI 3](https://github.com/OAI/OpenAPI-Specification) spec at runtime for a
[Spring Boot](https://spring.io/projects/spring-boot) application. It reads the Spring WebMVC handler methods and
their [Swagger annotations](https://github.com/swagger-api/swagger-core/tree/master/modules/swagger-annotations).

Each part of the build is a Spring bean that Spring Boot auto-configures with `@ConditionalOnMissingBean`. To change a
part, define your own bean of the same type. The interfaces you can implement, such as filters and customizers, are in
the [api module](openapi-spec-for-spring-api/src/main/java/io/meshcloud/openapispecforspring/common).

The library does not depend on the swagger-core or swagger-models modules.

## Origin

This project is a hard fork of
[qaware/openapi-generator-for-spring](https://github.com/qaware/openapi-generator-for-spring), written by QAware GmbH.
Thanks to QAware for the original work. meshcloud GmbH maintains this fork under the Apache License 2.0, see
[LICENSE.txt](LICENSE.txt) and [NOTICE](NOTICE).

## Getting started

The artifacts are in the GitHub Packages Maven repository `https://maven.pkg.github.com/meshcloud/openapi-spec-for-spring`.
GitHub Packages needs a GitHub token with the `read:packages` scope, also for public packages.

```groovy
repositories {
  maven {
    url = 'https://maven.pkg.github.com/meshcloud/openapi-spec-for-spring'
    credentials {
      username = providers.gradleProperty('gpr.user').orNull
      password = providers.gradleProperty('gpr.token').orNull
    }
  }
}

dependencies {
  implementation('io.meshcloud.openapispecforspring:openapi-spec-for-spring-boot4-starter:1.0.0')
}
```

Put `gpr.user` and `gpr.token` in `~/.gradle/gradle.properties`.

When the application runs, it serves the spec at `/v3/api-docs` as JSON. It also serves YAML to requests that accept
YAML when the application has `tools.jackson.dataformat:jackson-dataformat-yaml` on its classpath. See
the [WebMVC demo](demo/openapi-spec-for-spring-demo-webmvc).

## Jackson

The library derives the schemas with Jackson 3 (`tools.jackson`), the version that Spring Boot 4 writes the responses
with. Its interfaces, for example `SchemaCustomizer`, take Jackson 3 types such as `tools.jackson.databind.JavaType`.

The library's own mapper has the defaults of Jackson 2 (`configureForJackson2()`), so the spec of an application
stays the same when the application moves from Spring Boot 3. To derive the schemas from the application's own Jackson
configuration, define an `OpenApiObjectMapperSupplier` bean that returns the application's `JsonMapper` for
`SCHEMA_BUILDING`.

For the format of `java.time` types, the library reads the `JsonMapper` bean that Spring Boot configures.

## Spring Data

When the application has Spring Data and `org.springframework.boot:spring-boot-data-commons` on its classpath, the
spec describes a `Pageable` handler parameter as the query parameters for page, size and sort.

## Spring HATEOAS

When the application has Spring HATEOAS on its classpath, the spec describes every `RepresentationModel` in the HAL
format:

* A `RepresentationModel` subclass gets `_links` in place of `links`.
* `EntityModel<T>` is `allOf` the schema of `T` and an object with `_links`.
* `CollectionModel<T>` has `_embedded` with the content under its collection relation, and `_links`. The relation
  comes from the application's `LinkRelationProvider`, so `@Relation` applies.
* `PagedModel<T>` also has `page`.
* `_links` and `page` are `readOnly` and not required, because Spring HATEOAS leaves out empty links and a
  `PagedModel` can have no page metadata.

The spec does not check the media type of the response, so a `RepresentationModel` that the application also serves
as plain JSON still gets the HAL schema. Set `openapi-spec-for-spring.hateoas.enabled=false` to turn the HAL schemas
off.

## Branches and versions

Each Spring Boot major version has its own branch. The Spring Boot major is part of the artifactId:

| Spring Boot | Branch                                                                                         | Artifacts                         |
|-------------|------------------------------------------------------------------------------------------------|-----------------------------------|
| 4           | `spring-boot-4.x`, the default branch                                                          | `openapi-spec-for-spring-boot4-*` |
| 3           | [`spring-boot-3.x`](https://github.com/meshcloud/openapi-spec-for-spring/tree/spring-boot-3.x) | `openapi-spec-for-spring-boot3-*` |

For Spring Boot 3, read the README on the `spring-boot-3.x` branch.

A release is a tag `<branch>-v<semver>` on that branch, for example `spring-boot-4.x-v1.0.0`. The artifact version is
the semver part, here `1.0.0`.

Each push to `spring-boot-4.x` also publishes the version `spring-boot-4.x-SNAPSHOT`, and each pull request from a
branch of this repository publishes `spring-boot-4.x-PR-<number>-SNAPSHOT`, which is deleted when the pull request
closes. To try a change before its release, depend on such a version, for example
`io.meshcloud.openapispecforspring:openapi-spec-for-spring-boot4-starter:spring-boot-4.x-SNAPSHOT`.

## Configuration properties

All properties have the prefix `openapi-spec-for-spring`:

* [OpenApiConfigurationProperties](openapi-spec-for-spring-common/src/main/java/io/meshcloud/openapispecforspring/common/OpenApiConfigurationProperties.java)
* [OpenApiInfoConfigurationProperties](openapi-spec-for-spring-common/src/main/java/io/meshcloud/openapispecforspring/common/info/OpenApiInfoConfigurationProperties.java)
* [OpenApiHateoasConfigurationProperties](openapi-spec-for-spring-hateoas/src/main/java/io/meshcloud/openapispecforspring/hateoas/OpenApiHateoasConfigurationProperties.java)
* [OpenApiDataConfigurationProperties](openapi-spec-for-spring-data/src/main/java/io/meshcloud/openapispecforspring/data/OpenApiDataConfigurationProperties.java)
* [Java8TimeTypeResolverConfigurationProperties](openapi-spec-for-spring-common/src/main/java/io/meshcloud/openapispecforspring/common/schema/resolver/type/extension/java8/Java8TimeTypeResolverConfigurationProperties.java)

## Build

The build needs [Nix](https://nixos.org) with flakes:

```shell
nix develop --command ./gradlew build
```

The coverage report of all modules is in `openapi-spec-for-spring-test/build/reports/jacoco/testCodeCoverageReport/`.
