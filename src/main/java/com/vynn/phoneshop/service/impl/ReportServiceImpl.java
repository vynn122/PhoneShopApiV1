package com.vynn.phoneshop.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.vynn.phoneshop.projection.ProductSold;
import com.vynn.phoneshop.repository.SaleRepository;
import com.vynn.phoneshop.service.ReportService;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class ReportServiceImpl implements ReportService {
	private final SaleRepository saleRepository;

	@Override
	public List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate) {
		return saleRepository.findProductSold(startDate, endDate);
	}

}
