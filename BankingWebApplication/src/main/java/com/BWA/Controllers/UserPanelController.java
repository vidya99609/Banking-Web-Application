package com.BWA.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.ui.Model;
@Controller
public class UserPanelController {
	@RequestMapping("/aboutus")
	public String visitAboutUs() {
		return "aboutus";
	}
	@RequestMapping("/contact")
	public String visitContact() {
		return "contact";
	}
	@PostMapping("/contactSubmit")
	public String submitContactForm(Model model) {

	    model.addAttribute("successMessage",
	            "Thank you! Your message has been sent successfully.");

	    return "redirect:/contact";

	}


	
	@RequestMapping("/services")
	public String visitService() {
		return "services";
	}
	@RequestMapping("/home")
	public String visitHome() {
		return "userpanel";
	}
	
}
