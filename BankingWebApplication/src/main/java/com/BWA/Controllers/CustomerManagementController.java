package com.BWA.Controllers;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.BWA.Entites.Customer;
import com.BWA.Services.CustomerService;

import org.springframework.ui.Model;

@Controller
public class CustomerManagementController {
	@Autowired
	private CustomerService cservice;
	
	@RequestMapping("/cusManage")
	public String visitCusManage() {
		return"cusManage";
	}
	@RequestMapping("/viewInfo")
	public String visitVerifyFrom() {
	return "verifyForViewAccount";
	
}
	@RequestMapping("/verifyCustomer")
	public String viewCustomer(@RequestParam("cemail")String email ,Model model) {
		Customer cus =cservice.getSIngleData(email);
		if(cus != null) {
		model.addAttribute("cusData",cus);
		return "showCustomer";
		}else {
			return "NoSuchCus";
		}
	}
	@RequestMapping("/editform/{id}")
	public String visitEditForm(@PathVariable("id") int cid ,Model model) {
	Optional<Customer>op=cservice.getdatabyId(cid);
	Customer cus =op.get();
	model.addAttribute("cdata", cus);
		return"editCustomer";
	}
	@PostMapping("/editData")
	public String updateData(@ModelAttribute Customer cus, Model model) {
		cservice.addCust(cus);
		model.addAttribute("cusData",cus);
		return"showCustomer";
	}
}