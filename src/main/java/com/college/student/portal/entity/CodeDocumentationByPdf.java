package com.college.student.portal.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="code_documentation_by_pdf")
public class CodeDocumentationByPdf {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String fileName;

    @Lob
    private byte[] codeContent; // Uploaded file

    private String language;

    @Lob
    private byte[] pdfContent; // Generated file documentation by groq api

    private LocalDateTime createdAt = LocalDateTime.now();
}
