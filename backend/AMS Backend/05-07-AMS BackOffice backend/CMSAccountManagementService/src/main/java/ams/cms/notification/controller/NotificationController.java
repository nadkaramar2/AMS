package ams.cms.notification.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;

@RestController
@RequestMapping("/notify-by")
public class NotificationController 
{
	@Autowired
	private EmailService emailService;
	
	@RequestMapping(value = "/sendEmail", method = RequestMethod.POST)
	public ResponseEntity<?> sendEmail(@RequestBody EmailTemplate emailTemplate)
	{
		String result = "";
		try 
		{
			if (emailTemplate.getStrPathToAttachment()!=null) 
			{
				result = emailService.sendMessageWithAttachment(emailTemplate);
			}
			else
			{
				result = emailService.sendSimpleHtmlContentMessage(emailTemplate);				
			}
			return ResponseEntity.ok(result);
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return ResponseEntity.ok(null);
	}
}
