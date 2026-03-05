package com.ecommerce.sb.project.Controller;

import com.ecommerce.sb.project.Dtos.CartDTO;
import com.ecommerce.sb.project.Model.Cart;
import com.ecommerce.sb.project.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CartController {
    @Autowired
    private CartService cartService;

    @PostMapping("/carts/products/{productId}/quantity/{quantity}")
    public ResponseEntity<CartDTO> addProductToCart(@PathVariable Long productId,
                                           @PathVariable Integer quantity) {
        CartDTO addCart = cartService.addProductToCart(productId, quantity);
        return new ResponseEntity<CartDTO>(addCart, HttpStatus.CREATED);
    }
}
