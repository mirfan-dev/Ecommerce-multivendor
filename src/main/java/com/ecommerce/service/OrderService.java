package com.ecommerce.service;

import com.ecommerce.domain.OrderStatus;
import com.ecommerce.entity.*;
import com.ecommerce.exceptions.OrderException;

import java.util.List;
import java.util.Set;

public interface OrderService {

    Set<Order> createOrder(User user, Address shippingAddress, Cart cart);

    Order findOrderById(Long orderId) throws OrderException;

    List<Order> userOrderHistory(Long userId);

    List<Order> sellersOrder(Long sellerId);

    Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws OrderException;

    Order cancelOrder(Long orderId, User user) throws Exception;

    OrderItem getOrderItemById(Long orderItemId) throws Exception;
}
