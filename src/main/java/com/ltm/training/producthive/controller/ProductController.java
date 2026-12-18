package com.ltm.training.producthive.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PatchMapping;

import com.ltm.training.producthive.model.Product;
import com.ltm.training.producthive.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :12:37:05 pm
 * Project  :product-restapi
*/
/* Spring RestController annotation is used to create RESTful web services using Spring MVC. 
 * Spring RestController takes care of mapping request data to the defined request handler method. 
 * Once response body is generated from the handler method, it converts it to JSON or XML response.
 *  
 * @RestController indicates that this class handles HTTP requests and automatically 
 * serializes the results to JSON.
 * 
 * @RequestMapping - maps HTTP request with a path to a controller 
 * */
/**
 * The @CrossOrigin annotation enables Cross-Origin Resource Sharing (CORS) on specific 
 * controller classes or handler methods in Spring Boot. 
 * It instructs the browser to permit cross-domain HTTP requests that would otherwise be 
 * blocked by the Same-Origin Policy.
 */
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class ProductController {
	
	private final ProductService productService;

	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}
	
	
	/*
	 * In Spring Boot, a Response Entity is a class that helps in returning a response to a HTTP request. 
	 * It's part of the Spring Framework and is used to simplify the process of returning HTTP responses. 
	 * 
	 * A ResponseEntity typically includes the HTTP status code, headers, and a body. 
	 * This can be a JSON or XML response, or even a simple string. 
	 * ResponseEntity is a powerful and flexible way to return responses from a Spring Boot application, 
	 * making it easy to manage HTTP communication and handle errors.
	 * 
	 * @RequestBody annotation automatically deserializes the JSON into a Java type
	 * 
	 * @Valid: Standard Bean Validation annotation for cascading validation across objects and nested fields
	 */
	
	//ResponseEntity - Http Status code, headers, response body
	// http://localhost:8088/producthive/api/products
	@PostMapping("/products")
	public ResponseEntity<Product> saveProduct(@Valid @RequestBody Product product) {
	
		try {
			Product savedProduct = productService.saveProduct(product);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
		}
		catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}	
	}
	
	// http://localhost:8088/producthive/api/products
	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProducts() {
		try {
			List<Product> products = productService.listProducts();
			return ResponseEntity.ok(products);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
	
	// http://localhost:8088/producthive/api/products/1005
	@GetMapping("/products/{id}")
	public ResponseEntity<Product> getSingleProduct(@PathVariable("id") long productId) {
		Product product = productService.getSingleProduct(productId);
		return ResponseEntity.ok(product);
	}
	
	// http://localhost:8088/producthive/api/products/1005
	@PutMapping("/products/{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable("id") long productId,
			@Valid @RequestBody Product product) {
		Product updatedProduct = productService.updateProduct(productId, product);
		return ResponseEntity.ok(updatedProduct);
	}
	
	// http://localhost:8088/producthive/api/products/1010
	@DeleteMapping("/products/{id}")
	public ResponseEntity<Map<String,Boolean>> deleteProduct(@PathVariable("id") long productId) {
		productService.deleteProduct(productId);
		var response = Map.of("Deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
	
	// http://localhost:8088/producthive/api/products/1005/price
	@PatchMapping("/products/{id}/price")
	public ResponseEntity<Product> updateProductPrice(@PathVariable("id") long productId,
			@RequestBody BigDecimal newPrice) {
		Product updatedProduct = productService.updateProductPrice(productId, newPrice);
		return ResponseEntity.ok(updatedProduct);
	}
	
	/*
	 * In Spring Boot, RequestParam is a standard annotation used to inject request parameters 
	 * from a web request into a controller method. 
	 * It is often used to extract data from HTTP requests, such as form parameters or query parameters. 
	 * When a controller method is annotated with @RequestParam, the method parameter is 
	 * bound to the value of the corresponding request parameter. 
	 * For example, @RequestParam("name") String name would bind the name method parameter to 
	 * the value of the "name" request parameter.
	 * 	
	 * ResponseEntity<?> indicates that the body of the response can be any type, 
	 * making it a generic reusable class.
	 */
	// GET Request - http://localhost:8088/producthive/api/products/search?name=Laptop
	
	@GetMapping("/products/search")
	public ResponseEntity<?> searchProductsByName(
	        @RequestParam String name) {

	    try {
	        var products = productService.searchProductsByName(name);

	        if (products.isEmpty()) {
	            return ResponseEntity
	                    .status(HttpStatus.NOT_FOUND)
	                    .body("No products found with the given name.");
	        }

	        return ResponseEntity.ok(products);

	    } catch (Exception ex) {
	        return ResponseEntity
	                .internalServerError()
	                .body("An error occurred while searching for products.");
	    }
	}

}