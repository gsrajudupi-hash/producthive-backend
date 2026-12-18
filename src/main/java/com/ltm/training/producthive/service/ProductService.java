package com.ltm.training.producthive.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Product;
import com.ltm.training.producthive.repository.ProductRepository;

/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :12:18:33 pm
 * Project  :product-restapi
*/

/*
 * @Service annotation is a stereotype annotation that marks a class as a service layer component. 
 * It's one of the core annotations used to structure your application and enable dependency injection.
 * 
 * The @Service annotation tells Spring that the annotated class contains business logic. 
 * It's typically where you'll implement the core functionality of your application, 
 * such as calculations, data retrieval, or external API interactions.
 */
@Service
public class ProductService {
	
	private final ProductRepository productRepository;

	//Constructor Injection of ProductRepository
	public ProductService(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}
	
	  @Transactional
	public Product saveProduct(Product p) {
		return productRepository.save(p); //save() is pre-defined method in JPA Repo
	}
	  
	 @Transactional(readOnly = true)
	public List<Product> listProducts() {
		return productRepository.findAll(); //findAll() is pre-defined method in JPA Repo
	}

	 @Transactional(readOnly = true)
	// Optional return type is to handle Null Pointer Exception
	public Product getSingleProduct(long pid) {
		return productRepository.findById(pid)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + pid));
	}

	 @Transactional
	public Product updateProduct(long pid, Product product) {
		Product existingProduct = getSingleProduct(pid);
		existingProduct.setName(product.getName());
		existingProduct.setBrand(product.getBrand());
		existingProduct.setMadein(product.getMadein());
		existingProduct.setPrice(product.getPrice());
		return productRepository.save(existingProduct);
	}

	 @Transactional
	public void deleteProduct(long pid) {
		getSingleProduct(pid);
		productRepository.deleteById(pid);
	}
	 
	 @Transactional
	 public Product updateProductPrice(long pid, BigDecimal newPrice) {
		 Product existingProduct = getSingleProduct(pid);
		 existingProduct.setPrice(newPrice);
		 return productRepository.save(existingProduct);
	 }
	 
	 public List<Product> searchProductsByName(String name){
		   return productRepository.findProductsByName(name); //Invokes method with custom query
	   }
}