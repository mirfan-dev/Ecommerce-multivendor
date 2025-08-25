package com.ecommerce.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(SellerException.class)
    public ResponseEntity<ErrorDetails> sellerExceptionHandler(SellerException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<ErrorDetails> productExceptionHandler(ProductException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CartItemException.class)
    public ResponseEntity<ErrorDetails> cartItemExceptionHandler(CartItemException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(OrderException.class)
    public ResponseEntity<ErrorDetails> orderExceptionHandler(OrderException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PaymentOrderException.class)
    public ResponseEntity<ErrorDetails> paymentOrderExceptionHandler(PaymentOrderException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ReviewException.class)
    public ResponseEntity<ErrorDetails> transactionExceptionHandler(ReviewException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CouponException.class)
    public ResponseEntity<ErrorDetails> couponExceptionHandler(CouponException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HomeCategoryException.class)
    public ResponseEntity<ErrorDetails> couponExceptionHandler(HomeCategoryException seller, WebRequest request){

        ErrorDetails errorDetails=new ErrorDetails();
        errorDetails.setError(seller.getMessage());
        errorDetails.setDetails(request.getDescription(false));
        errorDetails.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }
}
