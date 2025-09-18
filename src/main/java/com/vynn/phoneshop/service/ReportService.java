package com.vynn.phoneshop.service;

import java.time.LocalDate;
import java.util.List;

import com.vynn.phoneshop.projection.ProductSold;

public interface ReportService {
	List<ProductSold> getProductSold(LocalDate startDate, LocalDate endDate);

}
