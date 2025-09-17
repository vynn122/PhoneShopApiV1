package com.vynn.phoneshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.ProductImportHistory;


@Repository
public interface ProductImportHistoryRepository extends JpaRepository<ProductImportHistory, Long> {

}
