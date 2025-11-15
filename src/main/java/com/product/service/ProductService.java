package com.product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.product.dao.ProductDao;
import com.product.entity.ProductEntity;
@Service
public class ProductService {
	@Autowired
	ProductDao md;
	public String postAll(List<ProductEntity> a) {
	
		return md.postAll(a);
	}
	public List<ProductEntity>getAll()
	{
		return md.getAll();
	}

}
