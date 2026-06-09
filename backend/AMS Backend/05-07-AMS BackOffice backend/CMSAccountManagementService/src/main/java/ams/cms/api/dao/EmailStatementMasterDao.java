package ams.cms.api.dao;

import java.util.List;

import ams.cms.api.model.EmailStatementMaster;
import ams.cms.dao.generic.GenericDao;
import ams.cms.util.ProcessWebResponse;

public interface EmailStatementMasterDao extends GenericDao<EmailStatementMaster> 
{
	boolean isRequestExistsForToday(EmailStatementMaster emailStatementMaster);

	// Added by Pramod for email Statement changes :Start
	int updateEmailStatementMaster(EmailStatementMaster emailStatement);
	
	List<EmailStatementMaster> getAllPendingStatements();
	// Added by Pramod for email Statement changes :End
	
	List<EmailStatementMaster> getStrIDByAccountNumber(EmailStatementMaster emailSatementmaster);
	
	EmailStatementMaster getEmailStatmentByStrId(EmailStatementMaster emailSatementmaster);
	
	List<EmailStatementMaster> getAllEmailStatments(EmailStatementMaster emailSatementmaster ,String pageNo , int rowCount);
	
	ProcessWebResponse getAllEmailStatmentss(EmailStatementMaster emailSatementmaster ,String pageNo , int rowCount);

	ProcessWebResponse getAllEmailStatmentsSearch(String keyword, String pageno, int offset);

}
