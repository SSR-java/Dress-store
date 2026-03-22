package org.example.dressstore;

import org.example.dressstore.validator.RequestValidator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DressStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(DressStoreApplication.class, args);
    }

    @Bean
    public RequestValidator requestValidator(){
        return new RequestValidator();
    }
}
