package ams.cms.api.service;


import java.util.List;

import ams.cms.api.model.EmailStatementMaster;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

public interface EmailStatementMasterService 
{
//	List<EmailStatementMaster> saveEmailStatementMaster(EmailStatementMaster emailStatementMaster);

	EmailStatementMaster saveEmailStatementMaster(EmailStatementMaster emailSatementmaster);

	int updateEmailStatementMaster(EmailStatementMaster emailStatement);

	boolean isRequestExistsForToday(EmailStatementMaster emailSatementmaster);
	
	// Added by Pramod for email statement : Start
	List<EmailStatementMaster> getAllPendingStatements();
	
	void sendEmailStatement(List<EmailStatementMaster> pendingEmailAccountsList);
	
	List<EmailStatementMaster> getStrIDByAccountNumber(EmailStatementMaster emailSatementmaster);
	
	EmailStatementMaster getEmailStatmentByStrId(EmailStatementMaster emailSatementmaster);
	
	List<EmailStatementMaster> getAllEmailStatments(EmailStatementMaster emailSatementmaster , String pageno , String rwcount );
	
	ProcessWebResponse getAllEmailStatmentss(EmailStatementMaster emailSatementmaster , String pageno , String rwcount );
	//int updateEmailStatement( EmailStatementMaster emailSatementmaster );
	// Added by Pramod for email statement : End

	ProcessWebResponse getAllEmailStatmentsSearch(String keyword, String pageno, String rwcount);
	

}
