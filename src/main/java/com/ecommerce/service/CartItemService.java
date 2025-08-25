package com.ecommerce.service;

import com.ecommerce.entity.CartItem;
import com.ecommerce.exceptions.CartItemException;

public interface CartItemService {

    CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem) throws Exception;

    void removeCartItem(Long userId, Long cartItemId) throws Exception;

    CartItem findCartItemById(Long id) throws CartItemException;
}
