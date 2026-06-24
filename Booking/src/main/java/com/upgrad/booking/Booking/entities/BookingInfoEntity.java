package com.upgrad.booking.Booking.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.ColumnDefault;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "booking")
@JsonIgnoreProperties("numOfRooms")
public class BookingInfoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "bookingId")
	private int id;
	private Date fromDate;
	private Date toDate;
	private String aadharNumber;
	private int numOfRooms;
	private String roomNumbers;
	@Column(nullable = false)
	private int roomPrice;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@ColumnDefault("0")
	private int transactionId;
	private Date bookedOn;

	public Date getFromDate() {
		return fromDate;
	}

	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}

	public Date getToDate() {
		return toDate;
	}

	public void setToDate(Date toDate) {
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

	public String getRoomNumbers() {
		return roomNumbers;
	}

	public void setRoomNumbers(String roomNumbers) {
		this.roomNumbers = roomNumbers;
	}

	public int getRoomPrice() {
		return roomPrice;
	}

	public void setRoomPrice(int roomPrice) {
		this.roomPrice = roomPrice;
	}

	public int getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(int transactionId) {
		this.transactionId = transactionId;
	}

	public Date getBookedOn() {
		return bookedOn;
	}

	public void setBookedOn(Date bookedOn) {
		this.bookedOn = bookedOn;
	}

	@Override
	public String toString() {
		return "BookingInfoEntity [id=" + id + ", fromDate=" + fromDate + ", toDate=" + toDate + ", aadharNumber="
				+ aadharNumber + ", numOfRooms=" + numOfRooms + ", roomNumbers=" + roomNumbers + ", roomPrice="
				+ roomPrice + ", transactionId=" + transactionId + ", bookedOn=" + bookedOn + "]";
	}

}
