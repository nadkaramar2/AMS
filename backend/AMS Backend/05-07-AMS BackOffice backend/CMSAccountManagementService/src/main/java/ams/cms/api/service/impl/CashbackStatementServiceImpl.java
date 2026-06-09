package ams.cms.api.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.CashbackStatementDao;
import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.CashbackAccountStatementObject;
import ams.cms.api.model.CashbackAccountStatementResponse;
import ams.cms.api.service.CashbackStatementService;
import ams.cms.dao.AccountMasterDao;
import ams.cms.model.AccountCreation;
import ams.cms.utility.Utils;

@Service
public class CashbackStatementServiceImpl implements CashbackStatementService {
	
	@Autowired
	private CashbackStatementDao cashbackStatementDao;
	
	@Autowired
	private AccountMasterDao accountMasterDao;

	
	@Override
	public CashbackAccountStatementResponse getCashbackStatement(CashbackAccountStatement cashbackAccountStatement) {
		CashbackAccountStatementResponse processResponse = new CashbackAccountStatementResponse();
		try {
		if(cashbackAccountStatement.getFromDate() !=null && cashbackAccountStatement.getToDate() != null ) 
		{
			String totalcashback = null;
			if(cashbackAccountStatement.getStrAccountNumber() !=null)
			{	
				AccountCreation accountCreation = new AccountCreation();
				accountCreation.setStrAccountNumber(cashbackAccountStatement.getStrAccountNumber());
				accountCreation.setStrCustId(cashbackAccountStatement.getCustId());
				AccountCreation accountMasterObj = accountMasterDao.getAccountInformation(accountCreation);
				if(accountMasterObj != null) 
				{	
				
				List<CashbackAccountStatementObject> cashbackAccountStatementObjects = new ArrayList<>();
				
				int offset = 0;
				if (cashbackAccountStatement.getPageSize()!= null && cashbackAccountStatement.getPageSize().trim().length() > 0) 
				{
					if (cashbackAccountStatement.getPageNumber() != null && cashbackAccountStatement.getPageNumber().trim().length() > 0)
					{
						offset = getOffsetValue(cashbackAccountStatement.getPageSize(), cashbackAccountStatement.getPageNumber());
					}
				}
				
				List<CashbackAccountStatement> cashbackAccountStatementObj = cashbackStatementDao.getCashbackStatement(cashbackAccountStatement,offset);
				if(cashbackAccountStatementObj.size()>0) {
					String totalcount = cashbackAccountStatementObj.get(0).getTotalCount();
					 totalcashback = cashbackAccountStatementObj.get(0).getTotalFinalcashback(); 
					cashbackAccountStatementObj.forEach(cashbackObj-> 
					{
						
						CashbackAccountStatementObject  cashbackAccountStatementObject = new CashbackAccountStatementObject();
						cashbackAccountStatementObject.setTxnMode(cashbackObj.getStrTransactionMode());
						cashbackAccountStatementObject.setTransactionType(cashbackObj.getStrTransactionType());
						cashbackAccountStatementObject.setTransactionStatus("SUCCESS");
						cashbackAccountStatementObject.setTxnId(cashbackObj.getStrTransactionID());
						cashbackAccountStatementObject.setCashbackAmount(Utils.bigDecimalToString(cashbackObj.getCashback()));
						cashbackAccountStatementObject.setTransactionDate(Utils.simpleDateTimeFormat.format(cashbackObj.getTransactionDate()));
						cashbackAccountStatementObject.setEntityInfo(cashbackObj.getEntityInfo());
						cashbackAccountStatementObjects.add(cashbackAccountStatementObject);
					});
					
					processResponse.setCode("S0000");
					processResponse.setSuccess(true);
					processResponse.setMessage("Successfully Retrieved Information.");
					processResponse.setTransactionCount(totalcount);
					processResponse.setTotalAvailableCashbackAmount(totalcashback);
					processResponse.setTransactions(cashbackAccountStatementObjects);
				}else
				{
					processResponse.setCode("E0000");
					processResponse.setSuccess(false);
					processResponse.setMessage("No Data Found");
				}
				}
				else
				{
					processResponse.setCode("E0000");
					processResponse.setSuccess(false);
					processResponse.setMessage("Account Not Found !");
				}
			}
			else
			{
				processResponse.setCode("E0000");
				processResponse.setSuccess(false);
				processResponse.setMessage("Account Number not found in request !");
			}
		}else 
		{
			processResponse.setCode("E0000");
			processResponse.setSuccess(false);
			processResponse.setMessage("From Date Or To Date not found in request !");
		}
		}
		catch (Exception e) 
		{
			processResponse.setCode("E0000");
			processResponse.setSuccess(false);
			processResponse.setMessage("Internal Server Error - "+e.getMessage());
			
		}
		
		return processResponse;
	}
	
	public static int getOffsetValue(String pageSize, String pageNumber)
	{
	int offset = 0;
	try 
	{
		int recordPerSize = Integer.parseInt(pageSize);
		int pageNo = Integer.parseInt(pageNumber);
		
		offset = (pageNo - 1) * recordPerSize;
	}
	catch (Exception e) {
		}
	return offset;
}

}


