package com.vynn.phoneshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.Model;
import com.vynn.phoneshop.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
