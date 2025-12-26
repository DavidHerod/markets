package com.davidherod.markets.data;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MarketsDataApplication {

  public static void main(String[] args) {
    SpringApplication.run(MarketsDataApplication.class, args);
  }

  @Bean
  public CommandLineRunner wsRunner() {
    return args -> {
    };

  }

}
