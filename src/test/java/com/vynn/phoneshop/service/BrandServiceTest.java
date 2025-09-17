package com.vynn.phoneshop.service;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.vynn.phoneshop.entity.Brand;
import com.vynn.phoneshop.exception.NotFoundException;
import com.vynn.phoneshop.repository.BrandRepository;
import com.vynn.phoneshop.service.impl.BrandServiceImpl;

//@DataJpaTest
@ExtendWith(MockitoExtension.class)
public class BrandServiceTest {

	@Mock
	private BrandRepository brandRepository;

	private BrandService brandService;

	// use @BeforeEach it execute before @Test case
	@BeforeEach
	public void setUp() {
		brandService = new BrandServiceImpl(brandRepository);

	}

	@Test
	public void testCreate() {
		// given
		Brand brand = new Brand();
		brand.setName("Apple");
		// when
		brandService.create(brand);
		// then
		// pel create jg mean chlong kat brandRepository 1 dong tv method save
		// time ng marn dong
		verify(brandRepository, times(1)).save(brand);
	}

	@Test
	public void testGetByIdSuccess() {
		// given
		Brand brand = new Brand();
		brand.setName("Apple");
		brand.setId(1L);

		// when
		when(brandRepository.findById(1L)).thenReturn(Optional.of(brand));
		Brand brandReturn = brandService.getOne(1L);
		// then

		assertEquals(1, brandReturn.getId());
		assertEquals("Apple", brandReturn.getName());

	}

	@Test
	public void testGetIdThrow() {
		// given
		Brand brand = new Brand();

		// when
		when(brandRepository.findById(2L)).thenReturn(Optional.empty());
		assertThatThrownBy(() -> brandService.getOne(2L)).isInstanceOf(NotFoundException.class)
				.hasMessage("Brand with id = 2 not found");
		// then

	}

	/*
	 * @Test public void testCreate() { //given Brand brand = new Brand();
	 * brand.setName("Apple"); brand.setId(1); Brand brand2 = new Brand();
	 * brand2.setName("Apple");
	 * 
	 * 
	 * 
	 * // when //when(brandRepository.save(any(Brand.class))).thenReturn(brand);
	 * //Brand brandReturn = brandService.create(new Brand());
	 * when(brandRepository.save(brand2)).thenReturn(brand); Brand brandReturn =
	 * brandService.create(brand2);
	 * 
	 * // then assertEquals(1, brandReturn.getId()); assertEquals("Apple",
	 * brandReturn.getName()); }
	 * 
	 */
}
