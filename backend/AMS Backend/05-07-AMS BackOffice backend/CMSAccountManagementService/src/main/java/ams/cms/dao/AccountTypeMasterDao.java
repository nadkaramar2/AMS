package ams.cms.dao;

import java.util.List;

import org.springframework.http.ResponseEntity;

import ams.cms.model.AccountTypeMaster;
import ams.cms.util.ProcessWebResponse;

public interface AccountTypeMasterDao extends GenericDao<AccountTypeMaster>
{
	AccountTypeMaster getAccountTypeObject(AccountTypeMaster accountTypeMster);
	
	List<AccountTypeMaster> getNonCreditAccounTypeObject(AccountTypeMaster accountTypeMster);
	
	int updateLastAccountNumber(AccountTypeMaster accountTypeMster);
	
	String getLastAccounNumberBasedOnAccountType(String accountType);
	
	List<AccountTypeMaster> getAccountTypeMastersByParticipantWise(AccountTypeMaster accountTypeMster);	
	
	boolean isAccounTypeAlreadyExist(AccountTypeMaster accountTypeMster);

	List<AccountTypeMaster> getYCreditAccounTypeObject(AccountTypeMaster accountTypeMaster);
	
	int updateIsRevolvingCreditFromMcc(AccountTypeMaster accountTypeMaster);

	int updateIsRevolvingCredit(AccountTypeMaster accountTypeMaster);
	
	String getisRevolingCredit(String accountType);
	
	List<AccountTypeMaster> getCreditAccounTypeObject(AccountTypeMaster accountTypeMaster);

	//created by ankit
	List<AccountTypeMaster> getAccountDescription(AccountTypeMaster accountTypeMaster);
	//created by ankit
	
	//created by ankit on 18-04-2023
	List<AccountTypeMaster> getOnlyAccountStatus(AccountTypeMaster accountTypeMaster);
	//created by ankit on 18-04-2023

	//created by ankit on 18-04-2023
	List<AccountTypeMaster> getGLAccountNoAndType(AccountTypeMaster accountTypeMaster);
	//created by ankit on 18-04-2023

	AccountTypeMaster getGLAccTypeAccNoOnAccType(AccountTypeMaster accountTypeMaster);

	boolean isGLAccountTypeAlreadyExist(AccountTypeMaster accountTypeMaster);

	List<AccountTypeMaster> getAccountTypeMasterDetailsBasedOnAccountType(AccountTypeMaster accountTypeMaster);

	int updateAccountTypeDetails(AccountTypeMaster accountTypeMaster);
	
	void updateNubanSerialNumberByAccountType(AccountTypeMaster accountTypeMaster);

	ResponseEntity<Object> getAccountTypePaginationDataRepo(long pageno, long rwcount);

	List<AccountTypeMaster> getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster,
			long pageno, long rwcount);

	boolean isCreditAccounType(AccountTypeMaster accountTypeMster);
	
	ProcessWebResponse getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster, String pageno, int rwcount);
		
	ProcessWebResponse getAccountTypePaginationDataRepo(String pageno, int rwcount);

	ProcessWebResponse getAccountTypeSearchList(String keyword, String pageno, int offset);
}
