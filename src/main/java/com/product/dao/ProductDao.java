package com.product.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.product.entity.ProductEntity;
import com.product.repositary.ProductRepositary;
@Repository
public class ProductDao {
	@Autowired
	ProductRepositary mr;

	public String postAll(List<ProductEntity> a) {
		mr.saveAll(a);
		
		return "saved succesfully";
	}
	public List<ProductEntity>getAll()
	{
		return mr.findAll();
	}

}
