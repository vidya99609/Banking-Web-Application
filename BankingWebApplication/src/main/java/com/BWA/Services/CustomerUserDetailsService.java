package com.BWA.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.BWA.Entites.Customer;
import com.BWA.Repository.CustomerRepository;
@Service
public class CustomerUserDetailsService implements UserDetailsService{
	
@Autowired
private CustomerRepository crepo;
	@Override
	public UserDetails loadUserByUsername(String cemail) throws UsernameNotFoundException {
	Customer cus =crepo.findbyemail(cemail);
		if(cus == null) {
		throw new UsernameNotFoundException("Invalid user : "+cemail);
	}
	List<GrantedAuthority> authorities =List.of(new SimpleGrantedAuthority("ROLE_"+cus.getRole()));
	
	return new User(cus.getCemail(),cus.getCpass(), authorities);
	}
}
