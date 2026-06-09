package ams.cms.api.controller;


import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.model.EmailStatementMaster;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.service.EmailStatementMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.ImageUtils;
import ams.cms.api.service.ImageService;
import ams.cms.config.FileUploadedConfig;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;

@RestController
@RequestMapping("/emailStatement")
public class EmailStatmentMasterController 
{
	
	@Autowired
	EmailStatementMasterService emailStatementMasterService;
	
	@Autowired
	private ImageService imageService;
	
	@Autowired
	FileUploadedConfig fileUploadedConfig;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getStrID", method = RequestMethod.POST)
	public ResponseEntity<?> getTotalAccoutData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getStrIDByAccountNumber(@RequestBody EmailStatementMaster emailStatementMaster )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			EmailStatementMaster emailStatementMaster = new ObjectMapper().readValue(decryptPayloadReq, EmailStatementMaster.class);
			
		    List<EmailStatementMaster> emailStatementStrIdList = emailStatementMasterService.getStrIDByAccountNumber(emailStatementMaster);
		    if (emailStatementStrIdList != null && emailStatementStrIdList.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved");
				processWebResponse.setEmailStatementStrIdList(emailStatementStrIdList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found for selected Account Number !");
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
	}
	
	@RequestMapping(value = "/getEmailStatment", method = RequestMethod.POST)
	public ResponseEntity<?> getEmailStatmentByStrId(HttpServletRequest request, @RequestBody PayloadRequest req)
//    public ResponseEntity<?> getEmailStatmentByStrId(@RequestBody EmailStatementMaster emailStatementMaster )
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			EmailStatementMaster emailStatementMaster = new ObjectMapper().readValue(decryptPayloadReq, EmailStatementMaster.class);
			
		    EmailStatementMaster emailStatement = emailStatementMasterService.getEmailStatmentByStrId(emailStatementMaster);
		    if (emailStatement != null )
			{	
		    	
				if( emailStatement.getFileName() !=  null && emailStatement.getFileName().trim().length() > 0 && emailStatement.getStatementEmailStatus().equalsIgnoreCase("Completed"))
				{
				    if(emailStatement.getFileName().contains("ams-statement")) 
				    {
				    	int index = emailStatement.getFileName().indexOf("ams-statement");
				    	String fileName = emailStatement.getFileName().substring(index);
						String imageUrl = ImageUtils.generatePdfUrl(fileName);
						emailStatement.setFileName(imageUrl);	
						
						processWebResponse.setCode("S0000");
						processWebResponse.setStatus("Success");
						processWebResponse.setMessage("Statement PDF Successfully Retrieved");
						processWebResponse.setEmailStatement(emailStatement);
				    }					
				}
				else 
				{
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
					processWebResponse.setMessage("Statement PDF not generated for selected strID !");
					processWebResponse.setEmailStatement(emailStatement);
				}
				
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Statement not found !");
            //  return ResponseEntity.ok(processWebResponse);
			}
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
//		return ResponseEntity.ok(processWebResponse);
		
		
	}
	
	@GetMapping("/downloadEmailStatement/{pdfName}")
	public ResponseEntity<?> getEmailStatmentByStrId(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pdfName)
//    public ResponseEntity<?> getEmailStatementPdf(@PathVariable String pdfName) 
	{
    	try
    	{
    		/*
    		Path imagPath = Paths.get(fileUploadedConfig.getPdfFilePath());
    		String pdfPath = imagPath.toString()+ File.separator + pdfName ;
    		
    		//String pdfPath = "D:/AMS/Speta/downloadFile/pdf/ams-statement-1707806820868.pdf";
    		System.out.println("pdfffpath =>"+pdfPath);
            Path path = Paths.get(pdfPath);
                        
            Resource resource = new UrlResource(path.toUri()); */
//    		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
//			EmailStatementMaster emailStatementMaster = new ObjectMapper().readValue(decryptPayloadReq, EmailStatementMaster.class);
    		String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			EmailStatementMaster emailStatementMaster = new ObjectMapper().readValue(decryptPayloadReq, EmailStatementMaster.class);
			
            Resource resourcee = imageService.getDownloadPdf(pdfName);
    		String fetchedImageName = resourcee.getFilename();
            
            HttpHeaders httpHeaders = new HttpHeaders();
            
            httpHeaders.add(HttpHeaders.CONTENT_DISPOSITION, "inline; pdfName=" + pdfName );
            
            return ResponseEntity.ok()
            		.headers(httpHeaders)
            		.contentType(MediaType.APPLICATION_PDF)
            		.body(resourcee);
            
    	}    
    	catch(Exception e) 
    	{
    		e.printStackTrace();
    		//return ResponseEntity.notFound().build();
    		return ResponseEntity.ok().contentType(MediaType.APPLICATION_PDF)
    				.header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + "notFound" + "\"")
    				.body("Broken PDF");
    	}
    }
	
	@RequestMapping(value = "/getAllEmailStatments/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
//	public ResponseEntity<?> getEmailStatmentByStrId(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	public ResponseEntity<?> getEmailStatmentByStrId(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno, @PathVariable String rwcount)
	//    public ResponseEntity<?> getEmailStatmentByStrId(@RequestBody EmailStatementMaster emailStatementMaster,@PathVariable String pageno, @PathVariable String rwcount )
	{
		
		
		//ProcessWebResponse processWebResponse = new ProcessWebResponse();
		/*try 
		{
		    List<EmailStatementMaster> emailStatementList = emailStatementMasterService.getAllEmailStatments(emailStatementMaster, pageno, rwcount);
		    if (emailStatementList != null )
			{	
		    	List<EmailStatementMaster> statementList = new ArrayList<EmailStatementMaster>();
		    	for(EmailStatementMaster emailStatement : emailStatementList)
		    	{
		    		if( emailStatement.getFileName() !=  null && emailStatement.getFileName().trim().length() > 0 )
					{
					    if(emailStatement.getFileName().contains("ams-statement")) 
					    {
					    	int index = emailStatement.getFileName().indexOf("ams-statement");
					    	String fileName = emailStatement.getFileName().substring(index);
							String imageUrl = ImageUtils.generatePdfUrl(fileName);
							emailStatement.setFileName(imageUrl);	
							
						//  processWebResponse.setCode("S0000");
					    //		processWebResponse.setStatus("Success");
						//	processWebResponse.setMessage("Statement PDF Successfully Retrieved");  
					   //		processWebResponse.setEmailStatement(emailStatement);  
							statementList.add(emailStatement);
					    }
					    
					}
					else 
					{
						statementList.add(emailStatement);
					}
		    	}
		    	processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Statement Data fetched for selected period.");  
				processWebResponse.setEmailStatementMasterList(statementList);
					
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Statement Data not found !");
            //  return ResponseEntity.ok(processWebResponse);
			}
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		} */
		ProcessWebResponse processWebResponse = new ProcessWebResponse(); 
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			EmailStatementMaster emailStatementMaster = new ObjectMapper().readValue(decryptPayloadReq, EmailStatementMaster.class);
			processWebResponse = emailStatementMasterService.getAllEmailStatmentss(emailStatementMaster, pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Statement Data not found !");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/getAllEmailStatmentsSearch/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getAllEmailStatmentsSearch(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public  ResponseEntity<?> getAllEmailStatmentsSearch(@RequestBody Map<String, String> requestBody ,@PathVariable String pageno, @PathVariable String rwcount )
	{
		
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body("Please Check Insert Parameter"); 
			}
			processWebResponse = emailStatementMasterService.getAllEmailStatmentsSearch(keyword ,  pageno , rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
			return ResponseEntity.ok(encryptProcessResponse);
//			return ResponseEntity.ok(transactionBatchStatementList);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error !");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
}
