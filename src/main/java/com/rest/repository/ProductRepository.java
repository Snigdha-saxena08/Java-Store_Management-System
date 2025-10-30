package com.rest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.rest.entity.Product;
import com.store.dto.ProductDTO;

import jakarta.transaction.Transactional;

public interface ProductRepository extends JpaRepository<Product, Long> {

	@Transactional
	@Modifying
	@Query(value = "DELETE FROM product WHERE id = ?1", nativeQuery = true)
	void deleteProductById(Long id);

	@Transactional
	@Modifying
	@Query(value = "UPDATE product SET name = ?2, price = ?3, stock_quantity = ?4 WHERE id = ?1", nativeQuery = true)
	void updateProductById(Long id, String name, double price, int stockQuantity);

	@Transactional
	@Modifying
	@Query(value = "UPDATE product SET price = ?2 WHERE name = ?1", nativeQuery = true)
	void updatePriceByName(String name, double price);

	@Query(value = "SELECT category FROM product WHERE id = ?1", nativeQuery = true)
	String findCategoryById(Long id);

	@Query(value = "SELECT name, brand FROM product WHERE id = ?1", nativeQuery = true)
	ProductDTO findNameAndBrandById1(Long id);
	
	@Query(value = "SELECT new com.store.dto.ProductDTO(p.name, p.brand) FROM Product p WHERE p.id = ?1")
    ProductDTO findNameAndBrandById(Long id);

	Product save(Product product);

	List<Product> findAll();
}
