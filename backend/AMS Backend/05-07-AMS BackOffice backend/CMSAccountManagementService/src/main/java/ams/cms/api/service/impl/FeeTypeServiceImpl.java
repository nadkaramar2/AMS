package ams.cms.api.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.FeeTypeMasterDao;
import ams.cms.api.model.FeeTypeMaster;
import ams.cms.api.service.FeeTypeService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class FeeTypeServiceImpl implements FeeTypeService
{
	
	@Autowired
	private FeeTypeMasterDao feeTypeMasterDao;

	@Override
	public List<FeeTypeMaster> getGLAccountInfoBasedOnFeeType(FeeTypeMaster feeTypeMaster) 
	{
		return feeTypeMasterDao.getGLAccountInfoBasedOnFeeType(feeTypeMaster);
	}

	@Override
	public List<FeeTypeMaster> getFeeCollectedBalance(FeeTypeMaster feeTypeMaster) 
	{
		return feeTypeMasterDao.getFeeCollectedBalance(feeTypeMaster);
	}

	@Override
	public Boolean validateFeeType(FeeTypeMaster feeTypeMaster) 
	{
		return feeTypeMasterDao.validateFeeType(feeTypeMaster);
	}

	@Override
	public FeeTypeMaster saveFeeTypeMappingData(FeeTypeMaster feeTypeMaster) {
		feeTypeMasterDao.save(feeTypeMaster);
		return feeTypeMaster;
	}

    public boolean isVatTypeAlreadyExist(FeeTypeMaster feeTypeMaster) 
    {	
	return feeTypeMasterDao.isVatTypeAlreadyExist(feeTypeMaster);
    }

	@Override
	public ProcessWebResponse getFeeCollectedBalance(FeeTypeMaster feeTypeMaster,String pageNo, String rwCount) 
	{
		int offset = Utils.getOffsetValue(pageNo,rwCount);
		ProcessWebResponse processResponse = feeTypeMasterDao.getFeeCollectedBalance(feeTypeMaster,pageNo,offset);
		double pageCount = processResponse.getTotalElementsSize() / Utils.stringToDouble(pageNo);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
		processResponse.setPageCount(pageCount);
		return processResponse;
	}

	@Override
	public List<String> getAllFeeAccountTypes() 
	{
		List<String> feeTypeList = new ArrayList<>();
		List<FeeTypeMaster> feeTypeMasterList = feeTypeMasterDao.getAllFeeAccountTypes();
		if(feeTypeMasterList.size()>0) {
			 feeTypeList = feeTypeMasterList.stream().map(FeeTypeMaster::getFeeType).collect(Collectors.toList());
		}
		return feeTypeList;
	}

	@Override
	public ProcessWebResponse getFeesCollectedSearch(String keyword, String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = feeTypeMasterDao.getFeesCollectedSearch(keyword , pageno , offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		return processWebResponse;
		
	}
}
