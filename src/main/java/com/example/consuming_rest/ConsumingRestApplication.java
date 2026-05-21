package com.example.consuming_rest;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestClient;


@SpringBootApplication
public class ConsumingRestApplication {

    private final Logger log =
            LoggerFactory.getLogger(ConsumingRestApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ConsumingRestApplication.class, args);
	}
    @Bean
    @Profile("!test")
    public ApplicationRunner run(RestClient.Builder builder) {
        // creates restClient with url given
        RestClient restClient = builder.baseUrl("http://localhost:8080").build();
        return args -> {
            Quote quote = restClient
                    .get().uri("/api/random") // append the give url in the base
                    .retrieve() // executes the http request throws exception on 4xx and 5xx
                    .body(Quote.class); // deconstruct the json according to Quote class
            log.info(quote.toString());
        };
    }

}
