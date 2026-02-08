package com.BWA.Services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BWA.Entites.Account;
import com.BWA.Repository.AccountRepository;

@Service
public class AccountService {
	
	@Autowired
	private AccountRepository acrepo;
	
	public Account addAccount(Account ac) {
		Account ac1=acrepo.save(ac);
		return ac1;
	}
   public Account getSingleData(long acno){
	   Optional<Account> no =acrepo.findById(acno);
	  
	   return no.orElse(null);
	   
	   }
	public Account withdrawAmt(long acno, double amt){
		Optional<Account> ac = acrepo.findById(acno);
		return ac.orElse(null);
	}
	
	public Account depositAmt(long acno, double amt){
		Optional<Account> ac = acrepo.findById(acno);
		return ac.orElse(null);
	}
	
	public Account transferAMT(long sender , long receiver, double amt){ 
		Optional<Account> sender1 =acrepo.findById(sender);
		Optional<Account> receiver1 =acrepo.findById(receiver);
		
		return sender1.orElse(null);			
	}
	
	public boolean deleteAccount(long acno) {
	    if (acrepo.existsById(acno)) {
	        acrepo.deleteById(acno);
	        return true;
	    }
	    return false;
	}
	
	

}
