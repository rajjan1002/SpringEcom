package com.telusko.SpringEcom.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {
    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        return builder.build();
    }
}

//Spring Boot starts
//Reads @Configuration class
//Finds @Bean method
//Injects ChatClient.Builder
//Calls builder.build()
//Registers ChatClient as a bean
//You can now use it in controllers/services