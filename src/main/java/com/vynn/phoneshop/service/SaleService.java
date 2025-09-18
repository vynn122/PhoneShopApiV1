package com.vynn.phoneshop.service;

import com.vynn.phoneshop.dto.SaleDTO;
import com.vynn.phoneshop.entity.Sale;

public interface SaleService {
	void sell(SaleDTO saleDTO);
	Sale getById(Long saleId);
	void cancleSale(Long saleId);
}
