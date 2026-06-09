package com.piggy.bank.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception thrown when a transaction fails business rule validation.
 * Automatically mapped to HTTP 422 Unprocessable Content by Spring.
 */
@ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
public class InvalidTransactionException extends RuntimeException {
  /**
   * Constructs a new exception with the given detail message.
   *
   * @param message the detail message
   */
  public InvalidTransactionException(String message) {
    super(message);
  }
}
