package com.college.student.portal.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.college.student.portal.dto.CodeDocumentationByPdfDTO;
import com.college.student.portal.dto.CodeDocumentationResponseDTO;
import com.college.student.portal.entity.CodeDocumentationByPdf;
import com.college.student.portal.service.CodeDocumentationByPdfService;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class CodeDocumentationByPdfController {

	private final CodeDocumentationByPdfService codeDocumentationByPdfService;

	public CodeDocumentationByPdfController(CodeDocumentationByPdfService codeDocumentationByPdfService) {
		super();
		this.codeDocumentationByPdfService = codeDocumentationByPdfService;
	}
	
	// Upload file
	@PostMapping("/upload-pdf")
	public ResponseEntity<CodeDocumentationResponseDTO> uploadCode(
	        @RequestPart("file") MultipartFile file,
	        @RequestPart("metadata") CodeDocumentationByPdfDTO dto)
	        throws Exception {
	    CodeDocumentationResponseDTO response =
	            codeDocumentationByPdfService.processCode(file, dto);
	    return ResponseEntity.ok(response);
	}

	// Download file
	@GetMapping("/download-pdf/{id}")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Integer id) {
        CodeDocumentationByPdf doc = codeDocumentationByPdfService.getPdfById(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=documentation.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(doc.getPdfContent());
    }
}
