package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import ams.cms.api.model.AccountStatementHeader;
import ams.cms.dao.GLAccountStatementDao;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.services.GLAccountStatementService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;

@Service
public class GLAccountStatementServiceImpl implements GLAccountStatementService 
{
	@Autowired
	GLAccountStatementDao glAccountStatementDao;
	
	@Override
	public GLAccountStatement addGlAccountStatementData(GLAccountStatement glAccountStatement) throws Exception
	{
			glAccountStatement.setCreatedDate(Utils.getCurrentDate());
			glAccountStatementDao.save(glAccountStatement);
			return glAccountStatement;
	}

	@Override
	public List<GLAccountStatement> getGLAccountStatement(GLAccountStatement glAccountStatement) throws Exception
	{
			return glAccountStatementDao.getGLAccountStatement(glAccountStatement);
	}
	
	//added by sunil Y , new api creation for header response in gl account statement and account statement , started
	@Override
	public List<AccountStatementHeader> getGLAccountStatementData(String strAccountNumber) throws Exception
	{
			return glAccountStatementDao.getAccountStatementAndGlDetails(strAccountNumber);
	}
	
	//added by sunil Y , new api creation for header response in gl account statement and account statement , started
		@Override
		public List<GLAccountTypeMaster> getGLAccountStatementDataHeader(String strAccountNumber) throws Exception
		{
				return glAccountStatementDao.getGlDetailsHeader(strAccountNumber);
		}
	
	
	@Override
	public GLAccountStatement addGLAccountStatementData(GLAccountStatement glAccountStatement) throws Exception
	{
		glAccountStatement.setCreatedDate(Utils.getCurrentDate());
		glAccountStatementDao.save(glAccountStatement);
		return glAccountStatement;
	}

	@Override
	public int[] batchEntryOfGLAccountStatement(List<GLAccountStatement> glAccountStatements) throws Exception 
	{
		return glAccountStatementDao.batchEntryOfGLAccountStatement(glAccountStatements);
	}

	/*
	 * @Override public List<AccountStatementHeader>
	 * getGLAccountStatementData(String strAccountNumber) throws Exception { return
	 * glAccountStatementDao.getAccountStatementAndGlDetails(strAccountNumber); }
	 */
	@Override
	public ProcessWebResponse getGLAccountStatementPaginationlist(GLAccountStatement glAccountStatement,String pageno, String rwcount) {
	ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
	try{
		int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse  = glAccountStatementDao.getGLAccountStatementPaginationlist(glAccountStatement,pageno,offset);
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
	public ProcessWebResponse getGlAccountStatementSearchList(String keyword,String fromDate,String toDate, String pageno, String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = glAccountStatementDao.getGlAccountStatementSearchList(keyword,fromDate,toDate,pageno,offset);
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
