package com.BWA.Controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.BWA.Entites.Account;
import com.BWA.Services.AccountService;

@Controller
public class AccountManagementController {
	@Autowired
	private AccountService acserv;
	
	@RequestMapping("/acManage")
	public String visitAcManage() {
		return "acManage";

}
	@RequestMapping("/openAC")
	public String openAccountForm() {
		return "acForm";
}
	@RequestMapping("/sendAcDetails")
	public String fetchDataOfAccount(@ModelAttribute Account ac, RedirectAttributes ra) {
		Account ac1=acserv.addAccount(ac);
		ra.addFlashAttribute("acdata",ac1);
		return"redirect:/transferdata";
	}
	@RequestMapping("/transferdata")
	public String showData(RedirectAttributes ra) {
		return"showAccount";
	}
	@GetMapping("/viewAC")
	public String verifyAcNum() {
		return "verifyAccount";
	}
	@GetMapping("/verify")
	public String fetchSingleData(@RequestParam("acnum")long acno , Model model) {
		Account ac = acserv.getSingleData(acno);
		if(ac !=null) {
     	model.addAttribute("acdata",ac);
		return"showAccount";
		}else {
			return "NoSucAc";
		}
	}
	@GetMapping("/editAC")
	public String editAcForm() {
		return "verifyforedit";
	}
	@RequestMapping("/verifyEdit")
	public String editAccount(@RequestParam("acnum")long acno, Model model) {
		Account op = acserv.getSingleData(acno);
   if(op !=null) {
		model.addAttribute("acdetail",op);
		return"editForm";
	}else {
		return "NoSucAc";
	}
	}
	@PostMapping("/sendEditedData")
	@ResponseBody
	public String fetchEditedData(@ModelAttribute Account ac) {
	    acserv.addAccount(ac);
	    return "Data is updated";
	}
	@RequestMapping("/deleteAccount")
	public String visitDeleteAccountForm() {
	    return "deleteAccount";
	}

	@PostMapping("/deleteAccount")
	public String deleteAccount(@RequestParam("acnum") long acno, Model model) {

	    boolean deleted = acserv.deleteAccount(acno);

	    if (deleted) {
	        model.addAttribute("msg", "Account deleted successfully");
	    } else {
	        model.addAttribute("msg", "Account not found");
	    }

	    return "redirect:/tansManage";

	}

}
