package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.PaymentOrder;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.PaymentOrderException;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

import java.util.Set;


public interface PaymentService {

    PaymentOrder createOrder(User user, Set<Order> orders);

    PaymentOrder getPaymentOrderById(Long orderId) throws PaymentOrderException;

    PaymentOrder getPaymentOrderPaymentId(String orderId) throws PaymentOrderException;

    Boolean proceedPaymentOrder(PaymentOrder paymentOrder,
                                String paymentId,String paymentLinkId) throws RazorpayException;

    PaymentLink createRazorpayPaymentLink(User user,Long amount,Long orderId) throws RazorpayException;

    String createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException;


}
