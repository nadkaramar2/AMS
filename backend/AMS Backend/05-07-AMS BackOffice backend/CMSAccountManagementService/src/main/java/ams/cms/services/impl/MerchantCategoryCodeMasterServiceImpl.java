package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MerchantCategoryCodeMasterDao;
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.services.MerchantCategoryCodeMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class MerchantCategoryCodeMasterServiceImpl implements MerchantCategoryCodeMasterService
{
	@Autowired
	MerchantCategoryCodeMasterDao merchantCategoryCodeMasterDao;
	
	@Override
	public List<MerchantCategoryCodeMaster> getAllListOfMerchantCategoryCode(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception
	{
		List<MerchantCategoryCodeMaster> listdata = merchantCategoryCodeMasterDao.findAll();
		return listdata;
	}
	
	@Override
	public List<MerchantCategoryCodeMaster> getSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception 
	{
		return merchantCategoryCodeMasterDao.getSelectedMccAndDescrList(merchantCategoryCodeMaster);
	}
	
	@Override
	public List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrList(MerchantCategoryCodeMaster merchantCategoryCodeMaster) throws Exception 
	{
		return merchantCategoryCodeMasterDao.getUnSelectedMccAndDescrList(merchantCategoryCodeMaster);
	}

	@Override
	public List<MerchantCategoryCodeMaster> getUnSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster,
			long pageno, long rwcount) {
		return merchantCategoryCodeMasterDao.getUnSelectedMccAndDescrListPaginationData(merchantCategoryCodeMaster,pageno,rwcount);
	}

	@Override
	public List<MerchantCategoryCodeMaster> getSelectedMccAndDescrListPaginationData(
			MerchantCategoryCodeMaster merchantCategoryCodeMaster, long pageno, long rwcount) {
		return merchantCategoryCodeMasterDao.getSelectedMccAndDescrListPaginationData(merchantCategoryCodeMaster,pageno,rwcount);
	}

	@Override
	public boolean alreadyExists(MerchantCategoryCodeMaster merchantCategoryCodeMaster) {
		boolean isAlreadyExist = merchantCategoryCodeMasterDao.alreadyExists(merchantCategoryCodeMaster);
		return isAlreadyExist;
	}

	@Override
	public MerchantCategoryCodeMaster addMccode(MerchantCategoryCodeMaster merchantCategoryCodeMaster) {
		merchantCategoryCodeMasterDao.save(merchantCategoryCodeMaster);
		return merchantCategoryCodeMaster;
	}

	@Override
	public ProcessWebResponse getUnSelectedallMccSearch(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = merchantCategoryCodeMasterDao.getUnSelectedallMccSearch(keyword ,pageno,offset);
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
