package com.BWA.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.BWA.Entites.Customer;
public interface CustomerRepository extends JpaRepository<Customer, Integer> {

    @Query("select c from Customer c where c. cemail=:cemail")
	Customer findbyemail(@Param("cemail")String cemail);   
}
