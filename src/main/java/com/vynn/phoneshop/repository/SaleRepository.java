package com.vynn.phoneshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.Sale;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

}
