package com.ecommerce.service;

import com.ecommerce.domain.AccountStatus;
import com.ecommerce.entity.Seller;
import com.ecommerce.exceptions.SellerException;

import java.util.List;

public interface SellerService {


    Seller getSellerProfile(String jwt) throws Exception;

    Seller createSeller(Seller seller) throws Exception;

    Seller getSellerById(Long id) throws SellerException;

    Seller getSellerByEmail(String email) throws Exception;

    List<Seller> getAllSeller(AccountStatus status);

    Seller updateSeller(Long id,Seller seller) throws SellerException;

    void deleteSeller(Long id) throws Exception;

    Seller verifyEmail(String email,String otp) throws Exception;

    Seller updateSellerAccountStatus(Long sellerId, AccountStatus status) throws SellerException;


}
