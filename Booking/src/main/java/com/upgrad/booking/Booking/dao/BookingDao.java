package com.upgrad.booking.Booking.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upgrad.booking.Booking.entities.BookingInfoEntity;

@Repository
public interface BookingDao extends JpaRepository<BookingInfoEntity, Integer> {

}
