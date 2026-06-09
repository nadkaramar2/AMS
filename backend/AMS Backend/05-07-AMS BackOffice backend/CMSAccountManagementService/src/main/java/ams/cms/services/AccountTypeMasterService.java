package ams.cms.services;

import java.util.List;

import org.springframework.http.ResponseEntity;

import ams.cms.model.AccountTypeMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTypeMasterService 
{
	AccountTypeMaster saveAccountTypeMaster(AccountTypeMaster accountTypeMaster) throws Exception;
	
	List<AccountTypeMaster> getNonCreditAccounTypeObject(AccountTypeMaster accountTypeMster);
	
	List<AccountTypeMaster> getAllAccountTypeMasterList() throws Exception;
	
	AccountTypeMaster getAccountTypeObject(AccountTypeMaster accountTypeMster) throws Exception;
	
	int updateLastAccountNumber(AccountTypeMaster accountTypeMster) throws Exception;
	
	String getLastAccounNumberBasedOnAccountType(String accountType) throws Exception;
	
	List<AccountTypeMaster> getAccountTypeMastersByParticipantWise(AccountTypeMaster accountTypeMaster) throws Exception;
	
	boolean isCreditTypeAccount(AccountTypeMaster accountTypeMster) throws Exception;
	
	boolean isAccounTypeAlreadyExist(AccountTypeMaster accountTypeMster) throws Exception;

	List<AccountTypeMaster> getYCreditAccounTypeObject(AccountTypeMaster accountTypeMaster);
	
	int updateIsRevolvingCredit(AccountTypeMaster accountTypeMaster) throws Exception;
	
	int updateIsRevolvingCreditFromMcc(AccountTypeMaster accountTypeMaster) throws Exception;
	
	String getisRevolingCredit(String accountType);
	
	List<AccountTypeMaster> getCreditAccounTypeObject(AccountTypeMaster accountTypeMaster);

	//created by ankit
	List<AccountTypeMaster> getAccountDescription(AccountTypeMaster accountTypeMaster);
	//created by ankit
	
	//created by ankit on 18-04-2023
	List<AccountTypeMaster> getOnlyAccountStatus(AccountTypeMaster accountTypeMaster);
	//created by ankit on 18-04-2023

	//created by ankit on 18-04-2023
	List<AccountTypeMaster> getGLAccontNoAndType(AccountTypeMaster accountTypeMaster);
	//created by ankit on 18-04-2023
	
	AccountTypeMaster getGLAccTypeAccNoOnAccType(AccountTypeMaster accountTypeMaster);
	
	boolean isGLAccountTypeAlreadyExist(AccountTypeMaster accountTypeMaster);

	List<AccountTypeMaster> getAccountTypeMasterDetailsBasedOnAccountType(AccountTypeMaster accountTypeMaster);

	int updateAccountTypeDetails(AccountTypeMaster accountTypeMaster);
	
	void updateNubanSerialNumberByAccountType(AccountTypeMaster accountTypeMaster);

	//added by ankit  -??- NOT SURE FOR NOW IF I ADD THIS OR NOT 
	ResponseEntity<Object> getAccountTypePaginationData(long pageno, long rwcount);

	List<AccountTypeMaster> getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster,long pageno, long rwcount);
	
	boolean isCreditAccounType(AccountTypeMaster accountTypeMster) throws Exception;
	
	ProcessWebResponse getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster,String pageno, String rwcount);
	
	ProcessWebResponse getAccountTypePaginationData(String pageno, String rwcount);
	
	//created by ankit -for dashboard-
	ProcessWebResponse getAllAccountTypeCount(AccountTypeMaster accountTypeMaster);
	

	ProcessWebResponse getAccountTypeTransactionCount(AccountTypeMaster accountTypeMaster);
	//created by ankit -for dashboard-

	ProcessWebResponse getAccountTypeSearchList(String keyword, String pageno, String rwcount);
}
