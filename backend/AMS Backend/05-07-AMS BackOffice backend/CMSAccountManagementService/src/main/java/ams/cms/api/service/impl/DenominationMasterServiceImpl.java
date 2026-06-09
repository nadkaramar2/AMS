package ams.cms.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.DenominationMasterDao;
import ams.cms.api.model.DenominationMaster;
import ams.cms.api.service.DenominationMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class DenominationMasterServiceImpl implements DenominationMasterService
{
	@Autowired
	DenominationMasterDao denominationMasterDao;

	@Override
	public DenominationMaster saveDenominationMasterData(DenominationMaster denominationMaster) throws Exception {
		denominationMasterDao.save(denominationMaster);
		return denominationMaster;
	}
	
	@Override
	public List<DenominationMaster> getTxnDenominationDetails(DenominationMaster denominationMaster) {

		return denominationMasterDao.getTxnDenominationDetails(denominationMaster);
	}

	public List<DenominationMaster> getTxnDenominationDetailsbyAgent(DenominationMaster denominationMaster) {

		return denominationMasterDao.getTxnDenominationDetailsbyAgent(denominationMaster);
	}
	
	@Override
	public ProcessWebResponse getTxnDenominationPaginationData(DenominationMaster denominationMaster, String pageno,String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
		int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse  = denominationMasterDao.getTxnDenominationPaginationData(denominationMaster,pageno,offset);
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
	public ProcessWebResponse getCashDeptSearchList(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = denominationMasterDao.getCashDeptSearchList(keyword,fromDate,toDate,pageno,offset);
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
