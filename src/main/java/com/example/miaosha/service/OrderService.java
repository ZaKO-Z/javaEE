package com.example.miaosha.service;

import com.example.miaosha.model.*;
import com.example.miaosha.repository.OrderItemRepository;
import com.example.miaosha.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    public Order createOrderFromCart(User user, Address address, List<CartItem> cartItems) {
        Order order = new Order();
        order.setUser(user);
        order.setAddress(address);
        order.setStatus("PAID"); // 简化：直接认为已支付成功

        BigDecimal total = cartItems.stream()
                .map(ci -> ci.getProduct().getMiaoshaPrice().multiply(BigDecimal.valueOf(ci.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(total);
        Order saved = orderRepository.save(order);

        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setOrder(saved);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getProduct().getMiaoshaPrice());
            orderItemRepository.save(oi);
        }
        return saved;
    }

    public List<Order> listByUser(User user) {
        return orderRepository.findByUser(user);
    }
}


