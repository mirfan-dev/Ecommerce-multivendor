package com.ecommerce.service.impl;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.Coupon;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.CouponException;
import com.ecommerce.repository.CartRepository;
import com.ecommerce.repository.CouponRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;


    @Override
    public Cart applyCoupon(String couponCode, double orderValue, User user) throws Exception {

        Coupon coupon=couponRepository.findByCode(couponCode);
        Cart cart=cartRepository.findByUserId(user.getId());

        if(coupon==null){
            throw new Exception("Coupon not valid");
        }
        if(user.getUsedCoupan().contains(coupon)){
            throw new Exception("Coupon all ready used");
        }
        if (orderValue < coupon.getMinimumOrderValue()) {
            throw new Exception("Order value is less than the minimum required to apply this coupon. "+coupon.getMinimumOrderValue());
        }
        if(coupon.isActive() &&
                LocalDate.now().isAfter(coupon.getValidityStartDate())&&
        LocalDate.now().isBefore(coupon.getValidityEndDate())){
            user.getUsedCoupan().add(coupon);
            userRepository.save(user);

            double discountPrice= (cart.getTotalSellingPrice()*coupon.getDiscountPercentage())/100;
            cart.setTotalSellingPrice(cart.getTotalSellingPrice()-discountPrice);
            cart.setCoupanCode(couponCode);
            cartRepository.save(cart);
            return cart;
        }

        throw new Exception("Coupon not valid");
    }

    @Override
    public Cart removeCoupon(String couponCode,User user) throws Exception {
        Coupon coupon=couponRepository.findByCode(couponCode);

        if(coupon==null){
            throw new Exception("Coupon not valid");
        }
        Cart cart=cartRepository.findByUserId(user.getId());
        double discountPrice= (cart.getTotalSellingPrice()*coupon.getDiscountPercentage())/100;
        cart.setTotalSellingPrice(cart.getTotalSellingPrice()+discountPrice);
        cart.setCoupanCode(null);

        return cartRepository.save(cart);
    }

    @Override
    public Coupon findCouponById(Long couponId) throws CouponException {
        return couponRepository.findById(couponId)
                .orElseThrow(() ->new CouponException("Coupon not found with given id "+couponId));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public Coupon createCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    @Override
    public List<Coupon> findAllCoupon() {
        return couponRepository.findAll();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCoupon(Long couponId) throws CouponException {

        findCouponById(couponId);
        couponRepository.deleteById(couponId);

    }
}
