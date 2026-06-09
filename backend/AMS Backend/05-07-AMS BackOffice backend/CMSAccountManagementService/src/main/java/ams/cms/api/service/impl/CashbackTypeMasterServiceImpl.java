package ams.cms.api.service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.CashbackTypeMasterDao;
import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.service.CashbackTypeMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class CashbackTypeMasterServiceImpl  implements CashbackTypeMasterService
{

	@Autowired
	private CashbackTypeMasterDao cashbackTypeMasterDao;

	
	@Override
	public ProcessResponse createCashbackTypeCreation(CashbackTypeMaster cashbackTypeMaster){
		ProcessResponse processResponse = new ProcessResponse();
		try {
		    DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");  
          
			if(cashbackTypeMaster != null && cashbackTypeMaster.getCashbackType() != null ) {
		
			CashbackTypeMaster cashbackTypeMasterObj = getCashbackTypeCreationByCashbackType(cashbackTypeMaster);
			if(cashbackTypeMasterObj != null && cashbackTypeMasterObj.getGlAccountNumber() != null) {
			
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Cashback Type Already Exist");
			}else {
				
				cashbackTypeMaster.setCreatedDate(Utils.getCurrentDate());
				cashbackTypeMaster.setCreatedBy(cashbackTypeMaster.getCreatedBy());
				cashbackTypeMasterDao.save(cashbackTypeMaster);
				processResponse.setCode("S0000");
				processResponse.setStatus("Scussed");
				processResponse.setMessage("Cashback Type Created Successfully");
			}			
			
			
		}else {
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("CashBack Type Not Found");
			
		}
		}
			catch (Exception e) 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Internal Server Error - "+e.getMessage());
			}
		return processResponse;
	}
	
	public CashbackTypeMaster getCashbackTypeCreationByCashbackType(CashbackTypeMaster cashbackTypeMaster) {
		if(cashbackTypeMaster != null && cashbackTypeMaster.getCashbackType()!= null) {
			cashbackTypeMaster = cashbackTypeMasterDao.getCashbackType(cashbackTypeMaster);
		}
		return cashbackTypeMaster;
		
	}

	@Override
	public ProcessResponse viewCashbackTypeCreation() {
		ProcessResponse processResponse = new ProcessResponse();
		try {
			List<CashbackTypeMaster> cashbackTypeMasterListObj = new ArrayList<>();
		List<CashbackTypeMaster> cashbackTypeMaster = cashbackTypeMasterDao.findAll();
		if(cashbackTypeMaster.size()>0) {
			
			cashbackTypeMaster.forEach(c -> {
				CashbackTypeMaster cashbackTypeMasterObj = new CashbackTypeMaster();
				cashbackTypeMasterObj.setCashbackType(c.getCashbackType());
				cashbackTypeMasterObj.setCreatedBy(c.getCreatedBy());
				cashbackTypeMasterObj.setCashbackDescr(c.getCashbackDescr());
				cashbackTypeMasterObj.setCreatedDate(c.getCreatedDate());
				cashbackTypeMasterObj.setGlAccountNumber(c.getGlAccountNumber());
				cashbackTypeMasterObj.setGlAccountType(c.getGlAccountType());
				cashbackTypeMasterListObj.add(cashbackTypeMasterObj);
			});
			processResponse.setCode("S0000");
			processResponse.setStatus("Scussed");
			processResponse.setMessage("Data Fetch Successfully");
			processResponse.setCashbackTypeMasterList(cashbackTypeMasterListObj);
			
		}else {
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("CashBack Type Data Not Found");
		}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - "+e.getMessage());
		}
		
		return processResponse;
	}

	@Override
	public ProcessResponse updateTypeCreation(CashbackTypeMaster cashbackTypeMaster) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
			
			if(cashbackTypeMaster != null && cashbackTypeMaster.getCashbackType() != null) {
				CashbackTypeMaster cashbackTypeMasterObj = cashbackTypeMasterDao.getCashbackType(cashbackTypeMaster);
				if(cashbackTypeMasterObj!= null) {
					
					int updateCashbackType = cashbackTypeMasterDao.updateCashbackType(cashbackTypeMaster);
					if(updateCashbackType > 0 ) {
						
						processResponse.setCode("S0000");
						processResponse.setStatus("Scussed");
						processResponse.setMessage("Cashback Data Type Update Successfully");
					}else {
						processResponse.setCode("S0000");
						processResponse.setStatus("Failed");
						processResponse.setMessage("Cashback Data Type Not Updated");
					}
					
					
				}else {
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("CashBack Type Data Not Found");
				}
			}
			
			}
			catch (Exception e) 
			{
				processResponse.setCode("E0000");
				processResponse.setStatus("Failed");
				processResponse.setMessage("Internal Server Error - "+e.getMessage());
			}
		return processResponse;
	}

	@Override
	public ProcessWebResponse getCashBackTypeSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = cashbackTypeMasterDao.getCashBackTypeSearchList(keyword,fromDate,toDate,pageno,offset);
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
