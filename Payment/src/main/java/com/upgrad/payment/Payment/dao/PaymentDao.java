package com.upgrad.payment.Payment.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.upgrad.payment.Payment.entities.TransactionDetailsEntity;

@Repository
public interface PaymentDao extends JpaRepository<TransactionDetailsEntity, Integer> {

}
