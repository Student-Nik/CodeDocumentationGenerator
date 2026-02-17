package com.college.student.portal.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.college.student.portal.repository.CodeDocumentationByPdfRepository;

@Service
public class CodeDocumentationByPdfService {

	private final CodeDocumentationByPdfRepository codeDocumentationByPdfRepository;

	public CodeDocumentationByPdfService(CodeDocumentationByPdfRepository codeDocumentationByPdfRepository) {
		super();
		this.codeDocumentationByPdfRepository = codeDocumentationByPdfRepository;
	}
	
	@Value("${groq.api-key}")
    private String apiKey;

    @Value("${groq.api.url}")
    private String apiUrl;

    @Value("${groq.model}")
    private String model;
}
