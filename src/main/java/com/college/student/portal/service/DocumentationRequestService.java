package com.college.student.portal.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.college.student.portal.dto.DocumentationRequestDTO;
import com.college.student.portal.entity.DocumentationRequest;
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
    
    // Generate Documentation
    public DocumentationRequest generateDocumentation(DocumentationRequestDTO documentationRequestDto) {
    	
    	// For Consuming GROQ POST API
    	RestTemplate restTemplate = new RestTemplate();
    	
    	// Create AI prompt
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
    			""".formatted(
    			        documentationRequestDto.getLanguage(),
    			        documentationRequestDto.getCode()
    			);

        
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
        
        // HttpEntity : Body + Headers
        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        // Send POST Request
        ResponseEntity<Map> response =
                restTemplate.postForEntity(apiUrl, request, Map.class);
        
        // Extract response
        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.getBody().get("choices");

        Map<String, Object> msg =
                (Map<String, Object>) choices.get(0).get("message");

        String generatedDoc = msg.get("content").toString();

        // Save to DB
        DocumentationRequest documentationRequest = new DocumentationRequest();
        documentationRequest.setCode(documentationRequestDto.getCode());
        documentationRequest.setLanguage(documentationRequestDto.getLanguage());
        documentationRequest.setGeneratedDoc(generatedDoc);
        documentationRequest.setCreatedAt(LocalDateTime.now());
        
        return documentationRequestRepository.save(documentationRequest);
        
    }
	
}
