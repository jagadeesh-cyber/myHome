package com.upgrad.booking.Booking.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Optional;
import java.util.Random;

import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.upgrad.booking.Booking.dao.BookingDao;
import com.upgrad.booking.Booking.dto.BookingDto;
import com.upgrad.booking.Booking.dto.PaymentDto;
import com.upgrad.booking.Booking.entities.BookingInfoEntity;
import com.upgrad.booking.Booking.exception.BookingIdException;
import com.upgrad.booking.Booking.exception.PaymentIdException;

@Service
public class BookingServiceImpl implements BookingService {

	@Autowired
	public BookingServiceImpl(BookingDao bookingDao, RestTemplate restTemplate, Producer<String, String> producer) {
		super();
		this.bookingDao = bookingDao;
		this.restTemplate = restTemplate;
		this.producer = producer;
	}

	BookingDao bookingDao;
	RestTemplate restTemplate;
	Producer<String, String> producer;
	private int pricePerRoomPerDay = 1000;

	@Value("${url.service.payment}")
	private String paymentServiceUrl;

	public static ArrayList<String> getRoomNumbers(int numOfRooms) {
		Random rand = new Random();
		int upperBound = 100;
		ArrayList<String> roomList = new ArrayList<String>();

		for (int i = 0; i < numOfRooms; i++) {
			roomList.add(String.valueOf(rand.nextInt(upperBound)));
		}

		return roomList;
	}

	@Override
	public BookingInfoEntity doPayment(PaymentDto paymentdetails) throws PaymentIdException, BookingIdException {
		// calling payment service and getting transactionId to save in booking
		System.out.println(paymentdetails.toString());
		String url = this.paymentServiceUrl + "/transaction";
		if (!(paymentdetails.getPaymentMode().trim().equalsIgnoreCase("UPI")
				| paymentdetails.getPaymentMode().trim().equalsIgnoreCase("CARD"))) {
			throw new PaymentIdException("Invalid mode of payment");
		}
		int bookingId = paymentdetails.getBookingId();
		Optional<BookingInfoEntity> bookingInfoOptional = bookingDao.findById(bookingId);
		if (bookingInfoOptional.isPresent()) {
			BookingInfoEntity bookingInfo = bookingInfoOptional.get();
			int transactionId = restTemplate.postForObject(url, paymentdetails, Integer.class);
			bookingInfo.setTransactionId(transactionId);
			bookingDao.save(bookingInfo);
			String message = "Booking confirmed for user with aadhar number: " + bookingInfo.getAadharNumber() + "  |  "
					+ "Here are the booking details:  " + bookingInfo.toString();
			producer.send(new ProducerRecord<String, String>("message", message));
			return bookingInfo;
		} else {
			throw new BookingIdException("Invalid booking Id");
		}
	}

	@Override
	public BookingInfoEntity bookingDetails(BookingDto bookingRequest) throws Exception {
		SimpleDateFormat formater = new SimpleDateFormat("yyyy-MM-dd");
		Date date = new Date();
		int requestedNumOfRooms = bookingRequest.getNumOfRooms();
		String roomNumbers = String.join(",", getRoomNumbers(requestedNumOfRooms));
		BookingInfoEntity bookingInfo = new BookingInfoEntity();
		bookingInfo.setRoomNumbers(roomNumbers);
		bookingInfo.setFromDate(formater.parse(bookingRequest.getFromDate()));
		bookingInfo.setToDate(formater.parse(bookingRequest.getToDate()));
		bookingInfo.setAadharNumber(bookingRequest.getAadharNumber());
		bookingInfo.setBookedOn(date);
		Long numberOfDays = getNumberOfDays(bookingInfo.getFromDate(), bookingInfo.getToDate());
		System.out.println("Number of Days: " + numberOfDays);
		int roomPrice = (int) (bookingRequest.getNumOfRooms() * pricePerRoomPerDay * numberOfDays);
		bookingInfo.setRoomPrice(roomPrice);
		System.out.println(bookingInfo.toString());
		bookingInfo.setNumOfRooms(bookingRequest.getNumOfRooms());
		return bookingDao.save(bookingInfo);
	}

	public long getNumberOfDays(Date fromDate, Date toDate) {
		Long fromDateInMins = fromDate.getTime();
		Long toDateInMins = toDate.getTime();
		return (toDateInMins - fromDateInMins) / (1000 * 60 * 60 * 24);
	}

}
