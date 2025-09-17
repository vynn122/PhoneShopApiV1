package com.vynn.phoneshop.controller;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vynn.phoneshop.dto.SaleDTO;
import com.vynn.phoneshop.service.ProductService;
import com.vynn.phoneshop.service.SaleService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("sales")
public class SaleController {
	private final ProductService productService;
	private final SaleService saleService;
	
	@PostMapping
	private ResponseEntity<?> create(@RequestBody SaleDTO saleDTO){
		saleDTO.setSaleDate(LocalDateTime.now());
		saleService.sell(saleDTO);
		return ResponseEntity.ok().build();
	}
	
	
	

}
