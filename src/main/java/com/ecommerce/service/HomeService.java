package com.ecommerce.service;

import com.ecommerce.entity.Home;
import com.ecommerce.entity.HomeCategory;

import java.util.List;

public interface HomeService {

    Home createHomePageData(List<HomeCategory> categories);
}
