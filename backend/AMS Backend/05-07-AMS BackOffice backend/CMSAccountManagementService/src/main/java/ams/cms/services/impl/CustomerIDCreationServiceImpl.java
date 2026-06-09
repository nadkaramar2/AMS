package ams.cms.services.impl;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.CustomerIdDao;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.service.PreAccountMasterService;
import ams.cms.dao.CustomerIDCreationDao;
import ams.cms.dao.CustomerIdTableDao;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountKycDetails;
import ams.cms.model.AccountStatement;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdMap;
import ams.cms.model.CustomerIdTable;
import ams.cms.notification.EmailTemplate;
import ams.cms.notification.email.EmailService;
import ams.cms.services.AccountKycDetailsService;
import ams.cms.services.AccountMasterService;
import ams.cms.services.CustomerIDCreationService;
import ams.cms.services.CustomerIdTableService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class CustomerIDCreationServiceImpl implements CustomerIDCreationService
{
	@Autowired
	CustomerIDCreationDao customerIdCreationDao;
	
	@Autowired
	CustomerIdTableDao customerIdTableDao;
	
	@Autowired
	CustomerIdDao customerIdDao;
	
	@Autowired
	AccountKycDetailsService accountKycDetailsService;
	
	@Autowired
	PreAccountMasterService preAccountMasterService;
	
	@Autowired 
	CustomerIdTableService customerIdTableService;
	
	@Autowired
	AccountMasterService accountMasterService;
	
	@Autowired
	EmailService emailService;
	
	@Override
	public String getCustomerId() throws Exception 
	{
		
		return customerIdCreationDao.getCustomerId();
	}

	@Override
	public CustomerIdCreation saveAccountInformation(CustomerIdCreation customerIdCreation) throws Exception
	{
		// TODO Auto-generated method stub
		return customerIdCreationDao.getSingleAccountKycDetail(customerIdCreation);
	}

	@Override
	public String getCustId(String year, String julianDate)
	{
		// TODO Auto-generated method stub
		return customerIdCreationDao.getCustid(year, julianDate) ;
	}

	@Override
	public int updateCustid(CustomerIdCreation customerIdCreation)
	{
		
		return customerIdCreationDao.updateCustid(customerIdCreation);
	}

	@Override
	public int updateCustIdTable(CustomerIdTable customerIdTable)
	{
		customerIdTableDao.save(customerIdTable);
		return 0;
	}
	
	@Override
	public int insertCustId(CustomerIdCreation customerIdCreation) 
	{
		customerIdCreationDao.save(customerIdCreation);
		return Integer.parseInt(customerIdCreation.getStrID());
	}

	@Override
	public  List<CustomerIdCreation>  getcustomerdetailsbyId(CustomerIdCreation customerIdCreation) 
	{
	
		return customerIdCreationDao.getcustomerdetailsbyId(customerIdCreation);
	}

	@Override
	public CustomerIdCreation getCustomerIdInfo(CustomerIdCreation customerIdCreation) throws Exception 
	{
		return customerIdCreationDao.getCustomerIdInfo(customerIdCreation);
	}

	@Override
	public CustomerIdCreation getCustomerIdInfoByMobile(String mobileNumber) throws Exception 
	{
		return customerIdCreationDao.getCustomerIdInfoByMobile(mobileNumber);
	}
	
	@Override
	public List<CustomerIdCreation> getCustomerAccountInfo(CustomerIdCreation customerIdCreation) 
	{
		return customerIdCreationDao.getCustomerAccountInfo(customerIdCreation);
	}

	@Override
	public List<CustomerIdCreation> getCustomerAccountDetailsBasedOnCustId(CustomerIdCreation customerIdCreation) 
	{
		return customerIdCreationDao.getCustomerAccountDetailsBasedOnCustId(customerIdCreation);
	}

	@Override
	public int updateCustomerAccountDetails(CustomerIdCreation customerIdCreation) 
	{
		return customerIdCreationDao.updateCustomerAccountDetails(customerIdCreation);
	}

	@Override
	public String getActiveTier(String strMobileNo)
	{
		return customerIdCreationDao.getActiveTier(strMobileNo);
	}

	@Override
	public CustomerIdCreation getCustomerInformationByCustId(CustomerIdCreation customerIdCreation) 
	{
		return customerIdDao.getCustomerInformationByCustId(customerIdCreation);
	}

	@Override
	public int updateCustomerAccountDetailsBasedOnParameter(CustomerIdCreation customerIdCreation)
	{
		return customerIdCreationDao.updateCustomerAccountDetailsBasedOnParameter(customerIdCreation);
	}
	
	@Override
	public ProcessWebResponse saveCustomerMasterAndPreAccountMaster(CustomerIdCreation customerIdCreation) throws Exception 
	{
	  //1 get Customer by phone no
		ProcessWebResponse processResponse = new ProcessWebResponse();
		
		SimpleDateFormat dt = new SimpleDateFormat("yyyy/MM/dd");
		CustomerIdCreation getCustomerInfo = getCustomerIdInfo(customerIdCreation); 
		if(getCustomerInfo != null && getCustomerInfo.getStrCustId() != null) 
		{
			processResponse.setCode("E0000");
			processResponse.setMessage("Customer is Already Exist");
		}
		else 
		{
			
			
			String phoneCode = customerIdCreation.getStrPhoneCode().split("-")[0].trim();
			String countryCodeShortName = customerIdCreation.getStrPhoneCode().split("-")[1].trim();
			phoneCode = "+"+phoneCode;
			customerIdCreation.setStrPhoneCode(phoneCode);
			
			int preCount  = 0;
			PreAccountMaster preAccountMaster = new PreAccountMaster();
			preAccountMaster.setStrMobileNo(customerIdCreation.getStrMobileNo());
			preAccountMaster = preAccountMasterService.getPreAccountMaster(preAccountMaster);
			
			if(preAccountMaster != null && preAccountMaster.getCust_id() != null)
			{
				preAccountMaster.setIsCustIdCreated("Y"); 
				preAccountMaster.setStrIsKycVerified("Y");
				preCount = preAccountMasterService.updatePreAccountMasterBasedOnParameter(preAccountMaster);
			}
			else 
			{
				preAccountMaster.setStrFirstName(customerIdCreation.getStrFirstName());
				preAccountMaster.setStrMiddleName(customerIdCreation.getStrMiddleName());
				preAccountMaster.setStrLastName(customerIdCreation.getStrLastName());
				preAccountMaster.setStrGender(customerIdCreation.getStrGender());
				preAccountMaster.setStrCountryCode(phoneCode);
				preAccountMaster.setStrCountryCodeShortName(countryCodeShortName);
				preAccountMaster.setStrMobileNo(customerIdCreation.getStrMobileNo());
				preAccountMaster.setStrEmailID(customerIdCreation.getStrEmailID());	
				preAccountMaster.setStrDOB(customerIdCreation.getStrDOB());
				preAccountMaster.setStrAccountType(customerIdCreation.getStrAccountType());
				

				preAccountMaster.setStrIsKycVerified("Y");
				preAccountMaster.setIsCustIdCreated("Y");
				
				Date birthDate = dt.parse(preAccountMaster.getStrDOB());
				preAccountMaster.setBirthDate(birthDate);
				preAccountMaster.setStrDateOfCreation(Utils.getCurrentDate());
				preAccountMaster = preAccountMasterService.saveSignUpData(preAccountMaster);
				
				if(preAccountMaster.getStrID() != null)
				{
					
				//	customerIdCreation.setStrCreatedBy(sessionDTO.getLoginID());
					//customerIdCreation.setStrParticipantID(participantId);			
					customerIdCreation.setStrKycUpdateRequired("NO");
					
					//CustomerIdMap customerIdMap = accountManagementService.getCustomerId();	
					//CustomerIdMap custIdMapData = new CustomerIdMap();
					CustomerIdMap custIdMapData = getCustId();

		 			String action = custIdMapData.getStrAction();
		 			String julianYear = custIdMapData.getStrYear();
		 			String customerID = custIdMapData.getStrCustID();
		 			String julianDate = custIdMapData.getStrJulianDate();
				
		 			Date dob = Utils.simpleDateFormat.parse(customerIdCreation.getStrDOB());
					customerIdCreation.setBirthDate(dob);
					customerIdCreation.setStrCustId(customerID);
					// tier 1 will be set always during registration Start
					customerIdCreation.setStrActiveTier("tier1");
					customerIdCreation.setStrActiveTierDate(Utils.getCurrentDate());
					customerIdCreation.setStrActiveTierTime(Utils.getFormattedCurrentTime());
					customerIdCreation.setStrTier1Date(Utils.getCurrentDate());
					customerIdCreation.setStrTier1Time(Utils.getFormattedCurrentTime());
					customerIdCreation.setStrTier1Status("A");
					// tier 1 will be set always during registration End
					 int count =  insertCustId(customerIdCreation);
					 if (count > 0)
					 {
						//Added KYC Details Start
						AccountKycDetails accountKycDetails = new AccountKycDetails();
						accountKycDetails = new AccountKycDetails();
						accountKycDetails.setDateOfSubmission(new Date());
						
						accountKycDetails.setStrParticipantID(customerIdCreation.getStrParticipantID());
						accountKycDetails.setStrCustId(customerIdCreation.getStrCustId());
						
						accountKycDetails.setStrMobileNo(customerIdCreation.getStrMobileNo());
						
						accountKycDetails.setStrAddressProofDocumentType(customerIdCreation.getStrAddressProofDocumentId());
						accountKycDetails.setStrAddressDocumentValue(customerIdCreation.getStrAddressProofDocumentValue());
						accountKycDetails.setStrIdentityProofDocumentType(customerIdCreation.getStrIdentityProofDocumentId());
						accountKycDetails.setStrIdentityProofDocumentValue(customerIdCreation.getStrIdentityProofDocumentValue());
						
						if("YES".equalsIgnoreCase(customerIdCreation.getStrKycUpdateRequired()))
						{
							accountKycDetailsService.updateKycDetail(accountKycDetails);
						}
						else
						{
							accountKycDetailsService.saveAccountKycDetails(accountKycDetails);
						}
						//Added KYC Details End	
					 
						
						
					 //update cust id 
						CustomerIdTable customerIdTable = new CustomerIdTable();			
						customerIdTable.setStrAction(action);
						customerIdTable.setstrLastTxnSerialNo(customerID);
						customerIdTable.setStrYear(julianYear);
						customerIdTable.setstrJulianDate(julianDate);
						//customerIdTable.setStrCreatedBy(sessionDTO.getLoginID());
						customerIdTable.setStrCreatedDate(Utils.getCurrentDate());
						
						 count = customerIdTableService.updateCustIdTable(customerIdTable);
						if(count >0) {
							String bodyMessage = "Dear User,<br/><br/> "
									+ "Please find the below created Customer Id : <br/> "
									+ "Customer Id is : <b>"+customerIdCreation.getStrCustId()+"</br> <br/> "
									+ "Powered by AMS Technologies Pvt Ltd.";
							
							EmailTemplate emailTemplate = new EmailTemplate();
							emailTemplate.setStrFrom("contactus@amstechnologies.com");
							emailTemplate.setStrTo(customerIdCreation.getStrEmailID());
							emailTemplate.setStrSubject("Regarding to Customer Id");
							emailTemplate.setStrText(bodyMessage.toString());
							
							String result =	emailService.sendSimpleHtmlContentMessage(emailTemplate);
							processResponse.setCode("S0000");
							processResponse.setMessage("Customer Created");
						
						}
					 }
				}
			}
			
			
		}
		return processResponse;
	}
	
	public CustomerIdMap getCustId() 
	{
		String customerID = null;	
		Map<String, String> CustomerIdMapValues = new HashMap<String, String>(); 
		
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try 
		{
			
			String year = String.valueOf((LocalDateTime.now().getYear()) % 100);//23
			String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());//37
			
			StringBuilder julianDayFormatSb = new StringBuilder("");
			
			if (dayOfCurrentYearinStr.length() == 1)
			{
				julianDayFormatSb.append("00").append(dayOfCurrentYearinStr);
			}
			else if (dayOfCurrentYearinStr.length() == 2) 
			{
				julianDayFormatSb.append("0").append(dayOfCurrentYearinStr);
			}
			else
			{
				julianDayFormatSb.append(dayOfCurrentYearinStr);
			}
			String julianDayFormat = julianDayFormatSb.toString();
			
			CustomerIdMapValues.put("julianYear", year);
			CustomerIdMapValues.put("julianDate", julianDayFormat);
			
			CustomerIdMap CustomerIdMap = new CustomerIdMap();
			CustomerIdMap.setStrYear(year);
			CustomerIdMap.setStrJulianDate(julianDayFormat);
			
			
			String Date = dateFormat.format(new Date());
			
			String custIdvalue = getCustId(year, julianDayFormat);
			
			//if(custIdvalue == null) 
			if(custIdvalue != null && custIdvalue.trim().length() > 0)
			{
				//String customerIdIncremnt = (custIdvalue.substring(2, (custIdvalue.length() - 3))); //000001 --2
				
				//int lastindexValue = customerIdIncremnt.lastIndexOf("0");
				
				//int customerIdValue = Integer.parseInt(customerIdIncremnt.substring(lastindexValue)); //1				
				//customerIdValue++;
				
				//String numbrofZeros = customerIdIncremnt.substring(0, lastindexValue + 1);
				
				//customerID = year + numbrofZeros + customerIdValue + julianDayFormat;
				String getIncrementalSerialNo = custIdvalue.substring(0, custIdvalue.length() - julianDayFormat.length());
				System.out.println("IncrementalSerialNo in str::"+getIncrementalSerialNo);
				
				int incrementalSerialNo = Integer.parseInt(getIncrementalSerialNo);			
				System.out.println("incrementalSerialNo::"+incrementalSerialNo);
				
				incrementalSerialNo = incrementalSerialNo + 1;
				System.out.println("New incrementalSerialNo::"+incrementalSerialNo);
				
				customerID = String.valueOf(incrementalSerialNo).concat(julianDayFormat);
				System.out.println("Updated lastSerialNo::"+customerID);
				
				CustomerIdMapValues.put("action", "U");
				CustomerIdMapValues.put("cust_id", customerID);
				CustomerIdMap.setStrAction("U");
			}
			else 
			{ 
				customerID = year + "000001" + julianDayFormat;
				CustomerIdMapValues.put("action", "A");
				CustomerIdMapValues.put("cust_id", customerID);
				CustomerIdMap.setStrAction("A");
			}	   
			 
			CustomerIdMap.setStrCustID(customerID);
			CustomerIdMapValues.put("cust_id", customerID );
			return CustomerIdMap;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
		
	}
	
	@Override
	public CustomerIdCreation getCustomerInformation(CustomerIdCreation customerIdCreation)
	{
		CustomerIdCreation result = null;
		try 
		{
			CustomerIdCreation customerIdCreationObj = getCustomerIdInfo(customerIdCreation);
			
			if(customerIdCreationObj != null)
			{
				Date birthDate = customerIdCreationObj.getBirthDate();
				if (birthDate!=null) 
				{
					String strDate = Utils.simpleDateFormat.format(birthDate);
					customerIdCreationObj.setStrDOB(strDate);
				}
				if (customerIdCreationObj.getStrTitle()==null) 
				{
					customerIdCreationObj.setStrTitle(" ");
				}
				
				AccountKycDetails accountKycDetails = new AccountKycDetails();
				accountKycDetails.setStrCustId(customerIdCreationObj.getStrCustId());
				accountKycDetails.setStrMobileNo(customerIdCreationObj.getStrMobileNo());
				
				accountKycDetails = accountKycDetailsService.getSingleAccountKycDetail(accountKycDetails);
				if (accountKycDetails!=null && accountKycDetails.getStrID()!=null)
				{
					customerIdCreationObj.setStrAddressProofDocumentId(accountKycDetails.getStrAddressProofDocumentType());
					customerIdCreationObj.setStrAddressProofDocumentValue(accountKycDetails.getStrAddressDocumentValue());
					
					customerIdCreationObj.setStrIdentityProofDocumentId(accountKycDetails.getStrIdentityProofDocumentType());
					customerIdCreationObj.setStrIdentityProofDocumentValue(accountKycDetails.getStrIdentityProofDocumentValue());
					
					customerIdCreationObj.setStrIdeProofImage(accountKycDetails.getStrIdentityProofDocumentName());
					customerIdCreationObj.setStrAddProofImage(accountKycDetails.getStrAddressDocumentName());

					customerIdCreationObj.setStrBvnNumber(accountKycDetails.getStrBvnNumber());
					customerIdCreationObj.setStrTier1PassportPhotograph(accountKycDetails.getStrTier1PassportPhotograph());
					customerIdCreationObj.setStrTier2PassportPhotograph(accountKycDetails.getStrTier2PassportPhotograph());
				}
				
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrCustId(customerIdCreationObj.getStrCustId());
				
				List<AccountCreation> accountCreations = accountMasterService.getAccountInformationList(accountCreation);
				
				if (accountCreations!=null && accountCreations.size() > 0)
				{
					StringBuilder accountTypeBuilder = new StringBuilder();					
					for(AccountCreation accCreation: accountCreations)
					{
						String accountType = accCreation.getStrAccountType();
						if (accountTypeBuilder.length() > 0) 
						{
							accountTypeBuilder.append(",").append(accountType);
						}
						else
						{
							accountTypeBuilder.append(accountType);
						}
					}
					customerIdCreationObj.setStrAccountType(accountTypeBuilder.toString());
				}
				return customerIdCreationObj;
			}			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return result;
    }


	@Override
	public ProcessWebResponse getCustomerAccountInfoPaginationData(CustomerIdCreation customerIdCreation,long pageno, long rwcount) 
	{
		ProcessWebResponse processResponse =  customerIdCreationDao.getCustomerAccountInfoPaginationData(customerIdCreation,pageno,rwcount);
		return processResponse;
	}

	@Override
	public List<CustomerIdCreation> getCustomerAccountDetailsBasedAccountNo(CustomerIdCreation customerIdCreation) 
	{
		return customerIdCreationDao.getCustomerAccountDetailsBasedAccountNo(customerIdCreation);
	}

	@Override
	public List<CustomerIdCreation> getViewPreviousTierLimits(CustomerIdCreation customerIdCreation)
	{		
		return customerIdCreationDao.getViewPreviousTierLimits(customerIdCreation);

	}
	
	
}


/*
 * 
 * 
 * @Override
	public List<PreviousTierLimitResponse> getViewPreviousTierLimits(CustomerIdCreation customerIdCreation)
	{		
        List<CustomerIdCreation> customerMasterlist = customerIdCreationDao.getViewPreviousTierLimits(customerIdCreation);
		
		List<PreviousTierLimitResponse> previousTierLimitResponses = new ArrayList<>();
		
		for(int i=0;i<customerMasterlist.size();i++)
		{
			CustomerIdCreation customerMasterData = customerMasterlist.get(i);
			
			PreviousTierLimitResponse mapCustomerIdCreationToPreviousTierLimitResponse = mapCustomerIdCreationToPreviousTierLimitResponse(customerMasterData);
			previousTierLimitResponses.add(mapCustomerIdCreationToPreviousTierLimitResponse);
		}
	    return previousTierLimitResponses;
	}
	
	
	private PreviousTierLimitResponse mapCustomerIdCreationToPreviousTierLimitResponse(CustomerIdCreation customerMasterData) 
	{
		PreviousTierLimitResponse previousTierLimitResponse = new PreviousTierLimitResponse();
		
	    previousTierLimitResponse.setAssignedDailyLimit(customerMasterData.getAssignedDailyLimit());
	    previousTierLimitResponse.setAssignedCumulativeBalance(customerMasterData.getAssignedCumulativeBalance());
	    previousTierLimitResponse.setCreated_date(customerMasterData.getCreated_date());
	    previousTierLimitResponse.setStrTierType(customerMasterData.getStrTierType());
	    
		return previousTierLimitResponse;
		
	}	
*/