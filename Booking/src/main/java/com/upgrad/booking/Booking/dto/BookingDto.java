package com.upgrad.booking.Booking.dto;

public class BookingDto {

	private String fromDate;
	private String toDate;
	private String aadharNumber;
	private int numOfRooms;

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public void setAadharNumber(String aadharNumber) {
		this.aadharNumber = aadharNumber;
	}

	public int getNumOfRooms() {
		return numOfRooms;
	}

	public void setNumOfRooms(int numOfRooms) {
		this.numOfRooms = numOfRooms;
	}

	@Override
	public String toString() {
		return "BookingDto [fromDate=" + fromDate + ", toDate=" + toDate + ", aadharNumber=" + aadharNumber
				+ ", numOfRooms=" + numOfRooms + "]";
	}

	public BookingDto(String fromDate, String toDate, String aadharNumber, int numOfRooms) {
		super();
		this.fromDate = fromDate;
		this.toDate = toDate;
		this.aadharNumber = aadharNumber;
		this.numOfRooms = numOfRooms;
	}

}
