package com.example.miaosha.controller;

import com.example.miaosha.model.Address;
import com.example.miaosha.model.CartItem;
import com.example.miaosha.model.Order;
import com.example.miaosha.model.User;
import com.example.miaosha.service.AddressService;
import com.example.miaosha.service.CartService;
import com.example.miaosha.service.OrderService;
import com.example.miaosha.service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final AddressService addressService;
    private final CartService cartService;

    public OrderController(OrderService orderService, UserService userService, AddressService addressService, CartService cartService) {
        this.orderService = orderService;
        this.userService = userService;
        this.addressService = addressService;
        this.cartService = cartService;
    }

    /**
     * 创建订单并“支付成功”，然后清空购物车
     */
    @PostMapping
    public Order create(@RequestParam Long userId, @RequestParam Long addressId) {
        User user = userService.findById(userId);
        Address address = addressService.findById(addressId);
        List<CartItem> items = cartService.listByUser(user);
        Order order = orderService.createOrderFromCart(user, address, items);
        cartService.clear(user);
        return order;
    }

    @GetMapping
    public List<Order> list(@RequestParam Long userId) {
        User user = userService.findById(userId);
        return orderService.listByUser(user);
    }
}


