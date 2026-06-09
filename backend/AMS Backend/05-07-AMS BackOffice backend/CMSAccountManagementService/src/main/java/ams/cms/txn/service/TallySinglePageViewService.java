package ams.cms.txn.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.response.AccountStatementObj;
import ams.cms.api.response.CreditIns;
import ams.cms.api.response.DebitIns;
import ams.cms.api.response.TallyAccountStatementDTO;
import ams.cms.api.response.TallyGLAccountStatementDTO;
import ams.cms.api.response.TallySinglePageResponse;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.constants.TransactionType.TallyTables;
import ams.cms.model.APIDataRecord;
import ams.cms.model.AccountTranMaster;
import ams.cms.services.APIDataRecordService;
import ams.cms.services.TransactionTallyService;
import ams.cms.utility.Utils;

@Service
public class TallySinglePageViewService 
{
	
	@Autowired
	private TransactionTallyService transactionTallyService;
	
	@Autowired
	private APIDataRecordService apiDataRecordService;
	

	public TallySinglePageResponse getSinglePageView(APIDataRecord apiDataRecord)
	{	
		//ProcessWebResponse processWebResponse = new ProcessWebResponse();
		TallySinglePageResponse tallySinglePageResponse = new TallySinglePageResponse();
		try
		{
		if(apiDataRecord != null && apiDataRecord.getTranId() != null && apiDataRecord.getTranId().trim().length() > 0)
		{  
			APIDataRecord apiDataRecordIns = apiDataRecordService.getAPIDataRecordBasedOnParam(apiDataRecord);
			if(apiDataRecordIns != null && apiDataRecordIns.getId() > 0)
			{
				APIDataRecord apiDataRecordRes = getAPIDataRecordInstance(apiDataRecordIns);
				List<TransactionTallyDTO> viewApiRecordTxnId = transactionTallyService.getTxnIdByApiRecord(apiDataRecordIns);
				if(viewApiRecordTxnId == null || viewApiRecordTxnId.isEmpty() || apiDataRecordIns != null ) 
				{
					tallySinglePageResponse.setCode("S0000");
					tallySinglePageResponse.setStatus("Sucess");
					tallySinglePageResponse.setMessage("Sucessfully Fetched Data.");
					  
					  AccountStatementObj accountStatementObj = new AccountStatementObj();
					  ArrayList<TallyAccountStatementDTO> accountStatement = new ArrayList<TallyAccountStatementDTO>();
					  ArrayList<DebitIns> debitArr = new ArrayList<DebitIns>();
					  ArrayList<CreditIns> creditArr = new ArrayList<CreditIns>();
					  List<TransactionTallyDTO> accountStatementIns = viewApiRecordTxnId.stream().distinct().filter(i ->i.getTableName().equalsIgnoreCase(TallyTables.AST.getTallyTable()) ).collect(Collectors.toList());
					  for(TransactionTallyDTO accStmt : accountStatementIns)
					  {
						 if(accStmt.getTxnMode() != null && "DEBIT".equalsIgnoreCase(accStmt.getTxnMode().trim()))
						 {
							 DebitIns debitIns = new DebitIns();
							 debitIns.setAccountNumber(accStmt.getAccountNumber());
							 debitIns.setTranAmount(accStmt.getTxnAmount());
							 
							 debitArr.add(debitIns);
						 }
						 else
						 {
							 CreditIns creditIns = new CreditIns();
							 creditIns.setAccountNumber(accStmt.getAccountNumber());
							 creditIns.setTranAmount(accStmt.getTxnAmount());
							 
							 creditArr.add(creditIns);
						 }
					  }
					  TallyAccountStatementDTO tallyAcctStatement = new TallyAccountStatementDTO();
					  tallyAcctStatement.setDebitArr(debitArr);
					  tallyAcctStatement.setCreditArr(creditArr);
					  
					  accountStatement.add(tallyAcctStatement);
					  accountStatementObj.setAccountStatement(accountStatement);
					  
					  ArrayList<DebitIns> gdebitArr = new ArrayList<DebitIns>();
					  ArrayList<CreditIns> gcreditArr = new ArrayList<CreditIns>();
					  
					  
					  ArrayList<TallyGLAccountStatementDTO> glaccountStatement = new ArrayList<TallyGLAccountStatementDTO>();
					  List<TransactionTallyDTO> glaccountStatementIns = viewApiRecordTxnId.stream().distinct().filter(i -> i.getTableName().equalsIgnoreCase(TallyTables.GAST.getTallyTable() )).collect(Collectors.toList());
					  for(TransactionTallyDTO glaccStmt : glaccountStatementIns)
					  {
						 if(glaccStmt.getTxnMode() != null && "DEBIT".equalsIgnoreCase(glaccStmt.getTxnMode().trim()))
						 {
							 DebitIns debitIns = new DebitIns();
							 debitIns.setAccountNumber(glaccStmt.getAccountNumber());
							 debitIns.setTranAmount(glaccStmt.getTxnAmount());
							 
							 gdebitArr.add(debitIns);
							 
						 }
						 else
						 {
							 CreditIns creditIns = new CreditIns();
							 creditIns.setAccountNumber(glaccStmt.getAccountNumber());
							 creditIns.setTranAmount(glaccStmt.getTxnAmount());
							 
							 gcreditArr.add(creditIns);
						 }
					  }
					  TallyGLAccountStatementDTO tallyGlAccountStat = new TallyGLAccountStatementDTO();
					  tallyGlAccountStat.setDebitArr(gdebitArr);
					  tallyGlAccountStat.setCreditArr(gcreditArr);
					  
					  glaccountStatement.add(tallyGlAccountStat);
					  accountStatementObj.setGlAccountStatement(glaccountStatement);
					  
					  ArrayList<AccountTranMaster> accountTranMaster = new ArrayList<AccountTranMaster>();
					  List<TransactionTallyDTO> tranAccountIns = viewApiRecordTxnId.stream().distinct().filter(i ->i.getTableName().equalsIgnoreCase(TallyTables.ATM.getTallyTable()) ).collect(Collectors.toList());
					  for(TransactionTallyDTO tranAcct : tranAccountIns)
					  {
						  AccountTranMaster accountTranMasterIns = new AccountTranMaster();
						  if(tranAcct.getAccountNumber()!= null)
						  {
							  String fromAccountNo = tranAcct.getAccountNumber().split(":")[0];
							  String toAccountNo = tranAcct.getAccountNumber().split(":")[1];
							  
							  accountTranMasterIns.setStrFrom_account_number(fromAccountNo);
							  accountTranMasterIns.setStrTo_account_number(toAccountNo);
							  
							  BigDecimal txnAmount = tranAcct.getTxnAmount();
							  accountTranMasterIns.setStrTransaction_amount(txnAmount);	 
						  }
						  accountTranMaster.add(accountTranMasterIns);  
					  }
					  tallySinglePageResponse.setApiDataRecord(apiDataRecordRes);
					  tallySinglePageResponse.setAccountStatementObj(accountStatementObj);
					  tallySinglePageResponse.setAccountTranMaster(accountTranMaster);
				}
				else
				{
					tallySinglePageResponse.setCode("E0000");
					tallySinglePageResponse.setStatus("Failed");
					tallySinglePageResponse.setMessage("Data Not Found !");		  
				}
			}
			else
			{
				tallySinglePageResponse.setCode("E0000");
				tallySinglePageResponse.setStatus("Failed");
				tallySinglePageResponse.setMessage("Data Not Found In ApiDataRecord !!");	
			}
		}
		else
		{
			tallySinglePageResponse.setCode("E0000");
			tallySinglePageResponse.setStatus("Failed");
			tallySinglePageResponse.setMessage("TranId Not Found In Request !!");	
		}
	}
	catch(Exception e)
	{
		e.printStackTrace();
		tallySinglePageResponse.setCode("E0000");
		tallySinglePageResponse.setStatus("Failed");
		tallySinglePageResponse.setMessage("Internal Server Error !");
	}
	return tallySinglePageResponse;
}
	
	private APIDataRecord getAPIDataRecordInstance(APIDataRecord apiDataRecord)
	{
		APIDataRecord apiDataRecordRes = new APIDataRecord();
		try
		{
			Date txnDateStr = apiDataRecord.getDate();
			Date txnTimeStr = apiDataRecord.getDate();
			String txnDate = Utils.simpleDateFormatter.format(txnDateStr);
			String txnTime = Utils.simpleTimeFormatter.format(txnTimeStr);
			
			apiDataRecordRes.setTxnDate(txnDate);
			apiDataRecordRes.setTxnTime(txnTime);
			
			apiDataRecordRes.setTranId(apiDataRecord.getTranId());
			apiDataRecordRes.setMontraTranId(apiDataRecord.getMontraTranId());
			apiDataRecordRes.setTranCode(apiDataRecord.getTranCode());
			apiDataRecordRes.setSenderAccount(apiDataRecord.getSenderAccount());
			apiDataRecordRes.setRecipientAccount(apiDataRecord.getRecipientAccount());
			apiDataRecordRes.setTranAmount(apiDataRecord.getTranAmount());
			apiDataRecordRes.setFeeAmount(apiDataRecord.getFeeAmount());
			apiDataRecordRes.setVatAmount(apiDataRecord.getVatAmount());
			apiDataRecordRes.setLevyAmount(apiDataRecord.getLevyAmount());
			apiDataRecordRes.setMscFeeAmount(apiDataRecord.getMscFeeAmount());
			apiDataRecordRes.setMscVatAmount(apiDataRecord.getMscVatAmount());
			apiDataRecordRes.setConvenienceFeeAmount(apiDataRecord.getConvenienceFeeAmount());
			apiDataRecordRes.setConvenienceVatAmount(apiDataRecord.getConvenienceVatAmount());
			apiDataRecordRes.setTotalAmount(apiDataRecord.getTotalAmount());
			apiDataRecordRes.setTransferInAmount(apiDataRecord.getTransferInAmount());
			apiDataRecordRes.setTransferOutAmount(apiDataRecord.getTransferOutAmount());
			apiDataRecordRes.setIsTwoLegTxn(apiDataRecord.getIsTwoLegTxn());
			apiDataRecordRes.setAgentParkedAmount(apiDataRecord.getAgentParkedAmount());
			
			apiDataRecordRes.setStatus(apiDataRecord.getStatus());
			apiDataRecordRes.setTranRespCode(apiDataRecord.getTranRespCode());

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return apiDataRecordRes;
	}
}
