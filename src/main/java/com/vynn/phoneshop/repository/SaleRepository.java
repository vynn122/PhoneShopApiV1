package com.vynn.phoneshop.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.vynn.phoneshop.entity.Sale;
import com.vynn.phoneshop.projection.ProductSold;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
	
	@Query(value = "select p.id as productId, p.name productName,  sum(sd.unit) unit, sum(sd.unit * sd.amount) totalAmount from sales_detail sd\r\n"
			+ "inner join sales s on sd.id = s.id\r\n"
			+ "inner join products p on p.id = sd.product_id\r\n"
			+ "where date(s.sold_date) >= :startDate and date(s.sold_date) <= :endDate\r\n"
			+ "group by p.id\r\n"
			+ "", nativeQuery = true)
	List<ProductSold> findProductSold(LocalDate startDate, LocalDate endDate);
}
