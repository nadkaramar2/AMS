package ams.cms.dao;

import java.util.List;

import org.springframework.http.ResponseEntity;

import ams.cms.model.JournalTransfer;
import ams.cms.util.ProcessWebResponse;

public interface JournalTransferDao extends GenericDao<JournalTransfer>
{
	List<JournalTransfer> getAccountVeriflylist(JournalTransfer journalTransfer);

	List<JournalTransfer> getTxnIdApprovalInfo(JournalTransfer journalTransfer);

	int getUpdateReasonlist(JournalTransfer journalTransfer);
	
	int updateJournalTransferTxnStatus(JournalTransfer journalTransfer);
	
	List<JournalTransfer> getTxnJournalReport(JournalTransfer journalTransfer);

	ResponseEntity<?> createInstanceAccountPaginationData(JournalTransfer journalTransfer, long pageno, long rwcount);

	ResponseEntity<?> getTxnIdApprovalInfoPaginationData(JournalTransfer journalTransfer, long pageno, long rwcount);

	ProcessWebResponse getTxnJournalReportPagination(JournalTransfer journalTransfer, String pageno, int rwcount);

	ProcessWebResponse getauthJournalTranSearchList(String keyword, String pageno, int offset);

	ProcessWebResponse getJournalTxnSearchList(String keyword, String fromDate, String toDate, String pageno,
			int offset);
}
