package com.vynn.phoneshop.service.impl;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.vynn.phoneshop.dto.ProductImportDTO;
import com.vynn.phoneshop.entity.Product;
import com.vynn.phoneshop.entity.ProductImportHistory;
import com.vynn.phoneshop.exception.ApiException;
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
	public Map<Integer, String> uploadProduct(MultipartFile file) {
		
		Map<Integer, String> map = new HashMap<>();
		try {
			Workbook workbook = new XSSFWorkbook(file.getInputStream());
			Sheet sheet = workbook.getSheet("Product");
			
			Iterator<Row> rowIterator = sheet.iterator();
			rowIterator.next();
			while(rowIterator.hasNext()) {
				Integer rowNumber =0;
				try {
					
					Row row = rowIterator.next();
					int cellIndex = 0;			
					
					Cell cellNo = row.getCell(cellIndex++);
					rowNumber = (int) cellNo.getNumericCellValue();
					Cell cellModelId = row.getCell(cellIndex++);
					Long modelId = (long)cellModelId.getNumericCellValue();
					Cell cellColorId = row.getCell(cellIndex++);
					Long colorId = (long)cellColorId.getNumericCellValue();
					Cell cellPrice = row.getCell(cellIndex++);
					Double importPrice = cellPrice.getNumericCellValue();
					Cell cellImportUnit = row.getCell(cellIndex++);
					Integer importUnit = (int)cellImportUnit.getNumericCellValue();
					//System.out.println(modelId);
					
					if(importUnit<1) {
						throw new ApiException(HttpStatus.BAD_REQUEST, "Unit must be greater than 0");
					}
					Product product = getByModelIdAndColorId(modelId, colorId);
					
					
					Integer availableUnit = 0;
					if(product.getAvailableUnit() != null) {
						availableUnit = product.getAvailableUnit();
					}
					product.setAvailableUnit(availableUnit + importUnit);
					productRepository.save(product);
					ProductImportHistory importHistory = new ProductImportHistory();
					importHistory.setDateImport(LocalDateTime.now());
					importHistory.setImportUnit(importUnit);
					importHistory.setPricePerUnit(BigDecimal.valueOf(importPrice));
					importHistory.setProduct(product);
					importHistoryRepository.save(importHistory);
					
				} catch (Exception e) {
					map.put(rowNumber, e.getMessage());
				}
				
				
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return map;
	}

	@Override
	public Product getByModelIdAndColorId(Long modelId, Long ColorId) {
		String errText = "Product with model id = %s and color id = %s was not found";
		return productRepository.findByModelIdAndColorId(modelId, ColorId)
				.orElseThrow(() -> new ApiException(HttpStatus.BAD_REQUEST, errText.formatted(modelId, ColorId)));
	}

}
