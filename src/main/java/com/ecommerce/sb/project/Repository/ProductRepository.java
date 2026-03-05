package com.ecommerce.sb.project.Repository;

import com.ecommerce.sb.project.Model.Category;
import com.ecommerce.sb.project.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryOrderByPriceAsc(Category category);

    List<Product> findByProductNameLikeIgnoreCase(String keyword);

    // Product save(Product product, Category categoryById);
}
