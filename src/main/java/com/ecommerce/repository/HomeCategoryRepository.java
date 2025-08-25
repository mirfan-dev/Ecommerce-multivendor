package com.ecommerce.repository;


import com.ecommerce.entity.HomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;


public interface HomeCategoryRepository extends JpaRepository<HomeCategory,Long> {
}
