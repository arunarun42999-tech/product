package com.product.repositary;


import org.springframework.data.jpa.repository.JpaRepository;

import com.product.entity.ProductEntity;

public interface ProductRepositary extends JpaRepository<ProductEntity,Integer>{}
