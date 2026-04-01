package com.jsp.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.ecommerce.entity.Product;

import ch.qos.logback.core.status.Status;

public interface ProductRepository extends JpaRepository<Product, Long>{

	List<Product> findByMerchant_id(Long id);

	List<Product> findByStatus(Status approved);

	List<Product> findByStatus(com.jsp.ecommerce.dto.Status approved);
}
