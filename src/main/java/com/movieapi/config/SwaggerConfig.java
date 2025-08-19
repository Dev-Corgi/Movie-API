package com.movieapi.config;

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
    public OpenAPI movieApiOpenAPI() {
        Server devServer = new Server();
        devServer.setUrl("http://localhost:8080");
        devServer.setDescription("Server URL in Development environment");
        
        Contact contact = new Contact();
        contact.setEmail("developer@movieapi.com");
        contact.setName("Movie API Team");
        contact.setUrl("https://www.movieapi.com");
        
        License mitLicense = new License()
                .name("MIT License")
                .url("https://choosealicense.com/licenses/mit/");
        
        Info info = new Info()
                .title("Movie Info API")
                .version("1.0")
                .contact(contact)
                .description("RESTful API for movie information management. " +
                           "This API provides comprehensive movie information including " +
                           "details like title, genre, release year, director, cast, ratings, and synopsis.")
                .termsOfService("https://www.movieapi.com/terms")
                .license(mitLicense);
        
        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer));
    }
}
