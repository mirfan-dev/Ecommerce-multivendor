package com.ecommerce.service;

import com.ecommerce.entity.HomeCategory;
import com.ecommerce.exceptions.HomeCategoryException;

import java.util.List;

public interface HomeCategoryService {

    HomeCategory createHomeCategory(HomeCategory homeCategory);

    List<HomeCategory> createCategories(List<HomeCategory> homeCategories);

    HomeCategory updateHomeCategory(HomeCategory homeCategory,Long id) throws HomeCategoryException;

    List<HomeCategory> getAllCategories();


}
