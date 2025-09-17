package com.vynn.phoneshop.exception;

import org.springframework.http.HttpStatus;

@SuppressWarnings("serial")
public class NotFoundException extends ApiException{

	public NotFoundException(String message, Long id) {
		super(HttpStatus.NOT_FOUND, String.format("%s with id = %d not found",message, id ));
	}
	

}
