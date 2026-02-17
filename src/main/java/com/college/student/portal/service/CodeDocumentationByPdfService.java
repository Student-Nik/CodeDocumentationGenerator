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
                Generate clean, professional documentation for the following %s code.

                Rules:
                - Return ONLY the improved documented code.
                - Add proper comments or docstrings.
                - Do NOT add markdown headings.
                - Do NOT add examples.
                - Do NOT add commit messages.
                - Do NOT add explanations outside the code.
                - Do NOT wrap the code in triple backticks.

                Code:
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
    public CodeDocumentationByPdf processCode(MultipartFile file, CodeDocumentationByPdfDTO dto) throws Exception {
       
    	// Read uploaded file content
        String code = new String(file.getBytes());

        // 2. Call Groq API
        String generatedDoc = callGroqApi(code, dto.getLanguage());

        // 3. Generate PDF
        byte[] pdfBytes = PdfUtils.generateDocumentationPdf(
            file.getOriginalFilename(),
            dto.getLanguage(),
            code,
            generatedDoc
        );

        // 4. Save to DB
        CodeDocumentationByPdf entity = new CodeDocumentationByPdf();
        entity.setFileName(file.getOriginalFilename());
        entity.setCodeContent(file.getBytes());
        entity.setLanguage(dto.getLanguage());
        entity.setPdfContent(pdfBytes);
        entity.setCreatedAt(LocalDateTime.now());

        return codeDocumentationByPdfRepository.save(entity);
    }
    
    // Download PDF
    public CodeDocumentationByPdf getPdfById(Integer id) {
        return codeDocumentationByPdfRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Documentation not found"));
    }
    
}
