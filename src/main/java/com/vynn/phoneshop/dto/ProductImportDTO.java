package com.vynn.phoneshop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductImportDTO {
	
	@NotNull(message = "Product Id can't be null!")
	private Long productId;
	@Min(value = 1, message = "Import Unit must be > 0")
	private Integer importUnit;
	@DecimalMin(value = "0.0000001", message = "price must be greater than 0")
	private BigDecimal importPrice;
	private LocalDateTime importDate;
}
