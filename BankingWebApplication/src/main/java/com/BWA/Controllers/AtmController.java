package com.BWA.Controllers;
	    import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
	    import org.springframework.ui.Model;
	    import org.springframework.web.bind.annotation.*;

import com.BWA.Services.AtmService;

	    @Controller
	    public class AtmController {
	    	 @Autowired
	 	    private AtmService atmService;
	    	 @GetMapping("/atmServices")
	    	    public String atmServicesPage() {
	    	        return "atmServices"; 
	    	    }
	    	 
	       
	        @GetMapping("/create-atm")
	        public String showAtmForm() {
	            return "atmServices";
	        }

	        @PostMapping("/create-atm")
	        public String createAtmCard(
	                @RequestParam("pin") String pin,
	                @RequestParam("name") String name,
	                @RequestParam("address") String address,
	                @RequestParam("accountNumber") String accountNumber,
	                @RequestParam("cardType") String cardType,
	                @RequestParam("validThru") String validThru,
	                Model model
	        ) {
	            model.addAttribute("pin", pin);
	            model.addAttribute("name", name);
	            model.addAttribute("address", address);
	            model.addAttribute("accountNumber", accountNumber);
	            model.addAttribute("cardType", cardType);
	            model.addAttribute("validThru", validThru);

	            return "atm-card-view"; 
	        }
	    }
