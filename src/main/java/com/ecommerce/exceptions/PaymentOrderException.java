package com.ecommerce.exceptions;

public class PaymentOrderException extends Exception{

    public PaymentOrderException() {
    }

    public PaymentOrderException(String message) {
        super(message);
    }
}
