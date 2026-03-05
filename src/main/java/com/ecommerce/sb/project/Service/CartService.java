package com.ecommerce.sb.project.Service;

import com.ecommerce.sb.project.Dtos.CartDTO;
import com.ecommerce.sb.project.Model.Cart;
import org.springframework.stereotype.Service;

public interface CartService {
    CartDTO addProductToCart(Long productId, Integer quantity);
}
