package ams.cms.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import ams.cms.config.TransactionIdCreationConfigDao;
import ams.cms.dao.JournalTransferDao;
import ams.cms.model.JournalTransfer;
import ams.cms.services.JournalTransferService;
import ams.cms.util.ProcessWebResponse;
import ams.cms.utility.Utils;
//created by ankit
@Service
public class JournalTransferServiceImpl implements JournalTransferService
{

	@Autowired
	private JournalTransferDao journalTransferDao;
	
	@Autowired
	TransactionIdCreationConfigDao transactionIdCreationConfigDao; 
	
	@Override
	public JournalTransfer addJournalTransferEntry(JournalTransfer journalTransfer) 
	{
		try
		{
			String transactionId = transactionIdCreationConfigDao.getTransactionId();
			journalTransfer.setStrTxnId(transactionId);
			journalTransfer.setStrTxnDate(Utils.getCurrentDate());
			journalTransfer.setStrTxnTime(Utils.getFormattedCurrentTime());
			journalTransfer.setStrTxnStatus("pending");
			journalTransferDao.save(journalTransfer);

		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return journalTransfer;
	}
	
	@Override
	public List<JournalTransfer> getAccountVeriflylist(JournalTransfer journalTransfer) 
	{
		return journalTransferDao.getAccountVeriflylist(journalTransfer);	
	}

	@Override
	public List<JournalTransfer> getTxnIdApprovalInfo(JournalTransfer journalTransfer)
	{
		return journalTransferDao.getTxnIdApprovalInfo(journalTransfer);	
	}

	@Override
	public int getUpdateReasonlist(JournalTransfer journalTransfer) 
	{
		return journalTransferDao.getUpdateReasonlist(journalTransfer);	
	}

	@Override
	public int updateJournalTransferTxnStatus(JournalTransfer journalTransfer) throws Exception 
	{
		return journalTransferDao.updateJournalTransferTxnStatus(journalTransfer);
	}
	
	@Override
	public List<JournalTransfer> getTxnJournalReport(JournalTransfer journalTransfer) {
		return journalTransferDao.getTxnJournalReport(journalTransfer);

	}
	
	@Override
	public ResponseEntity<?> createInstanceAccountPaginationData(JournalTransfer journalTransfer, long pageno,
			long rwcount) {
		return journalTransferDao.createInstanceAccountPaginationData(journalTransfer,pageno,rwcount);
	}
	
	@Override
	public ResponseEntity<?> getTxnIdApprovalInfoPaginationData(JournalTransfer journalTransfer, long pageno,
			long rwcount) {
		return journalTransferDao.getTxnIdApprovalInfoPaginationData(journalTransfer,pageno,rwcount);
	}
	
	@Override
	public  ProcessWebResponse getTxnJournalReportPagination(JournalTransfer journalTransfer, String pageno,String rwcount) {
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
		processWebResponse = journalTransferDao.getTxnJournalReportPagination(journalTransfer,pageno,offset);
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
	public ProcessWebResponse getauthJournalTranSearchList(String keyword, String pageno, String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = journalTransferDao.getauthJournalTranSearchList(keyword,pageno,offset);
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
	public ProcessWebResponse getJournalTxnSearchList(String keyword, String fromDate, String toDate, String pageno,String rwcount) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse() ;
		try
		{
			int offset = Utils.getOffsetValue(pageno,rwcount);
			processWebResponse = journalTransferDao.getJournalTxnSearchList(keyword,fromDate,toDate,pageno,offset);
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
