package com.ecommerce.controller;

import com.ecommerce.entity.Seller;
import com.ecommerce.entity.Transaction;
import com.ecommerce.service.SellerService;
import com.ecommerce.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private final SellerService sellerService;


    @GetMapping("/seller")
    public ResponseEntity<List<Transaction>> getTransactionBySellerId(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {
        Seller seller=sellerService.getSellerProfile(jwt);
        List<Transaction> transactions=transactionService.getTransactionBySellerId(seller);
        return new ResponseEntity<>(transactions, HttpStatus.OK);

    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransaction(){

        List<Transaction> transactions=transactionService.getAllTransaction();
        return new ResponseEntity<>(transactions,HttpStatus.OK);
    }
}
