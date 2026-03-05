package com.ecommerce.sb.project.Repository;

import com.ecommerce.sb.project.Model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CateroryRepository extends JpaRepository<Category, Long> {

    Category findByCategoryName(String categoryName);
}
