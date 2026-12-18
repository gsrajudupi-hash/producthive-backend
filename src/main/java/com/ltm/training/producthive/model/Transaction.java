package com.ltm.training.producthive.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :2:18:54 pm
 * Project  :product-restapi
*/
@Entity
@Table(name="bank_transactions")
@Data
public class Transaction {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId; // Usually null on creation, so no @NotNull here

    @NotNull(message = "Account number is required")
    @Positive(message = "Account number must be a positive number")
    private Long accountNo;

    @NotBlank(message = "Customer name cannot be blank")
    @Size(min = 2, max = 100, message = "Customer name must be between 2 and 100 characters")
    private String customerName;

    @NotBlank(message = "Transaction type is required")
    @Pattern(regexp = "^(CREDIT|DEBIT)$", message = "Transaction type must be either CREDIT or DEBIT")
    private String transactionType;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be greater than zero")
    //@Digits(integer = 12, fraction = 2, message = "Amount can have up to 12 integer digits and 2 decimal places")
    private Double amount; // Tip: Consider using BigDecimal instead of Double for currency

    @NotNull(message = "Transaction date is required")
    @PastOrPresent(message = "Transaction date cannot be in the future")
    private LocalDateTime transactionDate;

    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description; // Optional field, so @NotBlank is omitted

}
