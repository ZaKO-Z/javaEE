package com.example.miaosha.controller;

import com.example.miaosha.model.CartItem;
import com.example.miaosha.model.Product;
import com.example.miaosha.model.User;
import com.example.miaosha.service.CartService;
import com.example.miaosha.service.ProductService;
import com.example.miaosha.service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    private final CartService cartService;
    private final UserService userService;
    private final ProductService productService;

    public CartController(CartService cartService, UserService userService, ProductService productService) {
        this.cartService = cartService;
        this.userService = userService;
        this.productService = productService;
    }

    @GetMapping
    public List<CartItem> list(@RequestParam Long userId) {
        User user = userService.findById(userId);
        return cartService.listByUser(user);
    }

    @PostMapping("/increase")
    public String increase(@RequestParam Long userId, @RequestParam Long productId) {
        User user = userService.findById(userId);
        Product product = productService.findById(productId);
        // 检查库存是否足够
        boolean ok = productService.reduceStock(product, 1);
        if (!ok) {
            return "库存不足";
        }
        cartService.increase(user, product);
        return "数量增加成功";
    }

    @PostMapping("/decrease")
    public String decrease(@RequestParam Long userId, @RequestParam Long productId) {
        User user = userService.findById(userId);
        Product product = productService.findById(productId);
        boolean changed = cartService.decrease(user, product);
        if (changed) {
            // 归还库存
            productService.increaseStock(product, 1);
            return "数量减少成功";
        }
        return "购物车中无此商品";
    }
}


