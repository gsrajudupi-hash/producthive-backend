package com.ltm.training.producthive.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * GlobalExceptionHandler is a centralized exception handling component in a 
 * Spring Boot application.
 * 
 * This approach allows you to remove exception handling logic from 
 * individual controllers and keep it in one place,
 * 
 * @RestControllerAdvice annotation is a specialized version of @ControllerAdvice 
 * that combines @ControllerAdvice and @ResponseBody.
 * 
 * It makes this class a global exception handler that can handle exceptions 
 * thrown by any controller in the application.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	//@ExceptionHandler annotation is used to define a method that will handle 
	//a specific type of exception.
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException exception) {
		ErrorResponse error = new ErrorResponse(
				LocalDateTime.now(),
				HttpStatus.NOT_FOUND.value(),
				"Not Found",
				exception.getMessage());

		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}

	public record ErrorResponse(
			LocalDateTime timestamp,
			int status,
			String error,
			String message) {
	}
}
