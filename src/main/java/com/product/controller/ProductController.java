package com.product.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.product.entity.ProductEntity;
import com.product.service.ProductService;

@RestController
@RequestMapping(value="/pro/api")

public class ProductController {
	@Autowired
	ProductService ms;
	@PostMapping(value="/postvalue")
	public String postAll(@RequestBody List<ProductEntity> a) {
		return ms.postAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<ProductEntity>getAll()
	{
		return ms.getAll();
	}

	

}
