package com.rest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rest.entity.Product;
import com.rest.repository.ProductRepository;
import com.store.dto.ProductDTO;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	public Product addProduct(Product product) {
		return repo.save(product);
	}

	public List<Product> getAllProducts() {
		return repo.findAll();
	}

	public Product getProductById(Long id) {
		return repo.findById(id).orElse(null);
	}

	public Product updateProduct(Long id, Product product) {
		Optional<Product> existing = repo.findById(id);
		if (existing.isPresent()) {
			Product p = existing.get();
			p.setName(product.getName());
			p.setBrand(product.getBrand());
			p.setCategory(product.getCategory());
			p.setPrice(product.getPrice());
			p.setStockQuantity(product.getStockQuantity());
			p.setDescription(product.getDescription());
			p.setAvailable(product.isAvailable());
			return repo.save(p);
		} else {
			return null;
		}
	}

	public void deleteProduct(Long id) {
		repo.deleteById(id);
	}
	public ProductDTO getProductDTOById(Long id) {
        return repo.findNameAndBrandById(id);
    }
}
