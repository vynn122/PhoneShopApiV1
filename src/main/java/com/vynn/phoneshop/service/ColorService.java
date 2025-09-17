package com.vynn.phoneshop.service;

import com.vynn.phoneshop.entity.Color;

public interface ColorService {
	Color create(Color color);
	Color getById(Long id);
}
