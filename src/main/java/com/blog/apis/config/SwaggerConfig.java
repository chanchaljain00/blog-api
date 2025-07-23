package com.blog.apis.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {

    private static final String SWAGGER_API_VERSION = "1.0";
    private static final String SCHEME_NAME = "Bearer Authentication";

    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
        .info(new Info()
        .title("Blog Apis Documentation")
        .version(SWAGGER_API_VERSION)
        .description("This is a sample blog apis documentation using Swagger")
        .termsOfService("https://www.blogapis.com/terms")
        .license(new License()
            .name("Apache 2.0")
            .url("https://www.apache.org/licenses/LICENSE-2.0.html"))
        )
        .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME))
        .components(new Components()
        .addSecuritySchemes(SCHEME_NAME, new SecurityScheme()
        .type(SecurityScheme.Type.HTTP)
        .bearerFormat("JWT")
        .scheme("bearer")
        .description("Use your JWT token as Bearer token in the Authorization header")
        ));
    }

}
