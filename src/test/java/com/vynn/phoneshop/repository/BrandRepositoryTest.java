package com.vynn.phoneshop.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.vynn.phoneshop.entity.Brand;


@DataJpaTest
public class BrandRepositoryTest {
	
	
	@Autowired
	private BrandRepository brandRepository;
	
	
	@Test
	public void testFindByName() {
		// Given
		Brand brand = new Brand();
		brand.setName("Apple");
		
		Brand brand2 = new Brand();
		brand2.setName("SAmsung");
		brandRepository.save(brand);
		brandRepository.save(brand2);
		
		// when
		List<Brand> byNameLike = brandRepository.findByNameLike("%A%");
		
		// Then 
		assertEquals(2, byNameLike.size());
		// yg expect tha jinh Apple
		assertEquals("Apple", byNameLike.get(0).getName());
		// yg expect tha vea id lek1
		assertEquals(1, byNameLike.get(0).getId());
	}

}
