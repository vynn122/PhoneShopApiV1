package com.vynn.phoneshop.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.Brand;
import com.vynn.phoneshop.entity.Model;

@Repository
public interface ModelRepository extends JpaRepository<Model, Long> {
	List<Model> findByBrandId(Long BrandId);
}
