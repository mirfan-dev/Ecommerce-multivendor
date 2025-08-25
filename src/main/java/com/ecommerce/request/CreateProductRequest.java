package com.ecommerce.request;

import com.ecommerce.entity.Category;
import com.ecommerce.entity.Review;
import com.ecommerce.entity.Seller;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Data
public class CreateProductRequest {

    private String title;

    private String description;

    private int mrpPrice;

    private int sellingPrice;

    private int discoutPercentage;

    private int quantity;

    private String color;

    private List<String> images;

    private int numberOfRatings;

    private String category;

    private String category2;

    private String category3;

    private String sizes;


}
