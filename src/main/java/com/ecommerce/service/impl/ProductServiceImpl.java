package com.ecommerce.service.impl;

import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.Seller;
import com.ecommerce.exceptions.ProductException;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.request.CreateProductRequest;
import com.ecommerce.service.ProductService;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;


    @Override
    public Product createProduct(CreateProductRequest request, Seller seller) {

        Category category1=categoryRepository.findByCategoryId(request.getCategory());

        if(category1 == null){
            Category category=new Category();
            category.setCategoryId(request.getCategory());
            category.setLevel(1);
            category1=categoryRepository.save(category);
        }
        Category category2=categoryRepository.findByCategoryId(request.getCategory2());

        if(category2 == null){
            Category category=new Category();
            category.setCategoryId(request.getCategory2());
            category.setLevel(2);
            category.setParentCategory(category1);
            category2=categoryRepository.save(category);
        }
        Category category3=categoryRepository.findByCategoryId(request.getCategory3());

        if(category3 == null){
            Category category=new Category();
            category.setCategoryId(request.getCategory3());
            category.setLevel(3);
            category.setParentCategory(category1);
            category3=categoryRepository.save(category);
        }

        int discountPercentage=calculateDiscountPercentage(request.getMrpPrice(),request.getSellingPrice());

        Product product=new Product();
        product.setSeller(seller);
        product.setCategory(category3);
        product.setDescription(request.getDescription());
        product.setCreatedAt(LocalDateTime.now());
        product.setTitle(request.getTitle());
        product.setColor(request.getColor());
        product.setSellingPrice(request.getSellingPrice());
        product.setMrpPrice(request.getMrpPrice());
        product.setImages(request.getImages());
        product.setSizes(request.getSizes());
        product.setDiscoutPercentage(discountPercentage);

        return productRepository.save(product);
    }

    private int calculateDiscountPercentage(int mrpPrice, int sellingPrice) {

        if(mrpPrice <=0){
            throw new IllegalArgumentException("Actual price must be greater than zero");

        }
        double discount=mrpPrice-sellingPrice;
        double discountPercentage= (discount/mrpPrice)*100;

        return (int)discountPercentage;
    }

    @Override
    public void deleteProduct(Long id) throws ProductException {

        Product product=findProductById(id);
        productRepository.delete(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) throws ProductException {

        findProductById(id);
        product.setId(id);
        return productRepository.save(product);
    }

    @Override
    public Product findProductById(Long productId) throws ProductException {
        return productRepository.findById(productId)
                .orElseThrow(() -> new  ProductException("Product not fount with id "+productId));
    }

    @Override
    public List<Product> searchProduct(String query) {
        return productRepository.searchProduct(query);
    }

    @Override
    public Page<Product> getAllProduct(String category, String brand, String colors, String sizes, Integer minPrice, Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber) {

        Specification<Product> specification=(root,query,criteriaBuilder) ->{
            List<Predicate> predicates = new ArrayList<>();

            if(category != null){

                Join<Product,Category> categoryJoin = root.join("category");
                predicates.add(criteriaBuilder.equal(categoryJoin.get("categoryId"),category));
            }

            if(colors != null && !colors.isEmpty()){
                predicates.add(criteriaBuilder.equal(root.get("color"),colors));

            }

            if(sizes !=null && !sizes.isEmpty()){
                predicates.add(criteriaBuilder.equal(root.get("size"),sizes));
            }

            if(minPrice !=null){
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("sellingPrice"),minPrice));
            }

            if(maxPrice != null){
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("sellingPrice"),maxPrice));
            }

            if(minDiscount != null){

                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discountPercentage"),maxPrice));
            }

            if(stock !=null){
                predicates.add(criteriaBuilder.equal(root.get("stock"),stock));

            }

            return  criteriaBuilder.and(predicates.toArray(new Predicate[0]));

        };

        Pageable pageable;
        if(sort !=null && !sort.isEmpty()){
            switch (sort){
                case "price_low":
                    pageable= PageRequest.of(pageNumber !=null ?pageNumber:0,10,
                            Sort.by("sellingPrice").ascending());
                    break;

                case "price_high":
                    pageable= PageRequest.of(pageNumber !=null ?pageNumber:0,10,
                            Sort.by("sellingPrice").descending());
                    break;

                default:
                    pageable= PageRequest.of(pageNumber !=null ?pageNumber:0,10,
                            Sort.unsorted());
                    break;
            }
            }else {
            pageable=PageRequest.of(pageNumber !=null? pageNumber:0,10,Sort.unsorted());
        }
        return productRepository.findAll(specification,pageable);
    }

    @Override
    public List<Product> getProductBySellerId(Long sellerId) {
        return productRepository.findBySellerId(sellerId);
    }
}
