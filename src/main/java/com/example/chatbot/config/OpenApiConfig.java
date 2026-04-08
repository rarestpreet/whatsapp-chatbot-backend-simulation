package com.example.chatbot.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI chatbotOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("WhatsApp Chatbot Webhook API")
                        .description("REST API to process webhook messages and retrieve persistent chat history by user.")
                        .version("v1")
                        .contact(new Contact()
                                .name("Chatbot Backend")
                                .email("support@example.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")));
    }
}
