package com.college.student.portal.controller;

import org.springframework.web.bind.annotation.RestController;

import com.college.student.portal.service.CodeDocumentationByPdfService;

@RestController
public class CodeDocumentationByPdfController {

	private final CodeDocumentationByPdfService codeDocumentationByPdfService;

	public CodeDocumentationByPdfController(CodeDocumentationByPdfService codeDocumentationByPdfService) {
		super();
		this.codeDocumentationByPdfService = codeDocumentationByPdfService;
	}
	
	
}
