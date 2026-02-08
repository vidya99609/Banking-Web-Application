package com.BWA.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.BWA.Entites.Loan;
import com.BWA.Services.LoanService;

@Controller
public class AdminControllers {
	@Autowired
	private LoanService loanserv;
	@RequestMapping("/homeAdmin")
	public String visitAdminHome() {
		return "adminpanel";
	}
@RequestMapping("/loanQueries")
public String ShowLoanQueries(Model model) {
	List<Loan> list =loanserv.getAllData();
	model.addAttribute("lnlist",list);
	return "showAllLoanQueries";
}
 @RequestMapping("/approve/{lnid}")
 public String apporveStatus(@PathVariable("lnid")int id, Model model) {
	 loanserv.updatesStatus(id);
	 List<Loan> list =loanserv.getAllData();
	 model.addAttribute("lnlist",list);
	 return "showAllLoanQueries";
 }
 @RequestMapping("/disapprove/{lnid}")
 public String disapporveStatus(@PathVariable("lnid")int id, Model model) {
	 loanserv.updatesStatus(id);
	 List<Loan> list =loanserv.getAllData();
	 model.addAttribute("lnlist",list);
	 return "showAllLoanQueries";
 }
}
