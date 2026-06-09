package ams.cms.api.service.impl;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.VatTypeMasterDao;
import ams.cms.api.model.VatTypeMaster;
import ams.cms.api.service.VatTypeService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class VatTypeServiceImpl implements VatTypeService {

	@Autowired
	VatTypeMasterDao vatTypeMasterDao;

	@Override
	public List<VatTypeMaster> getVatCollectedBalance(VatTypeMaster vatTypeMaster) {

		return vatTypeMasterDao.getVatCollectedBalance(vatTypeMaster);
	}

	@Override
	public List<VatTypeMaster> getVatTypeList(VatTypeMaster vatTypeMaster) 
	{
		return vatTypeMasterDao.getVatTypeList(vatTypeMaster);
	}

	@Override
	public VatTypeMaster saveVatTypeMappingData(VatTypeMaster vatTypeMaster) 
	{
		vatTypeMasterDao.save(vatTypeMaster);
		return vatTypeMaster;
	}

	@Override
	public Boolean validateVatType(VatTypeMaster vatTypeMaster) 
	{
		return vatTypeMasterDao.validateVatType(vatTypeMaster);
	}

	@Override
	public ProcessWebResponse getVatCollectedBalancePagination(VatTypeMaster vatTypeMaster, String pageNo, String rwCount) {
		
		int offset = Utils.getOffsetValue(pageNo,rwCount);
		ProcessWebResponse processResponse = vatTypeMasterDao.getVatCollectedBalancePagination(vatTypeMaster,pageNo,offset);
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
	public ProcessWebResponse getVatCollectedSearch(String keyword, String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = vatTypeMasterDao.getVatCollectedSearch(keyword , pageno , offset);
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
