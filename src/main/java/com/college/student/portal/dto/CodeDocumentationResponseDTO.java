package com.college.student.portal.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodeDocumentationResponseDTO {

	private Integer id;
    private String message;
    private String downloadUrl;
    private String generatedDocumentation;
}
