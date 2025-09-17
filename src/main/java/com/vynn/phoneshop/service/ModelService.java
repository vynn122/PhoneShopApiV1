package com.vynn.phoneshop.service;

import java.util.List;

import com.vynn.phoneshop.entity.Model;

public interface ModelService {
	Model create(Model model);
	List<Model> getByBrand(Long brandId);
	Model getById(Long id);
	
}
