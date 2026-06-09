package ams.cms.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.PreSubAccountMasterDao;
import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.api.service.PreSubAccountMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class PreSubAccountMasterServiceImpl implements PreSubAccountMasterService
{
	
	@Autowired
	PreSubAccountMasterDao preSubAccountMasterDao; 

	@Override
	public PreSubAccountMaster savePreSubAccountMaster(PreSubAccountMaster preSubAccMaster) throws Exception
	{
	     preSubAccountMasterDao.save(preSubAccMaster);
		return preSubAccMaster;
	}

	@Override
	public String getAccountTypeExist(PreSubAccountMaster preSubAccMaster) throws Exception {
		return preSubAccountMasterDao.getAccountTypeExist(preSubAccMaster);
	}

	@Override
	public int updateIsAccountNoCreatedField(PreSubAccountMaster preSubAccountMaster) throws Exception {
		return preSubAccountMasterDao.updateIsAccountNoCreatedField(preSubAccountMaster);
	}

	@Override
	public List<PreSubAccountMaster> getPendingRegCustWithLinkAccount(PreSubAccountMaster preSubAccountMaster) 
	{
		return preSubAccountMasterDao.getPendingRegCustWithLinkAccount(preSubAccountMaster);
	}
	
	@Override
	public ProcessWebResponse getPendingRegCustWithLinkAccountPagination(PreSubAccountMaster preSubAccountMaster,String pageno, String rwcount) {
		
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse = preSubAccountMasterDao.getPendingRegCustWithLinkAccountPagination(preSubAccountMaster,pageno,offset);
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
	public ProcessWebResponse getRegisterLinkedSearchList(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = preSubAccountMasterDao.getRegisterLinkedSearchList(keyword,fromDate,toDate,pageno,offset);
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
