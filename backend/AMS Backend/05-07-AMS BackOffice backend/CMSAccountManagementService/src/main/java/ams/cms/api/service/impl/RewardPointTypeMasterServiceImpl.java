package ams.cms.api.service.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.RewardPointTypeMasterDao;
import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.api.service.RewardPointTypeMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class RewardPointTypeMasterServiceImpl implements RewardPointTypeMasterService 
{

	@Autowired
	private RewardPointTypeMasterDao rewardPointTypeMasterDao;

	
	@Override
	public ProcessResponse createPointsTypeCreation(RewardPointTypeMaster rewardPointTypeMaster){
		ProcessResponse processResponse = new ProcessResponse();
		try {
			 DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");  
	          
			if(rewardPointTypeMaster != null && rewardPointTypeMaster.getPointsType() != null) {
				
				RewardPointTypeMaster rewardPointTypeMasterObj = getRewardPointTypeMasterByPointType(rewardPointTypeMaster);
				if(rewardPointTypeMasterObj != null && rewardPointTypeMasterObj.getId() != null) {
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Reward Point Type Already Exist");
				}else {
					
					rewardPointTypeMaster.setCreatedBy(rewardPointTypeMaster.getCreatedBy());
					rewardPointTypeMaster.setCreatedDate(Utils.getCurrentDate());
					
					rewardPointTypeMasterDao.save(rewardPointTypeMaster);
					processResponse.setCode("S0000");
					processResponse.setStatus("Scussed");
					processResponse.setMessage("Reward Point Type Created Successfully");
				}
		}else {
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Reward Point Type Not Found");
		}
		}
		catch (Exception e) 
		{ 
			//1000007715
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Internal Server Error - "+e.getMessage());
			}
		return processResponse;
	}
	
	public RewardPointTypeMaster getRewardPointTypeMasterByPointType(RewardPointTypeMaster rewardPointTypeMaster) {
		
		 rewardPointTypeMaster = rewardPointTypeMasterDao.getRewardPointTypeMasterByPointType(rewardPointTypeMaster);
	
	return rewardPointTypeMaster;
	
}

	@Override
	public ProcessResponse viewRewardPointTypeCreation() {
		ProcessResponse processResponse = new ProcessResponse();
		try {
			List<RewardPointTypeMaster> rewardPointTypeMasters = new ArrayList<>();
			
		List<RewardPointTypeMaster> rewardPointTypeMastersList = rewardPointTypeMasterDao.findAll();
		if(rewardPointTypeMastersList.size()>0) {
			rewardPointTypeMastersList.forEach(r -> {
				RewardPointTypeMaster rewardPointTypeMaster = new RewardPointTypeMaster();
				rewardPointTypeMaster.setPointsDescr(r.getPointsDescr());
				rewardPointTypeMaster.setPointsType(r.getPointsType());
				rewardPointTypeMaster.setCreatedBy(r.getCreatedBy());
				rewardPointTypeMaster.setCreatedDate(r.getCreatedDate());
				rewardPointTypeMasters.add(rewardPointTypeMaster);
				
			});
			
			
			processResponse.setCode("S0000");
			processResponse.setStatus("Scussed");
			processResponse.setMessage("Data Fetch Successfully");
			processResponse.setRewardPointTypeMastersList(rewardPointTypeMasters);
			
		}else {
			processResponse.setCode("E0000");
			processResponse.setStatus("Failed");
			processResponse.setMessage("Reward Point Type Data Not Found");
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
	public ProcessResponse updateTypeCreation(RewardPointTypeMaster rewardPointTypeMaster) {
		ProcessResponse processResponse = new ProcessResponse();
		try {
			
			if(rewardPointTypeMaster != null && rewardPointTypeMaster.getPointsType() != null) {
				RewardPointTypeMaster rewardPointTypeMasterObj = rewardPointTypeMasterDao.getRewardPointTypeMasterByPointType(rewardPointTypeMaster);
					if(rewardPointTypeMasterObj!= null) {
					
					int updateCashbackType = rewardPointTypeMasterDao.updateCashbackType(rewardPointTypeMaster);
					if(updateCashbackType > 0 ) {
						
						processResponse.setCode("S0000");
						processResponse.setStatus("Scussed");
						processResponse.setMessage("Reward Point Type Update Successfully");
					}else {
						processResponse.setCode("E0000");
						processResponse.setStatus("Failed");
						processResponse.setMessage("Reward Point Type Not Updated");
					}
					
					
				}else {
					processResponse.setCode("E0000");
					processResponse.setStatus("Failed");
					processResponse.setMessage("Reward Point Type Data Not Found");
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
	public ProcessWebResponse getRewardPointSearchList(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = rewardPointTypeMasterDao.getRewardPointSearchList(keyword,pageno,offset);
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
