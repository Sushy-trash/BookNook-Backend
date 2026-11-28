
package backend_BookNook.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookNookOpenAPI() {

        final String esquemaSeguridad = "Bearer Authentication";

        return new OpenAPI()
                .info(new Info()
                        .title("BookNook API")
                        .description("API REST para la tienda BookNook")
                        .version("1.0.0"))
                .addSecurityItem(new SecurityRequirement()
                        .addList(esquemaSeguridad))
                .components(new Components()
                        .addSecuritySchemes(esquemaSeguridad,
                                new SecurityScheme()
                                        .name(esquemaSeguridad)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")));
    }
}
