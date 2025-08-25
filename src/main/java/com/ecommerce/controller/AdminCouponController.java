package com.ecommerce.controller;

import com.ecommerce.entity.Cart;
import com.ecommerce.entity.Coupon;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.CouponException;
import com.ecommerce.service.CartService;
import com.ecommerce.service.CouponService;
import com.ecommerce.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/coupon")
public class AdminCouponController {

    private final CouponService couponService;
    private final UserService userService;
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<Cart> applyCoupon(
            @RequestParam String apply,
            @RequestParam String code,
            @RequestParam double orderValue,
            @RequestHeader("Authorization") String jwt

    ) throws Exception {
        User user=userService.findUserByJwtToken(jwt);

        Cart cart;

        if(apply.equals("true")){
            cart=couponService.applyCoupon(code,orderValue,user);
        }else {
            cart=couponService.removeCoupon(code,user);
        }
        return new ResponseEntity<>(cart, HttpStatus.CREATED);
    }

    @PostMapping("/admin/create")
    public ResponseEntity<Coupon> createCoupon(
            @RequestBody Coupon coupon
    ){
        Coupon coupon1=couponService.createCoupon(coupon);
        return new ResponseEntity<>(coupon1,HttpStatus.CREATED);
    }

    @DeleteMapping("/{couponId}")
    public ResponseEntity<?> deleteCoupon(@PathVariable Long couponId) throws CouponException {
        couponService.deleteCoupon(couponId);
        return ResponseEntity.ok("Coupon deleted successfully");
    }

    @GetMapping
    public ResponseEntity<List<Coupon>> getAllCoupon(){
        List<Coupon> coupons=couponService.findAllCoupon();
        return ResponseEntity.ok(coupons);
    }
}
