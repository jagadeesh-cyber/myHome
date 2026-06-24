package com.upgrad.payment.Payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.upgrad.payment.Payment.dto.TransactionDto;
import com.upgrad.payment.Payment.entities.TransactionDetailsEntity;
import com.upgrad.payment.Payment.service.PaymentService;

@RestController
public class PaymentController {

	PaymentService paymentService;

	@Autowired
	public PaymentController(PaymentService paymentService) {
		super();
		this.paymentService = paymentService;
	}

	@PostMapping(value = "/transaction")
	public ResponseEntity<Integer> saveTransactionDetails(@RequestBody TransactionDto transactionrequest) {
		int transactionId = 0;
		try {
			transactionId = this.paymentService.saveTransactiontDetails(transactionrequest);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return new ResponseEntity<Integer>(transactionId, HttpStatus.CREATED);

	}

	@GetMapping(value = "/transaction/{transactionId}")
	public ResponseEntity<TransactionDetailsEntity> getTransactionDetails(
			@PathVariable(name = "transactionId") int transactionId) {
		TransactionDetailsEntity transactionDetailsEntity = null;
		try {
			transactionDetailsEntity = this.paymentService.getTransactionDetails(transactionId);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return new ResponseEntity<TransactionDetailsEntity>(transactionDetailsEntity, HttpStatus.OK);
	}

}
