package com.ecommerce.service;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.Coupon;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.CouponException;

import java.util.List;

public interface CouponService {

    Cart applyCoupon(String couponCode, double orderValue, User user) throws Exception;

    Cart removeCoupon(String couponCode,User user) throws Exception;

    Coupon findCouponById(Long couponId) throws CouponException;

    Coupon createCoupon(Coupon coupon);

    List<Coupon> findAllCoupon();

    void deleteCoupon(Long couponId) throws CouponException;
}
