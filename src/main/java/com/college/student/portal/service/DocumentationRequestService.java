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
        
        System.out.println("Generated Doc:"+generatedDoc);

        // Save to DB
        DocumentationRequest documentationRequest = new DocumentationRequest();
        documentationRequest.setCode(documentationRequestDto.getCode());
        documentationRequest.setLanguage(documentationRequestDto.getLanguage());
        documentationRequest.setGeneratedDoc(generatedDoc);
        documentationRequest.setCreatedAt(LocalDateTime.now());
        
        return documentationRequestRepository.save(documentationRequest);
        
        
        
    }
	
}
