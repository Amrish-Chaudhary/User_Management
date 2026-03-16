package com.assignment.userManagement.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;

@Configuration
public class WebClientConfig {

    @Value("${json.api.url}")
    private String jsonApiUrl;


    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        HttpClient httpClient = HttpClient.create()
                .responseTimeout(Duration.ofSeconds(5)); // Set a timeout of 5 seconds

        return WebClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com") // Set a default base URL
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .build();

    }
}
