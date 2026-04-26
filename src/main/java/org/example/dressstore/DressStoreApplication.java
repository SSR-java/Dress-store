package org.example.dressstore;

import org.example.dressstore.helper.validator.RequestValidator;
import org.example.dressstore.helper.security.PasswordEncryption;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@Configuration
@EnableJpaRepositories(basePackages = "org/example/dressstore/repo")
public class DressStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(DressStoreApplication.class, args);
    }

    @Bean
    public RequestValidator requestValidator(){
        return new RequestValidator();
    }

    @Bean
    public PasswordEncryption passwordEncryption() throws Exception {return new PasswordEncryption();}


}
