package com.vynn.phoneshop.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.repository.ModelRepository;
import com.vynn.phoneshop.service.ModelService;



@Service
public class ModelServiceImpl implements ModelService{
	@Autowired
	private ModelRepository modelRepository;
	@Override
	public Model create(Model model) {
		return modelRepository.save(model);
	}
	@Override
	public List<Model> getByBrand(Long brandId) {
		return modelRepository.findByBrandId(brandId);
	}
	@Override
	public Model getById(Long id) {
		
		return modelRepository.findById(id).orElseThrow(() -> new NotFoundException("Model", id));
	}

}
