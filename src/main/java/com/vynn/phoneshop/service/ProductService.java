package com.vynn.phoneshop.service;

import java.math.BigDecimal;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.vynn.phoneshop.dto.ProductImportDTO;
import com.vynn.phoneshop.entity.Product;

public interface ProductService {
	Product create(Product product);
	
	Product getById(Long id);
	
	Product getByModelIdAndColorId(Long modelId, Long ColorId);
	void importProduct(ProductImportDTO importDTO);
	void setSalePrice(Long productId, BigDecimal price);
	void validateStock(Long productId, Integer requestUnit);
	//void uploadProduct(MultipartFile file);
	Map<Integer, String> uploadProduct(MultipartFile file);
}
