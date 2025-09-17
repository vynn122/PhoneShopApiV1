package com.vynn.phoneshop.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.vynn.phoneshop.entity.Brand;

public interface BrandService {
	Brand create(Brand brand);
	Brand getOne(Long id);
	Brand update(Long id, Brand brandUpdate);
	//List<Brand> getBrands();
	List<Brand> getBrands(String name);
	//List<Brand> getBrands(Map<String, String> param);
	Page<Brand> getBrands(Map<String, String> param);

}
