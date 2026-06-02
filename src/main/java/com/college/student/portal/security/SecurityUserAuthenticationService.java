package com.college.student.portal.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.college.student.portal.entity.Customer;
import com.college.student.portal.repository.CustomerRepository;

@Component
public class SecurityUserAuthenticationService implements UserDetailsService{

	private final CustomerRepository customerRepository;
	
	public SecurityUserAuthenticationService(CustomerRepository customerRepository) {
		super();
		this.customerRepository = customerRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		Customer customer = customerRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Customer not found with email: " + email));
		return new CustomerUserDetails(customer);
	}

}
