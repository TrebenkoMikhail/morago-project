package com.habsida.moragoproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.habsida.moragoproject.repository")
public class MoragoProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(MoragoProjectApplication.class, args);
    }

}
