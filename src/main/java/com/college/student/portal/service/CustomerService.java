package com.college.student.portal.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.college.student.portal.dto.LoginCustomerDTO;
import com.college.student.portal.dto.RegisterCustomerDTO;
import com.college.student.portal.entity.Customer;
import com.college.student.portal.repository.CustomerRepository;
import com.college.student.portal.security.CustomerUserDetails;
import com.college.student.portal.security.JwtUtil;

@Service
public class CustomerService {

	private final CustomerRepository userRegisterRepository;
	private final SendMailService sendMailService;
	private final JwtUtil jwtUtil;
	
	private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	
	public CustomerService(CustomerRepository userRegisterRepository, SendMailService sendMailService,
			JwtUtil jwtUtil) {
		super();
		this.userRegisterRepository = userRegisterRepository;
		this.sendMailService = sendMailService;
		this.jwtUtil = jwtUtil;
	}

	// Register User
	
	public ResponseEntity<Map<String, Object>> registerUser(RegisterCustomerDTO userRegisterDto){
		
		if(userRegisterRepository.findByEmail(userRegisterDto.getEmail()).isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "This E-mail already exists, please try another one!"));
		}
		
		Customer user = new Customer();
		user.setFirstName(userRegisterDto.getFirstName());
		user.setLastName(userRegisterDto.getLastName());
		user.setEmail(userRegisterDto.getEmail());
		user.setPassword(passwordEncoder.encode(userRegisterDto.getPassword()));
		
		userRegisterRepository.save(user);
		
		sendMailService.sendRegistrationEmail(user.getEmail(), user.getFirstName());
		
		return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of(
                    "message", "User registration successful and email sent!"
                ));
	}
	
	// Login User

	public ResponseEntity<Map<String, Object>> loginUser(LoginCustomerDTO loginDTO) {

	    Customer customer = userRegisterRepository.findByEmail(loginDTO.getEmail())
	            .orElse(null);

	    if (customer == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(Map.of("message", "User not found"));
	    }

	    if (!passwordEncoder.matches(loginDTO.getPassword(), customer.getPassword())) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body(Map.of("message", "Invalid password"));
	    }
	    
	    CustomerUserDetails userDetails = new CustomerUserDetails(customer);

        String token = jwtUtil.createToken(userDetails.getUsername());

	    System.out.println("Generated Token:"+token);

	    return ResponseEntity.ok(
	            Map.of(
	                    "message", "Login successful",
	                    "userName", customer.getFirstName(),
	                    "token", token
	            )
	    );
	}

	
}
