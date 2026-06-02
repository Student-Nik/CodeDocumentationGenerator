package com.college.student.portal.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.college.student.portal.dto.CodeDocumentationByPdfDTO;
import com.college.student.portal.dto.CodeDocumentationResponseDTO;
import com.college.student.portal.entity.CodeDocumentationByPdf;
import com.college.student.portal.repository.CodeDocumentationByPdfRepository;
import com.college.student.portal.utils.PdfUtils;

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
    
    // Call GROQ API
    private String callGroqApi(String code, String language) {
    	
        RestTemplate restTemplate = new RestTemplate();

        // AI Prompt
        String prompt = """
                You are an expert software engineer and technical writer. 
                Your task is to generate **clean, professional, and well-structured documentation** for the following %s code.

                Instructions:
                - Output ONLY the improved documented code.
                - Include meaningful comments or docstrings for functions, classes, and important logic.
                - Maintain the original code structure and formatting.
                - Do NOT include markdown headings, examples, commit messages, or explanations outside the code.
                - Do NOT wrap the code in triple backticks.

                Code to document:
                %s
                """.formatted(language, code);


        // Headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        // Messages
        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        // Request Body
        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("messages", List.of(message));

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        // Send POST Request
        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);

        // Extract generated content
        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
        
        Map<String, Object> msg = (Map<String, Object>) choices.get(0).get("message");

        return msg.get("content").toString();
    }
    
    // handle Multipart file + DTO
    public CodeDocumentationResponseDTO processCode(
            MultipartFile file,
            CodeDocumentationByPdfDTO dto) throws Exception {
    	
    	String fileName = file.getOriginalFilename();

    	if (fileName == null ||
    	    !(fileName.endsWith(".java") ||
    	      fileName.endsWith(".c") ||
    	      fileName.endsWith(".cpp") ||
    	      fileName.endsWith(".py") ||
    	      fileName.endsWith(".js"))) {

    	    throw new RuntimeException("Only source code files (.java, .c, .cpp, .py, .js) are allowed.");
    	}


        String code = new String(file.getBytes());

        String generatedDoc = callGroqApi(code, dto.getLanguage());

        byte[] pdfBytes = PdfUtils.generateDocumentationPdf(
                file.getOriginalFilename(),
                dto.getLanguage(),
                code,
                generatedDoc
        );

        CodeDocumentationByPdf entity = new CodeDocumentationByPdf();
        entity.setFileName(file.getOriginalFilename());
        entity.setCodeContent(file.getBytes());
        entity.setLanguage(dto.getLanguage());
        entity.setPdfContent(pdfBytes);
        entity.setCreatedAt(LocalDateTime.now());

        CodeDocumentationByPdf saved =
                codeDocumentationByPdfRepository.save(entity);
        
        System.out.println("Generated Doc:\n" + generatedDoc);


        return new CodeDocumentationResponseDTO(
                saved.getId(),
                "Documentation generated successfully",
                "/download-pdf/" + saved.getId(),
                generatedDoc
        );
    }

    // Download PDF
    public CodeDocumentationByPdf getPdfById(Integer id) {
        return codeDocumentationByPdfRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Documentation not found"));
    }
    
}
