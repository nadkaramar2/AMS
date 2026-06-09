package ams.cms.services.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import ams.cms.api.utitlity.Utils;
import ams.cms.dao.MccWiseInterestDao;
import ams.cms.model.MccWiseInterestModel;
import ams.cms.services.MccWiseInterestService;
import ams.cms.util.ProcessWebResponse;

@Service
public class MccWiseInterestServiceImpl implements MccWiseInterestService
{
	@Autowired
	MccWiseInterestDao mccWiseInterestDao;
	
	@Override
	public MccWiseInterestModel saveMccWiseInterest(MccWiseInterestModel mccWiseInterestModel) throws Exception 
	{
		mccWiseInterestModel.setStrCreatedDate(new Date());
		mccWiseInterestDao.save(mccWiseInterestModel);
		return mccWiseInterestModel;
	}
	
	@Override
	public List<MccWiseInterestModel> getMccWiseInterest(MccWiseInterestModel mccWiseInterestModel) throws Exception 
	{
		return mccWiseInterestDao.getMccWiseInterest(mccWiseInterestModel);
	}
	//Added by Pankaj P for validate values - Start
	@Override
	public Boolean validateMccWiseInterst(MccWiseInterestModel mccWiseInterestModel) {
		// TODO Auto-generated method stub
		return mccWiseInterestDao.validateMccWiseInterst(mccWiseInterestModel);
	}
	//Added by Pankaj P for validate values - End

	//Added by Abhishek T for view Mcc_wise_interest table-start
	@Override
	public List<MccWiseInterestModel> getMccWiseInterestView(MccWiseInterestModel mccWiseInterestModel) {
		
		return mccWiseInterestDao.getMccWiseInterestView(mccWiseInterestModel);
	}
	//Added by Abhishek T for view Mcc_wise_interest table-End
	
	@Override
	public String getGracePeriod(String mcc) {
		return mccWiseInterestDao.getGracePeriod(mcc);
	}
	
	@Override
	public ProcessWebResponse getMccWiseInterestViewPaginationData(
			MccWiseInterestModel mccWiseInterestModel,
			long pageno,long rwcount) {
		ProcessWebResponse processResponse = mccWiseInterestDao.getMccWiseInterestViewPaginationData(mccWiseInterestModel,
				pageno,rwcount);
		return processResponse;
	}

	@Override
	public ProcessWebResponse getMcWiseInterestViewSearch(String keyword, String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = mccWiseInterestDao.getMcWiseInterestViewSearch(keyword , pageno , offset);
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
