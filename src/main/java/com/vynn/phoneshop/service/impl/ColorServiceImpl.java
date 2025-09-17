package com.vynn.phoneshop.service.impl;

import org.springframework.stereotype.Service;

import com.vynn.phoneshop.entity.Color;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.repository.ColorRepository;
import com.vynn.phoneshop.service.ColorService;

import lombok.RequiredArgsConstructor;



@RequiredArgsConstructor
@Service
public class ColorServiceImpl implements ColorService {
	private final ColorRepository colorRepository;
	@Override
	public Color create(Color color) {
		return colorRepository.save(color);
	}

	@Override
	public Color getById(Long id) {
		return colorRepository.findById(id).orElseThrow(() -> new NotFoundException("Color", id));
	}

}
