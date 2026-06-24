package com.upgrad.booking.Booking.service;

import com.upgrad.booking.Booking.dto.BookingDto;
import com.upgrad.booking.Booking.dto.PaymentDto;
import com.upgrad.booking.Booking.entities.BookingInfoEntity;
import com.upgrad.booking.Booking.exception.BookingIdException;
import com.upgrad.booking.Booking.exception.PaymentIdException;
public interface BookingService {
	public BookingInfoEntity doPayment(PaymentDto paymentdetails) throws PaymentIdException,BookingIdException ;

	public BookingInfoEntity bookingDetails(BookingDto bookingRequest) throws Exception;
}
