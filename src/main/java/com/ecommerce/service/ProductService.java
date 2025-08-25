package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.Seller;
import com.ecommerce.exceptions.ProductException;
import com.ecommerce.request.CreateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {


    public Product createProduct(CreateProductRequest request, Seller seller);

    public void deleteProduct(Long id) throws ProductException;

    public Product updateProduct(Long id, Product product) throws ProductException;

    public Product findProductById(Long productId) throws ProductException;

    public List<Product> searchProduct(String query);

    public Page<Product> getAllProduct(
            String category,
            String brand,
            String colors,
            String sizes,
            Integer minPrice,
            Integer maxPrice,
            Integer minDiscount,
            String sort,
            String stock,
            Integer pageNumber

    );

    public List<Product> getProductBySellerId(Long sellerId);
}
