package com.piggy.bank.exception;

import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for consistent error responses across all controllers.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  /**
   * Handles Jakarta validation errors and returns a 422 ProblemDetail with field-level messages.
   *
   * @param ex the exception
   * @return a ProblemDetail with status 422 and validation details
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ProblemDetail handleValidationError(MethodArgumentNotValidException ex) {
    String detail = ex.getBindingResult().getFieldErrors().stream()
        .map(FieldError::getDefaultMessage)
        .collect(Collectors.joining(", "));
    ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
        HttpStatus.UNPROCESSABLE_CONTENT, detail);
    problemDetail.setTitle("Validation Error");
    return problemDetail;
  }

  /**
   * Handles unreadable request body and returns a 400 ProblemDetail.
   *
   * @param ex the exception
   * @return a ProblemDetail with status 400 and a generic error message
   */
  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ProblemDetail handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
    ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
          HttpStatus.BAD_REQUEST, "Request body is missing or unreadable");
    problemDetail.setTitle("Bad request");
    return problemDetail;
  }

  /**
   * Handles all unexpected exceptions and returns a 500 ProblemDetail.
   *
   * @param ex the exception
   * @return a ProblemDetail with status 500 and a generic error message
   */
  @ExceptionHandler(Exception.class)
  public ProblemDetail handleUnexpected(Exception ex) {
    ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
        HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
    problemDetail.setTitle("Internal Server Error");
    return problemDetail;
  }
}
