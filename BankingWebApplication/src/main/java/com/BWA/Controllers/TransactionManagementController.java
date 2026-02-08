package com.BWA.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import com.BWA.Entites.Account;
import com.BWA.Services.AccountService;

@Controller
public class TransactionManagementController {
	
	@Autowired
	private AccountService accountservice;
	@RequestMapping("/tansManage")
	public String visitTranManage() {
		return"transManage";
	}
	@RequestMapping("/withdrawForm")
	public String visitWithdrawForm() {
		return "withdrawForm";
	}
	@PostMapping("/withdraw")
	public String withdrawAmt(@RequestParam("acnum")long acno, @RequestParam("withdrawAMT") double amt,Model model) {
		Account ac=accountservice.withdrawAmt(acno, amt);
		
		if(ac != null) {
       double existingBalanace= ac.getAcbalance();
		
		if(existingBalanace >= amt) {
			existingBalanace-=amt;
			
			ac.setAcbalance(existingBalanace);
			accountservice.addAccount(ac);
			model.addAttribute("acdata",ac);
		}else {
			return "InvalidAcDetails";
		}	
			return "showAccount";
		}else {
			return "InvalidAcDetails";
		}		
	}
		
		
	@RequestMapping("/depositForm")
	public String visitDepositForm() {
		return "depositForm";
	}
	@PostMapping("/deposit")
	public String depositAmt(@RequestParam("acnum")long acno, @RequestParam("depositAMT") double amt,Model model) {
		Account ac=accountservice.depositAmt(acno, amt);

		if(ac != null) {
       double existingBalanace= ac.getAcbalance();
		
		if(existingBalanace >= amt) {
			existingBalanace+=amt;
			
			ac.setAcbalance(existingBalanace);
			accountservice.addAccount(ac);
			model.addAttribute("acdata",ac);
		}else {
			return "InvalidAcDetails1";
		}	
			return "showAccount";
		}else {
			return "InvalidAcDetails1";
		}		
	}

	@RequestMapping("/bankTransferForm")
	public String visitBankTransferForm() {
		return "banktranferForm";
		
	}
	
	@PostMapping("/banktransfer")
	public String transferAMT(@RequestParam("acnum1")long acno1, @RequestParam("acnum2")long acno2,@RequestParam("transferAMT")double amt,Model model){
		Account sender=accountservice.transferAMT(acno1,acno2,amt);
		Account reciever=accountservice.getSingleData(acno2);
		
		if(sender !=null && reciever != null) {
		double senderBalance =sender.getAcbalance();
		double recieverBalance=reciever.getAcbalance();
		
		if(senderBalance >= amt) {
			senderBalance-=amt;
			recieverBalance +=amt;
			
			sender.setAcbalance(senderBalance);
			reciever.setAcbalance(senderBalance);
			
			accountservice.addAccount(sender);
			accountservice.addAccount(reciever);
			
		}else {
		return "insufficientBalanace";
	}
		model.addAttribute("acdata",sender);
	return "showAccount";
}else {
	return "checkAcDetails";
}
}
	
	
}

