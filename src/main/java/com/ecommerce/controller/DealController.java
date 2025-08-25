package com.ecommerce.controller;

import com.ecommerce.entity.Deal;
import com.ecommerce.exceptions.DealException;
import com.ecommerce.response.ApiResponse;
import com.ecommerce.service.DealService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/deals")
public class DealController {

    private final DealService dealService;

    @PostMapping
    public ResponseEntity<Deal> createDeal(
            @RequestBody Deal deal
    ){
        Deal deal1=dealService.createDeal(deal);
        return new ResponseEntity<>(deal1, HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Deal> updateDeal(
            @RequestBody Deal deal,
            @PathVariable Long id
        ) throws DealException {
          Deal deal1=dealService.updateDeal(deal,id);
          return new ResponseEntity<>(deal1,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDeal(@PathVariable Long id) throws DealException {
        dealService.deleteDeal(id);
        ApiResponse response=new ApiResponse();
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);

    }
}
