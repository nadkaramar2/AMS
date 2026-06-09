package ams.cms.api.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.CurrencyMasterDao;
import ams.cms.api.model.CurrencyMaster;
import ams.cms.api.service.CurrencyMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class CurrencyMasterServiceImpl implements CurrencyMasterService
{
	
	@Autowired
	CurrencyMasterDao currencyMasterDao;
	
	@Override
	public CurrencyMaster addCurrency(CurrencyMaster currencyMaster) throws Exception {
		currencyMaster.setCreatedDate(new Date());
		currencyMasterDao.save(currencyMaster);
		return currencyMaster;
	}

	@Override
	public Boolean alreadyExist(CurrencyMaster currencyMaster) {
		Boolean alreadyExists = currencyMasterDao.alreadyExist(currencyMaster);
		return alreadyExists;
	}

	@Override
	public Boolean updateCurrencyMaster(CurrencyMaster currencyMaster) {
		Boolean updateCurrencyMaster = currencyMasterDao.updateCurrencyMaster(currencyMaster);
		return updateCurrencyMaster;
	}

	@Override
	public Boolean isBaseCountryExists(CurrencyMaster currencyMaster) {
		Boolean baseCountryExists = currencyMasterDao.isBaseCountryExists(currencyMaster);
		return baseCountryExists;
	}

	@Override
	public List<CurrencyMaster> getCurrencyList() 
	{
		List<CurrencyMaster> currencyMasterList = currencyMasterDao.getCurrencyList();
		return currencyMasterList;
	}

	@Override
	public boolean IsGLAccTypeAlreadyExist(CurrencyMaster currencyMaster) {
		
		return currencyMasterDao.IsGLAccTypeAlreadyExist(currencyMaster);
	}

	@Override
	public ProcessWebResponse getCurrencySearchList(String keyword, String pageno, String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = currencyMasterDao.getCurrencySearchList(keyword,pageno,offset);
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
