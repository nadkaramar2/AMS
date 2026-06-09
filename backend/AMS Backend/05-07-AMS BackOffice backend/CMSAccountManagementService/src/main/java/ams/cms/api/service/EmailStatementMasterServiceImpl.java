package ams.cms.api.service;


import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import javax.transaction.Transactional;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.api.controller.CommonApiController;
import ams.cms.api.dao.EmailStatementMasterDao;
import ams.cms.model.AccountStatement;
import ams.cms.api.model.EmailStatementMaster;
import ams.cms.api.utitlity.Utils;
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.config.AppInfo;
import ams.cms.notification.email.EmailService;
import ams.cms.services.AccountStatementService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.ImageUtils;


@Service
public class EmailStatementMasterServiceImpl implements EmailStatementMasterService
{
	@Autowired
	private Environment environment;
	
	@Autowired
	EmailStatementMasterDao emailStatementMasterDao;
	
	@Autowired 
	CommonApiController commonApiController;
	
	@Autowired
	AccountStatementService accountStatementService;
	
	@Autowired
	private EmailService emailService;
	
	@Override
	public EmailStatementMaster saveEmailStatementMaster(EmailStatementMaster emailSatementmaster) 
	{
		  emailStatementMasterDao.save(emailSatementmaster);
		return emailSatementmaster;
	}

	@Override
	public int updateEmailStatementMaster(EmailStatementMaster emailStatement) 
	{
		return emailStatementMasterDao.updateEmailStatementMaster(emailStatement);

	}

	@Override
	public boolean isRequestExistsForToday(EmailStatementMaster emailSatementmaster) 
	{
		return emailStatementMasterDao.isRequestExistsForToday(emailSatementmaster);
	
	}

	// Added by pramod for email statement : Start.
	@Override
	public List<EmailStatementMaster> getAllPendingStatements() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void sendEmailStatement(List<EmailStatementMaster> pendingEmailAccountsList) {
		// TODO Auto-generated method stub
		
	}
	// Added by pramod for email statement : End.
	
	@Override
	public List<EmailStatementMaster> getStrIDByAccountNumber(EmailStatementMaster emailSatementmaster) {
		// TODO Auto-generated method stub
		return emailStatementMasterDao.getStrIDByAccountNumber(emailSatementmaster);
	}
	
	@Override
	public EmailStatementMaster getEmailStatmentByStrId(EmailStatementMaster emailSatementmaster) {
		// TODO Auto-generated method stub
		return emailStatementMasterDao.getEmailStatmentByStrId(emailSatementmaster);
	}

	@Override
	public List<EmailStatementMaster> getAllEmailStatments(EmailStatementMaster emailSatementmaster ,String pageNo ,String rowCount) {
		// TODO Auto-generated method stub
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		List<EmailStatementMaster> emailStatementList = null;
		try 
		{
			int offset = Utils.getOffsetValue(pageNo,rowCount);
		//	processWebResponse = EmailStatementMasterDao.getAllEmailStatments(emailSatementmaster, pageNo, offset);
			emailStatementList = emailStatementMasterDao.getAllEmailStatments(emailSatementmaster, pageNo, offset);
			
			double pageNoVal = Double.parseDouble(pageNo);
			double pageCount = emailStatementList.get(0).getStrCount() / pageNoVal;
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
			
	        processWebResponse.setPageCount(pageCount);
			return emailStatementList;
	    }
		catch(Exception e) {
			e.printStackTrace();
		}
		return emailStatementList;

	}
	
	@Override
	public ProcessWebResponse getAllEmailStatmentss(EmailStatementMaster emailSatementmaster ,String pageNo ,String rowCount) {
		// TODO Auto-generated method stub
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		List<EmailStatementMaster> emailStatementList = null;
		try 
		{
			int offset = Utils.getOffsetValue(pageNo,rowCount);
			emailStatementList = emailStatementMasterDao.getAllEmailStatments(emailSatementmaster, pageNo, offset);
			
			if(emailStatementList != null )
			{
				if( !emailStatementList.isEmpty() )
				{
					double pageNoVal = Double.parseDouble(pageNo);
					double pageCount = emailStatementList.get(0).getStrCount() / pageNoVal;
					if(String.valueOf(pageCount).lastIndexOf(".") > 0)
					{
						String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
						pageCount = Double.parseDouble(pageCnt)+1;
					}
					
			        processWebResponse.setPageCount(pageCount);
			        processWebResponse.setTotalElementsSize(emailStatementList.get(0).getStrCount());
			        
			        try 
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
										statementList.add(emailStatement);
								    }
								    else 
									{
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
					catch(Exception ex)
					{
						System.out.println(ex);
					}  
					return processWebResponse;
				}
				else
				{
					processWebResponse.setPageCount(1.0);
					processWebResponse.setTotalElementsSize(0.0);
					processWebResponse.setCode("E0000");
					processWebResponse.setStatus("Failed");
					processWebResponse.setMessage("Statement Data not found !");
				}
				
			}
			else
			{
				processWebResponse.setPageCount(1.0);
				processWebResponse.setTotalElementsSize(0.0);
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Statement Data not found !");
			}
			
	    }
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse getAllEmailStatmentsSearch(String keyword, String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = emailStatementMasterDao.getAllEmailStatmentsSearch(keyword , pageno , offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
		
	}
	
}

/*
 * -----old changes comment it-------------
 *
	private ProcessResponse validateRequestData(EmailStatementMaster emailSatementmaster,AccountCreation accountInformation) 
	{
		
		ProcessResponse processResponse = new ProcessResponse();
		try 
		{
		String strAccountNumber = emailSatementmaster.getStrAccountNumber();
		if (strAccountNumber == null) 
		{
			processResponse.setMessage("Please send Account No");
		}
		else
		{
			if (emailSatementmaster.getStrEmailID() == null) 
			{
				processResponse.setMessage("Please check emailId");
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				return processResponse;
			}
			if ("Active".equalsIgnoreCase(accountInformation.getStrStatus())) 
			{
				 Date fromDate = emailSatementmaster.getFromdate();
				 SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				 
				 if (accountInformation.getStrDateOfCreation().compareTo(fromDate) >= 0) // Check if Account Open date is earlier than from date
			   	 {
				  if (accountInformation.getLastTxnDate().compareTo(fromDate) >= 0) // Check if Last Transaction date is later than from date
					 {	
						processResponse.setMessage("Sucess."); 
						processResponse.setCode("S0000");
						processResponse.setStatus("Sucess");
					 }
					 else
					 {
						processResponse.setCode("E0000");
						processResponse.setStatus("Failed");
						processResponse.setMessage("Please Select earlier from date"); 			
					 }	
				 }
				else 
				{    
					 processResponse.setCode("E0000");
					  processResponse.setStatus("Failed");
					 processResponse.setMessage("Please Select valid date"); 
				}
			}
	         else 
			{
	        	processResponse.setCode("E0000");
		        processResponse.setStatus("Failed");
				processResponse.setMessage("Account Is Not Active");
			}		
		}	
		return processResponse;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

*/