package com.college.student.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.college.student.portal.dto.DocumentationRequestDTO;
import com.college.student.portal.entity.DocumentationRequest;
import com.college.student.portal.service.DocumentationRequestService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class DocumentationRequestController {

	private final DocumentationRequestService documentationRequestService;

	@Autowired
	public DocumentationRequestController(DocumentationRequestService documentationRequestService) {
		super();
		this.documentationRequestService = documentationRequestService;
	}
	
	@PostMapping("/generate-documentation-by-text")
    public DocumentationRequest generate(
            @Valid @RequestBody DocumentationRequestDTO dto) {
        return documentationRequestService.generateDocumentation(dto);
    }
}
