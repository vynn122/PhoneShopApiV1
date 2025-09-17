package com.vynn.phoneshop.service;

import java.math.BigDecimal;

import org.springframework.web.multipart.MultipartFile;

import com.vynn.phoneshop.dto.ProductImportDTO;
import com.vynn.phoneshop.entity.Product;

public interface ProductService {
	Product create(Product product);
	
	Product getById(Long id);
	void importProduct(ProductImportDTO importDTO);
	void setSalePrice(Long productId, BigDecimal price);
	void validateStock(Long productId, Integer requestUnit);
	void uploadProduct(MultipartFile file);
}
