package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ProcessorTypeMasterDao;
import ams.cms.model.ProcessorTypeMaster;
import ams.cms.services.ProcessorTypeMasterService;


@Service
public class ProcessorTypeMasterServiceImpl implements ProcessorTypeMasterService
{
	@Autowired
	ProcessorTypeMasterDao  processorTypeMasterDao;

	@Override
	public ProcessorTypeMaster addProcessorTypeMaster(ProcessorTypeMaster processorTypeMaster) 
	{
		try 
		{
			processorTypeMaster.setCreatedDate(new Date());
		/*	if (processorTypeMaster.getBankCreditGlAccountNumber() !=null && processorTypeMaster.getBankCreditGlAccountNumber().trim().length() > 0)
			{
				processorTypeMaster.setBankCreditGlAccountNumber(processorTypeMaster.getBankCreditGlAccountNumber().split("-")[1]);
			}

			if (processorTypeMaster.getBankDebitGlAccountNumber() !=null && processorTypeMaster.getBankDebitGlAccountNumber().trim().length() > 0)
			{
				processorTypeMaster.setBankDebitGlAccountNumber(processorTypeMaster.getBankDebitGlAccountNumber().split("-")[1]);
			}
			
			 if (processorTypeMaster.getWalletDebitGlAccountNumber() !=null && processorTypeMaster.getWalletDebitGlAccountNumber().trim().length() > 0)
			{
				 processorTypeMaster.setWalletDebitGlAccountNumber(processorTypeMaster.getWalletDebitGlAccountNumber().split("-")[1]);
			}
				
			if (processorTypeMaster.getWalletCreditGlAccountNumber() !=null && processorTypeMaster.getWalletCreditGlAccountNumber().trim().length() > 0)
			{
				processorTypeMaster.setWalletCreditGlAccountNumber(processorTypeMaster.getWalletCreditGlAccountNumber().split("-")[1]);
			}	
			*/
			processorTypeMasterDao.save(processorTypeMaster);
			return processorTypeMaster;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	   return null;
	}

	@Override
	public List<ProcessorTypeMaster> getallProcessorTypedata(ProcessorTypeMaster processorTypeMaster) 
	{
		List<ProcessorTypeMaster> processorlistdata = processorTypeMasterDao.findAll();
		return  processorlistdata;
	}
	
}
	