package com.ltm.training.producthive.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ltm.training.producthive.model.Transaction;
import com.ltm.training.producthive.service.TransactionService;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :2:51:02 pm
 * Project  :product-restapi
 */

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	private final TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		super();
		this.transactionService = transactionService;
	}

	// 1. Get all transactions with pagination
	// http://localhost:8088/producthive/api/transactions/page?page=0&size=10
	//http://localhost:8088/producthive/api/transactions/page
	//http://localhost:8088/producthive/api/transactions/page?page=1&size=10
	@GetMapping("/page")
	public ResponseEntity<Page<Transaction>> getAllTransactions(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size) {

		return ResponseEntity.ok(transactionService.getAllTransactions(page, size));
	}

	// 2. Get all transactions with pagination and sorting
	// http://localhost:8088/producthive/api/transactions/sort?page=0&size=10
	// http://localhost:8088/producthive/api/transactions/sort?page=0&size=10&sortBy=amount&direction=asc
    @GetMapping("/sort")
    public ResponseEntity<Page<Transaction>> getTransactionsWithSorting(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "transactionDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                transactionService.getTransactionsWithSorting(
                        page, size, sortBy, direction)
        );
    }
    
    // 3. Get transactions by account number
 // http://localhost:8088/producthive/api/transactions//account/10010010?page=0&size=10
    @GetMapping("/account/{accountNo}")
    public ResponseEntity<Page<Transaction>> getTransactionsByAccount(
            @PathVariable Long accountNo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "transactionDate") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                transactionService.getTransactionsByAccount(accountNo, page, size, sortBy, direction)
        );
    }
 

}
