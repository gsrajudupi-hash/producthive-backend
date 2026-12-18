package com.ltm.training.producthive.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ltm.training.producthive.model.Transaction;
import com.ltm.training.producthive.repository.TransactionRepository;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :2:45:25 pm
 * Project  :product-restapi
*/

@Service
public class TransactionService {
	
	private final TransactionRepository transactionRepository;

	public TransactionService(TransactionRepository transactionRepository) {
		super();
		this.transactionRepository = transactionRepository;
	}
	
	// 1. Get all transactions with pagination
    public Page<Transaction> getAllTransactions(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return transactionRepository.findAll(pageable);
    }
    
 // 2. Get all transactions with pagination and sorting
    public Page<Transaction> getTransactionsWithSorting(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort.Direction sortDirection = Sort.Direction.fromString(direction);

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy) //Sort.by(sortDirection, sortBy) creates a Sort object based on the specified direction (ASC or DESC) and the field to sort by.
        );

        return transactionRepository.findAll(pageable);
    }

    
    // 3. Get transactions by account number
    public Page<Transaction> getTransactionsByAccount(
            Long accountNo,
            int page,
            int size,
            String sortBy,
            String direction) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(
                    Sort.Direction.fromString(direction),
                    sortBy
                )
        );

        return transactionRepository.findByAccountNo(accountNo, pageable);//Invokes Custom method
    }

}
