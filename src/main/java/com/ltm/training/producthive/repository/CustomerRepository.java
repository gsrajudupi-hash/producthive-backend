package com.ltm.training.producthive.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ltm.training.producthive.model.Customer;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :4:59:59 pm
 * Project  :product-restapi
*/

public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
