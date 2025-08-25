package com.ecommerce.service.impl;

import com.ecommerce.entity.Deal;
import com.ecommerce.entity.HomeCategory;
import com.ecommerce.exceptions.DealException;
import com.ecommerce.repository.DealRepository;
import com.ecommerce.repository.HomeCategoryRepository;
import com.ecommerce.service.DealService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final HomeCategoryRepository homeCategoryRepository;

    @Override
    public List<Deal> getAllDeal() {
        return dealRepository.findAll();
    }

    @Override
    public Deal createDeal(Deal deal) {
        HomeCategory category=homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);
        Deal newDeal=dealRepository.save(deal);
        newDeal.setCategory(category);
        newDeal.setDiscount(deal.getDiscount());
        return dealRepository.save(newDeal);
    }

    @Override
    public Deal updateDeal(Deal deal,Long id) throws DealException {
        Deal existingDeal=dealRepository.findById(id)
                .orElseThrow(()->new DealException("Deal not found"));
        HomeCategory category=homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);

        if(existingDeal!=null){
            if(deal.getDiscount()!=null){
                existingDeal.setDiscount(deal.getDiscount());
            }
            if(category!=null){
                existingDeal.setCategory(category);
            }
            return dealRepository.save(existingDeal);
        }
        throw new DealException("Deal not found");
    }

    @Override
    public Deal deleteDeal(Long dealId) throws DealException {

        Deal deal=dealRepository.findById(dealId)
                .orElseThrow(()->new DealException("Deal Not found"));
        dealRepository.delete(deal);
        return null;
    }
}
