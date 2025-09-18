package com.vynn.phoneshop.entity;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "productImport")
public class ProductImportHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	//@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "import_date")
	private LocalDateTime dateImport;
	
	@Column(name = "import_unit")
	private Integer importUnit;

	@Column(name = "unit_price")
	private BigDecimal pricePerUnit;

	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;
	

}
