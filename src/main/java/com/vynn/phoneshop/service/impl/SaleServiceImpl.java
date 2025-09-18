package com.vynn.phoneshop.service.impl;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.vynn.phoneshop.dto.ProductSoldDTO;
import com.vynn.phoneshop.dto.SaleDTO;
import com.vynn.phoneshop.entity.Product;
import com.vynn.phoneshop.entity.Sale;
import com.vynn.phoneshop.entity.SaleDetail;
import com.vynn.phoneshop.exception.ApiException;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.repository.ProductRepository;
import com.vynn.phoneshop.repository.SaleDetailRepository;
import com.vynn.phoneshop.repository.SaleRepository;
import com.vynn.phoneshop.service.ProductService;
import com.vynn.phoneshop.service.SaleService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SaleServiceImpl implements SaleService {
	private final ProductService productService;
	private final ProductRepository productRepository;
	private final SaleRepository saleRepository;
	private final SaleDetailRepository saleDetailRepository;
	@Override
	public void sell(SaleDTO saleDTO) {
		List<Long> productIds = saleDTO.getProducts().stream().map(ProductSoldDTO::getProductId).toList();
		// validate product
		productIds.forEach(productService::getById);
		List<Product> products = productRepository.findAllById(productIds);
		Map<Long, Product> productMap = products.stream()
				.collect(Collectors.toMap(Product::getId, Function.identity()));
		// validate stock
		saleDTO.getProducts().forEach(proSale -> {
			Product product = productMap.get(proSale.getProductId());
			if(product.getAvailableUnit() <proSale.getQuantity()) {
				throw new ApiException(HttpStatus.BAD_REQUEST,"Product [%s] is not enough in stock".formatted(product.getName()));
			}
		});
		
		// save sale
		Sale sale = new Sale();
		sale.setSoldDate(saleDTO.getSaleDate());
		saleRepository.save(sale);
		
		// save sale detail
		saleDTO.getProducts().forEach(proSale-> {
			Product product = productMap.get(proSale.getProductId());
			SaleDetail saleDetail = new SaleDetail();
			saleDetail.setAmount(product.getSalaPrice());
			saleDetail.setProduct(product);
			saleDetail.setSale(sale);
			saleDetail.setUnit(proSale.getQuantity());
			saleDetailRepository.save(saleDetail);
			
			// cut stock
			Integer newAvailableUnit  = product.getAvailableUnit() - proSale.getQuantity();
			product.setAvailableUnit(newAvailableUnit);
			productRepository.save(product);
		});
		

		
		
		   
	}
	private void saveSale(SaleDTO saleDTO) {
		Sale sale = new Sale();
		sale.setSoldDate(saleDTO.getSaleDate());
		saleRepository.save(sale);
		// save saleDetail
		
		saleDTO.getProducts().forEach(ps->{
			SaleDetail  saleDetail = new SaleDetail();
			saleDetail.setAmount(null);
			
		});
		
	}
	
	private void validate(SaleDTO saleDTO) {
		
		saleDTO.getProducts().forEach(ps->{
			Product product = productService.getById(ps.getProductId());
			if(product.getAvailableUnit()<ps.getQuantity()) {
				throw new ApiException(HttpStatus.BAD_REQUEST,"Product [%s] is not enough in stock".formatted(product.getName()));
			}
		});

		
		
	}
	
	private void validate2(SaleDTO saleDTO) {
		// validate product
//		saleDTO.getProducts().stream()
//								.map(ProductSoldDTO::getProductId)
//								.map(productService::getById);
//								.forEach(proId-> {
//			productService.getById(proId);
//		});;
		
		List<Long> productIds = saleDTO.getProducts().stream().map(ProductSoldDTO::getProductId).toList();

		productIds.forEach(productService::getById);
		
		List<Product> products = productRepository.findAllById(productIds);
		Map<Long, Product> productMap = products.stream()
													.collect(Collectors.toMap(Product::getId, Function.identity()));
		
		// validate stock
		
		
		
		saleDTO.getProducts().forEach(ps->{
			Product product = productMap.get(ps.getProductId());
			if(product.getAvailableUnit()<ps.getQuantity()) {
				throw new ApiException(HttpStatus.BAD_REQUEST, "Product [%s] is not enough in stock".formatted(product.getName()));
			}
		});
	}
	@Override
	public void cancleSale(Long saleId) {
		// update sale status
		Sale sale = getById(saleId);
		sale.setStatus(false);
		saleRepository.save(sale);
		
		// update stock
		List<SaleDetail> saleDetails = saleDetailRepository.findBySaleId(saleId);
		List<Long> productIds = saleDetails.stream().map(sd -> sd.getProduct().getId()).toList();
		
		List<Product> products = productRepository.findAllById(productIds);
		Map<Long, Product> productMap = products.stream()
				.collect(Collectors.toMap(Product::getId, Function.identity()));
		saleDetails.forEach(sd->{
			Product product = productMap.get(sd.getProduct().getId());
			product.setAvailableUnit(product.getAvailableUnit() + sd.getUnit());
			productRepository.save(product);
		});

	}
	
	
	@Override
	public Sale getById(Long saleId) {
		
		return saleRepository.findById(saleId).orElseThrow(() -> new NotFoundException("sale", saleId));
	}

}
