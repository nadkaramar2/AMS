package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.GLAccountTypeMasterDao;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.services.GLAccountTypeMasterService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class GLAccountTypeMasterServiceImpl implements GLAccountTypeMasterService
{
	@Autowired
	GLAccountTypeMasterDao glAccountTypeMasterDao;
	
	@Override
	public List<GLAccountTypeMaster> getGLAccountTypesList(GLAccountTypeMaster glAccountTypeMaster) 
	{
		return glAccountTypeMasterDao.getGLAccountTypesList(glAccountTypeMaster);
	}

	@Override
	public String getClosingBalanceOfGlAccount(GLAccountTypeMaster glAccountTypeMaster) 
	{
		return glAccountTypeMasterDao.getClosingBalanceOfGlAccount(glAccountTypeMaster);
	}
	
	@Override
	public int updateGLAccountTypeDetails(GLAccountTypeMaster glAccountTypeMaster) 
	{
		return glAccountTypeMasterDao.updateGLAccountTypeDetails(glAccountTypeMaster);
	}

	@Override
	public List<GLAccountTypeMaster> GLAccountcreationView( GLAccountTypeMaster glAccountviewModel) {
		return glAccountTypeMasterDao.GLAccountcreationView(glAccountviewModel);
		
	}

	@Override
	public GLAccountTypeMaster getSingleGLAccountTypeMasterObj(GLAccountTypeMaster glAccountviewModel) throws Exception 
	{
		return glAccountTypeMasterDao.getSingleGLAccountTypeMasterObj(glAccountviewModel);
	}

	@Override
	public GLAccountTypeMaster getMappedGLAccountTypeMasterObjWithAccountType(GLAccountTypeMaster glAccountTypeMaster) throws Exception 
	{
		return glAccountTypeMasterDao.getMappedGLAccountTypeMasterObjWithAccountType(glAccountTypeMaster);
	}
	
	// Added by pankaj pawar for charts of accounts menu [Start]
	@Override
	public List<GLAccountTypeMaster> getGLAccountList(GLAccountTypeMaster glAccountTypeMaster) 
	{
		return glAccountTypeMasterDao.getGLAccountList(glAccountTypeMaster);
	}
	// Added by pankaj pawar for charts of accounts menu [End]
	
	//created by ankit -start-
	@Override
	public List<GLAccountTypeMaster> getGLAccountTypesListThirdPartyAllow() 
	{
		
		List<GLAccountTypeMaster> glAccountTypeListThirdPartyAllow = glAccountTypeMasterDao.getGLAccountTypeListThirdPartyAllow();
		return glAccountTypeListThirdPartyAllow;
	}
	
	@Override
	public List<GLAccountTypeMaster> getDataOfGLAccount(GLAccountTypeMaster glAccountTypeMaster) 
	{
		
		List<GLAccountTypeMaster> dataOfGLAccount = glAccountTypeMasterDao.getDataOfGLAccount(glAccountTypeMaster);
		return dataOfGLAccount;
	}
	
	@Override
	public List<GLAccountTypeMaster> getGLDescription(GLAccountTypeMaster glAccountTypeMaster) 
	{
		List<GLAccountTypeMaster> glAccountDescription = glAccountTypeMasterDao.getGLAccountDescription(glAccountTypeMaster);
		return glAccountDescription;
	}
	//created by ankit -end-
	
	//created by ankit on 04-05-2023
	@Override
	public List<GLAccountTypeMaster> getClosingBalanceAndDescriptionOfGlAccount(GLAccountTypeMaster glAccountTypeMaster)
	{
	    return glAccountTypeMasterDao.getGLClosingBalanceAndDescription(glAccountTypeMaster);
	    
	}
	//created by ankit on 04-05-2023
	
	@Override
	public GLAccountTypeMaster getGLAccountNumberOnAccountType(GLAccountTypeMaster glAccountTypeMaster) 
	{

		return glAccountTypeMasterDao.getGLAccountNumberOnAccountType(glAccountTypeMaster);
	}

	@Override
	public int[] updatesBatchEntryOfLinkedGLAccount(List<GLAccountTypeMaster> glAccountTypeMasters) throws Exception 
	{
		return glAccountTypeMasterDao.updatesBatchEntryOfLinkedGLAccount(glAccountTypeMasters);
	}
	
	@Override
	public GLAccountTypeMaster getGLAccountDetailsByAccountNo(GLAccountTypeMaster glAccountTypeMaster)
	{
		return glAccountTypeMasterDao.getGLAccountDetailsByAccountNo(glAccountTypeMaster);
	}
	
	@Override
	public ProcessWebResponse getGLpaginationData(long pageno, long rwcount) {
		ProcessWebResponse ProcessWebResponse = glAccountTypeMasterDao.getGLpaginationDataRepo(pageno,rwcount);
		return ProcessWebResponse;
	} 
	
	@Override
	public ProcessWebResponse getGLAccountPaginationList(GLAccountTypeMaster glAccountTypeMaster, String pageno,String rwcount) {
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse =  glAccountTypeMasterDao.getGLAccountPaginationList(glAccountTypeMaster,pageno,offset);
		double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
        processWebResponse.setPageCount(pageCount);
		return processWebResponse;
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}

	@Override
	public ProcessWebResponse GLAccountcreationViewDataPagination(GLAccountTypeMaster glAccountviewModel, String pageno,
			String rwcount) {
		ProcessWebResponse processWebResponse= new ProcessWebResponse();
		try {
			int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse = glAccountTypeMasterDao.GLAccountcreationViewDataPagination(glAccountviewModel,pageno,offset);
		double pageCount = processWebResponse.getTotalElementsSize() / Utils.stringToDouble(pageno);
		if(String.valueOf(pageCount).lastIndexOf(".") > 0)
		{
			String pageCnt = String.valueOf(pageCount).substring(0, String.valueOf(pageCount).lastIndexOf("."));
			pageCount = Double.parseDouble(pageCnt)+1;
		}
        processWebResponse.setPageCount(pageCount);
		return processWebResponse;
	}
		catch(Exception e) {
			e.printStackTrace();
		}
		return processWebResponse;
	}
	

	@Override
	public List<GLAccountTypeMaster> getAcctypeglAccType(GLAccountTypeMaster glAccountTypeMaster) 
	{

		return glAccountTypeMasterDao.getAcctypeglAccTypes(glAccountTypeMaster);
	}

	@Override
	public ProcessWebResponse getChartAccountSearchList(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = glAccountTypeMasterDao.getAcctypeglAccTypes(keyword,pageno,offset);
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
	public ProcessWebResponse getGlAccountTypeSearch(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = glAccountTypeMasterDao.getGlAccountTypeSearch(keyword,pageno,offset);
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

