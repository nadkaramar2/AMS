package ams.cms.services.impl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.MultiCurrencyFinancialYearMasterDao;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.MultiCurrencyFinancialYearMaster;
import ams.cms.services.AcTypeLrsTcsMasterService;
import ams.cms.services.AccountTypeMasterService;
import ams.cms.services.MultiCurrencyFinancialYearMasterService;
import ams.cms.utility.Utils;

@Service
public class MultiCurrencyFinancialYearMasterServiceImpl implements MultiCurrencyFinancialYearMasterService {
	
	@Autowired
	private MultiCurrencyFinancialYearMasterDao multiCurrencyFinancialYearMasterDao;
	
	
	
	@Autowired
	private AccountTypeMasterService accountTypeMasterService;
	
	@Autowired
	private AcTypeLrsTcsMasterService acTypeLrsTcsMasterService;
	

	@Override
	public MultiCurrencyFinancialYearMaster getFinancialYearNyAccountNumber(MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMaster) 
	{		
		return multiCurrencyFinancialYearMasterDao.getFinancialYearNyAccountNumber(multiCurrencyFinancialYearMaster);
	}

	@Override
	public void updatFinancialYearTable(MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMaster) 
	{
		multiCurrencyFinancialYearMasterDao.updatFinancialYearTable(multiCurrencyFinancialYearMaster);
	}

	@Override
	public MultiCurrencyFinancialYearMaster saveMultiCurrencyFinancialYearMaster(MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMaster)
	{
		multiCurrencyFinancialYearMaster.setCreatedDate(Utils.getCurrentSqlDate());
		multiCurrencyFinancialYearMasterDao.save(multiCurrencyFinancialYearMaster);
		return multiCurrencyFinancialYearMaster;
	}


	@Override
	public List<MultiCurrencyFinancialYearMaster> getListFinancialYearNyAccountNumberAndChannel(MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMasterObj)
	{
		return multiCurrencyFinancialYearMasterDao.getListFinancialYearNyAccountNumberAndChannel(multiCurrencyFinancialYearMasterObj);
	}

	@Override
	public void createMultiCurrencyFinancialYearMasterForAccount(AccountCreation accountCreation) 
	{
		try 
		{
		//get account Type Creation
		AccountTypeMaster accountTypeMaster = new AccountTypeMaster();
		accountTypeMaster.setStrAccountType(accountCreation.getStrAccountType());
		accountTypeMaster = accountTypeMasterService.getAccountTypeObject(accountTypeMaster);
	/*
		if(accountTypeMaster != null) 
		{
			if("Y".equalsIgnoreCase(accountTypeMaster.getStrIsMultiCurrencySupport())) 
			{		
			//For Each AccountTypeTcsLrs Create Finicial Year Master 
				String financialYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
				String nextYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR) + 1);
				
				
				AcTypeLrsTcsMaster acTypeLrsTcsMaster = new AcTypeLrsTcsMaster();
				acTypeLrsTcsMaster.setStrAccountType(accountCreation.getStrAccountType());
				List<AcTypeLrsTcsMaster> acTypeLrsTcsMastersList = acTypeLrsTcsMasterService.getAccountTypeTcsAndLrs(acTypeLrsTcsMaster);
				
				if(acTypeLrsTcsMastersList.size() > 0) {	
				    if("Y".equalsIgnoreCase(accountTypeMaster.getIsChannel())) {
				        for(AcTypeLrsTcsMaster i : acTypeLrsTcsMastersList) {
				            MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMaster = new MultiCurrencyFinancialYearMaster();
				            multiCurrencyFinancialYearMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				            multiCurrencyFinancialYearMaster.setAccountNumber(accountCreation.getStrAccountNumber());
				            multiCurrencyFinancialYearMaster.setAccountType(accountCreation.getStrAccountType());
				            multiCurrencyFinancialYearMaster.setCustId(accountCreation.getStrCustId());
				            multiCurrencyFinancialYearMaster.setChannelCode(i.getStrChannelCode());
				            multiCurrencyFinancialYearMaster.setAvailableLrsLimit(0);
				            multiCurrencyFinancialYearMaster.setTotalTcsOn(0);
				            multiCurrencyFinancialYearMaster.setTotalLrsConsumed(0);
				            multiCurrencyFinancialYearMaster.setTotalLoaded(0);
				            multiCurrencyFinancialYearMaster.setTotalExcessLoading(0);
				            multiCurrencyFinancialYearMaster.setLrsLimit(0);
				            multiCurrencyFinancialYearMaster.setCreatedDate(Utils.getCurrentSqlDate());
				            multiCurrencyFinancialYearMaster.setFinancialYear(String.valueOf(financialYear.substring(2)+"-"+nextYear.substring(2)));
				            multiCurrencyFinancialYearMasterDao.save(multiCurrencyFinancialYearMaster);
				        }
				    } else {
				        MultiCurrencyFinancialYearMaster multiCurrencyFinancialYearMaster = new MultiCurrencyFinancialYearMaster();
				        multiCurrencyFinancialYearMaster.setStrParticipantId(accountCreation.getStrParticipantID());
				        multiCurrencyFinancialYearMaster.setAccountNumber(accountCreation.getStrAccountNumber());
				        multiCurrencyFinancialYearMaster.setAccountType(accountCreation.getStrAccountType());
				        multiCurrencyFinancialYearMaster.setCustId(accountCreation.getStrCustId());
				        multiCurrencyFinancialYearMaster.setAvailableLrsLimit(0);
				        multiCurrencyFinancialYearMaster.setTotalTcsOn(0);
				        multiCurrencyFinancialYearMaster.setTotalLrsConsumed(0);
				        multiCurrencyFinancialYearMaster.setTotalLoaded(0);
				        multiCurrencyFinancialYearMaster.setTotalExcessLoading(0);
				        multiCurrencyFinancialYearMaster.setLrsLimit(0);
				        multiCurrencyFinancialYearMaster.setCreatedDate(Utils.getCurrentSqlDate());
				        multiCurrencyFinancialYearMaster.setFinancialYear(String.valueOf(financialYear.substring(2)+"-"+nextYear.substring(2)));
				        multiCurrencyFinancialYearMasterDao.save(multiCurrencyFinancialYearMaster);						
				    }			
				}
		    }
		  }	  */
		}
		catch (Exception e) 
		{
			e.printStackTrace();			
		}
   }

	
}
