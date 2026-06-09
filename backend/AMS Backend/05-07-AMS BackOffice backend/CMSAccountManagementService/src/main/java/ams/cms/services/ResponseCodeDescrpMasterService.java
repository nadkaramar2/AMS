package ams.cms.services;

import java.util.List;

import ams.cms.model.AccountTranMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.util.ProcessWebResponse;

public interface ResponseCodeDescrpMasterService
{
	public ResponseCodeDescrptionMaster addResponseCode(ResponseCodeDescrptionMaster codeDescrptionMaster);
	
	public int isAlreadyExists(ResponseCodeDescrptionMaster codeDescrptionMaster);

	public List<ResponseCodeDescrptionMaster> viewAllCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster);

	public List<AccountTranMaster> viewResponseTxnReport(AccountTranMaster accountTranMaster);

	public List<ResponseCodeDescrptionMaster> viewAllResponseLinkedCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster);

	public ProcessWebResponse viewResponseCodeSearch(String keyword, String pageno, String rwcount);

	public ProcessWebResponse getresponseTxnReportPagination(AccountTranMaster accountTranMaster, String pageno,
			String rwcount);

}
