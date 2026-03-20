package co.com.pragma.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "co.com.pragma")
@EntityScan(basePackages = "co.com.pragma.jpa.entity")
@EnableJpaRepositories(basePackages = "co.com.pragma.jpa.repository")

public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
