package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import ams.cms.api.response.DashboardAccountTypeResponse;
import ams.cms.dao.AccountMasterDao;
import ams.cms.dao.AccountTypeMasterDao;
import ams.cms.model.AccountTypeMaster;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class AccountTypeMasterServiceImpl implements AccountTypeMasterService
{
	@Autowired
	AccountTypeMasterDao accountTypeMasterDao;
	
	@Autowired
	AccountMasterDao accountMasterDao;
	
	@Override
	public AccountTypeMaster saveAccountTypeMaster(AccountTypeMaster accountTypeMaster) throws Exception
	{
		accountTypeMasterDao.save(accountTypeMaster);
		return accountTypeMaster;
	}
	
	@Override
	public List<AccountTypeMaster> getAllAccountTypeMasterList() throws Exception
	{
		//Pageable pageable = PageRequest.of(page, size);
		return accountTypeMasterDao.findAll();
	}
	
	@Override
	public AccountTypeMaster getAccountTypeObject(AccountTypeMaster accountTypeMster) throws Exception
	{
		return accountTypeMasterDao.getAccountTypeObject(accountTypeMster);
	}
	
	@Override
	public List<AccountTypeMaster> getNonCreditAccounTypeObject(AccountTypeMaster accountTypeMster) 
	{
		return accountTypeMasterDao.getNonCreditAccounTypeObject(accountTypeMster);
	}
	
	@Override
	public int updateLastAccountNumber(AccountTypeMaster accountTypeMster) throws Exception {
		return accountTypeMasterDao.updateLastAccountNumber(accountTypeMster);
	}
	
	@Override
	public String getLastAccounNumberBasedOnAccountType(String accountType) throws Exception {
		return accountTypeMasterDao.getLastAccounNumberBasedOnAccountType(accountType);
	}
	
	@Override
	public List<AccountTypeMaster> getAccountTypeMastersByParticipantWise(AccountTypeMaster accountTypeMster) throws Exception {
		return accountTypeMasterDao.getAccountTypeMastersByParticipantWise(accountTypeMster);
	}
	
	@Override
	public boolean isCreditTypeAccount(AccountTypeMaster accountTypeMster) throws Exception 
	{
		try 
		{
			accountTypeMster = accountTypeMasterDao.getAccountTypeObject(accountTypeMster);
			if (accountTypeMster.getStrIsCreditType()!=null && accountTypeMster.getStrIsCreditType().trim().equalsIgnoreCase("Y")) 
			{
				return true;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	@Override
	public boolean isAccounTypeAlreadyExist(AccountTypeMaster accountTypeMster) throws Exception 
	{
		return accountTypeMasterDao.isAccounTypeAlreadyExist(accountTypeMster);
	}

	@Override
	public List<AccountTypeMaster> getYCreditAccounTypeObject(AccountTypeMaster accountTypeMaster) 
	{
		return accountTypeMasterDao.getYCreditAccounTypeObject(accountTypeMaster);
	}
	
	@Override
	public int updateIsRevolvingCreditFromMcc(AccountTypeMaster accountTypeMaster) {
		
		return accountTypeMasterDao.updateIsRevolvingCreditFromMcc(accountTypeMaster);
	}

	@Override
	public int updateIsRevolvingCredit(AccountTypeMaster accountTypeMaster) {
		
		return accountTypeMasterDao.updateIsRevolvingCredit(accountTypeMaster);
	}
	
	@Override
	public String getisRevolingCredit(String accountType) {
		return accountTypeMasterDao.getisRevolingCredit(accountType);
	}
	
	@Override
	public List<AccountTypeMaster> getCreditAccounTypeObject(AccountTypeMaster accountTypeMaster) 
	{
		return accountTypeMasterDao.getCreditAccounTypeObject(accountTypeMaster);
	}

	//created by ankit
	@Override
	public List<AccountTypeMaster> getAccountDescription(AccountTypeMaster accountTypeMaster) {
		return accountTypeMasterDao.getAccountDescription(accountTypeMaster);
	}
	//created by ankit
	//created by ankit on 18-04-2023
	@Override
	public List<AccountTypeMaster> getOnlyAccountStatus(AccountTypeMaster accountTypeMaster) {
		return accountTypeMasterDao.getOnlyAccountStatus(accountTypeMaster);
	}
	//created by ankit on 18-04-2023
	
	//created by ankit on 18-04-2023
	@Override
	public List<AccountTypeMaster> getGLAccontNoAndType(AccountTypeMaster accountTypeMaster) {
		return accountTypeMasterDao.getGLAccountNoAndType(accountTypeMaster);
	}
	//created by ankit on 18-04-2023
	
	
	@Override
	public AccountTypeMaster getGLAccTypeAccNoOnAccType(AccountTypeMaster accountTypeMaster) 
	{
		return accountTypeMasterDao.getGLAccTypeAccNoOnAccType(accountTypeMaster);
	}
	
	@Override
	public boolean isGLAccountTypeAlreadyExist(AccountTypeMaster accountTypeMaster) 
	{
		return accountTypeMasterDao.isGLAccountTypeAlreadyExist(accountTypeMaster);
	}

	@Override
	public List<AccountTypeMaster> getAccountTypeMasterDetailsBasedOnAccountType(AccountTypeMaster accountTypeMaster) 
	{
		return accountTypeMasterDao.getAccountTypeMasterDetailsBasedOnAccountType(accountTypeMaster);
	}

	@Override
	public int updateAccountTypeDetails(AccountTypeMaster accountTypeMaster)
	{
		return accountTypeMasterDao.updateAccountTypeDetails(accountTypeMaster);
	}
	
	@Override
	public void updateNubanSerialNumberByAccountType(AccountTypeMaster accountTypeMaster)
	{
		accountTypeMasterDao.updateNubanSerialNumberByAccountType(accountTypeMaster);
	}

	@Override
	public ResponseEntity<Object> getAccountTypePaginationData(long pageno, long rwcount) {
		return accountTypeMasterDao.getAccountTypePaginationDataRepo(pageno,rwcount);
		
	}

	@Override
	public List<AccountTypeMaster> getAccountTypeMastersByParticipantWisePaginationData(
			AccountTypeMaster accountTypeMaster, long pageno, long rwcount) {
		return accountTypeMasterDao.getAccountTypeMastersByParticipantWisePaginationData(accountTypeMaster,pageno,rwcount);
	}

	@Override
	public boolean isCreditAccounType(AccountTypeMaster accountTypeMster) throws Exception 
	{
		return accountTypeMasterDao.isCreditAccounType(accountTypeMster);
	}
	
	@Override
	public ProcessWebResponse getAccountTypeMastersByParticipantWisePaginationData(AccountTypeMaster accountTypeMaster, String pageno, String rwcount) 
	{
	   ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
	try
	{
		int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse = accountTypeMasterDao.getAccountTypeMastersByParticipantWisePaginationData(accountTypeMaster,pageno,offset);
		double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
        processWebResponse.setPageCount(pageCount);
     }
	 catch (Exception e) 
	{
		e.printStackTrace();
    }
	return processWebResponse;
	}
	
	@Override
	public ProcessWebResponse getAccountTypePaginationData(String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try 
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);	
			processWebResponse= accountTypeMasterDao.getAccountTypePaginationDataRepo(pageno,offset);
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
	
	@Override
	public ProcessWebResponse getAllAccountTypeCount(AccountTypeMaster accountTypeMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String strAccountType = accountTypeMaster.getStrAccountType();
			String fromDate = accountTypeMaster.getFromDate();
			String toDate = accountTypeMaster.getToDate();
			List<AccountTypeMaster> findAll = accountTypeMasterDao.findAll();
			List<DashboardAccountTypeResponse> dashboardAccountTypeResponseList = new ArrayList<>();
			if(strAccountType == null || strAccountType.trim().isEmpty())
			{
				for (AccountTypeMaster accountTypeMasterData : findAll) 
				{
					String currentAccountType = accountTypeMasterData.getStrAccountType();
					Map<String, Object> totalBalanceAndCountByAccountType = accountMasterDao.getTotalBalanceAndCountByAccountType(currentAccountType,fromDate,toDate);
					DashboardAccountTypeResponse dashboardAccountTypeResponse = new DashboardAccountTypeResponse();
					dashboardAccountTypeResponse.setAccountType(currentAccountType);
					dashboardAccountTypeResponse.setAccountTypeData(totalBalanceAndCountByAccountType);
					processWebResponse.setCount(String.valueOf(findAll.size()));
					dashboardAccountTypeResponseList.add(dashboardAccountTypeResponse);
					processWebResponse.setMessage("All Account Types Data");
					processWebResponse.setCode("S0000");
					processWebResponse.setStatus("Success");
				}
			}
			else
			{
				Map<String, Object> totalBalanceAndCountByAccountType = accountMasterDao.getTotalBalanceAndCountByAccountTypeOnDate(strAccountType, fromDate, toDate);
				DashboardAccountTypeResponse dashboardAccountTypeResponse = new DashboardAccountTypeResponse();
				dashboardAccountTypeResponse.setAccountType(strAccountType);
				dashboardAccountTypeResponse.setAccountTypeData(totalBalanceAndCountByAccountType);
				dashboardAccountTypeResponseList.add(dashboardAccountTypeResponse);
				
				processWebResponse.setMessage("Account Types Data");
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
			}
			processWebResponse.setDashboardAccountTypeResponseList(dashboardAccountTypeResponseList);
		}
		catch(Exception e)
		{
			e.printStackTrace();
			processWebResponse.setMessage("Internal Server Error!");
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Error");
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse getAccountTypeTransactionCount(AccountTypeMaster accountTypeMaster)
	{
		String strAccountType = accountTypeMaster.getStrAccountType();
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		if(strAccountType == null || strAccountType.trim().isEmpty())
		{
			Map<String, Object> accountTypeTransactionCount = accountMasterDao.getAccountTypeTransactionCount();
			processWebResponse.setMap(accountTypeTransactionCount);
		}
		else 
		{
			Map<String, Object> accountTypeTransactionCount = accountMasterDao.getAccountTypeTransactionCount();
			processWebResponse.setMap(accountTypeTransactionCount);	
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse getAccountTypeSearchList(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = accountTypeMasterDao.getAccountTypeSearchList(keyword,pageno,offset);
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
