package ams.cms.api.service;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.controller.SignUpController;
import ams.cms.api.dao.TillManagerDao;
import ams.cms.api.model.TillManager;
import ams.cms.api.utitlity.Utils;
import ams.cms.logger.AMSLogger;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;


@Service
public class TillManagerServiceImpl implements TillManagerService
{
	
	@Autowired
	TillManagerDao tillManagerDao;
	
	private AMSLogger amsLogger = AMSLogger.getInstance(SignUpController.class);

	@Override
	public TillManager addTillManager(TillManager tillManager) {
		tillManager.setStrCreatedDate(new Date());
		tillManager.setStrTillMangrAccCreationDate(new Date());
		tillManagerDao.save(tillManager);
		return tillManager;
	}

	@Override
	public TillManager getAccountInformation(TillManager tillManager) {
		tillManager = tillManagerDao.getAccountInformation(tillManager);
		return tillManager;
	}

	@Override
	public ProcessResponse createTillManagerData(TillManager tillManager) {
		ProcessResponse processResponse = new ProcessResponse();
		processResponse.setCode("S000");
		try
		{
			if(tillManager.getPersonalInfo() != null) {
			tillManager.setStrTitle(tillManager.getPersonalInfo().getStrTitle());
			tillManager.setStrFirstName(tillManager.getPersonalInfo().getStrFirstName());
			tillManager.setStrMiddleName(tillManager.getPersonalInfo().getStrMiddleName());
			tillManager.setStrLastName(tillManager.getPersonalInfo().getStrLastName());
			tillManager.setStrDob(tillManager.getPersonalInfo().getStrDob());
			tillManager.setStrGender(tillManager.getPersonalInfo().getStrGender());
			tillManager.setStrEmail(tillManager.getPersonalInfo().getStrEmail());
			tillManager.setStrMobileNo(tillManager.getPersonalInfo().getStrMobileNo());
			tillManager.setStrAddress1(tillManager.getPersonalInfo().getStrAddress1());
			tillManager.setStrAddress2(tillManager.getPersonalInfo().getStrAddress3());
			tillManager.setStrAddress3(tillManager.getPersonalInfo().getStrAddress3());
			tillManager.setStrPincode(tillManager.getPersonalInfo().getStrPincode());
			tillManager.setStrCity(tillManager.getPersonalInfo().getStrCity());
			tillManager.setStrState(tillManager.getPersonalInfo().getStrState());
			tillManager.setStrCountry(tillManager.getPersonalInfo().getStrCountry());
			tillManager.setStrPhoneNo(tillManager.getPersonalInfo().getStrPhoneNo());
			}
			addTillManager(tillManager);
			
		}
		catch(Exception e)
		{
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - " + e.getMessage());
			amsLogger.writeExceptionLog("Exception occured::" + ExceptionUtils.getStackTrace(e));
		}
		return processResponse;
	}

	@Override
	public List<TillManager> getTillManagerList(TillManager tillManager) 
	{
		return tillManagerDao.getTillManagerList(tillManager);
	}

	@Override
	public ProcessWebResponse getTillManagersData(TillManager tillManager, String pageNo, String rowCount)
	{
		// TODO Auto-generated method stub
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try 
		{
			int offset = Utils.getOffsetValue(pageNo,rowCount);
			processWebResponse = tillManagerDao.getTillManagersData(tillManager, pageNo, offset);
					//getAccountsInfoData(accountsInfoMaster, pageNo, offset);
			
			double pageNoVal = Double.parseDouble(pageNo);
			double pageCount = processWebResponse.getTotalElementsSize() / pageNoVal;
			if(String.valueOf(pageCount).lastIndexOf(".") > 0)
			{
				String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
				pageCount = Double.parseDouble(pageCnt)+1;
			}
	        processWebResponse.setPageCount(pageCount);
			return processWebResponse;
	    }
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse getTillManagerSerch(String keyword, String fromDate, String toDate, String pageno,String rwcount)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = tillManagerDao.getTillManagerSerch(keyword,fromDate,toDate,pageno,offset);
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
