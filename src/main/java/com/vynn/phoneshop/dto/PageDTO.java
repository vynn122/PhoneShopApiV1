package com.vynn.phoneshop.dto;

import java.util.List;

import org.springframework.data.domain.Page;

import lombok.Data;


@Data
public class PageDTO {
	private List<?> list;
	private PaginationDTO pagination;
	
	public PageDTO(Page<?> page) {
		this.list = page.getContent();
		this.pagination = PaginationDTO.builder()
				.empty(page.isEmpty())
				.first(page.isFirst())
				.last(page.isLast())
				.pageNumber(page.getNumber() +1)
				.pageSize(page.getSize())
				.totalElements(page.getTotalElements())
				.totalPages(page.getTotalPages())
				.numberOfElements(page.getNumberOfElements())
				.build();  
	}
	
}
