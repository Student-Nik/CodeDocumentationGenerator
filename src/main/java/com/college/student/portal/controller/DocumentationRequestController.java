package com.college.student.portal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.college.student.portal.service.DocumentationRequestService;

@RestController
public class DocumentationRequestController {

	private final DocumentationRequestService documentationRequestService;

	@Autowired
	public DocumentationRequestController(DocumentationRequestService documentationRequestService) {
		super();
		this.documentationRequestService = documentationRequestService;
	}
	
	
}
