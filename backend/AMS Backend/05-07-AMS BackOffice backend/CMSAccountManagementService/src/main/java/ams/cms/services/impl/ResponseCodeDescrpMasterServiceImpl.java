package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ResponseCodeDescrptionMasterDao;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.services.ResponseCodeDescrpMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class ResponseCodeDescrpMasterServiceImpl implements ResponseCodeDescrpMasterService 
{

	@Autowired
	ResponseCodeDescrptionMasterDao responseCodeDescrptionDao;
	
	@Override
	public ResponseCodeDescrptionMaster addResponseCode(ResponseCodeDescrptionMaster codeDescrptionMaster) {
		codeDescrptionMaster.setStrCreatedDate(Utils.getCurrentDate());
		responseCodeDescrptionDao.save(codeDescrptionMaster);
		return codeDescrptionMaster;
	}

	@Override
	public int isAlreadyExists(ResponseCodeDescrptionMaster codeDescrptionMaster) {
		return responseCodeDescrptionDao.isAlreadyExists(codeDescrptionMaster);
	}

	@Override
	public List<ResponseCodeDescrptionMaster> viewAllCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster) {
		return responseCodeDescrptionDao.viewAllCodes(responseCodeDescrptionMaster);
	}
	
	@Override
	public List<AccountTranMaster> viewResponseTxnReport(AccountTranMaster accountTranMaster) {
		return responseCodeDescrptionDao.viewResponseTxnReport(accountTranMaster);
	}

	@Override
	public List<ResponseCodeDescrptionMaster> viewAllResponseLinkedCodes(ResponseCodeDescrptionMaster responseCodeDescrptionMaster) 
	{
		return responseCodeDescrptionDao.viewAllResponseLinkedCodes(responseCodeDescrptionMaster);
	}

	@Override
	public ProcessWebResponse viewResponseCodeSearch(String keyword,String pageno,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = responseCodeDescrptionDao.viewResponseCodeSearch(keyword,pageno,offset);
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

	@Override
	public ProcessWebResponse getresponseTxnReportPagination(AccountTranMaster accountTranMaster, String pageno,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = responseCodeDescrptionDao.getresponseTxnReportPagination(accountTranMaster,pageno,offset);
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
