package ams.cms.services;

import java.util.List;

import org.springframework.http.ResponseEntity;

import ams.cms.model.JournalTransfer;
import ams.cms.util.ProcessWebResponse;

//created by ankit
public interface JournalTransferService
{
	JournalTransfer addJournalTransferEntry(JournalTransfer journalTransfer);
	
	List<JournalTransfer> getAccountVeriflylist(JournalTransfer journalTransfer);

	List<JournalTransfer> getTxnIdApprovalInfo(JournalTransfer journalTransfer);

	int getUpdateReasonlist(JournalTransfer journalTransfer);
	
	int updateJournalTransferTxnStatus(JournalTransfer journalTransfer) throws Exception;
	
	List<JournalTransfer> getTxnJournalReport(JournalTransfer journalTransfer);

	ResponseEntity<?> createInstanceAccountPaginationData(JournalTransfer journalTransfer, long pageno, long rwcount);

	ResponseEntity<?> getTxnIdApprovalInfoPaginationData(JournalTransfer journalTransfer, long pageno, long rwcount);

	ProcessWebResponse getTxnJournalReportPagination(JournalTransfer journalTransfer, String pageno, String rwcount);

	ProcessWebResponse getauthJournalTranSearchList(String keyword, String pageno, String rwcount);

	ProcessWebResponse getJournalTxnSearchList(String keyword, String fromDate, String toDate, String pageno,
			String rwcount);

}
