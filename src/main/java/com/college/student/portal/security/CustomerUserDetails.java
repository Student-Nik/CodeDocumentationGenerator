package com.college.student.portal.security;

import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.college.student.portal.entity.Customer;

public class CustomerUserDetails implements UserDetails{

	private final Customer customer;
	
	public CustomerUserDetails(Customer customer) {
		super();
		this.customer = customer;
	}

    public String getPassword() {
        return customer.getPassword();
    }

    public String getUsername() {
        return customer.getEmail();
    }

    public boolean isAccountNonExpired() { return true; }

    public boolean isAccountNonLocked() { return true; }

    public boolean isCredentialsNonExpired() { return true; }

    public boolean isEnabled() { return true; }

    public Customer getCustomer() {
        return customer;
    }
    
    public Long getId() {
        return customer.getId();
    }

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return null;
	}

}
