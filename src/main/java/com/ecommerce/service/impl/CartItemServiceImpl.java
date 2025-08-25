package com.ecommerce.service.impl;

import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.CartItemException;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.service.CartItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {

    private final CartItemRepository cartItemRepository;


    @Override
    public CartItem updateCartItem(Long userId, Long cartItemId, CartItem cartItem) throws Exception {

        CartItem item=findCartItemById(cartItemId);

        User userCartItem= item.getCart().getUser();

        if(userCartItem.getId().equals(userId)){
            item.setQuantity(cartItem.getQuantity());
            item.setMrpPrice(item.getQuantity()*item.getProduct().getMrpPrice());
            item.setSellingPrice(item.getQuantity() * item.getProduct().getSellingPrice());
            return cartItemRepository.save(item);
        }

        throw new Exception("You can't update this cartItem");
    }

    @Override
    public void removeCartItem(Long userId, Long cartItemId) throws Exception {

        CartItem item = findCartItemById(cartItemId);
        User userCartItem = item.getCart().getUser();
        if (userCartItem.getId().equals(userId)) {
            cartItemRepository.delete(item);
        } else {
            throw new Exception("You can't delete this item");
        }
    }

    @Override
    public CartItem findCartItemById(Long id) throws CartItemException {
        return cartItemRepository.findById(id)
                .orElseThrow(() -> new CartItemException("CartItem not found with id "+id));
    }
}
