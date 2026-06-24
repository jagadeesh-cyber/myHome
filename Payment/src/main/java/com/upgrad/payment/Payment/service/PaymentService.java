package com.upgrad.payment.Payment.service;

import com.upgrad.payment.Payment.dto.TransactionDto;
import com.upgrad.payment.Payment.entities.TransactionDetailsEntity;

public interface PaymentService {
	public int saveTransactiontDetails(TransactionDto transactionDetails) throws Exception;

	public TransactionDetailsEntity getTransactionDetails(int transactionId) throws Exception;
}
