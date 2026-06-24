package com.upgrad.booking.Booking.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.upgrad.booking.Booking.model.ErrorModel;

@ControllerAdvice
public class ExceptionControllerAdvice {

	@ExceptionHandler(PaymentIdException.class)
	ResponseEntity<ErrorModel> handelPaymentidException() {
		ErrorModel errorMessage = new ErrorModel();
		errorMessage.setMessage("Invalid mode of payment");
		errorMessage.setStatusCode(400);
		return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(BookingIdException.class)
	ResponseEntity<ErrorModel> HandleBookingIdException() {
		ErrorModel errorMessage = new ErrorModel();
		errorMessage.setMessage("Invalid booking Id");
		errorMessage.setStatusCode(400);
		return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);
	}

}
