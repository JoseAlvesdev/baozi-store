
package br.com.baozistore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Baozi Store API")
                        .description(
                                "API REST para gerenciamento de clientes, produtos e pedidos de uma loja especializada em pães chineses."
                        )
                        .version("v1")
                        .contact(new Contact()
                                .name("José Alves")
                        )
                );
    }
}
