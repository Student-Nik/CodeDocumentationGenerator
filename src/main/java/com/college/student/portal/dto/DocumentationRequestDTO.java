package com.college.student.portal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentationRequestDTO {

    private Integer id;

    @NotBlank(message = "Code cannot be empty")
    @Size(min = 5, message = "Code must be at least 5 characters")
    private String code;

    @NotBlank(message = "Language cannot be empty")
    private String language;
}
