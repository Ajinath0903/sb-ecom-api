package com.ecommerce.sb.project.Service;

import com.ecommerce.sb.project.Dtos.ProductDTO;
import com.ecommerce.sb.project.Dtos.ProductResponse;
import com.ecommerce.sb.project.Model.Product;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {
    ProductDTO addProduct(Product product, Long categoryId);

    ProductResponse getAllProducts();

    ProductResponse searchByCategory(Long categoryId);

    ProductResponse searchProductByKeyword(String keyword);

    ProductDTO updateProduct(Long productId, Product product);

    String deleteProduct(Long productId);

    ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException;

    List<Product> getProductByPage(int pageNumber, int pageSise);
}
