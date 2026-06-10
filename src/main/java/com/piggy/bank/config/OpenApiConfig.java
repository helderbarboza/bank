package com.piggy.bank.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Configuration for OpenAPI documentation. */
@Configuration
public class OpenApiConfig {

  /**
   * Configures the OpenAPI info metadata.
   *
   * @return the OpenAPI bean
   */
  @Bean
  public OpenAPI customOpenapi() {
    return new OpenAPI()
        .info(new Info()
            .title("Piggy Bank API")
            .version("0.0.1-SNAPSHOT")
            .description(
                "REST API for managing transactions and retrieving aggregated statistics"));
  }
}
