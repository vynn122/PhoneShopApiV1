package com.vynn.phoneshop.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.support.PageableUtils;
import org.springframework.stereotype.Service;

import com.vynn.phoneshop.entity.Brand;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.repository.BrandRepository;
import com.vynn.phoneshop.service.BrandService;
import com.vynn.phoneshop.service.util.PageUtil;
import com.vynn.phoneshop.specification.BrandFilter;
import com.vynn.phoneshop.specification.BrandSpec;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

	@Autowired
	private final BrandRepository brandRepository;

	@Override
	public Brand create(Brand brand) {
		return brandRepository.save(brand);
	}

	@Override
	public Brand getOne(Long id) {
		return brandRepository.findById(id).orElseThrow(() -> new NotFoundException("Brand", id));
	}

	@Override
	public Brand update(Long id, Brand brandUpdate) {
		Brand brand = getOne(id);
		brand.setName(brandUpdate.getName());
		return brandRepository.save(brand);
	}

	/*
	@Override
	public List<Brand> getBrands(Map<String, String> params) {
		BrandFilter brandFilter = new BrandFilter();
		if(params.containsKey("name")) {
			String name = params.get("name");
			//if ban key name dak vea jol brandFilter
			brandFilter.setName(name);
		}
		
		if(params.containsKey("id")) {
			String id = params.get("id");
			brandFilter.setId(Integer.parseInt(id));	
		}
		int pageLimit =1;
		if(params.containsKey(PageUtil.PAGE_LIMIT)) {
			pageLimit = Integer.parseInt(params.get(PageUtil.PAGE_LIMIT));
		}
		int pageNumber =1;
		if(params.containsKey(PageUtil.PAGE_NUMBER)) {
			pageNumber = Integer.parseInt(params.get(PageUtil.PAGE_NUMBER));
		}
		
		BrandSpec brandSpec = new BrandSpec(brandFilter);
		
		Pageable pageable =  PageUtil.getPageable(pageNumber, pageLimit);
		//return brandRepository.findAll(brandSpec);
		return brandRepository.findAll(brandSpec);
	}
	
	*/
	
	@Override
	public Page<Brand> getBrands(Map<String, String> params) {
		BrandFilter brandFilter = new BrandFilter();
		if(params.containsKey("name")) {
			String name = params.get("name");
			//if ban key name dak vea jol brandFilter
			brandFilter.setName(name);
		}
		
		if(params.containsKey("id")) {
			String id = params.get("id");
			brandFilter.setId(Integer.parseInt(id));	
		}
		int pageLimit =PageUtil.DEFAULT_PAGE_LIMIT;
		if(params.containsKey(PageUtil.PAGE_LIMIT)) {
			pageLimit = Integer.parseInt(params.get(PageUtil.PAGE_LIMIT));
		}
		int pageNumber = PageUtil.DEFAULT_PAGE_NUMBER;
		if(params.containsKey(PageUtil.PAGE_NUMBER)) {
			pageNumber = Integer.parseInt(params.get(PageUtil.PAGE_NUMBER));
		}
		
		BrandSpec brandSpec = new BrandSpec(brandFilter);
		
		Pageable pageable =  PageUtil.getPageable(pageNumber, pageLimit);
		//return brandRepository.findAll(brandSpec);
		 Page<Brand> page = brandRepository.findAll(brandSpec, pageable);
		 return page;
	}

//	@Override
//	public List<Brand> getBrands() {
//		return brandRepository.findAll();
//
//	}

	@Override
	public List<Brand> getBrands(String name) {
		//return brandRepository.findByNameIgnoreCase(name);
		//return brandRepository.findByNameLike("%" +name + "%");
		return brandRepository.findByNameContaining(name);
	}

}
