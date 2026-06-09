package ams.cms.api.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;

import ams.cms.api.request.DashboardRequest;
import ams.cms.api.response.DashboardInternalDTO;
import ams.cms.api.response.DashboardResponse;
import ams.cms.api.response.DashboardTallyResponse;
import ams.cms.api.response.DashboardTransactionTypeResponse;
import ams.cms.api.service.DashboardService;
import ams.cms.constants.TallyStatus;
import ams.cms.dao.APIDataRecordDao;
import ams.cms.dao.AccountStatementDao;
import ams.cms.dao.AccountTranMasterDao;
import ams.cms.dao.GLAccountStatementDao;
import ams.cms.dao.TransactionTypeDao;

@Service
public class DashboardServiceImpl implements DashboardService
{
	
	@Autowired
	GLAccountStatementDao glAccountStatementDao;
	
	@Autowired
	AccountStatementDao accountStatementDao;
	
	@Autowired
	AccountTranMasterDao accountTranMasterDao;
	
	@Autowired
	TransactionTypeDao transactionTypeDao;

	@Autowired
	APIDataRecordDao apiDataRecordDao;
	
	@Override
	public DashboardResponse getTransactionDashboardData(DashboardRequest dashboardRequest)
	{
		
		DashboardResponse dashboardResponse = new DashboardResponse();
		try
		{
		DashboardInternalDTO successAndDeclinedTransactionCountByDate = accountTranMasterDao.getSuccessAndDeclinedTransactionCountByDate(dashboardRequest);
		Long totalSuccessTxnCount = successAndDeclinedTransactionCountByDate.getTotalSuccessTxnCount();
		
		DashboardInternalDTO creditDebitAmountAndCountByDate = accountStatementDao.getCreditDebitAmountAndCountByDate(dashboardRequest);	
		
		BigDecimal totalAccountCreditTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnAmount();
		Long totalAccountCreditTxnCount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnCount();
		BigDecimal totalAccountDebitTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnAmount();
		Long totalAccountDebitTxnCount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnCount();
		
		DashboardInternalDTO creditDebitGLAmountAndCountByDate = glAccountStatementDao.getCreditDebitGLAmountAndCountByDate(dashboardRequest);
		
		BigDecimal totalGLCreditTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnAmount();
		Long totalGLCreditTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnCount();
		BigDecimal totalGLDebitTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnAmount();
		Long totalGLDebitTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnCount();
		
		BigDecimal totalCreditTxnAmount = totalAccountCreditTxnAmount.add(totalGLCreditTxnAmount);
		Long totalCreditTxnCount = totalAccountCreditTxnCount + totalGLCreditTxnCount;
		BigDecimal totalDebitTxnAmount = totalAccountDebitTxnAmount.add(totalGLDebitTxnAmount);
		Long totalDebitTxnCount = totalAccountDebitTxnCount + totalGLDebitTxnCount; 
		
		DashboardInternalDTO linkedGLCreditDebitGLAmountAndCountByDate = glAccountStatementDao.getLinkedGLCreditDebitGLAmountAndCountByDate(dashboardRequest);
		
		dashboardResponse.setTotalCreditTxnAmount(totalCreditTxnAmount.toString());
		dashboardResponse.setTotalDebitTxnAmount(totalDebitTxnAmount.toString());
		dashboardResponse.setTotalCreditTxnCount(totalCreditTxnCount.toString());
		dashboardResponse.setTotalDebitTxnCount(totalDebitTxnCount.toString());
		dashboardResponse.setTotalSuccessTxnCount(totalSuccessTxnCount.toString());
		dashboardResponse.setCount(totalSuccessTxnCount.toString());
		
		
		if(totalSuccessTxnCount > 0)
		{
			dashboardResponse.setCode("S0000");
			dashboardResponse.setMessage("All Transaction Count");
			dashboardResponse.setStatus("Success");
		}
		else
		{
			dashboardResponse.setMessage("All Transaction Count");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");
		}

		DashboardInternalDTO createAllDateResponse = createAllDateResponse(successAndDeclinedTransactionCountByDate,creditDebitAmountAndCountByDate,creditDebitGLAmountAndCountByDate,
				linkedGLCreditDebitGLAmountAndCountByDate);
		dashboardResponse.setTransactionDataRefrence(createAllDateResponse);
		}catch(Exception e)
		{
			e.printStackTrace();
			dashboardResponse.setMessage("All Transaction Count");
			dashboardResponse.setCode("E0000");
			dashboardResponse.setStatus("Error");
		}
		return dashboardResponse;
	}

	private DashboardInternalDTO createAllDateResponse(DashboardInternalDTO successAndDeclinedTransactionCountByDate, DashboardInternalDTO creditDebitAmountAndCountByDate, DashboardInternalDTO creditDebitGLAmountAndCountByDate, DashboardInternalDTO linkedGLCreditDebitGLAmountAndCountByDate)
	{
		
		Long totalTxnCount = successAndDeclinedTransactionCountByDate.getTotalTxnCount();
		Long totalSuccessTxnCount = successAndDeclinedTransactionCountByDate.getTotalSuccessTxnCount();
		Long totalDeclinedTxnCount = successAndDeclinedTransactionCountByDate.getTotalDeclinedTxnCount();
		
		String totalStatementCount = creditDebitAmountAndCountByDate.getTotalStatementCount();
		BigDecimal totalAccountCreditTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnAmount();
		Long totalAccountCreditTxnCount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnCount();
		BigDecimal totalAccountDebitTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnAmount();
		Long totalAccountDebitTxnCount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnCount();
		
		Long totalGLStatementCount = creditDebitGLAmountAndCountByDate.getTotalGLStatementCount();
		BigDecimal totalGLCreditTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnAmount();
		Long totalGLCreditTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnCount();
		BigDecimal totalGLDebitTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnAmount();
		Long totalGLDebitTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnCount();
		
		Long totalLinkedGLStatementCount = linkedGLCreditDebitGLAmountAndCountByDate.getTotalLinkedGLStatementCount();
		Long totalLinkedGLDebitTxnCount = linkedGLCreditDebitGLAmountAndCountByDate.getTotalLinkedGLDebitTxnCount();
		BigDecimal totalLinkedGLDebitTxnAmount = linkedGLCreditDebitGLAmountAndCountByDate.getTotalLinkedGLDebitTxnAmount();
		Long totalLinkedGLCreditTxnCount = linkedGLCreditDebitGLAmountAndCountByDate.getTotalLinkedGLCreditTxnCount();
		BigDecimal totalLinkedGLCreditTxnAmount = linkedGLCreditDebitGLAmountAndCountByDate.getTotalLinkedGLCreditTxnAmount();
		
		DashboardInternalDTO dashboardInternalDTO = new DashboardInternalDTO();
		dashboardInternalDTO.setTotalStatementCount(totalStatementCount);
		dashboardInternalDTO.setTotalAccountCreditTxnAmount(totalAccountCreditTxnAmount);
		dashboardInternalDTO.setTotalAccountCreditTxnCount(totalAccountCreditTxnCount);
		dashboardInternalDTO.setTotalAccountDebitTxnAmount(totalAccountDebitTxnAmount);
		dashboardInternalDTO.setTotalAccountDebitTxnCount(totalAccountDebitTxnCount);
		
		dashboardInternalDTO.setTotalDeclinedTxnCount(totalDeclinedTxnCount);
		dashboardInternalDTO.setTotalTxnCount(totalTxnCount);
		dashboardInternalDTO.setTotalSuccessTxnCount(totalSuccessTxnCount);
		
		dashboardInternalDTO.setTotalGLStatementCount(totalGLStatementCount);
		dashboardInternalDTO.setTotalGLCreditTxnAmount(totalGLCreditTxnAmount);
		dashboardInternalDTO.setTotalGLCreditTxnCount(totalGLCreditTxnCount);
		dashboardInternalDTO.setTotalGLDebitTxnAmount(totalGLDebitTxnAmount);
		dashboardInternalDTO.setTotalGLDebitTxnCount(totalGLDebitTxnCount);
		
		dashboardInternalDTO.setTotalLinkedGLCreditTxnAmount(totalLinkedGLCreditTxnAmount);
		dashboardInternalDTO.setTotalLinkedGLCreditTxnCount(totalLinkedGLCreditTxnCount);
		dashboardInternalDTO.setTotalLinkedGLDebitTxnAmount(totalLinkedGLDebitTxnAmount);
		dashboardInternalDTO.setTotalLinkedGLDebitTxnCount(totalLinkedGLDebitTxnCount);
		dashboardInternalDTO.setTotalLinkedGLStatementCount(totalLinkedGLStatementCount);
		
		return dashboardInternalDTO;
	}

	@Override
	public DashboardResponse getTransactingTransactionTypesV2(DashboardRequest dashboardRequest)
	{	
		DashboardResponse dashboardResponse = new DashboardResponse();
		String txnTypeKeyword = dashboardRequest.getTxnTypeKeyword();
		if(dashboardRequest.getTxnTypeKeyword() == null || dashboardRequest.getTxnTypeKeyword().isEmpty())
		{
			List<DashboardTransactionTypeResponse> transactingTransactionTypesV2 = transactionTypeDao.getTransactingTransactionTypesV2(dashboardRequest);
			if(transactingTransactionTypesV2.isEmpty())
			{
				dashboardResponse.setMessage("Transacting Transaction Types");
				dashboardResponse.setStatus("Error");
				dashboardResponse.setCode("E0000");	
				dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV2.size()));
				dashboardResponse.setTransactionTypeResponse(transactingTransactionTypesV2);
			}
			else
			{
				dashboardResponse.setMessage("Transacting Transaction Types");
				dashboardResponse.setStatus("Success");
				dashboardResponse.setCode("S0000");			
				dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV2.size()));
				dashboardResponse.setTransactionTypeResponse(transactingTransactionTypesV2);
			}
		}
		else
		{
			DashboardTransactionTypeResponse selectedTransactionTypeByTxnKeyword = transactionTypeDao.getSelectedTransactionTypeByTxnKeyword(dashboardRequest);
			if(selectedTransactionTypeByTxnKeyword.getTxnTypeKeyword() == null)
			{
				dashboardResponse.setMessage("Selected Transaction Type");
				dashboardResponse.setStatus("Error");
				dashboardResponse.setCode("E0000");			
				dashboardResponse.setCount("0");
				DashboardTransactionTypeResponse newTransactionType = new DashboardTransactionTypeResponse();
				newTransactionType.setTxnTypeKeyword(txnTypeKeyword);
				newTransactionType.setTotalCreditTxnAmount("0");
				newTransactionType.setTotalTransactionAmount("0");
				newTransactionType.setTranTypeCount("0");
				newTransactionType.setTotalDebitTxnAmount("0");
				dashboardResponse.setTransactionType(newTransactionType);
			}
			else
			{
				dashboardResponse.setMessage("Selected Transaction Type");
				dashboardResponse.setStatus("Success");
				dashboardResponse.setCode("S0000");			
				dashboardResponse.setCount("1");
				dashboardResponse.setTransactionType(selectedTransactionTypeByTxnKeyword);	
			}
			
		}
		return dashboardResponse;
	}

	@Override
	public DashboardResponse getNonTransactingTransactiontypesV2(DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		String txnTypeKeyword = dashboardRequest.getTxnTypeKeyword();
		if(dashboardRequest.getTxnTypeKeyword() == null || dashboardRequest.getTxnTypeKeyword().isEmpty())
		{
			List<DashboardTransactionTypeResponse> transactingTransactionTypesV2 = transactionTypeDao.getNonTransactingTransactionTypesV2(dashboardRequest);
			if(transactingTransactionTypesV2.isEmpty())
			{
				dashboardResponse.setMessage("Transacting Transaction Types");
				dashboardResponse.setStatus("Error");
				dashboardResponse.setCode("E0000");	
				dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV2.size()));
				dashboardResponse.setTransactionTypeResponse(transactingTransactionTypesV2);
			}
			else
			{
				dashboardResponse.setMessage("Transacting Transaction Types");
				dashboardResponse.setStatus("Success");
				dashboardResponse.setCode("S0000");			
				List<DashboardTransactionTypeResponse> dataList = transactingTransactionTypesV2.stream()
                        .map(this::nonTransactingTxnTypeDataSetter)
                        .collect(Collectors.toList());
				dashboardResponse.setTransactionTypeResponse(dataList);
				dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV2.size()));
				
			}
		}
		else
		{
			List<DashboardTransactionTypeResponse> transactingTransactionTypesV4 = transactionTypeDao.getSelectedTransactionTypeByTxnKeywordV4(dashboardRequest);
			List<DashboardTransactionTypeResponse> glTransactingTransactionTypeByTxnKeywordV4 = transactionTypeDao.getGLSelectedTransactionTypeByTxnKeywordV4(dashboardRequest);
			
			List<DashboardTransactionTypeResponse> 
			responseListTxns = new ArrayList<>();
			
			if(transactingTransactionTypesV4.isEmpty() && glTransactingTransactionTypeByTxnKeywordV4.isEmpty())
			{
				dashboardResponse.setMessage("Transacting Transaction Types");
				dashboardResponse.setStatus("Success");
				dashboardResponse.setCode("S0000");	
				dashboardResponse.setCount(String.valueOf(responseListTxns.size()));
				DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
				dashboardTransactionTypeResponse.setTxnTypeKeyword(txnTypeKeyword);
				dashboardTransactionTypeResponse.setTranTypeCount("0");
				dashboardTransactionTypeResponse.setTotalCreditTxnAmount("0.00");
				dashboardTransactionTypeResponse.setTotalDebitTxnAmount("0.00");
				dashboardTransactionTypeResponse.setTotalTransactionAmount("0.00");
				dashboardTransactionTypeResponse.setAccStmtTxnTypeKeywordCount("0");
				
				dashboardTransactionTypeResponse.setGlStmtTxnTypeKeywordCount("0");
				dashboardTransactionTypeResponse.setTotalGLStmtCreditTxnAmount(BigDecimal.ZERO);
				dashboardTransactionTypeResponse.setTotalGLStmtDebitTxnAmount(BigDecimal.ZERO);
				
				dashboardTransactionTypeResponse.setAccStmtTxnTypeKeywordCount("0");
				dashboardTransactionTypeResponse.setTotalAccStmtCreditTxnAmount(BigDecimal.ZERO);
				dashboardTransactionTypeResponse.setTotalAccStmtDebitTxnAmount(BigDecimal.ZERO);
				
				//responseListTxn.add(dashboardTransactionTypeResponse);
				//dashboardResponse.setTransactionTypeResponse(responseListTxn);
				dashboardResponse.setTransactionType(dashboardTransactionTypeResponse);
			}
			else
			{ 
					responseListTxns = Stream.concat
					(transactingTransactionTypesV4.stream(), glTransactingTransactionTypeByTxnKeywordV4.stream())
					.collect(
							Collectors.toMap(DashboardTransactionTypeResponse::getTxnTypeKeyword,
							Function.identity(),
							(existing,updated) -> 
							{
								DashboardTransactionTypeResponse mergedDataList = getMergedDataList(existing,updated);
								return mergedDataList;
							},
							 LinkedHashMap::new
							))
							.values()
			                .stream()
			                .map(db -> {
				                	if(db.getGlStmtTxnTypeKeywordCount() == null || db.getGlStmtTxnTypeKeywordCount().equals("0"))
				                	{
				                		db.setGlStmtTxnTypeKeywordCount("0");
				                		db.setTotalGLStmtCreditTxnAmount(BigDecimal.ZERO);
				                		db.setTotalGLStmtDebitTxnAmount(BigDecimal.ZERO);
				                		db.setTotalCreditTxnAmount(db.getTotalAccStmtCreditTxnAmount().toString());
				                		db.setTotalDebitTxnAmount(db.getTotalAccStmtDebitTxnAmount().toString());
				                	}
				                	else if(db.getAccStmtTxnTypeKeywordCount() == null || db.getAccStmtTxnTypeKeywordCount().equals("0"))
				                	{
				                		db.setAccStmtTxnTypeKeywordCount("0");
				                		db.setTotalAccStmtCreditTxnAmount(BigDecimal.ZERO);
				                		db.setTotalAccStmtDebitTxnAmount(BigDecimal.ZERO);
				                		db.setTotalCreditTxnAmount(db.getTotalGLStmtCreditTxnAmount().toString());
				                		db.setTotalDebitTxnAmount(db.getTotalGLStmtDebitTxnAmount().toString());
				                	}
			                	return db;
			                	}
			                ).collect(Collectors.toList());
					
					DashboardTransactionTypeResponse selectedTransactionTypeByTxnKeyword = responseListTxns.get(0);
					dashboardResponse.setMessage("Selected Transaction Type");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");			
					dashboardResponse.setCount("1");
					dashboardResponse.setTransactionType(selectedTransactionTypeByTxnKeyword);
					//dashboardResponse.setTransactionTypeResponse(responseListTxns);
			}			
		}
		return dashboardResponse;
	}
	
	public DashboardTransactionTypeResponse nonTransactingTxnTypeDataSetter(DashboardTransactionTypeResponse dashboardTxnTypeResp)
	{
		DashboardTransactionTypeResponse dashboardTransactionResponse = new DashboardTransactionTypeResponse();
		dashboardTransactionResponse.setTxnTypeKeyword(dashboardTxnTypeResp.getTxnTypeKeyword());
		dashboardTransactionResponse.setTotalCreditTxnAmount("0");
		dashboardTransactionResponse.setTotalTransactionAmount("0");
		dashboardTransactionResponse.setTranTypeCount("0");
		dashboardTransactionResponse.setTotalDebitTxnAmount("0");
		return dashboardTransactionResponse;
	}

	@Override
	public DashboardResponse getDeclinedTransactionsByResponseCodeV2(DashboardRequest dashboardRequest) {
		DashboardResponse dashboardResponse = new DashboardResponse();
		try
		{
			if(dashboardRequest.getParticipantId() == null || dashboardRequest.getParticipantId().isEmpty())
			{
				dashboardResponse.setMessage("Participant Id Not Found In Rquest");
				dashboardResponse.setStatus("Error");
				dashboardResponse.setCode("E0000");
			}	
			else
			{
				List<Map<String,Object>> declinedTransactionsByResponseCode = accountTranMasterDao.getDeclinedTransactionsByResponseCodeV2(dashboardRequest);	
				dashboardResponse.setDataList(declinedTransactionsByResponseCode);
				dashboardResponse.setCount(String.valueOf(declinedTransactionsByResponseCode.size()));
				if(declinedTransactionsByResponseCode.size() > 0)
				{
					dashboardResponse.setMessage("Declined Transaction Code List");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");
				}
				else
				{
					dashboardResponse.setMessage("Declined Transaction Code List");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setCode("E0000");
				}
			}
			return dashboardResponse;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			dashboardResponse.setMessage("Internal Server Error");
			dashboardResponse.setStatus("Error");
			dashboardResponse.setCode("E0000");
		}
		return dashboardResponse;
	}

	@Override
	public DashboardResponse getTransactingTransactionTypesV3(DashboardRequest dashboardRequest) {
		DashboardResponse dashboardResponse = new DashboardResponse();
		String txnTypeKeyword = dashboardRequest.getTxnTypeKeyword();
		try
		{
			if(dashboardRequest.getTxnTypeKeyword() == null || dashboardRequest.getTxnTypeKeyword().isEmpty())
			{
				List<DashboardTransactionTypeResponse> transactingTransactionTypesV3 = transactionTypeDao.getTransactingTransactionTypesV3(dashboardRequest);
				if(transactingTransactionTypesV3.isEmpty())
				{
					dashboardResponse.setMessage("Transacting Transaction Types");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setCode("E0000");	
					dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV3.size()));
					dashboardResponse.setTransactionTypeResponse(transactingTransactionTypesV3);
				}
				else
				{
					dashboardResponse.setMessage("Transacting Transaction Types");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");			
					dashboardResponse.setCount(String.valueOf(transactingTransactionTypesV3.size()));
					dashboardResponse.setTransactionTypeResponse(transactingTransactionTypesV3);
				}
			}
			else
			{
				DashboardTransactionTypeResponse selectedTransactionTypeByTxnKeywordV3 = transactionTypeDao.getSelectedTransactionTypeByTxnKeywordV3(dashboardRequest);
				if(selectedTransactionTypeByTxnKeywordV3.getTxnTypeKeyword() == null)
				{
					dashboardResponse.setMessage("Selected Transaction Type");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setCode("E0000");			
					dashboardResponse.setCount("0");
					DashboardTransactionTypeResponse newTransactionType = new DashboardTransactionTypeResponse();
					newTransactionType.setTxnTypeKeyword(txnTypeKeyword);
					newTransactionType.setTotalCreditTxnAmount("0");
					newTransactionType.setTotalTransactionAmount("0");
					newTransactionType.setTranTypeCount("0");
					newTransactionType.setTotalDebitTxnAmount("0");
					dashboardResponse.setTransactionType(newTransactionType);
				}
				else
				{
					dashboardResponse.setMessage("Selected Transaction Type");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");			
					dashboardResponse.setCount("1");
					dashboardResponse.setTransactionType(selectedTransactionTypeByTxnKeywordV3);	
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			dashboardResponse.setMessage("Internal Server Error");
			dashboardResponse.setStatus("Error");
			dashboardResponse.setCode("E0000");			
		}

		return dashboardResponse;
	}

	@Override
	public DashboardResponse getTransactingTransactionTypesV4(DashboardRequest dashboardRequest) {
		DashboardResponse dashboardResponse = new DashboardResponse();
		String txnTypeKeyword = dashboardRequest.getTxnTypeKeyword();
		try
		{
			//List<DashboardTransactionTypeResponse> responseListTxn = transactionTypeDao.getTransactingTransactionTypesV4(dashboardRequest);
			List<DashboardTransactionTypeResponse> responseListTxn = new ArrayList<>();
			if(dashboardRequest.getTxnTypeKeyword() == null || dashboardRequest.getTxnTypeKeyword().isEmpty())
			{
				List<DashboardTransactionTypeResponse> transactingTransactionTypesV4 = transactionTypeDao.getTransactingTransactionTypesV4(dashboardRequest);
				List<DashboardTransactionTypeResponse> glTransactingTransactionTypeByTxnKeywordV4 = transactionTypeDao.getGLTransactingTransactionTypeByTxnKeywordV4(dashboardRequest);
				
				if(transactingTransactionTypesV4.isEmpty() && glTransactingTransactionTypeByTxnKeywordV4.isEmpty())
				{
					dashboardResponse.setMessage("Transacting Transaction Types");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setCode("E0000");	
					dashboardResponse.setCount(String.valueOf(responseListTxn.size()));
					dashboardResponse.setTransactionTypeResponse(responseListTxn);
				}
				else
				{	
					responseListTxn = Stream.concat
					(transactingTransactionTypesV4.stream(), glTransactingTransactionTypeByTxnKeywordV4.stream())
					.collect(
							Collectors.toMap(DashboardTransactionTypeResponse::getTxnTypeKeyword,
							Function.identity(),
							(existing,updated) -> 
							{
								DashboardTransactionTypeResponse mergedDataList = getMergedDataList(existing,updated);
								return mergedDataList;
							}
							))
							.values()
			                .stream()
			                .map(db -> {
			                	if(db.getGlStmtTxnTypeKeywordCount() == null || db.getGlStmtTxnTypeKeywordCount().equals("0"))
			                	{
			                		db.setGlStmtTxnTypeKeywordCount("0");
			                		db.setTotalGLStmtCreditTxnAmount(BigDecimal.ZERO);
			                		db.setTotalGLStmtDebitTxnAmount(BigDecimal.ZERO);
			                		db.setTotalCreditTxnAmount(db.getTotalAccStmtCreditTxnAmount().toString());
			                		db.setTotalDebitTxnAmount(db.getTotalAccStmtDebitTxnAmount().toString());
			                	}
			                	else if(db.getAccStmtTxnTypeKeywordCount() == null || db.getAccStmtTxnTypeKeywordCount().equals("0"))
			                	{
			                		db.setAccStmtTxnTypeKeywordCount("0");
			                		db.setTotalAccStmtCreditTxnAmount(BigDecimal.ZERO);
			                		db.setTotalAccStmtDebitTxnAmount(BigDecimal.ZERO);
			                		db.setTotalCreditTxnAmount(db.getTotalGLStmtCreditTxnAmount().toString());
			                		db.setTotalDebitTxnAmount(db.getTotalGLStmtDebitTxnAmount().toString());
			                	}
		                	return db;
			                }
			               ) .collect(Collectors.toList());
					
					dashboardResponse.setMessage("Transacting Transaction Types");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");			
					dashboardResponse.setCount(String.valueOf(responseListTxn.size()));
					dashboardResponse.setTransactionTypeResponse(responseListTxn);
				}
			}
			else
			{
				
				List<DashboardTransactionTypeResponse> transactingTransactionTypesV4 = transactionTypeDao.getSelectedTransactionTypeByTxnKeywordV4(dashboardRequest);
				List<DashboardTransactionTypeResponse> glTransactingTransactionTypeByTxnKeywordV4 = transactionTypeDao.getGLSelectedTransactionTypeByTxnKeywordV4(dashboardRequest);
				
				List<DashboardTransactionTypeResponse> 
				responseListTxns = new ArrayList<>();
				
				if(transactingTransactionTypesV4.isEmpty() && glTransactingTransactionTypeByTxnKeywordV4.isEmpty())
				{
					dashboardResponse.setMessage("Transacting Transaction Types");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setCode("S0000");	
					dashboardResponse.setCount(String.valueOf(responseListTxn.size()));
					DashboardTransactionTypeResponse dashboardTransactionTypeResponse = new DashboardTransactionTypeResponse();
					dashboardTransactionTypeResponse.setTxnTypeKeyword(txnTypeKeyword);
					dashboardTransactionTypeResponse.setTranTypeCount("0");
					dashboardTransactionTypeResponse.setTotalCreditTxnAmount("0.00");
					dashboardTransactionTypeResponse.setTotalDebitTxnAmount("0.00");
					dashboardTransactionTypeResponse.setTotalTransactionAmount("0.00");
					dashboardTransactionTypeResponse.setAccStmtTxnTypeKeywordCount("0");
					
					dashboardTransactionTypeResponse.setGlStmtTxnTypeKeywordCount("0");
					dashboardTransactionTypeResponse.setTotalGLStmtCreditTxnAmount(BigDecimal.ZERO);
					dashboardTransactionTypeResponse.setTotalGLStmtDebitTxnAmount(BigDecimal.ZERO);
					
					dashboardTransactionTypeResponse.setAccStmtTxnTypeKeywordCount("0");
					dashboardTransactionTypeResponse.setTotalAccStmtCreditTxnAmount(BigDecimal.ZERO);
					dashboardTransactionTypeResponse.setTotalAccStmtDebitTxnAmount(BigDecimal.ZERO);
					
					//responseListTxn.add(dashboardTransactionTypeResponse);
					//dashboardResponse.setTransactionTypeResponse(responseListTxn);
					dashboardResponse.setTransactionType(dashboardTransactionTypeResponse);
				}
				else
				{ 
						responseListTxns = Stream.concat
						(transactingTransactionTypesV4.stream(), glTransactingTransactionTypeByTxnKeywordV4.stream())
						.collect(
								Collectors.toMap(DashboardTransactionTypeResponse::getTxnTypeKeyword,
								Function.identity(),
								(existing,updated) -> 
								{
									DashboardTransactionTypeResponse mergedDataList = getMergedDataList(existing,updated);
									return mergedDataList;
								},
								 LinkedHashMap::new
								))
								.values()
				                .stream()
				                .map(db -> {
					                	if(db.getGlStmtTxnTypeKeywordCount() == null || db.getGlStmtTxnTypeKeywordCount().equals("0"))
					                	{
					                		db.setGlStmtTxnTypeKeywordCount("0");
					                		db.setTotalGLStmtCreditTxnAmount(BigDecimal.ZERO);
					                		db.setTotalGLStmtDebitTxnAmount(BigDecimal.ZERO);
					                		db.setTotalCreditTxnAmount(db.getTotalAccStmtCreditTxnAmount().toString());
					                		db.setTotalDebitTxnAmount(db.getTotalAccStmtDebitTxnAmount().toString());
					                	}
					                	else if(db.getAccStmtTxnTypeKeywordCount() == null || db.getAccStmtTxnTypeKeywordCount().equals("0"))
					                	{
					                		db.setAccStmtTxnTypeKeywordCount("0");
					                		db.setTotalAccStmtCreditTxnAmount(BigDecimal.ZERO);
					                		db.setTotalAccStmtDebitTxnAmount(BigDecimal.ZERO);
					                		db.setTotalCreditTxnAmount(db.getTotalGLStmtCreditTxnAmount().toString());
					                		db.setTotalDebitTxnAmount(db.getTotalGLStmtDebitTxnAmount().toString());
					                	}
				                	return db;
				                	}
				                ).collect(Collectors.toList());
						
						DashboardTransactionTypeResponse selectedTransactionTypeByTxnKeyword = responseListTxns.get(0);
						dashboardResponse.setMessage("Selected Transaction Type");
						dashboardResponse.setStatus("Success");
						dashboardResponse.setCode("S0000");			
						dashboardResponse.setCount("1");
						dashboardResponse.setTransactionType(selectedTransactionTypeByTxnKeyword);
						//dashboardResponse.setTransactionTypeResponse(responseListTxns);
				}
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			dashboardResponse.setMessage("Internal Server Error");
			dashboardResponse.setStatus("Error");
			dashboardResponse.setCode("E0000");			
		}
		return dashboardResponse;
	}
	
	public static DashboardTransactionTypeResponse getMergedDataList(DashboardTransactionTypeResponse account,DashboardTransactionTypeResponse gl)
	{
		DashboardTransactionTypeResponse resp = new DashboardTransactionTypeResponse();
		
		//Account Realted Changes
		String accStmtTxnTypeKeywordCount = account.getAccStmtTxnTypeKeywordCount();
		BigDecimal totalAccStmtDebitTxnAmount = account.getTotalAccStmtDebitTxnAmount();
		BigDecimal totalAccStmtCreditTxnAmount = account.getTotalAccStmtCreditTxnAmount();
		
		//GL Realted Changes
		String glStmtTxnTypeKeywordCount = gl.getGlStmtTxnTypeKeywordCount();
		BigDecimal totalGLStmtCreditTxnAmount = gl.getTotalGLStmtCreditTxnAmount();
		BigDecimal totalGLStmtDebitTxnAmount = gl.getTotalGLStmtDebitTxnAmount();
		
		resp.setTxnTypeKeyword(account.getTxnTypeKeyword());
		resp.setTranTypeCount(account.getTranTypeCount());
		resp.setTotalTransactionAmount(account.getTotalTransactionAmount());
		
		resp.setTotalCreditTxnAmount(totalGLStmtCreditTxnAmount.add(totalAccStmtCreditTxnAmount).toString());
		resp.setTotalDebitTxnAmount(totalGLStmtDebitTxnAmount.add(totalAccStmtDebitTxnAmount).toString());
		
		resp.setAccStmtTxnTypeKeywordCount(accStmtTxnTypeKeywordCount);
		resp.setTotalAccStmtDebitTxnAmount(totalAccStmtDebitTxnAmount);
		resp.setTotalAccStmtCreditTxnAmount(totalAccStmtCreditTxnAmount);
		
		resp.setGlStmtTxnTypeKeywordCount(glStmtTxnTypeKeywordCount);
		resp.setTotalGLStmtCreditTxnAmount(totalGLStmtCreditTxnAmount);
		resp.setTotalGLStmtDebitTxnAmount(totalGLStmtDebitTxnAmount);
		
		return resp;
	}

	@Override
	public DashboardResponse getTranferInAndOutData(DashboardRequest dashboardRequest)
	{
		DashboardResponse dashboardResponse = new DashboardResponse();
		try
		{
			List<Map<String,Object>> transferInAndTransferOutByDate = accountTranMasterDao.getTransferInAndTransferOutByDate(dashboardRequest);
			dashboardResponse.setDataList(transferInAndTransferOutByDate);
			dashboardResponse.setMessage("Transer In and Transfer Out");
			dashboardResponse.setStatus("Success");
			dashboardResponse.setCode("S0000");		
		}
		catch(Exception e)
		{
			e.printStackTrace();
			dashboardResponse.setMessage("Internal Server Error");
			dashboardResponse.setStatus("Error");
			dashboardResponse.setCode("E0000");		
		}
		return dashboardResponse;
	}
	
		@Override
		public DashboardResponse getTransactionDashboardDataV3(DashboardRequest dashboardRequest)
		{
			DashboardResponse dashboardResponse = new DashboardResponse();
			try
			{
				
			//query to get Decline Count
			DashboardInternalDTO uniqueSuccessAndDeclinedTransactionCountByDate = accountTranMasterDao.getUniqueSuccessAndDeclinedTransactionCountByDateV3(dashboardRequest);
			Long totalSuccessTxnCount = uniqueSuccessAndDeclinedTransactionCountByDate.getTotalSuccessTxnCount();
			
			//query to get the Credit And Debit Amount
			DashboardInternalDTO creditDebitAmountAndCountByDate = accountStatementDao.getCreditDebitAmountAndCountByDateV3(dashboardRequest);	
			
			BigDecimal totalAccountCreditTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnAmount();
			Long totalAccountCreditTxnCount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnCount();
			BigDecimal totalAccountDebitTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnAmount();
			Long totalAccountDebitTxnCount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnCount();
			
			//Query to Get the GL Debit And Credit Amount 
			DashboardInternalDTO creditDebitGLAmountAndCountByDate = glAccountStatementDao.getCreditDebitGLAmountAndCountByDateV3(dashboardRequest);
			
			BigDecimal totalGLCreditTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnAmount();
			Long totalGLCreditTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnCount();
			BigDecimal totalGLDebitTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnAmount();
			Long totalGLDebitTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnCount();
			
			BigDecimal totalCreditTxnAmount = totalAccountCreditTxnAmount.add(totalGLCreditTxnAmount);
			Long totalCreditTxnCount = totalAccountCreditTxnCount + totalGLCreditTxnCount;
			BigDecimal totalDebitTxnAmount = totalAccountDebitTxnAmount.add(totalGLDebitTxnAmount);
			Long totalDebitTxnCount = totalAccountDebitTxnCount + totalGLDebitTxnCount; 
			
			//Transaction Entries []		
			DashboardInternalDTO successAndDeclinedTransactionEntriesByDate = accountTranMasterDao.getSuccessAndDeclinedTransactionEntriesByDateV3(dashboardRequest);
			Long totalSuccessTxnEntries = successAndDeclinedTransactionEntriesByDate.getTotalSuccessTxnEntries();
			
			dashboardResponse.setTotalCreditTxnAmount(totalCreditTxnAmount.toString());
			dashboardResponse.setTotalDebitTxnAmount(totalDebitTxnAmount.toString());
			dashboardResponse.setTotalCreditTxnCount(totalCreditTxnCount.toString());
			dashboardResponse.setTotalDebitTxnCount(totalDebitTxnCount.toString());
			dashboardResponse.setTotalSuccessTxnCount(totalSuccessTxnCount.toString());
			dashboardResponse.setTotalSuccessTxnEntries(totalSuccessTxnEntries.toString());
			dashboardResponse.setCount(totalSuccessTxnCount.toString());
			
			
			if(totalSuccessTxnCount > 0)
			{
				dashboardResponse.setCode("S0000");
				dashboardResponse.setMessage("All Transaction Count");
				dashboardResponse.setStatus("Success");
			}
			else
			{
				dashboardResponse.setMessage("All Transaction Count");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");
			}

			
			
			DashboardInternalDTO createAllDateResponse = 
					createAllDateResponseV3(
							successAndDeclinedTransactionEntriesByDate,
							uniqueSuccessAndDeclinedTransactionCountByDate,
							creditDebitAmountAndCountByDate,
							creditDebitGLAmountAndCountByDate);
			dashboardResponse.setTransactionDataRefrence(createAllDateResponse);
			}catch(Exception e)
			{
				e.printStackTrace();
				dashboardResponse.setMessage("All Transaction Count");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");
			}
			return dashboardResponse;
		}
		
		public void getTransactionDashboardDataV5()
		{
			
		}

		
		private DashboardInternalDTO createAllDateResponseV3(
				DashboardInternalDTO successAndDeclinedTransactionEntriesByDate,
				DashboardInternalDTO successAndDeclinedTransactionCountByDate,
				DashboardInternalDTO creditDebitAmountAndCountByDate,
				DashboardInternalDTO creditDebitGLAmountAndCountByDate) {
			Long totalTxnCount = successAndDeclinedTransactionCountByDate.getTotalTxnCount();
			Long totalSuccessTxnCount = successAndDeclinedTransactionCountByDate.getTotalSuccessTxnCount();
			Long totalDeclinedTxnCount = successAndDeclinedTransactionCountByDate.getTotalDeclinedTxnCount();
			
			Long totalTxnEntries = successAndDeclinedTransactionEntriesByDate.getTotalTxnEntries();
			Long totalSuccessTxnEntries = successAndDeclinedTransactionEntriesByDate.getTotalSuccessTxnEntries();
			Long totalDeclinedTxnEntries = successAndDeclinedTransactionEntriesByDate.getTotalDeclinedTxnEntries();
			
			String totalStatementCount = creditDebitAmountAndCountByDate.getTotalStatementCount();
			BigDecimal totalAccountCreditTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnAmount();
			Long totalAccountCreditTxnCount = creditDebitAmountAndCountByDate.getTotalAccountCreditTxnCount();
			BigDecimal totalAccountDebitTxnAmount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnAmount();
			Long totalAccountDebitTxnCount = creditDebitAmountAndCountByDate.getTotalAccountDebitTxnCount();
			
			Long totalGLStatementCount = creditDebitGLAmountAndCountByDate.getTotalGLStatementCount();
			BigDecimal totalGLCreditTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnAmount();
			Long totalGLCreditTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLCreditTxnCount();
			BigDecimal totalGLDebitTxnAmount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnAmount();
			Long totalGLDebitTxnCount = creditDebitGLAmountAndCountByDate.getTotalGLDebitTxnCount();
			
			DashboardInternalDTO dashboardInternalDTO = new DashboardInternalDTO();
			dashboardInternalDTO.setTotalStatementCount(totalStatementCount);
			dashboardInternalDTO.setTotalAccountCreditTxnAmount(totalAccountCreditTxnAmount);
			dashboardInternalDTO.setTotalAccountCreditTxnCount(totalAccountCreditTxnCount);
			dashboardInternalDTO.setTotalAccountDebitTxnAmount(totalAccountDebitTxnAmount);
			dashboardInternalDTO.setTotalAccountDebitTxnCount(totalAccountDebitTxnCount);
			
			dashboardInternalDTO.setTotalDeclinedTxnCount(totalDeclinedTxnCount);
			dashboardInternalDTO.setTotalTxnCount(totalTxnCount);
			dashboardInternalDTO.setTotalSuccessTxnCount(totalSuccessTxnCount);
			
			dashboardInternalDTO.setTotalGLStatementCount(totalGLStatementCount);
			dashboardInternalDTO.setTotalGLCreditTxnAmount(totalGLCreditTxnAmount);
			dashboardInternalDTO.setTotalGLCreditTxnCount(totalGLCreditTxnCount);
			dashboardInternalDTO.setTotalGLDebitTxnAmount(totalGLDebitTxnAmount);
			dashboardInternalDTO.setTotalGLDebitTxnCount(totalGLDebitTxnCount);
			
			dashboardInternalDTO.setTotalTxnEntries(totalTxnEntries);
			dashboardInternalDTO.setTotalSuccessTxnEntries(totalSuccessTxnEntries);
			dashboardInternalDTO.setTotalDeclinedTxnEntries(totalDeclinedTxnEntries);
			
			return dashboardInternalDTO;
		}
		//created new by ankit

		@Override
		public DashboardResponse getTallyStatusByData(DashboardRequest dashboardRequest) {
			
			DashboardResponse dashboardResponse = new DashboardResponse();
			try {
				DashboardTallyResponse tallyStatusDataByDate = apiDataRecordDao.getTallyStatusDataByDate(dashboardRequest);
				
				if(tallyStatusDataByDate != null)
				{
					dashboardResponse.setCode("S0000");
					dashboardResponse.setMessage("Tally Status Transaction Count");
					dashboardResponse.setStatus("Success");
					dashboardResponse.setDashboardTallyResponse(tallyStatusDataByDate);
				}
				else 
				{
					dashboardResponse.setCode("E0000");
					dashboardResponse.setMessage("Tally Status Not Found");
					dashboardResponse.setStatus("Error");
					dashboardResponse.setDashboardTallyResponse(new DashboardTallyResponse());	
				}
				
				
			}
			catch(Exception e)
			{
				e.printStackTrace();
				dashboardResponse.setMessage("All Transaction Count");
				dashboardResponse.setCode("E0000");
				dashboardResponse.setStatus("Error");
			}
			return dashboardResponse;
		}

		@Override
		public List<DashboardResponse> getTallyStatusByDateForGraph(DashboardRequest dashboardRequest)
		{
				
			List<DashboardResponse> dashboardResponseList = new ArrayList<>();
			List<Map<String,Object>> tallyStatusDataByDateForGraph = apiDataRecordDao.getTallyStatusDataByDateForGraph(dashboardRequest);
			
			Map<String, Object> map = tallyStatusDataByDateForGraph.get(0);
			
			DashboardResponse dashboardResponseObj1 = new DashboardResponse();
			dashboardResponseObj1.setStatus("Total_Transactions");
			dashboardResponseObj1.setCount(map.get("transactionCount").toString());
			dashboardResponseList.add(dashboardResponseObj1);
			
			DashboardResponse dashboardResponseObj2 = new DashboardResponse();
			dashboardResponseObj2.setStatus("Tallied");
			dashboardResponseObj2.setCount(map.get("talliedCount").toString());
			dashboardResponseList.add(dashboardResponseObj2);
			
			DashboardResponse dashboardResponseObj3 = new DashboardResponse();
			dashboardResponseObj3.setStatus("Untallied");
			dashboardResponseObj3.setCount(map.get("untalliedCount").toString());
			dashboardResponseList.add(dashboardResponseObj3);
			
			DashboardResponse dashboardResponseObj4 = new DashboardResponse();
			dashboardResponseObj4.setStatus("UntalliedA");
			dashboardResponseObj4.setCount(map.get("untalliedACount").toString());
			dashboardResponseList.add(dashboardResponseObj4);
			
			DashboardResponse dashboardResponseObj5 = new DashboardResponse();
			dashboardResponseObj5.setStatus("UntalliedT");
			dashboardResponseObj5.setCount(map.get("untalliedTCount").toString());
			dashboardResponseList.add(dashboardResponseObj5);
			
			DashboardResponse dashboardResponseObj6 = new DashboardResponse();
			dashboardResponseObj6.setStatus("Success_Count");
			dashboardResponseObj6.setCount(map.get("successCount").toString());
			dashboardResponseList.add(dashboardResponseObj6);
			
			DashboardResponse dashboardResponseObj7 = new DashboardResponse();
			dashboardResponseObj7.setStatus("Declined_Count");
			dashboardResponseObj7.setCount(map.get("declinedCount").toString());
			dashboardResponseList.add(dashboardResponseObj7);
			
			return dashboardResponseList;
		}
		
		
		
}
