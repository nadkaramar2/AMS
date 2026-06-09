package ams.cms.api.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.RewardPointAccountDao;
import ams.cms.api.dao.RewardPointStatementDao;
import ams.cms.api.model.PointsAccountStatementResponse;
import ams.cms.api.model.RewardPointAccountMaster;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.api.model.RewardPointAccountStatementResponse;
import ams.cms.api.service.RewardPointStatementService;
import ams.cms.utility.Utils;

@Service
public class RewardPointStatementServiceImpl implements RewardPointStatementService 
{
	
	@Autowired
	private RewardPointAccountDao rewardPointAccountDao;
	
	@Autowired
	private RewardPointStatementDao rewardAccountStatementDao;

	@Override
	public RewardPointAccountStatementResponse getRewardPointStatement(RewardPointAccountStatement rewardPointAccountStatement) {
		RewardPointAccountStatementResponse processResponse = new RewardPointAccountStatementResponse();
		try
		{
			if(rewardPointAccountStatement.getFromDate() !=null && rewardPointAccountStatement.getToDate() != null ) 
			{
				String totalPoints = null;
				if(rewardPointAccountStatement.getAccountNumber() !=null) 
				{
					RewardPointAccountMaster rewardPointAccountMaster = new RewardPointAccountMaster();
					rewardPointAccountMaster.setRewardAccountNumber(rewardPointAccountStatement.getAccountNumber());
					rewardPointAccountMaster.setCustId(rewardPointAccountStatement.getCustId());
					rewardPointAccountMaster = rewardPointAccountDao.getRewardPointAccountByAccountNumber(rewardPointAccountMaster);
					if(rewardPointAccountMaster != null && rewardPointAccountMaster.getRewardAccountNumber() != null) {
						
					int offset = 0;
					if (rewardPointAccountStatement.getPageSize()!= null && rewardPointAccountStatement.getPageSize().trim().length() > 0) 
					{
						if (rewardPointAccountStatement.getPageNumber() != null && rewardPointAccountStatement.getPageNumber().trim().length() > 0)
							{
								offset = getOffsetValue(rewardPointAccountStatement.getPageSize(), rewardPointAccountStatement.getPageNumber());
							}
						}
						
					List<PointsAccountStatementResponse> pointsAccountStatementResponses = new ArrayList<>();
					List<RewardPointAccountStatement> rewardPointAccountStatements = rewardAccountStatementDao.getRewardPointsAccountStatementList(rewardPointAccountStatement, offset);
					if(rewardPointAccountStatements.size()>0) 
					{
						String totalcount = rewardPointAccountStatements.get(0).getTotalCount();
						rewardPointAccountStatements.forEach(pointObject-> 
						{
							PointsAccountStatementResponse  pointsAccountStatementResponse = new PointsAccountStatementResponse();
							
							pointsAccountStatementResponse.setTxnMode(pointObject.getTransactionMode());
							pointsAccountStatementResponse.setTransactionType(pointObject.getTransactionType());
							pointsAccountStatementResponse.setTransactionStatus("SUCCESS");
							pointsAccountStatementResponse.setTransactionId(pointObject.getTransactionId());
						//	pointsAccountStatementResponse.setPoints(pointObject.getPoints());
							pointsAccountStatementResponse.setPoints(pointObject.getPoints().toString());
							pointsAccountStatementResponse.setTransactionDate(Utils.simpleDateTimeFormat.format(pointObject.getTransactionDate()));
							pointsAccountStatementResponse.setPointstype(pointObject.getPointsType());
							pointsAccountStatementResponse.setPointsdescr(pointObject.getPointsDescr());
							pointsAccountStatementResponse.setEntityInfo(pointObject.getEntityInfo());
							
							pointsAccountStatementResponses.add(pointsAccountStatementResponse);
						});
						
						processResponse.setCode("S0000");
						processResponse.setSuccess(true);
						processResponse.setMessage("Successfully Retrieved Information.");
						processResponse.setTransactioncount(totalcount);
						processResponse.setTotalAvailablePoints(totalPoints);
						processResponse.setTransactions(pointsAccountStatementResponses);
					}else {
						processResponse.setCode("E0000");
						processResponse.setSuccess(false);
						processResponse.setMessage("No Data Found");
					}
					}else {
						processResponse.setCode("E0000");
						processResponse.setSuccess(false);
						processResponse.setMessage("Reward Point Account Not Found.");
					}
				}else {
				
					processResponse.setCode("E0000");
					processResponse.setSuccess(false);
					processResponse.setMessage("Account Number not found in request");
				}
			}else {
				processResponse.setCode("E0000");
				processResponse.setSuccess(false);
				processResponse.setMessage("From Date and To Date not found in request");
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
