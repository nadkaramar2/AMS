package ams.cms.services.impl;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.CustomerIdDao;
import ams.cms.api.handler.TransactionHandlerAPI;
import ams.cms.config.TransactionConfig;
import ams.cms.dao.AccountMasterDao;
import ams.cms.dao.AccountTypeMasterDao;
import ams.cms.dao.CustomerIDCreationDao;
import ams.cms.dao.DormantMasterDao;
import ams.cms.dao.DormantToActiveDao;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.DormantAccountInformation;
import ams.cms.model.DormantAccountMaster;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;
import ams.cms.services.DormantMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
@Component("DormantMasterService")
public class DormantMasterServiceImpl implements DormantMasterService{

	@Autowired
	private AccountMasterDao accountMasterDao;
	
	@Autowired
	TransactionHandlerAPI transactionHandlerAPI;
	
	@Autowired
	private EmailService emailService;
	
	//getAccountTypeObject
	@Autowired
	private AccountTypeMasterDao accountTypeMasterDao;
	
	@Autowired
	private DormantMasterDao dormantMasterDao;
	
	@Autowired
	private DormantToActiveDao dormantToActiveDao;
	
	@Autowired
	private CustomerIdDao customerIdDao;
	
	@Autowired
	private CustomerIDCreationDao customerIDCreationDao;
	
	 SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	
	@Override
	@Transactional
	public void accountDormancyChecker(String Test) {
		
		//get Current Date 
		Date currentDate = new Date();
		
		//get All Account with Status "ACTIVE" and Last Txn Date
		AccountCreation accountCreation = new AccountCreation();
		accountCreation.setStrStatus("Active");
		List<AccountCreation>  listOfAccountMaster = accountMasterDao.getActiveAccountList(accountCreation);
		
		if(listOfAccountMaster.size()>0) {
			listOfAccountMaster.forEach(accountMaster -> {
				if(accountMaster.getLastTxnDate() != null) {
				String currentDates = dateFormat.format(currentDate) ;
				
				String lastTxnDate= dateFormat.format(accountMaster.getLastTxnDate());
				int days = Utils.daysBetweenDates(currentDates,lastTxnDate);
				
				AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
				accountTypeMaster.setStrAccountType(accountMaster.getStrAccountType());
				accountTypeMaster = accountTypeMasterDao.getAccountTypeObject(accountTypeMaster);
				
				if(accountTypeMaster != null && accountTypeMaster.getStrDormancyPeriodsInDays() != null) {
				
					int dormancyPeriod = Integer.parseInt(accountTypeMaster.getStrDormancyPeriodsInDays());  
					if(dormancyPeriod>0 && days>0) {
						
						if(days >= dormancyPeriod) {
							
							//update Account Master for Dormant
							accountCreation.setStrStatus("Dormant");
							accountCreation.setStrAccountNumber(accountMaster.getStrAccountNumber());
							accountCreation.setDormantMarkedDate(currentDate);
							accountMasterDao.updateAccountMasterForDormancy(accountCreation);
							
							//Entry in Dormant Account Master
							DormantAccountMaster dormantAccountMaster = new DormantAccountMaster();
							dormantAccountMaster.setAccountBalance(accountMaster.getStrClosingBalance());
							dormantAccountMaster.setAccountDormantDate(new Date());
							dormantAccountMaster.setAccountNumber(accountMaster.getStrAccountNumber());
							dormantAccountMaster.setAccountOpenedDate(accountMaster.getStrDateOfCreation());
							dormantMasterDao.save(dormantAccountMaster);
						}			
					}
				}
			}
			});
		}
		
	}

	@Override
	public ProcessResponse DormancyValidationProcess(AccountCreation accountMaster) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
		if(accountMaster != null && accountMaster.getStrAccountNumber() != null) {
			AccountCreation accountCreation = accountMasterDao.getAccountInformation(accountMaster);
			if(accountCreation != null && accountCreation.getStrAccountNumber().equalsIgnoreCase(accountMaster.getStrAccountNumber())) {
				if("Dormant".equalsIgnoreCase(accountCreation.getStrStatus())) {
					
					DormantAccountMaster dormantAccountMaster = new DormantAccountMaster();
					dormantAccountMaster.setAccountNumber(accountMaster.getStrAccountNumber());
					dormantAccountMaster = dormantMasterDao.getAccountInformantion(dormantAccountMaster);
					
					if(dormantAccountMaster != null) {
						
						DormantAccountInformation dormantAccountInformation = new DormantAccountInformation();
						
						dormantAccountInformation.setAccountHolderName(dormantAccountMaster.getStrAccountHolderName());
						dormantAccountInformation.setAccountType(dormantAccountMaster.getAccountType());
						dormantAccountInformation.setClosingBalance(dormantAccountMaster.getClosingBalance());
						dormantAccountInformation.setCreationDate(dormantAccountMaster.getCreationDate());
						dormantAccountInformation.setDescription(dormantAccountMaster.getDescription());
						dormantAccountInformation.setDormantMarkedDate(dormantAccountMaster.getDormantMarkedDate());
						dormantAccountInformation.setLastTxnDate(dormantAccountMaster.getLastTxnDate());
						dormantAccountInformation.setStatus(dormantAccountMaster.getStatus());
						dormantAccountInformation.setAccountNumber(dormantAccountMaster.getAccountNumber());
						
						processResponse.setCode("S0000");
						processResponse.setMessage("Data Fetch Scussefully");
						processResponse.setDormantAccountInformation(dormantAccountInformation);
					}else{
						processResponse.setCode("E0000");
						processResponse.setMessage("Data Not Fetch");
					}
					
					
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("Account Not Dormant");	
				}
				
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Account Not Found By This Account Number");	
			}
			
			
		}else{
			processResponse.setCode("E0000");
			processResponse.setMessage("Please Enter Account Number");
		}
		} 
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		
		return processResponse;
	}

	@Override
	public ProcessResponse makerProcessForDormancy(DormantAccountMaster dormantAccountMaster) {
		
		ProcessResponse processResponse = new ProcessResponse();
		try {
		//check if Aredy Exist
		DormantToActiveMaster dormantToActiveMasterObj = new DormantToActiveMaster();
		dormantToActiveMasterObj.setAccountNumber(dormantAccountMaster.getAccountNumber());
		dormantToActiveMasterObj = dormantToActiveDao.findDormantToActiveRequest(dormantToActiveMasterObj);
		if(dormantToActiveMasterObj == null) {
		//check Account Exist or not
		AccountCreation accountCreation = new AccountCreation();
		accountCreation.setStrAccountNumber(dormantAccountMaster.getAccountNumber());
		accountCreation = accountMasterDao.getAccountInformation(accountCreation);
		if(accountCreation != null && accountCreation.getStrAccountNumber() != null) {
			
			if("Active".equalsIgnoreCase(dormantAccountMaster.getCurrentStatus())) {
		
		// We will get AcconutNo , Account Type , dormantMarkedDate , MakerId , reason
		if(dormantAccountMaster != null && dormantAccountMaster.getAccountNumber() != null) {
			DormantToActiveMaster dormantToActiveMaster = new DormantToActiveMaster();
			dormantToActiveMaster.setAccountNumber(dormantAccountMaster.getAccountNumber());
			dormantToActiveMaster.setAccountType(dormantAccountMaster.getAccountType());
			dormantToActiveMaster.setDormantMarkedDate(Utils.getCurrentDate());
			dormantToActiveMaster.setReasonForActive(dormantAccountMaster.getReason());
			dormantToActiveMaster.setRequestDate(Utils.getCurrentDate());
			dormantToActiveMaster.setRequestTime(Utils.getCurrentSqlTime());
			dormantToActiveMaster.setRequestRaisedBy(dormantAccountMaster.getMakerId());
			dormantToActiveMaster.setStatus("Pending");
			dormantToActiveDao.save(dormantToActiveMaster);
			if(dormantToActiveMaster.getId() != null) {
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Saved Scussefully");
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Issue Wile Saving Data");
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Request Data Empty");
		}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Account Not Selected As Active");
		}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Account Not Found");
		}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Account Already Exist");
		}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return processResponse;
	}

	@Override
	public ProcessResponse checkerProcessForDormancy(DormantAccountMaster dormantAccountMaster) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
		//check if status is not null and reason 
		if(dormantAccountMaster.getStatus() != null && dormantAccountMaster.getReason() != null) {
			DormantToActiveMaster dormantToActiveMaster = new DormantToActiveMaster();
			dormantToActiveMaster.setAccountNumber(dormantAccountMaster.getAccountNumber());
			dormantToActiveMaster = dormantToActiveDao.findDormantToActiveRequest(dormantToActiveMaster);
			
			if("Authorized".equalsIgnoreCase(dormantAccountMaster.getStatus())) {
				
				if(dormantToActiveMaster != null && dormantToActiveMaster.getAccountNumber() != null) {
					dormantToActiveMaster.setRequestAuthorisedBy(dormantAccountMaster.getCheckerId());
					dormantToActiveMaster.setRequestAuthorisedDate(Utils.getCurrentDate());
					dormantToActiveMaster.setRequestAuthorisedTime(Utils.getCurrentSqlTime());
					dormantToActiveMaster.setRequestAuthorisedReason(dormantAccountMaster.getReason());
					dormantToActiveMaster.setAccountNumber(dormantAccountMaster.getAccountNumber());
					dormantToActiveMaster.setStatus(dormantAccountMaster.getStatus());
					dormantToActiveDao.updateDormantToActiveByAccountNumber(dormantToActiveMaster);	
					
					
					//update Dormant Account Table
					DormantAccountMaster dormantAccountMasterObj = new DormantAccountMaster();
					dormantAccountMasterObj.setAccountNumber(dormantAccountMaster.getAccountNumber());
					dormantAccountMasterObj = dormantMasterDao.getDormantAccountInformantion(dormantAccountMasterObj);
					if(dormantAccountMasterObj != null && dormantAccountMasterObj.getAccountNumber() != null && dormantAccountMasterObj.getId() != null) {
						dormantAccountMasterObj.setAccountDormantReleasedDate(Utils.getCurrentDate());
						dormantAccountMasterObj.setDormantReleasedReason(dormantAccountMaster.getReason());
						dormantAccountMasterObj.setReleasedBy(dormantAccountMaster.getCheckerId());
						dormantAccountMasterObj.setAccountNumber(dormantAccountMaster.getAccountNumber());
						dormantMasterDao.updateDormantAccountMasterByAccountNo(dormantAccountMasterObj);
						
						//update AccountMaster
						AccountCreation accountCreation = new AccountCreation();
						accountCreation.setStrAccountNumber(dormantAccountMaster.getAccountNumber());
						accountCreation = accountMasterDao.getAccountInformation(accountCreation);
						if(accountCreation != null && accountCreation.getStrID() != null ) {
							accountCreation.setDormantMarkedDate(null);
							accountCreation.setDormantReleasedDate(Utils.getCurrentDate());
							accountCreation.setStrStatus("Active");
							accountMasterDao.updateAccountMasterForDormant(accountCreation);
							
							//send Mail To Customer
							sendMailToCustomer(accountCreation.getStrEmailID(),accountCreation.getStrAccountHolderName() , accountCreation.getStrAccountNumber() , accountCreation.getStrAccountType());
							processResponse.setCode("S0000");
							processResponse.setMessage("Account Authorized");
						}else {
							processResponse.setCode("E0000");
							processResponse.setMessage("No Account Found");
						}
						}else {
							processResponse.setCode("E0000");
							processResponse.setMessage("No Dormant Account Found");
						}
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("No Account Found");
				}
				}else if("Reject".equalsIgnoreCase(dormantAccountMaster.getStatus())) {
				
				
				if(dormantToActiveMaster != null && dormantToActiveMaster.getAccountNumber() != null) {
					dormantToActiveMaster.setRequestRejectedBy(dormantAccountMaster.getCheckerId());
					dormantToActiveMaster.setRequestRejectedTime(Utils.getCurrentSqlTime());
					dormantToActiveMaster.setRequestRejectedDate(Utils.getCurrentDate());
					dormantToActiveMaster.setRequestRejectedReason(dormantAccountMaster.getReason());
					dormantToActiveMaster.setStatus(dormantAccountMaster.getStatus());
					dormantToActiveDao.updateDormantToActiveByAccountNumberForReject(dormantToActiveMaster);	
					processResponse.setCode("S0000");
					processResponse.setMessage("Account Rejected");
				}
				
				
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("UnKnown Status");
			}
			}
		
			else
			{
				processResponse.setCode("E0000");
				processResponse.setMessage("Unknow Status");
			}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
			
		
		return processResponse;
	}
	
	public boolean sendMailToCustomer(String custEmailId, String accountHolderName , String accountNo ,String accountType) 
	{
		try 
		{
			EmailTemplate emailTemplate = new EmailTemplate();
			
			String subject = "Dormant To Active Account";
			StringBuilder bodyMsg = new StringBuilder("Dear User,<br/><br/>");
			bodyMsg.append("Dear " +accountHolderName +" Your Account Number "+accountNo+ " of Account type "+accountType+" which was marked Dormant has now been marked as active. Kindly perform transactions as appropriate. " );
			bodyMsg.append("</b><br/><br/><br/>");			
			bodyMsg.append("Powered by AMS Technologies Pvt Ltd.");
			emailTemplate.setStrFrom("contactus@amstechnologies.com");
			emailTemplate.setStrTo(custEmailId);
			emailTemplate.setStrSubject(subject);
			emailTemplate.setStrText(bodyMsg.toString());
		
			String result =	emailService.sendSimpleHtmlContentMessage(emailTemplate);
			if (result!=null) 
			{
				return true;
			}
		}
		catch (Exception e) 
		{
			
		}
		return false;
	}

	@Override
	public ProcessResponse makerProcessForMobileDormancy(AccountCreation accountCreation) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
		
		//chek the cust id is present or not 
		if(accountCreation != null && accountCreation.getStrCustId() != null) {
			CustomerIdCreation  customerIdCreation = new CustomerIdCreation();
			customerIdCreation.setStrCustId(accountCreation.getStrCustId());
			CustomerIdCreation customerIdCreationObj = customerIDCreationDao.getCustomerIdInfo(customerIdCreation);
					//getCustomerIdInfo
			
			if(customerIdCreationObj != null && customerIdCreationObj.getStrCustId() != null) {
			
				accountCreation.setStrCustPin(accountCreation.getStrCustPin());
				TransactionConfig transactionHandlerAPIObj = transactionHandlerAPI.verifyCustomerPin(accountCreation);
				
				if(transactionHandlerAPIObj.getCode().equalsIgnoreCase("S0000")) {
				
			AccountCreation accountMaster = new AccountCreation();
			accountMaster.setStrAccountNumber(accountCreation.getStrAccountNumber());
			accountMaster.setStrCustId(accountCreation.getStrCustId());
			AccountCreation accountMasterObj = accountMasterDao.getAccountInformation(accountMaster);
			
			if(accountMasterObj != null && accountMasterObj.getStrCustId()!= null && accountMasterObj.getStrAccountNumber()!= null) {
				
			if("Dormant".equalsIgnoreCase(accountMasterObj.getStrStatus())) {
				
				DormantToActiveMaster dormantToActiveMasterObj = new DormantToActiveMaster();
				dormantToActiveMasterObj.setAccountNumber(accountMasterObj.getStrAccountNumber());
				dormantToActiveMasterObj = dormantToActiveDao.findDormantToActiveRequest(dormantToActiveMasterObj);
				if(dormantToActiveMasterObj != null && dormantToActiveMasterObj.getAccountNumber() !=null) {
					processResponse.setCode("S0000");
					processResponse.setMessage("Accout Request Already Added.");
					return processResponse;
				}
				
				   //Entry in DormantToActive
					DormantToActiveMaster dormantToActiveMaster = new DormantToActiveMaster();
					dormantToActiveMaster.setAccountNumber(accountMasterObj.getStrAccountNumber());
					dormantToActiveMaster.setAccountType(accountMasterObj.getStrAccountType());
					dormantToActiveMaster.setDormantMarkedDate(accountMasterObj.getDormantMarkedDate());
					dormantToActiveMaster.setRequestDate(Utils.getCurrentDate());
					dormantToActiveMaster.setRequestTime(Utils.getCurrentSqlTime());
					dormantToActiveMaster.setRequestRaisedBy(accountMasterObj.getStrCustId());
					dormantToActiveMaster.setReasonForActive(accountCreation.getReason());
					dormantToActiveMaster.setStatus("Pending");
					dormantToActiveDao.save(dormantToActiveMaster);
					
					//send email to Backoffice
					accountMasterObj.setReason(accountCreation.getReason());
					sendMailToGroup(accountMasterObj,dormantToActiveMaster);
					
					processResponse.setCode("S0000");
					processResponse.setMessage("Request Added Scussefully");
				}else {
					processResponse.setCode("E0000");
					processResponse.setMessage("Account Status is Active");
				}
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Account Not Found");
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Wrong Pin");
		}
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("No Customer Account Found");
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Customer Not Exist");
		}
		
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return processResponse;
	}

	@Override
	public ProcessResponse checkerProcessValidation(AccountCreation accountCreation) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
		if(accountCreation != null && accountCreation.getStrAccountNumber() != null) {
			
			AccountCreation accountCreationObj = accountMasterDao.getAccountInformation(accountCreation);
			if(accountCreationObj != null && accountCreationObj.getStrAccountNumber() != null) {
				
				DormantAccountInformation dormantAccountInformation = new DormantAccountInformation();
				dormantAccountInformation.setAccountHolderName(accountCreationObj.getStrFirstName() +" "+accountCreationObj.getStrLastName());
				dormantAccountInformation.setAccountType(accountCreationObj.getStrAccountType());
				dormantAccountInformation.setClosingBalance(accountCreationObj.getStrClosingBalance().toPlainString());
				dormantAccountInformation.setCreationDate(String.valueOf(accountCreationObj.getStrDateOfCreation()));
				dormantAccountInformation.setDescription(accountCreationObj.getStrAccountType());
				dormantAccountInformation.setDormantMarkedDate(String.valueOf(accountCreationObj.getDormantMarkedDate()));
				dormantAccountInformation.setLastTxnDate(String.valueOf(accountCreationObj.getLastTxnDate()));
				dormantAccountInformation.setStatus(accountCreationObj.getStrStatus());
				dormantAccountInformation.setAccountNumber(accountCreationObj.getStrAccountNumber());
				
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetch Scussefully");
				processResponse.setDormantAccountInformation(dormantAccountInformation);
			}else {
				processResponse.setCode("E0000");
				processResponse.setMessage("Account Not Exist");
			}
			
			
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Account Number Not Found");
		}
		}
		catch (Exception e) 
		{
		processResponse.setCode("E0000");
		processResponse.setStatus("Failed");
		processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return processResponse;
	}
	
	
	private void sendMailToGroup(AccountCreation accountCreation, DormantToActiveMaster dormantToActiveMaster) 
	{
		try 
		{
			StringBuilder bodyMsg = new StringBuilder("Dear User,");
			bodyMsg.append("<br/><br/>");
			bodyMsg.append("Account Request for Dormant To Active  has been initiated by Customer ");
			bodyMsg.append(accountCreation.getStrCustId());
			bodyMsg.append(" on " );
			bodyMsg.append(Utils.simpleDateFormat4.format(new Date()));
			bodyMsg.append(" ");
			bodyMsg.append(Utils.simpleTimeFormat1.format(Utils.getCurrentSqlTime()));
			bodyMsg.append(" for ");
			bodyMsg.append(accountCreation.getStrAccountType());
			bodyMsg.append(" having account Number ");
			bodyMsg.append(accountCreation.getStrAccountNumber());
			bodyMsg.append(".");
			bodyMsg.append("<br/>");
			bodyMsg.append("<br/>");
			bodyMsg.append("Please note the reason for ");
			bodyMsg.append(accountCreation.getReason());
			bodyMsg.append(".");
			bodyMsg.append("<br/>");
			bodyMsg.append("Kindly log into back-office and Approve/Reject the Authorise Dormant To Active .");
			
			String emailSubject = "Authorise Dormant To Active";
			System.out.println(bodyMsg.toString());
			sendMailToMultiplePerson(bodyMsg.toString(), emailSubject);
		}
		catch (Exception e) {
			
		}
	}
	
	private void sendMailToMultiplePerson(String bodyMsg, String subject) 
	{
		try {
			ArrayList<String> toMailId = Utils.getGroupMailId();
			EmailTemplate emailTemplate = Utils.getEmailTemplateForSendMailToMultiple("contactus@amstechnologies.com", toMailId, subject, bodyMsg);
			emailService.sendSimpleHtmlContentMessage(emailTemplate);
		} catch (Exception e) {
			
		}
	}

	@Override
	public ProcessResponse dormantStatusByAccountNo(DormantAccountMaster dormantAccountMaster) {
		ProcessResponse processResponse = new ProcessResponse();
		
		try {
			List<DormantAccountMaster> dormantAccountMastersList = new ArrayList<>();
		if(dormantAccountMaster != null && dormantAccountMaster.getAccountNumber() != null) {
			List<DormantAccountMaster> dormantAccountMasters = dormantMasterDao.getDormantStatusByAccountNumber(dormantAccountMaster);
			if(dormantAccountMasters.size()>0) {
				
				dormantAccountMasters.forEach(d->{
					
					DormantAccountMaster dormantAccountMasterObj = new DormantAccountMaster();
					dormantAccountMasterObj.setAccountNumber(d.getAccountNumber());
					dormantAccountMasterObj.setAccountOpenedDate(d.getAccountOpenedDate());
					dormantAccountMasterObj.setAccountBalance(d.getAccountBalance());
					dormantAccountMasterObj.setAccountDormantReleasedDate(d.getAccountDormantReleasedDate());
					dormantAccountMasterObj.setDormantReleasedReason(d.getDormantReleasedReason());
					dormantAccountMasterObj.setReleasedBy(d.getReleasedBy());
					dormantAccountMasterObj.setAccountDormantDate(d.getAccountDormantDate());
					dormantAccountMastersList.add(dormantAccountMasterObj);
					
				});
				
				processResponse.setDormantAccountMaster(dormantAccountMastersList);
				processResponse.setCode("S0000");
				processResponse.setMessage("Data Fetch Scussefully");
			}
			else {
				processResponse.setCode("E0000");
				processResponse.setMessage("No Data Found");
			}
		}else {
			processResponse.setCode("E0000");
			processResponse.setMessage("Please Enter Account Number");
		}
		
		}
		
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		return processResponse;
	}

	@Override
	public ProcessWebResponse getListOfDormanyAccount(String pageno, String rwCount) {
		ProcessWebResponse processResponse = new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(pageno,rwCount);
			
		 processResponse = dormantMasterDao.getListOfDormanyAccount(pageno,offset);
		double pageCount = processResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
		processResponse.setPageCount(pageCount);
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
		}
		
		
		return processResponse;
	}

	
}
