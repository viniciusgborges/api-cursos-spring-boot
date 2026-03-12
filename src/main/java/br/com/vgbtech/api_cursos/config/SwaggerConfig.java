package br.com.vgbtech.api_cursos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(apiInfo())
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Desenvolvimento")
                ));
    }

    private Info apiInfo() {
        return new Info()
                .title("API Cursos")
                .description("""
                        API RESTful para gerenciamento de cursos online.

                        ## Recursos disponíveis
                        - **Cursos** — criação, listagem, atualização, exclusão e controle de status

                        ## Filtros de listagem
                        Utilize os parâmetros `name` e `category` para filtrar cursos por nome ou categoria (busca parcial, case-insensitive).
                        """)
                .version("1.0.0")
                .contact(new Contact()
                        .name("VGBTech")
                        .email("viniciusg.borges@outlook.com.br"))
                .license(new License()
                        .name("MIT License")
                        .url("https://opensource.org/licenses/MIT"));
    }

}
