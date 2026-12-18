package com.ltm.training.producthive.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ltm.training.producthive.model.Transaction;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :2:28:20 pm
 * Project  :product-restapi
*/

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
	/*
	 * Page :   A Page is a sublist of a list of objects. 
	 * 			It allows you to retrieve a specific portion of the data, 
	 *          along with information about the total number of pages, 
	 *          the current page number, and the total number of elements.
	 *          
	 * Pageable :  Pageable is an interface that provides pagination & sorting information,
	 * 				such as the page number, page size, and sorting criteria.
	 * 				
	 */
	
	//Find Transactions by Account Number with Pagination
	Page<Transaction> findByAccountNo(Long accountNo,Pageable pageable);
	
	//Find Transactions by Transaction Type with Pagination
	Page<Transaction> findByTransactionType(String transactionType,Pageable pageable);
	
	//Find Transactions by Account Number & Transaction Type with Pagination
	Page<Transaction> findByAccountNoAndTransactionType(
			Long accountNo,String transactionType,Pageable pageable);
	
	//Find Transactions by Customer Name
	Page<Transaction> findByCustomerNameContainingIgnoreCase(
			String customerName,Pageable pageable);

}
