package com.ecommerce.sb.project.Repository;

import com.ecommerce.sb.project.Model.Cart;
import com.ecommerce.sb.project.Model.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    @Query("SELECT c FROM Cart c WHERE c.user.email = :email")
    Cart findCartByEmail(@Param("email") String email);

    @Query("SELECT ci FROM CartItems ci WHERE ci.cart.id = :cardId AND ci.product.id = :productId")
    CartItems findCartItemByProductIdAndCartId(Long cardId, Long productId);
}

