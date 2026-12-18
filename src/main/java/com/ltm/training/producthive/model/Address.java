package com.ltm.training.producthive.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :4:34:51 pm
 * Project  :product-restapi
 * 
 * Lombok's @Data annotation generates boilerplate code for Java classes by combining
 *  @Getter, @Setter, @RequiredArgsConstructor, @ToString, and @EqualsAndHashCode
 *  
• Getters (@Getter): Public getters for all fields (skips static fields).
• Setters (@Setter): Public setters for all non-final, non-static fields.
• Constructor (@RequiredArgsConstructor): Generates a constructor for final fields 
	and @NonNull     fields. (If you write explicit constructors, Lombok skips generating one.)
• toString() (@ToString): Generates a string representation using field values.
• equals() and hashCode() (@EqualsAndHashCode): Generates equality and hash code methods based on non-transient, non-static fields.
*/

@Entity
@Data
public class Address {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    @Column(nullable = false)
    private String street;

    @Column(nullable = false)
    private String city;

    private int pincode;
    
    /* Owning Side of 1-1 Relationship*/
    @OneToOne
    @JoinColumn(name = "dealer_id",unique = true) //Defines Foreign key field
    @JsonBackReference //Prevents infinite recursion during JSON serialization
    private Dealer dealer; 
}