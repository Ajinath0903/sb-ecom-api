package com.ecommerce.sb.project.ServiceImpl;

import com.ecommerce.sb.project.Dtos.ProductDTO;
import com.ecommerce.sb.project.Dtos.ProductResponse;
import com.ecommerce.sb.project.Exception.ResourceNotFoundexception;
import com.ecommerce.sb.project.Model.Category;
import com.ecommerce.sb.project.Model.Product;
import com.ecommerce.sb.project.Repository.CateroryRepository;
import com.ecommerce.sb.project.Repository.ProductRepository;
import com.ecommerce.sb.project.Service.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CateroryRepository cateroryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductDTO addProduct(Product product, Long categoryId) {
        Category categoryById = cateroryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResourceNotFoundexception("Category", "CategoryId", categoryId));
        product.setImage("default.png");
        product.setCategory(categoryById);
        double specialPrice = product.getPrice() - ((product.getDiscount() * 0.01) * product.getPrice());
        product.setSpecialPrice(specialPrice);
        Product savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct, ProductDTO.class);
    }

    @Override
    @Cacheable(value = "products")
    public ProductResponse getAllProducts() {
        List<Product> listOfProducts = productRepository.findAll();
        List<ProductDTO> productDTOS = listOfProducts.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);

        return productResponse;
    }

    @Override
    @Cacheable
    public ProductResponse searchByCategory(Long categoryId) {
        Category category = cateroryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundexception("Category", "categoryId", categoryId));
        List<Product> products = productRepository.findByCategoryOrderByPriceAsc(category);
        List<ProductDTO> productDTOS = products.stream()
                .map(product -> modelMapper.map(product, ProductDTO.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);

        return productResponse;
    }

    @Override
    public ProductResponse searchProductByKeyword(String keyword) {

        List<Product> product = productRepository.findByProductNameLikeIgnoreCase('%' + keyword + '%');
        List<ProductDTO> productDTOS = product.stream()
                .map(product1 -> modelMapper.map(product, ProductDTO.class)).toList();
        ProductResponse productResponse = new ProductResponse();
        productResponse.setContent(productDTOS);

        return productResponse;
    }

    @Override
    @CachePut
    public ProductDTO updateProduct(Long productId, Product product) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundexception("Product", "productId", productId));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setDiscount(product.getDiscount());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setSpecialPrice(product.getSpecialPrice());

        Product updatedProduct = productRepository.save(existingProduct);

        return modelMapper.map(updatedProduct, ProductDTO.class);
    }

    @Override
    @CacheEvict
    public String deleteProduct(Long productId) {
        Optional<Product> productList = productRepository.findById(productId);
        Product product = productList.stream().filter(n -> n.getProductId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundexception("Product", "productId", productId));
        productRepository.delete(product);
        return "Product with id: " + productId + " deleted successfully..!!";
    }

    @Override
    public ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException {
        String path = "images/";

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundexception("Product", "productId", productId));
        product.setImage(image.getContentType());
        String fileName = uploadImage(path, image);
        product.setImage(fileName);
        productRepository.save(product);

        return modelMapper.map(product, ProductDTO.class);
    }

    @Override
    public List<Product> getProductByPage(int pageNumber, int pageSise) {

       List<Product> productCount = productRepository.findAll();
        return productCount;
    }

    private String uploadImage(String path, MultipartFile file) throws IOException {
        String originalFileName = file.getOriginalFilename();
        String randomId = UUID.randomUUID().toString();
        String fileName = randomId.concat(originalFileName.substring(originalFileName.lastIndexOf('.')));
        String filePath = path + File.separator + fileName;

        File folder = new File(path);
        if (!folder.exists()) {
            folder.mkdir();
        }
        Files.copy(file.getInputStream(), Paths.get(filePath));
        return originalFileName;
    }
}
