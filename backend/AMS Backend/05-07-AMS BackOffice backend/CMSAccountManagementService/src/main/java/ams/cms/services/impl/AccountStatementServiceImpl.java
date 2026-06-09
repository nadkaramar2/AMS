package ams.cms.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.model.AccountStatementResponse;
import ams.cms.api.model.AccountStatementSortResponse;
import ams.cms.api.model.AccountTranscationResponse;
import ams.cms.dao.AccountStatementDao;
import ams.cms.model.AccountStatement;
import ams.cms.services.AccountStatementService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class AccountStatementServiceImpl implements AccountStatementService
{
	@Autowired
	AccountStatementDao accountStatementDao; 

	@Override
	public AccountStatement addAccountTransactionData(AccountStatement accountStatement) throws Exception 
	{
		accountStatement.setTransactionDate(new Date());
		accountStatementDao.save(accountStatement);
		return accountStatement;
	}
	
	@Override
	public List<AccountStatement> getAccountStatementBasedonParameter(AccountStatement accountStatement) throws Exception 
	{
		return accountStatementDao.getAccountStatementBasedonParameter(accountStatement);
	}
	
	@Override
	public List<AccountStatementResponse> getAccountStatementlist(AccountStatement accountStatement) throws Exception
	{
		List<AccountStatement> accountStatementlist=accountStatementDao.getAccountStatementBasedonParameter(accountStatement);
		
		List<AccountStatementResponse> accountStatementResponses=new ArrayList<>();
		
		for(int i=0;i<accountStatementlist.size();i++)
		{
			AccountStatement accountStatmentData =accountStatementlist.get(i);
			
			AccountStatementResponse mapAccountStatementToAccountStatementResponse= mapAccountStatementToAccountStatementResponse(accountStatmentData);
			accountStatementResponses.add(mapAccountStatementToAccountStatementResponse);
		}
	    return accountStatementResponses;
	}
	
	private AccountStatementResponse mapAccountStatementToAccountStatementResponse(AccountStatement accountStatmentData) 
	{
	     
		AccountStatementResponse accountStatementResponse=new AccountStatementResponse();
		accountStatementResponse.setStrParticipantId(accountStatmentData.getStrParticipantId());
		accountStatementResponse.setStrAccountNumber(accountStatmentData.getStrAccountNumber());
		accountStatementResponse.setStrAccountType(accountStatmentData.getStrAccountType());
		accountStatementResponse.setStrClosingBalance(accountStatmentData.getStrClosingBalance().toPlainString());
		accountStatementResponse.setStrTransactionAmount(accountStatmentData.getStrTransactionAmount().toPlainString());
		accountStatementResponse.setStrTransactionID(accountStatmentData.getStrTransactionID());
		accountStatementResponse.setStrTransactionType(accountStatmentData.getStrTransactionType());
		accountStatementResponse.setStrTransactionMode(accountStatmentData.getStrTranMode());
		accountStatementResponse.setStrTransactionDate(accountStatmentData.getStrTransactionDate());
	
		
		return accountStatementResponse;
	}

	@Override
	public List<AccountStatementSortResponse> updateAccountStatementlist(AccountStatement accountStatement) throws Exception 
	{
      List<AccountStatement> accountUpdatelist=accountStatementDao.updateAccountStatementlist(accountStatement);
		
		List<AccountStatementSortResponse> accountStatementSortResponse =new ArrayList<>();
		
		for (int i = 0; i < accountUpdatelist.size(); i++) 
		{
			AccountStatement accountStatementSortData=accountUpdatelist.get(i);
			
			AccountStatementSortResponse mapAccountUpateToAccountStatementSortResponse=mapAccountUpateToAccountStatementSortResponse(accountStatementSortData);
			accountStatementSortResponse.add(mapAccountUpateToAccountStatementSortResponse);
		
		}	
		return accountStatementSortResponse;				  
	}
	
	private AccountStatementSortResponse mapAccountUpateToAccountStatementSortResponse(AccountStatement accountStatementSortData) {
	     
		AccountStatementSortResponse accountStatementSortResponse=new AccountStatementSortResponse();
		accountStatementSortResponse.setStrParticipantId(accountStatementSortData.getStrParticipantId());
		accountStatementSortResponse.setStrAccountNumber(accountStatementSortData.getStrAccountNumber());
		accountStatementSortResponse.setStrAccountType(accountStatementSortData.getStrAccountType());
		accountStatementSortResponse.setStrClosingBalance(accountStatementSortData.getStrClosingBalance().toPlainString());
		accountStatementSortResponse.setStrTransactionAmount(accountStatementSortData.getStrTransactionAmount().toPlainString());
		accountStatementSortResponse.setStrTransactionID(accountStatementSortData.getStrTransactionID());
		accountStatementSortResponse.setStrTransactionType(accountStatementSortData.getStrTransactionType());
		accountStatementSortResponse.setStrTransactionMode(accountStatementSortData.getStrTranMode());
		accountStatementSortResponse.setStrTransactionDate(accountStatementSortData.getStrTransactionDate());
		
		return accountStatementSortResponse;
	}

	@Override
	public List<AccountStatement> getAccountStatements(AccountStatement accountStatement) throws Exception {
		return accountStatementDao.getAccountStatements(accountStatement);
	}

	@Override
	public List<AccountStatement> getAccountStatementByDate(AccountStatement accountStatement) throws Exception {
		return accountStatementDao.getAccountStatementByDate(accountStatement);
	}

	@Override
	public AccountStatement saveSenderAccountstAccountStatement(AccountStatement accountStatement) throws Exception {
		accountStatement.setTransactionDate(new Date());
		accountStatementDao.save(accountStatement);
		return accountStatement;
	}

	@Override
	public AccountStatement saveRecipientAccountStatement(AccountStatement accountStatement) throws Exception {
		accountStatement.setTransactionDate(new Date());
		accountStatementDao.save(accountStatement);
		return accountStatement;
	}	
	
	@Override
	public List<AccountTranscationResponse> getLastFiveAccountTxn(AccountStatement accountStatement) 
	{
		List<AccountStatement> accountTransactionlist = accountStatementDao.getLastFiveAccountTxn(accountStatement);
		return getAccountTransactionResponseList(accountTransactionlist);
	}

	@Override
	public List<AccountTranscationResponse> getAccountTranscation(AccountStatement accountStatement) 
	{
		List<AccountStatement> accountTransactionlist = accountStatementDao.getAccountTranscation(accountStatement);
		return getAccountTransactionResponseList(accountTransactionlist);
	}
	
	private List<AccountTranscationResponse> getAccountTransactionResponseList(List<AccountStatement> accountTransactionlist)
	{
		List<AccountTranscationResponse> accountTransactionResponseList = new ArrayList<AccountTranscationResponse>();
		try 
		  {  
			if (accountTransactionlist!=null && accountTransactionlist.size() > 0) 
			{
			    for(int i=0;i<accountTransactionlist.size();i++)
			    {
				AccountStatement accountStatmentInfo =accountTransactionlist.get(i);
				
				AccountTranscationResponse mapAccountTransactionToAccountTranscationResponse= mapAccountTransactionToAccountTranscationResponse(accountStatmentInfo);
				accountTransactionResponseList.add(mapAccountTransactionToAccountTranscationResponse);
			 }
			  return accountTransactionResponseList;
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return accountTransactionResponseList;
	}
			

	private AccountTranscationResponse mapAccountTransactionToAccountTranscationResponse(AccountStatement accountStatmentInfo) 
	{
		AccountTranscationResponse accountTranscationResponse=new AccountTranscationResponse();
		accountTranscationResponse.setStrAccountType(accountStatmentInfo.getStrAccountType());
		accountTranscationResponse.setStrClosingBalance(accountStatmentInfo.getStrClosingBalance().toPlainString());
		accountTranscationResponse.setStrTransactionAmount(accountStatmentInfo.getTransactionAmount());
		accountTranscationResponse.setStrTransactionID(accountStatmentInfo.getStrTransactionID());
		accountTranscationResponse.setStrTransactionType(accountStatmentInfo.getStrTransactionType());
		accountTranscationResponse.setStrTransactionMode(accountStatmentInfo.getStrTranMode());
		accountTranscationResponse.setStrTransactionDate(accountStatmentInfo.getStrTransactionDate());
	
	
		return accountTranscationResponse;
	}
	
	@Override
	public AccountStatement addAccountStatementData(AccountStatement accountStatement) 
	{
		accountStatement.setTransactionDate(new Date());
		accountStatementDao.save(accountStatement);
		return accountStatement;

	}
	
	@Override
	public AccountStatement addAccountStatement(AccountStatement accountStatement) throws Exception 
	{
		accountStatementDao.save(accountStatement);
		return accountStatement;
	}

	@Override
	public int[] batchEntryOfAccountStatementMaster(List<AccountStatement> accountStatements) throws Exception 
	{
		return accountStatementDao.batchEntryOfAccountStatementMaster(accountStatements);
	}

	@Override
	public ProcessWebResponse getAccountStatementPaginationData(AccountStatement accountStatement, String pageno ,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try {
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = accountStatementDao.getAccountStatementPaginationData(accountStatement,pageno,offset);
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
	

	//added by ankit for dashboard
	@Override
	public ProcessWebResponse getTotalTxnCountAndAmount(AccountStatement accountStatement)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try
		{
			Map<String, Object> totalTxnCountAndAmount = accountStatementDao.getTotalTxnCountAndAmount(accountStatement);
			Integer txnCount = (Integer) totalTxnCountAndAmount.get("totalTxnCount");
			processWebResponse.setData(totalTxnCountAndAmount);
			processWebResponse.setCount(txnCount.toString());
			if(txnCount > 0)
			{
				processWebResponse.setMessage("All Transaction Count and Balance");
				processWebResponse.setStatus("Status");
				processWebResponse.setCode("S0000");
			}
			else
			{
				processWebResponse.setMessage("All Transaction Count and Balance");
				processWebResponse.setStatus("Error");
				processWebResponse.setCode("E0000");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			processWebResponse.setMessage("Internal Server Error");
			processWebResponse.setStatus("Error");
			processWebResponse.setCode("E0000");
		}
		return processWebResponse;
	}
	//added by ankit for dashboard

   	@Override
   	public ProcessWebResponse getAccountStatementSearchList(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
   	{
      ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = accountStatementDao.getAccountStatementSearchList(keyword,fromDate,toDate,pageno,offset);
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

	@Override
	public ProcessWebResponse serchByCashBackAccountStatement(String keyword, String fromDate, String toDate,String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = accountStatementDao.serchByCashBackAccountStatement(keyword,fromDate,toDate,pageno , offset);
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

	@Override
	public ProcessWebResponse serchByRewardAccountStatement(String keyword , String pageNo , String rowCount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageNo,rowCount);
			processWebResponse = accountStatementDao.serchByRewardAccountStatement(keyword , pageNo , offset);
			double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageNo);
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
