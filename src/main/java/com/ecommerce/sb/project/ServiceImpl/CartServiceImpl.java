package com.ecommerce.sb.project.ServiceImpl;

import com.ecommerce.sb.project.Dtos.CartDTO;
import com.ecommerce.sb.project.Dtos.ProductDTO;
import com.ecommerce.sb.project.Exception.APICustomException;
import com.ecommerce.sb.project.Exception.ResourceNotFoundexception;
import com.ecommerce.sb.project.Model.Cart;
import com.ecommerce.sb.project.Model.CartItems;
import com.ecommerce.sb.project.Model.Product;
import com.ecommerce.sb.project.Repository.CartItemRepository;
import com.ecommerce.sb.project.Repository.CartRepository;
import com.ecommerce.sb.project.Repository.ProductRepository;
import com.ecommerce.sb.project.Service.CartService;
//import com.ecommerce.sb.project.Utils.AuthUtil.AuthUtil;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class CartServiceImpl implements CartService {
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private ProductRepository productRepository;

//    @Autowired
//    AuthUtil authUtil;
    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CartDTO addProductToCart(Long productId, Integer quantity) {
        Cart cart = new Cart();

        Cart createCart = createCart();

        Product product = productRepository.findById(productId).orElseThrow(() ->
                new ResourceNotFoundexception("Product", "ProdcutId", productId));

        CartItems cartItem = cartRepository.findCartItemByProductIdAndCartId(cart.getCartId(), productId);

        if (cartItem != null) {
            throw new APICustomException("product " + product.getProductName() + " already exist in card");
        }
        if (product.getQuantity() == 0) {
            throw new APICustomException(product.getProductName() + " This not available..!");
        }
        if (product.getQuantity() < quantity) {
            throw new APICustomException("please make order less number of product quantity " + product.getProductName());
        }
        CartItems newCartItem = new CartItems();
        newCartItem.setProduct(product);
        newCartItem.setCart(cart);
        newCartItem.setQuantity(quantity);
        newCartItem.setDiscount(product.getDiscount());
        newCartItem.setProductPrice(product.getSpecialPrice());

        CartItems cartItems = cartItemRepository.save(newCartItem);
        product.setQuantity(product.getQuantity() - quantity);
        cart.setTotalPrice(cart.getTotalPrice() + (product.getSpecialPrice() * quantity));

        cartRepository.save(cart);
        CartDTO cartDTO = modelMapper.map(cart, CartDTO.class);

        List<CartItems> cartItemsList = cart.getCartItems();
        Stream<ProductDTO> productDTOStream = cartItemsList.stream().map(item->{
            ProductDTO map = modelMapper.map(item.getProduct(), ProductDTO.class);
            map.setQuantity(item.getQuantity());
            return map;
        });
        return cartDTO;
    }

    private Cart createCart() {
//        Cart createCart = cartRepository.findCartByEmail((authUtil.loggedInEmail()));
//        if (createCart != null) {
//            return createCart;
//        }
        Cart cart = new Cart();
        cart.setTotalPrice(0.00);
//        cart.setUser(authUtil.loggedInUser());
        Cart newCart = cartRepository.save(cart);
        return newCart;
    }
}
