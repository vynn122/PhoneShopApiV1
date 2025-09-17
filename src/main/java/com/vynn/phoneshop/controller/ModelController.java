package com.vynn.phoneshop.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vynn.phoneshop.dto.ModelDTO;
import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.mapper.ModelMapper;
import com.vynn.phoneshop.service.ModelService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@RestController
@RequestMapping("/models")
public class ModelController {
	
	private final ModelService modelService;
	private final ModelMapper modelMapper;
	
	@PostMapping
	public ResponseEntity<?> create(@RequestBody ModelDTO modelDTO){
		Model model = modelMapper.toModelEntity(modelDTO);
		model = modelService.create(model);
		return ResponseEntity.ok(modelMapper.toModelDTO(model));
	}

}
