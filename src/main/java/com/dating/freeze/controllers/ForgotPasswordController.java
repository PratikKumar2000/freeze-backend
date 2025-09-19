package com.dating.freeze.controllers;


import java.io.UnsupportedEncodingException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dating.freeze.dto.ForgotPasswordDto;
import com.dating.freeze.dto.ResetPasswordDto;
import com.dating.freeze.exceptions.UserNotFoundException;
import com.dating.freeze.models.User;
import com.dating.freeze.services.UserService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import net.bytebuddy.utility.RandomString;

@Controller
@RequestMapping("/app/v1/users")
public class ForgotPasswordController {
	
	private final JavaMailSender mailSender;
	private final UserService userService;
	
	public ForgotPasswordController(JavaMailSender mailSender, UserService userService) {
		this.mailSender = mailSender;
		this.userService = userService;
	}

	@PostMapping("/forgot_password")
	public ResponseEntity<String> processForgotPassword(@RequestBody ForgotPasswordDto fd) throws UserNotFoundException, UnsupportedEncodingException, MessagingException {
	    String token = RandomString.make(30);
	     
	    userService.updateResetPasswordToken(token, fd.getEmail());
        String resetPasswordLink = fd.getBaseUrl() + "/reset_password?token=" + token;
        sendEmail(fd.getEmail(), resetPasswordLink);
	         
	    return ResponseEntity.ok("We have sent a mail ... please check");
	}
	
	public void sendEmail(String recipientEmail, String link)
	        throws MessagingException, UnsupportedEncodingException {
	    MimeMessage message = mailSender.createMimeMessage();              
	    MimeMessageHelper helper = new MimeMessageHelper(message);
	     
	    helper.setFrom("pramics244@gmail.com", "Freeze Corporation");
	    helper.setTo(recipientEmail);
	     
	    String subject = "Here's the link to reset your password";
	     
	    String content = "<p>Hello,</p>"
	            + "<p>You have requested to reset your password.</p>"
	            + "<p>Click the link below to change your password:</p>"
	            + "<p><a href=\"" + link + "\">Change my password</a></p>"
	            + "<br>"
	            + "<p>Ignore this email if you do remember your password, "
	            + "or you have not made the request.</p>";
	     
	    helper.setSubject(subject);
	     
	    helper.setText(content, true);
	     
	    mailSender.send(message);
	}
	
	@PostMapping("/reset_password")
	public ResponseEntity<String> processResetPassword(@RequestBody ResetPasswordDto rd) {
	    String token = rd.getToken();
	    String password = rd.getPassword();
	     
	    User user = userService.getByResetPasswordToken(token);
	    
	    if (user == null) {
	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Session timeout");
	    } else {
	    	userService.updatePassword(user, password);
	    	return ResponseEntity.ok("Password updated sucessfully");
	    }
	    
	}
}
