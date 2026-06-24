package com.upgrad.booking.Booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.booking.Booking.dto.BookingDto;
import com.upgrad.booking.Booking.dto.PaymentDto;
import com.upgrad.booking.Booking.entities.BookingInfoEntity;

import com.upgrad.booking.Booking.service.BookingService;

@RestController
public class BookingController {

	BookingService bookingService;

	@Autowired
	public BookingController(BookingService bookingService) {
		super();
		this.bookingService = bookingService;
	}

	@PostMapping(value = "/booking")
	public ResponseEntity<BookingInfoEntity> bookingDetails(@RequestBody BookingDto bookingRequest) {
		BookingInfoEntity bookingInfo = null;
		try {
			bookingInfo = this.bookingService.bookingDetails(bookingRequest);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return new ResponseEntity<BookingInfoEntity>(bookingInfo, HttpStatus.CREATED);
	}

	@PostMapping(value = "/booking/{bookingId}/transaction")
	public ResponseEntity<BookingInfoEntity> doPayment(@PathVariable(name = "bookingId") int bookingId,
			@RequestBody PaymentDto paymentDetails) {
		BookingInfoEntity bookingInfo = null;
		bookingInfo = this.bookingService.doPayment(paymentDetails);
		return new ResponseEntity<BookingInfoEntity>(bookingInfo, HttpStatus.CREATED);
	}

}
