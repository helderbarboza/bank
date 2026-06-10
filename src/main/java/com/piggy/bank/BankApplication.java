package com.piggy.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Entry point for the Piggy Bank application. */
@SpringBootApplication
public class BankApplication {
  private static final Logger log = LoggerFactory.getLogger(BankApplication.class);

  /**
   * Runs the Spring Boot application.
   *
   * @param args command-line arguments
   */
  public static void main(String[] args) {
    SpringApplication.run(BankApplication.class, args);
    log.info("Bank application started successfully");
  }

}
