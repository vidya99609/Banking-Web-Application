package com.BWA.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BWA.Entites.Loan;
import com.BWA.Repository.LoanRepository;

@Service
public class LoanService {
	@Autowired
	private LoanRepository lnrepo;
	
	public Loan addLoanDetails(Loan ln) {
		lnrepo.save(ln);
		return ln;
		
	}
	
	public Optional<Loan> getSingleData(int lnid){
	    return lnrepo.findById(lnid);
	}
	public List<Loan> getAllData(){
		List<Loan> all =lnrepo.findAll();
		return all;
	}
	public Optional<Loan>updatesStatus(int id){
		Optional<Loan> op = lnrepo.findById(id);
		Loan ln =op.get();
		ln.setLoanStatus("Approved");
		lnrepo.save(ln);
		return op;
	}
	public Optional<Loan>updatesDisapprovesStatus(int id){
		Optional<Loan> op = lnrepo.findById(id);
		Loan ln =op.get();
		ln.setLoanStatus("Disapproved");
		lnrepo.save(ln);
		return op;
	}

}
