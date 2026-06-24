package com.upgrad.booking.Booking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class BookingIdException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public BookingIdException(String message) {
		super(message);
	}

}
