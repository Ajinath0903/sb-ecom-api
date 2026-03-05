package com.ecommerce.sb.project.Repository;

import com.ecommerce.sb.project.Model.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository  extends JpaRepository<CartItems, Long> {
}
