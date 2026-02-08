package com.BWA.Repository;

	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.stereotype.Repository;

import com.BWA.Entites.Atm;

	@Repository
	public interface AtmRepository extends JpaRepository<Atm, Long> {

	    
	    Atm findByAccountNumber(String accountNumber);

	   
	    Atm findByCardType(String cardType);

	   
	    Atm findByName(String name);
	}



