package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.Payment;

@RestController
public class PaymentControllerClass 
{
	@Autowired
	private Payment payment;
	
	@GetMapping("/get")
	public String get()
	{
		return payment.pay();
	}
}
