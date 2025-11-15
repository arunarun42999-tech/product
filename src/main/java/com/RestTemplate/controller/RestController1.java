package com.RestTemplate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
@RestController
public class RestController1 {
	@Autowired
	RestTemplate rt;
	@GetMapping(value="/getprovalues")
	
	public List<PojoProduct>getTaxValue(){
		String url1="http://localhost:8086/pro/api/getvalue";
		String url2="http://localhost:8089/gst/api/valuegs/" ;
		List<PojoProduct> x = rt.exchange(url1, HttpMethod.GET,null ,new ParameterizedTypeReference<List<PojoProduct>>(){}).getBody();
		
		x.forEach(y->{
			int a=rt.exchange(url2+y.getHsncode(),HttpMethod.GET, null,Integer.class).getBody();
			y.setPrice(y.getPrice()+y.getPrice()*a/100);
		});
		return x;
	}

}
