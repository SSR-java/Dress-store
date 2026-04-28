package org.example.dressstore;

<<<<<<< HEAD
import org.example.dressstore.validator.RequestValidator;
=======
import org.example.dressstore.helper.validator.RequestValidator;
import org.example.dressstore.security.PasswordEncryption;
>>>>>>> 5180551 (refactor(security): reorganize package structure and update imports)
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


}
