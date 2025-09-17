package com.vynn.phoneshop.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.vynn.phoneshop.dto.BrandDTO;
import com.vynn.phoneshop.entity.Brand;

@Mapper
public interface BrandMapper {
	BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);
	//@Mapping(source = "vs", target = "version")
	Brand toBrandEntity(BrandDTO dto);
	BrandDTO toBrandDTO(Brand entity);
}
