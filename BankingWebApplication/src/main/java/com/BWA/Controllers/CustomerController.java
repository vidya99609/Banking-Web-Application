package com.BWA.Controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.BWA.Entites.Customer;
import com.BWA.Services.CustomerService;

@Controller
public class CustomerController {
	@Autowired
	private CustomerService cserv;
	@GetMapping("/visitRForm")
	public String visitRegistration() {
		return"singup";
	}

	@PostMapping("/addUser")
	public String getNewUser(@ModelAttribute Customer cus) {
		cserv.addCust(cus);
		return"showCustomer";
		
	}
	@RequestMapping("/gotologin")
	public String visitLogin() {
		return"login";
	}
	@RequestMapping("/userpanel")
	public String visitUserDashBoard() {
		return "userpanel";
	}
	@RequestMapping("/adminpanel")
	public String visitAdminDashBoard() {
		return "adminpanel";
	}
	@RequestMapping("/logout")
	public String logoutPage() {
		return "login";
	}
	
	
}


