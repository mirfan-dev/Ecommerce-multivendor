package com.ecommerce.controller;

import com.ecommerce.entity.Product;
import com.ecommerce.exceptions.ProductException;
import com.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable Long productId) throws ProductException {

        Product product=productService.findProductById(productId);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }
    @GetMapping("/searchProduct")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam(required = false) String query){

        List<Product> products=productService.searchProduct(query);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<Page<Product>> getAllProduct(
            @RequestParam(required = false)String category,
            @RequestParam(required = false)String brand,
            @RequestParam(required = false) String colors,
            @RequestParam(required = false) String sizes,
            @RequestParam(required = false) Integer minPrice,
            @RequestParam(required = false) Integer maxPrice,
            @RequestParam(required = false) Integer minDiscount,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String stock,
            @RequestParam(defaultValue = "0") Integer pageNumber){

        return new ResponseEntity<>(productService.getAllProduct(category, brand,             colors, sizes, minPrice,
                maxPrice, minDiscount, sort,
                stock, pageNumber),HttpStatus.OK);

    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long productId){
        try {
            productService.deleteProduct(productId);
            return new ResponseEntity<>(HttpStatus.OK);

        }catch (ProductException e){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateProduct(
                                                @PathVariable Long productId,
                                                 @RequestBody Product product){
        try{
            Product updateProduct=productService.updateProduct(productId,product);
            return new ResponseEntity<>(updateProduct,HttpStatus.OK);
        }catch (ProductException e){

            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


}
