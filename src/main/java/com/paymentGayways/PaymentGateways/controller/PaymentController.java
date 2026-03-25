package com.paymentGayways.PaymentGateways.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.paymentGayways.PaymentGateways.service.RazorPayService;
import com.razorpay.RazorpayException;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	@Autowired
	private RazorPayService razorPayService;
	
	@PostMapping("/create-order")
	public String createOrder(@RequestParam int amount , @RequestParam String currency) throws RazorpayException
	{
		
		return razorPayService.creatOrder(amount, currency, "recepient_1000");
	}

}
