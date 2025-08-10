package com.restApi.udemy.exception.handler;

import java.time.LocalDateTime;
import java.util.logging.LogManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.Nullable;
import org.springframework.validation.annotation.Validated;
import org.springframework.validation.method.MethodValidationException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.http.HttpResponse;
import java.time.LocalDate;

import com.restApi.udemy.exception.entity.ErrorDetails;

import ch.qos.logback.classic.Logger;

@ControllerAdvice

public class CustomExceptionHandler extends ResponseEntityExceptionHandler {
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> handleAllExceptionsss(Exception ex) throws Exception {
		ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getMessage(),"pls check the user-Id once you used");
		//System.out.println("Response Status:"+res.statusCode());
		return new ResponseEntity<ErrorDetails>(error,HttpStatus.FORBIDDEN);
}
	@Override
	
	protected ResponseEntity<Object> handleHandlerMethodValidationException(   
			HandlerMethodValidationException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		    System.out.println("Inside handleHandlerMethodValidationExceptio");
            ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getAllValidationResults().toString(),request.getDescription(false)); 
		   return new ResponseEntity(error,HttpStatus.BAD_REQUEST);
	}
	
	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(
			MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		    ErrorDetails error=new ErrorDetails(LocalDateTime.now(),ex.getErrorCount()+"-error count,First error "+ex.getFieldErrors(),HttpStatus.EXPECTATION_FAILED.toString()); 
			return new ResponseEntity(error,HttpStatus.BAD_REQUEST);
	}

}
