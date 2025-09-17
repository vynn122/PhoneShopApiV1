package com.vynn.phoneshop.service.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface PageUtil {
	int DEFAULT_PAGE_LIMIT = 10;
	int DEFAULT_PAGE_NUMBER=1;
	String PAGE_LIMIT = "_getPageablelimit";
	String PAGE_NUMBER = "_page";
	
	static Pageable getPageable(int pageNumber, int pageSize) {
		if(pageNumber< DEFAULT_PAGE_NUMBER) {
			pageNumber=1;
		}
		if (pageSize <1) {
			pageSize = DEFAULT_PAGE_LIMIT;
		}
		//default pageNumber start from 0
		Pageable pageable = PageRequest.of(pageNumber-1, pageSize);
		return pageable;
	}

}
