package com.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.entity.Product;
import com.rest.service.ProductService;
import com.store.dto.ProductDTO;

@RestController
@RequestMapping("/api/products")

public class ProductController {

	@Autowired
	private ProductService service;

	@PostMapping(path="/addproduct",consumes="application/json")
	public Product addProduct(@RequestBody Product product) {
		return service.addProduct(product);
	}

	@GetMapping(path="/showall",produces="application/json")
	public List<Product> getAllProducts() {
		return service.getAllProducts();
	}

	@GetMapping(path="/updateById/{id}",produces="application/json")
	public Product getProductById(@PathVariable Long id) {
		return service.getProductById(id);
	}

	@PutMapping(path="/updateById/{id}",produces="application/json")
	public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {
		return service.updateProduct(id, product);
	}

    @DeleteMapping(path="/deleteById/{id}",produces="application/json")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
}
    @GetMapping("/name-brand/{id}")
    public ProductDTO getNameAndBrand(@PathVariable Long id) {
        return service.getProductDTOById(id);
}
}