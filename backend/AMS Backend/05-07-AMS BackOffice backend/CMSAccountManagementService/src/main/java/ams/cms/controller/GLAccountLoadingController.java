package ams.cms.controller;

import java.math.BigDecimal;
import java.sql.Time;
import java.util.Date;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.config.TransactionIdCreationConfigDao;
import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.GLAccountLoadingMaster;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.services.AccountStatementService;
import ams.cms.services.AccountTranMasterService;
import ams.cms.services.GLAccountLoadingMasterService;
import ams.cms.services.GLAccountStatementService;
import ams.cms.services.GLAccountTypeMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@RestController
@RequestMapping("/gl-account-load")
public class GLAccountLoadingController 
{
	@Autowired
	GLAccountLoadingMasterService glAccountLoadingMasterService;
	
	@Autowired
	AccountTranMasterService accountTranMasterService;
	
	@Autowired
	GLAccountTypeMasterService glAccountTypeMasterService;
	
	@Autowired
	AccountStatementService accountStatementService;
	
	@Autowired
	GLAccountStatementService glAccountStatementService;
	
	@Autowired
	TransactionIdCreationConfigDao transactionIdCreationConfigDao;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public ResponseEntity<?> saveGLAccountLoadMasterInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveGLAccountLoadMasterInfo(@RequestBody GLAccountLoadingMaster glAccountLoadingMaster) 
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountLoadingMaster glAccountLoadingMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountLoadingMaster.class);

			glAccountLoadingMaster = glAccountLoadingMasterService.saveGLAccountLoadMasterInfo(glAccountLoadingMaster);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(glAccountLoadingMaster.getStrId());
			return ResponseEntity.ok(encryptProcessResponse);
		} 
		catch (Exception e) 
		{
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/addGLAccountLoadMaster", method = RequestMethod.POST)
	public ResponseEntity<?> saveGLAcountLoadMasterInfo(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> saveGLAcountLoadMasterInfo(@RequestBody GLAccountLoadingMaster glAccountLoadingMaster) 
	{
		String result = null;
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			GLAccountLoadingMaster glAccountLoadingMaster = new ObjectMapper().readValue(decryptPayloadReq, GLAccountLoadingMaster.class);

			GLAccountTypeMaster glAccountTypeMaster = new GLAccountTypeMaster();
			String txnId = transactionIdCreationConfigDao.getTransactionId();
            
              glAccountLoadingMaster.setStrTransactionId(txnId);
//            glAccountLoadingMaster.setStrAccountCreatedBy(sessionDTO.getLoginID());
            
             glAccountLoadingMaster.setStrTimeOfLoading(Utils.getLocalTime());
             

             
             AccountTranMaster accountTranMaster = new AccountTranMaster();
    		accountTranMaster.setStrTxn_id(glAccountLoadingMaster.getStrTransactionId());  //changes for txn_id
    		//accountTranMaster.setStrSys_id(glAccountLoadingMaster.getStrTransactionId()); 
    		accountTranMaster.setStrTransaction_amount(glAccountLoadingMaster.getStrLoadedBalance());
    		
    	
    		accountTranMaster.setStrTran_type("CR");
    		accountTranMaster.setStrLocal_tran_date(new Date());
	    	accountTranMaster.setStrLocal_tran_time(new Time(0));
	    	accountTranMaster.setStrFrom_account_number(glAccountLoadingMaster.getStrAccountNumber());
	    	accountTranMaster.setStrAuthCode("00");                //SET AuthCode 
	    	accountTranMaster.setStrParticipantId("HDF232370000001");  //SET Participant Id for Static
	    	
    		
        	//Inserting in account_tran master table
        	// AccountTranMaster accountTranMaster = accountManagementService.addAccountTransactionMasterForGLAccount(glAccountLoadingMaster);
    		accountTranMaster = accountTranMasterService.addAccountTransactionData(accountTranMaster);
        	if (accountTranMaster != null)
        	{
        		//Inserting in gl_account_load_master master table
        		glAccountLoadingMaster = glAccountLoadingMasterService.saveGLAccountLoadMasterInfo(glAccountLoadingMaster);
        		
        		glAccountTypeMaster.setStrGLAccountType(glAccountLoadingMaster.getStrGLAccountType());
        		glAccountTypeMaster.setStrAccountNumber(glAccountLoadingMaster.getStrAccountNumber());
        		
        		String closingBalance = glAccountTypeMasterService.getClosingBalanceOfGlAccount(glAccountTypeMaster);
        		if(closingBalance == null) 
        		{
        			closingBalance = "";
        		}
        		
        		Double closingBal = (closingBalance!=null && closingBalance.length() > 0) ? Double.parseDouble(closingBalance) : 0;
        		Double updatedClosingBalance = closingBal + glAccountLoadingMaster.getStrLoadedBalance().doubleValue();
        		
        		if(closingBalance!=null && closingBalance.trim().length() == 0) 
        		{
        			glAccountTypeMaster.setStrOpeningBalance(glAccountLoadingMaster.getStrLoadedBalance());
        		}
        		
        		glAccountTypeMaster.setStrClosingBalance(Utils.stringToBigDecimal(String.valueOf(updatedClosingBalance)));
        		
        		//updating gl_account_type_master table
        		glAccountTypeMasterService.updateGLAccountTypeDetails(glAccountTypeMaster);
        		
        		//Inserting in account_statement table
        		accountTranMaster.setStrAccountNumber(glAccountLoadingMaster.getStrAccountNumber());
        		accountTranMaster.setStrAccountType(glAccountLoadingMaster.getStrGLAccountType());
        		
        		AccountStatement accountStatement = new AccountStatement();
        		accountStatement.setStrAccountNumber(accountTranMaster.getStrAccountNumber());
        		accountStatement.setStrAccountType(accountTranMaster.getStrAccountType());
        	//	accountStatement.setStrClosingBalance(updatedClosingBalance+"");
        		accountStatement.setStrClosingBalance(new BigDecimal(updatedClosingBalance + ""));

        		
        		accountStatement.setStrTransactionAmount(accountTranMaster.getStrTransaction_amount());			
        		accountStatement.setStrTransactionID(accountTranMaster.getStrTxn_id());
        		accountStatement.setStrParticipantId(accountTranMaster.getStrParticipantId());
        		
        		accountStatement.setStrIsGLType("Y");
        		accountStatement.setStrTransactionMode("CREDIT");
        		accountStatement.setStrTransactionType("Deposit");
        		
        		// accountManagementService.addAccountStatementForGLAccount(accountTranMaster, updatedClosingBalance + "");
        		accountStatement = accountStatementService.addAccountTransactionData(accountStatement);
        		
        		
        		GLAccountStatement gLAccountStatement = new GLAccountStatement();
    			gLAccountStatement.setStrAccountNumber(accountTranMaster.getStrAccountNumber());
    		//	gLAccountStatement.setStrClosingBalance(closingBalance);
    			gLAccountStatement.setStrClosingBalance(new BigDecimal(closingBalance));
    			
    			gLAccountStatement.setStrAmount(accountTranMaster.getStrTransaction_amount());
    			gLAccountStatement.setStrGLAccountType(accountTranMaster.getStrAccountType());
    		//	gLAccountStatement.setStrTxnId(accountTranMaster.getStrSys_id());     //getStrTxn_id());   //CHNAGES For Txn Id
    			gLAccountStatement.setStrTxnId(accountTranMaster.getStrTxn_id());
    			gLAccountStatement.setTransactionDate(new Date());
    			gLAccountStatement.setStrTranType(accountTranMaster.getStrAccountType());
    			gLAccountStatement.setStrRef("CI Charges");
    			gLAccountStatement.setStrTranMode("Deposit");
    			
    			GLAccountStatement glAccountStatementObj = glAccountStatementService.addGlAccountStatementData(gLAccountStatement);	
        	//	accountManagementService.addAccountStatementForGLAccountStatement(accountTranMaster, updatedClosingBalance + "");
        		
			
			if(glAccountLoadingMaster != null)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Added.");
				processWebResponse.setGlAccountLoadingMaster(glAccountLoadingMaster);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Added ");
			}
		 }
		}
		catch (Exception e) {
			System.out.println("Exception in addAccountTypeWiseWallet::" + e);
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
