package com.BWA.Controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.BWA.Entites.Loan;
import com.BWA.Services.LoanService;

import org.springframework.ui.Model;

@Controller
public class LoanManagementController {
	@Autowired
	private LoanService lnserv;
	@RequestMapping("/loanManage")
	public String visitLoanManage() {
		return"loanManage";
	}
	@RequestMapping("/loanForm")
	public String visitLoanForm() {
		return"loanForm";
	}
	@RequestMapping("/applyforloan")
	public String addLoandDetails(@ModelAttribute Loan ln) {
		lnserv.addLoanDetails(ln);
		return"successLoanDetails";
	}
	@RequestMapping("/verifyLoanId")
	public String verifyLoanid() {
		return"verifyLnId";
	}
	@GetMapping("/verifyID")
	public String fetchDataOfLoan(@RequestParam("loanId") int lnid, Model model) {
	    Optional<Loan> op = lnserv.getSingleData(lnid);
	    if(op.isPresent()) {
	        model.addAttribute("lnData", op.get());
	        return "showLoan";
	    } else {
	        model.addAttribute("errorMessage", "Loan ID not found!");
	        return "InvalidID"; 
	    }
	}

}