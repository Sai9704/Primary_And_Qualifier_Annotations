package com.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
@Qualifier("paymentUsingCard")
public class PaymentUsingCard implements Payment
{
	PaymentUsingCard paymentUsingCard;

	@Override
	public String pay() 
	{
		return "Payment Done Using Card Method";
	}
}
