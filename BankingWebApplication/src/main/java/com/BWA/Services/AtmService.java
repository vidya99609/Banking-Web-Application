package com.BWA.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BWA.Entites.Atm;
import com.BWA.Repository.AtmRepository;
	@Service
	public class AtmService {

	    @Autowired
	    private AtmRepository atmRepository;

	    
	    public Atm createAtm(Atm atm) {
	        return atmRepository.save(atm);
	    }
	    public Atm getByAccountNumber(String accountNumber) {
	        return atmRepository.findByAccountNumber(accountNumber);
	    }

	  
	    public boolean validatePin(String accountNumber, int pin) {
	        Atm atm = atmRepository.findByAccountNumber(accountNumber);
	        return atm != null && atm.getPin() == pin;
	    }

	    public Atm updateAddress(String accountNumber, String newAddress) {
	        Atm atm = atmRepository.findByAccountNumber(accountNumber);
	        if (atm != null) {
	            atm.setAddress(newAddress);
	            return atmRepository.save(atm);
	        }
	        return null;
	    }
	    
	    public void deleteAtm(Long id) {
	        atmRepository.deleteById(id);
	    }
	}
