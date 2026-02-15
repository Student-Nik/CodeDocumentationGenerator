package com.college.student.portal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.college.student.portal.repository.DocumentationRequestRepository;


@Service
public class DocumentationRequestService {

	private final DocumentationRequestRepository documentationRequestRepository;

	@Autowired
	public DocumentationRequestService(DocumentationRequestRepository documentationRequestRepository) {
		super();
		this.documentationRequestRepository = documentationRequestRepository;
	}
	
	@Value("${groq.api-key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.model}")
    private String model;
	
}
