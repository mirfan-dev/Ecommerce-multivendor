package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Seller;
import com.ecommerce.entity.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(Order order);

    List<Transaction> getTransactionBySellerId(Seller seller);

    List<Transaction> getAllTransaction();
}
