package com.example.miaosha.repository;

import com.example.miaosha.model.Order;
import com.example.miaosha.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}


