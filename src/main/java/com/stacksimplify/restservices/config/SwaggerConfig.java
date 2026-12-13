package com.stacksimplify.restservices.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI api() {
		return new OpenAPI().info(new Info().title("Spring Boot Building Blocks API").version("v1")
				.description("REST API documentation"));
	}

	@Bean
	public GroupedOpenApi userApi() {
		return GroupedOpenApi.builder().group("user-api").packagesToScan("com.stacksimplify.restservices.controllers")
				.pathsToMatch("/users/**").build();
	}

	// Swagger Meta Data - http://localhost:8080/v3/api-docs

	// Swagger URl = http://localhost:8080/swagger-ui/index.html
}
