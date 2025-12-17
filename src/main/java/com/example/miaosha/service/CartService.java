package com.example.miaosha.service;

import com.example.miaosha.model.CartItem;
import com.example.miaosha.model.Product;
import com.example.miaosha.model.User;
import com.example.miaosha.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public List<CartItem> listByUser(User user) {
        return cartItemRepository.findByUser(user);
    }

    public void increase(User user, Product product) {
        CartItem item = cartItemRepository.findByUserAndProduct(user, product)
                .orElseGet(() -> {
                    CartItem ci = new CartItem();
                    ci.setUser(user);
                    ci.setProduct(product);
                    ci.setQuantity(0);
                    return ci;
                });
        item.setQuantity(item.getQuantity() + 1);
        cartItemRepository.save(item);
    }

    public boolean decrease(User user, Product product) {
        return cartItemRepository.findByUserAndProduct(user, product)
                .map(item -> {
                    int q = item.getQuantity() - 1;
                    if (q <= 0) {
                        cartItemRepository.delete(item);
                    } else {
                        item.setQuantity(q);
                        cartItemRepository.save(item);
                    }
                    return true;
                })
                .orElse(false);
    }

    @Transactional
    public void clear(User user) {
        cartItemRepository.deleteByUser(user);
    }
}


