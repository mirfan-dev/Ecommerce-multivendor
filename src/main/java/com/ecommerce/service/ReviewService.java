package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.Review;
import com.ecommerce.entity.User;
import com.ecommerce.exceptions.ReviewException;
import com.ecommerce.request.CreateReviewRequest;

import java.util.List;

public interface ReviewService {

    Review createReview(CreateReviewRequest request,
                        User user,
                        Product product);

    List<Review> getReviewByProductId(Long productId);

    Review updateReview(Long reviewId,CreateReviewRequest request,Long userId) throws ReviewException;


    void deleteReview(Long reviewId,Long userId) throws ReviewException;

    Review findReviewById(Long reviewId) throws ReviewException;
}
