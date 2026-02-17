package com.college.student.portal.utils;

import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class PdfUtils {

	public static byte[] generateDocumentationPdf(String fileName, String language, String code, String generatedDoc) throws Exception {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        
        Document document = new Document();
        
        PdfWriter.getInstance(document, baos);
        document.open();

        // Fonts
        Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
        Font subtitleFont = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
        Font codeFont = new Font(Font.FontFamily.COURIER, 11, Font.NORMAL);
        Font docFont = new Font(Font.FontFamily.HELVETICA, 11, Font.NORMAL);

        // Title
        Paragraph title = new Paragraph("Code Documentation", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(Chunk.NEWLINE);

        // File Info
        document.add(new Paragraph("File Name: " + fileName, subtitleFont));
        document.add(new Paragraph("Language: " + language, subtitleFont));
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        document.add(new Paragraph("Generated At: " + timestamp, subtitleFont));

        document.add(Chunk.NEWLINE);

        // Original Code
        document.add(new Paragraph("Original Code:", subtitleFont));
        Paragraph codePara = new Paragraph(code, codeFont);
        codePara.setSpacingBefore(5);
        codePara.setSpacingAfter(10);
        document.add(codePara);

        // Generated Documentation
        document.add(new Paragraph("Generated Documentation:", subtitleFont));
        Paragraph docPara = new Paragraph(generatedDoc, docFont);
        docPara.setSpacingBefore(5);
        document.add(docPara);

        document.close();
        return baos.toByteArray();
    }
}
