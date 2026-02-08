package com.BWA.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.BWA.Entites.Customer;
import com.BWA.Repository.CustomerRepository;

@Service
public class CustomerService {
	@Autowired
	private CustomerRepository crepo;
	
	public void addCust(Customer cus ) {
		crepo.save(cus);
		System.out.println("Data is added Successfully.... ");
		
	}
	public Customer getSIngleData(String email) {
	Customer cus= crepo.findbyemail(email);
		return cus;
		
	}
	public Optional <Customer> getdatabyId(int id) {
		Optional<Customer>op =crepo.findById(id);
		return op;
	}

}
