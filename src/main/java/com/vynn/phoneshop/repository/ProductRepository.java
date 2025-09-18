package com.vynn.phoneshop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	Optional<Product> findByModelIdAndColorId(Long modelId, Long colorId);
}
