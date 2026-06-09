package ams.cms.dao;

import java.util.List;

import ams.cms.model.AccountTranMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.util.ProcessWebResponse;


public interface ResponseCodeDescrptionMasterDao extends GenericDao<ResponseCodeDescrptionMaster>{

	int isAlreadyExists(ResponseCodeDescrptionMaster codeDescrptionMaster);

	List<ResponseCodeDescrptionMaster> viewAllCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster);

	List<AccountTranMaster> viewResponseTxnReport(AccountTranMaster accountTranMaster);

	List<ResponseCodeDescrptionMaster> viewAllResponseLinkedCodes(
			ResponseCodeDescrptionMaster responseCodeDescrptionMaster);

	ProcessWebResponse viewResponseCodeSearch(String keyword, String pageno, int offset);

	ProcessWebResponse getresponseTxnReportPagination(AccountTranMaster accountTranMaster, String pageno, int offset);
}
