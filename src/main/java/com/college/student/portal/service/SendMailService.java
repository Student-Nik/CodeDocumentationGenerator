package com.college.student.portal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class SendMailService {

	private JavaMailSender javaMailSender;

	@Autowired
	public SendMailService(JavaMailSender javaMailSender) {
		super();
		this.javaMailSender = javaMailSender;
	}
	
	public void sendRegistrationEmail(String toEmail, String firstName) {

        try {

            MimeMessage mimeMessage = javaMailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject("Welcome to CodeDocs Generator");

            String htmlContent = """
                    
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <style>
                            body {
                                font-family: Arial, sans-serif;
                                background-color: #f4f4f4;
                                padding: 20px;
                            }

                            .container {
                                max-width: 600px;
                                margin: auto;
                                background: white;
                                border-radius: 10px;
                                overflow: hidden;
                                box-shadow: 0 4px 10px rgba(0,0,0,0.1);
                            }

                            .header {
                                background: #2563eb;
                                color: white;
                                padding: 20px;
                                text-align: center;
                            }

                            .content {
                                padding: 30px;
                                color: #333;
                                line-height: 1.6;
                            }

                            .button {
                                display: inline-block;
                                padding: 12px 20px;
                                margin-top: 20px;
                                background: #2563eb;
                                color: white !important;
                                text-decoration: none;
                                border-radius: 5px;
                            }

                            .footer {
                                background: #f1f1f1;
                                padding: 15px;
                                text-align: center;
                                font-size: 12px;
                                color: #777;
                            }
                        </style>
                    </head>

                    <body>

                        <div class="container">

                            <div class="header">
                                <h1>CodeDocs Generator</h1>
                            </div>

                            <div class="content">

                                <h2>Welcome, %s 👋</h2>

                                <p>
                                    Thank you for registering with
                                    <strong>CodeDocs Generator</strong>.
                                </p>

                                <p>
                                    You can now upload your source code,
                                    generate AI-powered documentation,
                                    and download professional PDF reports instantly.
                                </p>

                                <a href="http://localhost:3000"
                                   class="button">
                                   Start Generating Docs
                                </a>

                            </div>

                            <div class="footer">
                                © 2026 CodeDocs Generator. All rights reserved.
                            </div>

                        </div>

                    </body>
                    </html>
                    """.formatted(firstName);

            helper.setText(htmlContent, true);

            javaMailSender.send(mimeMessage);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}
