package com.vynn.phoneshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.vynn.phoneshop.dto.ProductDTO;
import com.vynn.phoneshop.dto.ProductImportDTO;
import com.vynn.phoneshop.entity.Product;
import com.vynn.phoneshop.entity.ProductImportHistory;
import com.vynn.phoneshop.service.ColorService;
import com.vynn.phoneshop.service.ModelService;

@Mapper(componentModel = "spring", uses = {ModelService.class, ColorService.class})
public interface ProductMapper {
	
	@Mapping(target = "model", source = "modelId")
	@Mapping(target = "color", source = "colorId")
	Product toProductEntity(ProductDTO productDTO);
	
	// import product
	
	@Mapping(target = "pricePerUnit", source = "importDTO.importPrice")
	@Mapping(target = "dateImport", source = "importDTO.importDate")
	@Mapping(target = "product", source = "product")
	@Mapping(target = "id", ignore = true)
	ProductImportHistory toProductImport(ProductImportDTO importDTO, Product product);
}
