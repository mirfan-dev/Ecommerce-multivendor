package com.ecommerce.service;

import com.ecommerce.entity.Deal;
import com.ecommerce.exceptions.DealException;

import java.util.List;

public interface DealService {

    List<Deal> getAllDeal();

    Deal createDeal(Deal deal);

    Deal updateDeal(Deal deal,Long id) throws DealException;

    Deal deleteDeal(Long dealId) throws DealException;
}
