package com.example.VirtualBookstore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityScheme.In;
import io.swagger.v3.oas.models.security.SecurityScheme.Type;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger/OpenAPI configuration for Virtual Bookstore.
 *
 * ✅ Adds JWT Bearer authorization (Authorize button) ✅ Displays title,
 * description, version, contact, license ✅ Declares local/prod servers ✅
 * Creates an "admin" group to highlight endpoints needing admin token
 */
@Configuration
public class SwaggerConfig {

	/**
	 * Global OpenAPI spec with JWT Bearer security.
	 */
	@Bean
	public OpenAPI customOpenAPI() {
		// 1) SecurityScheme: JWT bearer
		SecurityScheme bearerAuth = new SecurityScheme().type(Type.HTTP).scheme("bearer").bearerFormat("JWT")
				.in(In.HEADER).name("Authorization"); // header name

		// 2) Security requirement: apply bearer to all operations by default
		SecurityRequirement securityRequirement = new SecurityRequirement().addList("bearerAuth");

		// 3) API metadata
		Info apiInfo = new Info().title("Virtual Bookstore API").version("v1.0.0").description("""
				Backend for Virtual Bookstore (Spring Boot 3, Spring Security JWT, JPA, PostgreSQL).

				**Auth flow**
				1) Register: POST /api/auth/register
				2) Login:    POST /api/auth/login  -> returns JWT
				3) Click 'Authorize' in Swagger and paste: Bearer <your-token>
				4) Call protected endpoints.

				**Admin access**
				Endpoints requiring admin are locked by Spring Security and
				method-level annotations (e.g., @PreAuthorize("hasRole('ADMIN')")).
				Use a token from an admin account to access them.
				""").contact(new Contact().name("Virtual Bookstore Team").email("support@example.com"))
				.license(new License().name("Apache 2.0").url("https://www.apache.org/licenses/LICENSE-2.0.html"));

		// 4) Servers (adjust as needed)
		Server local = new Server().url("http://localhost:8000").description("Local Development Server");
		Server prod = new Server().url("https://api.yourdomain.com").description("Production Server");

		// 5) Build OpenAPI
		return new OpenAPI().info(apiInfo).addServersItem(local).addServersItem(prod)
				.components(new Components().addSecuritySchemes("bearerAuth", bearerAuth))
				.addSecurityItem(securityRequirement);
	}

	/**
	 * Group "admin" endpoints for clarity in Swagger. These paths typically require
	 * an admin token to access.
	 *
	 * Note: Actual enforcement is done by Spring Security + @PreAuthorize.
	 */
	@Bean
	public GroupedOpenApi adminApi() {
		return GroupedOpenApi.builder().group("admin")
				// Put all admin-only paths here:
				.pathsToMatch("/api/admin/**", // general admin management
						"/api/books/**" // if CRUD on books is admin-only in your controllers
				).build();
	}

	/**
	 * Group "public" (or user) endpoints. You can adjust paths to match what you
	 * consider non-admin.
	 */
	@Bean
	public GroupedOpenApi publicApi() {
		return GroupedOpenApi.builder().group("public").pathsToMatch("/api/auth/**", "/api/books/**", // browsing/search
																										// typically
																										// public
				"/api/reviews/**", "/api/cart/**", "/api/orders/**", "/api/recommendations/**").build();
	}
}
