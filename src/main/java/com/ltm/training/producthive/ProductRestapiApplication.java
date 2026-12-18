package com.ltm.training.producthive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Spring Boot RESTful Web Services for Product Management System using 
 * Spring Data JPA - Hibernate with MySQL Database with Registration & Login Module.
 */

/*
 * The @SpringBootApplication annotation is a central component in Spring Boot applications.
 * 
 * The @SpringBootApplication annotation is a convenience annotation that enables 
 * auto-configuration, enabling features such as component scanning and the creation 
 * of a bean factory post processor. 
 * It's a popular annotation used in Spring Boot applications to simplify the 
 * configuration process. This annotation is equivalent to using 
 * @Configuration, @EnableAutoConfiguration, and @ComponentScan annotations together. 
 * 
 * By using @SpringBootApplication, developers can quickly start building a 
 * Spring Boot application without needing to configure each feature individually. 
 * It's a great way to get started with Spring Boot development.
 * 
 * @Configuration: This annotation indicates that the class is a source of bean definitions.
 * It allows you to define beans and their dependencies using Java-based configuration.
 * 
 * @EnableAutoConfiguration: This annotation enables Spring Boot's auto-configuration feature.
 * It automatically configures the application based on the dependencies present in the classpath.
 * For example, if you have a database dependency, Spring Boot will automatically configure
 * a DataSource bean for you.
 * 
 * @ComponentScan: This annotation enables component scanning, which allows Spring to discover
 * 					and register beans defined in the application. It scans the specified package and its sub-packages
 * 					for classes annotated with @Component, @Service, @Repository, and other stereotype annotations.
 * 
 * 
 */

@SpringBootApplication
public class ProductRestapiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductRestapiApplication.class, args);
	}

}
