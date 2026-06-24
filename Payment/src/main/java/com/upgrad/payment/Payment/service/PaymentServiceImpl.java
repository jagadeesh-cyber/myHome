package com.upgrad.payment.Payment.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upgrad.payment.Payment.dao.PaymentDao;
import com.upgrad.payment.Payment.dto.TransactionDto;
import com.upgrad.payment.Payment.entities.TransactionDetailsEntity;

@Service
public class PaymentServiceImpl implements PaymentService {
	PaymentDao paymentDao;

	@Autowired
	public PaymentServiceImpl(PaymentDao paymentDao) {
		super();
		this.paymentDao = paymentDao;
	}

	@Override
	public int saveTransactiontDetails(TransactionDto transactionDetails) throws Exception {
		TransactionDetailsEntity transactionInfo = new TransactionDetailsEntity();
		transactionInfo.setBookingId(transactionDetails.getBookingId());
		transactionInfo.setPaymentMode(transactionDetails.getPaymentMode());
		transactionInfo.setUpiId(transactionDetails.getUpiId());
		transactionInfo.setCardNumber(transactionDetails.getCardNumber());
		int TransactionId = this.paymentDao.save(transactionInfo).getId();
		return TransactionId;
	}

	@Override
	public TransactionDetailsEntity getTransactionDetails(int transactionId) throws Exception {
		Optional<TransactionDetailsEntity> transactioDetailsInfo = this.paymentDao.findById(transactionId);
		if (transactioDetailsInfo.isPresent()) {
			return transactioDetailsInfo.get();
		} else {
			return null;
		}

	}

}
