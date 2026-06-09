package ams.cms.notification.email;

import java.io.File;
import java.util.Arrays;

import javax.mail.internet.MimeMessage;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import ams.cms.logger.AMSLogger;
import ams.cms.notification.EmailTemplate;

@Service
public class EmailServiceImpl implements EmailService
{
	private AMSLogger amsLogger = AMSLogger.getInstance(EmailServiceImpl.class);
	
	@Autowired
	private JavaMailSender javaMailSender;

	@Override
	public String sendSimpleMessage(EmailTemplate emailTemplate) throws Exception
	{
		try 
		{
			// Creating a simple mail message
            SimpleMailMessage mailMessage = new SimpleMailMessage();
 
            // Setting up necessary details
            mailMessage.setFrom(emailTemplate.getStrFrom());
            mailMessage.setTo(emailTemplate.getStrTo());
            mailMessage.setText(emailTemplate.getStrText());
            mailMessage.setSubject(emailTemplate.getStrSubject());
 
            // Sending the mail
            javaMailSender.send(mailMessage);
            
            return "Success:Email Sent";
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public String sendMessageWithAttachment(EmailTemplate emailTemplate) throws Exception 
	{
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper;
        
        try 
        {
        	// Setting multipart as true for attachments to
            // be send
            mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
            mimeMessageHelper.setFrom(emailTemplate.getStrFrom());
           //mimeMessageHelper.setTo(emailTemplate.getStrTo());
            
            getToDataForMail(mimeMessageHelper, emailTemplate);            
			getBccDataForMail(mimeMessageHelper, emailTemplate);			
			getCcDataForMail(mimeMessageHelper, emailTemplate);
            
            //mimeMessageHelper.setText(emailTemplate.getStrText());
            mimeMessageHelper.setText("",emailTemplate.getStrText());
            mimeMessageHelper.setSubject(emailTemplate.getStrSubject());
 
            // Adding the attachment   //comments for error sending mail for account number generation 
          //  FileSystemResource file = new FileSystemResource(new File(emailTemplate.getStrPathToAttachment()));
 
          //  mimeMessageHelper.addAttachment(file.getFilename(), file);
 
            // Sending the mail
            javaMailSender.send(mimeMessage);
            return "Mail sent Successfully";
        }
        catch (Exception e) 
        {
        	e.printStackTrace();
		}
		return null;
	}

	@Override
	public String sendSimpleHtmlContentMessage(EmailTemplate emailTemplate) throws Exception
	{
		MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		try 
		{
			MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true);
			
			mimeMessageHelper.setFrom(emailTemplate.getStrFrom());
			
            //mimeMessageHelper.setTo(emailTemplate.getStrTo());
			getToDataForMail(mimeMessageHelper, emailTemplate);            
			getBccDataForMail(mimeMessageHelper, emailTemplate);			
			getCcDataForMail(mimeMessageHelper, emailTemplate);
            
            mimeMessageHelper.setText("",emailTemplate.getStrText());
            mimeMessageHelper.setSubject(emailTemplate.getStrSubject());
	            
            // Sending the mail
            javaMailSender.send(mimeMessage);
            
            return "Success: Mail sent Successfully.";   
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	MimeMessageHelper getToDataForMail(MimeMessageHelper mimeMessageHelper, EmailTemplate emailTemplate) 
	{
		try 
		{
			if(emailTemplate.getStrTo()!=null)
			{
				mimeMessageHelper.setTo(emailTemplate.getStrTo());
			}
            else if (emailTemplate.getStrToList()!=null && emailTemplate.getStrToList().size() > 0) 
            {
            	//String[] strToArr = new String[emailTemplate.getStrToList().size()];
            	String[] strToArr = Arrays.copyOf(emailTemplate.getStrToList().toArray(), emailTemplate.getStrToList().size(), String[].class);
            	amsLogger.writeInfoLog("Inside performTxn PayloadReq::"+Arrays.toString(strToArr));
            	mimeMessageHelper.setTo(strToArr);
            }
            else
            {
            	amsLogger.writeInfoLog("----No TO Added For MAIL------");
            }
		}
		catch (Exception e) {
			//e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return mimeMessageHelper;
	}
	
	MimeMessageHelper getCcDataForMail(MimeMessageHelper mimeMessageHelper, EmailTemplate emailTemplate) 
	{
		try 
		{
			if(emailTemplate.getStrCc()!=null) 
			{
				mimeMessageHelper.setCc(emailTemplate.getStrCc());
			}
			else if (emailTemplate.getStrCcList()!=null && emailTemplate.getStrCcList().size() > 0) 
			{
				String[] strCcArr = new String[emailTemplate.getStrCcList().size()];
				mimeMessageHelper.setCc(strCcArr);
			}
			else
			{
				amsLogger.writeInfoLog("----No CC Added For MAIL------");
			}
		}
		catch (Exception e) {
			//e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return mimeMessageHelper;
	}
	
	MimeMessageHelper getBccDataForMail(MimeMessageHelper mimeMessageHelper, EmailTemplate emailTemplate)
	{
		try 
		{
			if(emailTemplate.getStrBcc()!=null) 
			{
				mimeMessageHelper.setBcc(emailTemplate.getStrBcc());
			}
			else if (emailTemplate.getStrBccList()!=null && emailTemplate.getStrBccList().size() > 0)
			{
				String[] strBccArr = new String[emailTemplate.getStrBccList().size()];
				mimeMessageHelper.setBcc(strBccArr);
			}
			else
			{
				amsLogger.writeInfoLog("----No BCC Added For MAIL------");
			}
		}
		catch (Exception e) {
			//e.printStackTrace();
			amsLogger.writeExceptionLog("Exception occured::"+ExceptionUtils.getStackTrace(e));
		}
		return mimeMessageHelper;
	}
	
}
