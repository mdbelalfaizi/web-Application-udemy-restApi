package com.restApi.udemy.exception.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ErrorDetails {
	
	private LocalDateTime timestamps;
	private String message;
	private String description;
	public ErrorDetails(LocalDateTime timestamp, String message,String description) {
		super();
		this.timestamps = timestamp;
		this.message = message;
		this.description = description;
	}
	public ErrorDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LocalDateTime getTimestamp() {
		return timestamps;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamps = timestamp;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getCode() {
		return description;
	}
	public void setCode(String description) {
		this.description = description;
	}
	
	

}
