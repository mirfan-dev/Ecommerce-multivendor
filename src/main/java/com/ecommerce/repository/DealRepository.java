package com.ecommerce.repository;

import com.ecommerce.entity.Deal;
import com.ecommerce.entity.Home;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealRepository extends JpaRepository<Deal,Long> {
}
