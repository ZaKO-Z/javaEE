package com.example.miaosha.controller;

import com.example.miaosha.model.Product;
import com.example.miaosha.model.User;
import com.example.miaosha.service.CartService;
import com.example.miaosha.service.ProductService;
import com.example.miaosha.service.UserService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService productService;
    private final UserService userService;
    private final CartService cartService;

    public ProductController(ProductService productService, UserService userService, CartService cartService) {
        this.productService = productService;
        this.userService = userService;
        this.cartService = cartService;
    }

    @GetMapping
    public List<Product> list() {
        return productService.listAll();
    }

    /**
     * 简化的秒杀接口：检查时间和库存，成功后减库存并加入购物车
     */
    @PostMapping("/{productId}/miaosha")
    public String miaosha(@PathVariable Long productId, @RequestParam Long userId) {
        User user = userService.findById(userId);
        Product product = productService.findById(productId);
        if (!productService.isInMiaoshaTime(product)) {
            return "秒杀未开始或已结束";
        }
        boolean ok = productService.reduceStock(product, 1);
        if (!ok) {
            return "库存不足";
        }
        cartService.increase(user, product);
        return "秒杀成功，已加入购物车";
    }
}


