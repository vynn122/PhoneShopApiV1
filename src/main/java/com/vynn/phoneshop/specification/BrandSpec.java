package com.vynn.phoneshop.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.vynn.phoneshop.entity.Brand;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.Data;


@Data
public class BrandSpec implements Specification<Brand> {
	private final BrandFilter brandFilter;
	List<Predicate> predicates = new ArrayList<>();
	@Override
	public Predicate toPredicate(Root<Brand> brand, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) {
		
		if(brandFilter.getName() != null) {
//			Predicate name = brand.get("name").in(brandFilter.getName());
//			predicates.add(name);
			Predicate name = criteriaBuilder.like(criteriaBuilder.upper(brand.get("name")),"%" +brandFilter.getName().toUpperCase() + "%");
			predicates.add(name);
		}
		if(brandFilter.getId()!= null) {
			Predicate id = brand.get("id").in(brandFilter.getId());
			predicates.add(id);
		}
		// convert list to array
		//Predicate[] predicateArr = predicates.toArray(new Predicate[0]);
		//return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
		// constructor reference
		return criteriaBuilder.and(predicates.toArray(Predicate[]::new));
	}

}
