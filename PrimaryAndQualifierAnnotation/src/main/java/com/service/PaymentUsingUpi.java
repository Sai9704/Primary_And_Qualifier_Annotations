package com.service;
import org.springframework.stereotype.Service;

@Service
//@Primary
public class PaymentUsingUpi implements Payment
{
	@Override
	public String pay() 
	{
		return "Payment Done Using UPI Method";
	}
}
