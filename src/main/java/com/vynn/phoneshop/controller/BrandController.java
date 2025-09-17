package com.vynn.phoneshop.controller;

import java.util.List;
import java.util.Map;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vynn.phoneshop.dto.BrandDTO;
import com.vynn.phoneshop.dto.ModelDTO;
import com.vynn.phoneshop.dto.PageDTO;
import com.vynn.phoneshop.entity.Brand;
import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.mapper.BrandMapper;
import com.vynn.phoneshop.mapper.ModelMapper;
import com.vynn.phoneshop.service.BrandService;
import com.vynn.phoneshop.service.ModelService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@RestController
@RequestMapping("brands")
public class BrandController {
	
	private final BrandService brandService;
	private final ModelService modelService;
	private final ModelMapper modelMapper;
	
	
	
	
//	@RequestMapping(method = RequestMethod.POST)
	@PostMapping
	public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO){
		//Brand brand = Mapper.toBrandEntity(brandDTO);
		Brand brand = BrandMapper.INSTANCE.toBrandEntity(brandDTO);
		brand = brandService.create(brand);
		return ResponseEntity.ok(brand);
	
	}
	
	
	/*
	@GetMapping
	public ResponseEntity<?> getBrands(){
//		List<Brand> brands = brandService.getBrands();
		List<BrandDTO> brands = brandService.getBrands().stream()
			.map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
			.collect(Collectors.toList());
		
		return ResponseEntity.ok(brands);	
	}
	*/
	
	/*

	@GetMapping()
	public ResponseEntity<?> getBrands(@RequestParam("name") String name){
		List<BrandDTO> brands = brandService.getBrands(name).stream()
									.map(brand -> BrandMapper.INSTANCE.toBrandDTO(brand))
									.collect(Collectors.toList());
		
		return ResponseEntity.ok(brands);
		
	}
	*/
	
	//use @PathVariable to jab query param
	@GetMapping("{id}")
	public ResponseEntity<?> FindById(@PathVariable Long id){
		Brand brand = brandService.getOne(id);
		return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
	}
	

	
	@PutMapping("{id}")
	public ResponseEntity<?> update(@PathVariable Long id, @RequestBody BrandDTO brandDTO){
		Brand brand = BrandMapper.INSTANCE.toBrandEntity(brandDTO);
		Brand brandUpdate = brandService.update(id, brand);
		return ResponseEntity.ok(brandUpdate);
	}
	
	
	@GetMapping
	public ResponseEntity<?> getBrands(@RequestParam Map<String, String> params){
//		List<BrandDTO> brands = brandService.getBrands(params)
//								.stream()
//								.map(brand-> BrandMapper.INSTANCE.toBrandDTO(brand))
//								.collect(Collectors.toList());
		
		Page<Brand> page = brandService.getBrands(params);
		PageDTO pageDTO = new PageDTO(page);		
		return ResponseEntity.ok(pageDTO);
	}
	
	@GetMapping("{id}/models")
	public ResponseEntity<?> getModelByBrandId(@RequestParam Long brandId){
		List<Model> byBrands = modelService.getByBrand(brandId);
		List<ModelDTO> list = byBrands.stream()
//					.map(model -> modelMapper.toModelDTO(model))
					.map(modelMapper::toModelDTO)
					.toList();
		return ResponseEntity.ok(list);
		
	}
	
	
	

}
