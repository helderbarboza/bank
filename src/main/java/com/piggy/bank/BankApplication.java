package com.piggy.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point for the Piggy Bank application. */
@SpringBootApplication
public class BankApplication {
  /**
   * Runs the Spring Boot application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(BankApplication.class, args);
  }

}
