package com.vynn.phoneshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.vynn.phoneshop.dto.ModelDTO;
import com.vynn.phoneshop.entity.Brand;
import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.service.BrandService;



@Mapper(componentModel = "spring",uses = {BrandService.class})
public interface ModelMapper {
	ModelMapper INSTANCE = Mappers.getMapper(ModelMapper.class);
	// field name ti2 field bos dto
	@Mapping(target = "brand", source = "brandId")
	Model toModelEntity(ModelDTO dto);
	
	@Mapping(target = "brandId", source = "brand.id")
	ModelDTO toModelDTO(Model model);
	
	/*
	default Brand toBrand(Integer brId) {
		Brand brand = new Brand();
		brand.setId(brId);
		return brand;
	}
	*/
}
