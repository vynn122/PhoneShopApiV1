package com.vynn.phoneshop.service.impl;

import java.io.IOException;
import java.math.BigDecimal;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.vynn.phoneshop.dto.ProductImportDTO;
import com.vynn.phoneshop.entity.Product;
import com.vynn.phoneshop.entity.ProductImportHistory;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.mapper.ProductMapper;
import com.vynn.phoneshop.repository.ProductImportHistoryRepository;
import com.vynn.phoneshop.repository.ProductRepository;
import com.vynn.phoneshop.service.ProductService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProdoctServiceImpl implements ProductService {
	private final ProductRepository productRepository;
	private final ProductImportHistoryRepository importHistoryRepository;
	private final ProductMapper productMapper;

	@Override
	public Product create(Product product) {
		String name = "%s %s" .formatted( product.getModel().getName(),product.getColor().getName());
		product.setName(name);
		return productRepository.save(product);
	}

	@Override
	public Product getById(Long id) {
		
		return productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product", id));
	}

	@Override
	public void importProduct(ProductImportDTO importDTO) {
		// save product
		//check id exist or not
		Product product = this.getById(importDTO.getProductId());
		// update availableUnit
		
		//Integer availableUnit  = product.getAvailableUnit() + importDTO.getImportUnit();
		Integer availableUnit = (product.getAvailableUnit() == null ? 0 : product.getAvailableUnit()) 
		        + importDTO.getImportUnit();

		product.setAvailableUnit(availableUnit);
		productRepository.save(product);
		
		// save product import history
		ProductImportHistory productImport = productMapper.toProductImport(importDTO, product);
		importHistoryRepository.save(productImport);
		
	}

	@Override
	public void setSalePrice(Long productId, BigDecimal price) {
		Product product = getById(productId);
		product.setSalaPrice(price);
		productRepository.save(product);
		
	}

	@Override
	public void validateStock(Long productId, Integer requestUnit) {
		
	}

	@Override
	public void uploadProduct(MultipartFile file) {
		try {
			Workbook workbook = new XSSFWorkbook(file.getInputStream());
			Sheet sheet = workbook.getSheet("Product");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
