package com.example.wschools.service;

import java.io.File;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {


	    @Autowired
	    private JavaMailSender javaMailSender;
	    
	    public void sendEmailToOne(String to, String subject, String message) {
	        SimpleMailMessage mailMessage=new SimpleMailMessage();
	        mailMessage.setTo(to);
	        mailMessage.setFrom("studentdiyajain@gmail.com");
	        mailMessage.setSubject(subject);
	        mailMessage.setText(message);
	        javaMailSender.send(mailMessage);
	    }

	    public void sendEmailToMany(String[] to, String subject, String message) {
	        SimpleMailMessage mailMessage=new SimpleMailMessage();
	        mailMessage.setTo(to);
	        mailMessage.setFrom("studentdiyajain@gmail.com");
	        mailMessage.setSubject(subject);
	        mailMessage.setText(message);
	        javaMailSender.send(mailMessage);
	    }

	    public boolean sendEmailWithHtml(String to, String subject, String htmlContent) {
	    	boolean f=false;
	        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
	        try{
	              MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
	              helper.setTo(to);
	              helper.setFrom("studentdiyajain@gmail.com");
	              helper.setSubject(subject);
	              helper.setText(htmlContent, true);
	              javaMailSender.send(mimeMessage);
	              f=true;
	            } catch (MessagingException e) {
	            throw new RuntimeException(e);
	        }
	        return f;
	    }

	   
	    public void sendEmailWithFile(String to, String subject, String message, File file) {
	        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
	        try{
	            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
	            helper.setTo(to);
	            helper.setFrom("studentdiyajain@gmail.com");
	            helper.setSubject(subject);
	            helper.setText(message);
	            //send file
	            FileSystemResource fileSystemResource=new FileSystemResource(file);
	            helper.addAttachment(fileSystemResource.getFilename(),file);
	            javaMailSender.send(mimeMessage);
	        } catch (MessagingException e) {
	            throw new RuntimeException(e);
	        }
	    }
	    
	    
	    

	}

