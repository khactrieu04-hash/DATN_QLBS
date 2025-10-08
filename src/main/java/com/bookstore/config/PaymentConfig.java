package com.bookstore.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {
	// Thông tin cấu hình VNPay hoặc Payment Gateway khác
	public static final String VNPAY_URL = "https://sandbox.vnpayment.vn/paymentv2/vpcpay.html";
	public static final String VNPAY_RETURN_URL = "http://localhost:8080/api/payment/return";
	public static final String VNPAY_TMN_CODE = "XXXXXX";
	public static final String VNPAY_HASH_SECRET = "YYYYYY";
}
