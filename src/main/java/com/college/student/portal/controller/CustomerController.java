package com.college.student.portal.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.college.student.portal.dto.LoginCustomerDTO;
import com.college.student.portal.dto.RegisterCustomerDTO;
import com.college.student.portal.service.CustomerService;

import jakarta.validation.Valid;

@RestController
public class CustomerController {

	private final CustomerService userService;

	@Autowired
	public CustomerController(CustomerService userService) {
		super();
		this.userService = userService;
	}
	
	@PostMapping("/register/user")
    public ResponseEntity<Map<String, Object>> registerUser(
            @Valid @RequestBody RegisterCustomerDTO registerUserDTO) {

        return userService.registerUser(registerUserDTO);
    }
	
	@PostMapping("/login/user")
	public ResponseEntity<Map<String, Object>> loginUser(
	        @Valid @RequestBody LoginCustomerDTO loginDTO) {

	    return userService.loginUser(loginDTO);
	}
	
}
