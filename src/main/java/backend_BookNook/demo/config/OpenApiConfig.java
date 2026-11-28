package backend_BookNook.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bookNookOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BookNook API")
                        .description("API REST para la tienda BookNook")
                        .version("1.0.0"));
    }
}
