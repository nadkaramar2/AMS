package ams.cms.api.handler;

import java.util.List;


import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.http.ResponseEntity;

import ams.cms.api.model.BulkTransfer;
import ams.cms.api.model.BulkTransferDto;
import ams.cms.util.ProcessWebResponse;

public interface BulkTransferHandler 
{
	ProcessWebResponse bulkTransferOneToMany(BulkTransferDto bulkTransferDto);

	ProcessWebResponse bulkTransferManyToOne(BulkTransferDto bulkTransferDto);

	ProcessWebResponse verifyBulkTransferEntries(BulkTransfer bulkTransfer);

	ProcessWebResponse approveBulkTransfers(BulkTransfer bulkTransfer);

	List<BulkTransfer> getBulkTransfer(BulkTransferDto bulkTransfer);

	List<BulkTransfer> findAll();

	List<BulkTransfer> findAllByPreTransactionId(BulkTransferDto bulkTransferDto);

	List<BulkTransfer> getPreTransactionIdByTxnAmount(BulkTransfer bulkTransfer);

	List<BulkTransfer> getAuthorizeBlukTransferList(BulkTransfer bulkTransfer);	
	
	List<BulkTransfer> getAuthorizePreTxnIdBulklist(BulkTransfer bulkTransfer);
	
	ProcessWebResponse rejectBulkTransfersWithReason(BulkTransfer bulkTransfer);
	
	ProcessWebResponse getBulkTransferExcelReqRes(Workbook workbook);
	
	ProcessWebResponse saveBulkTransferExcelData(BulkTransferDto bulkTransfer);
	
	ResponseEntity<?> getAccountLimitInfo(BulkTransferDto bulkTransfer);

	ResponseEntity<?> getCumlativeBalanceCompareTransAmt(BulkTransferDto bulkTransfer);
	
	List<BulkTransfer> getPreTxnIdBulklistForVerify(BulkTransfer bulkTransfer);
	
	//added by ankit
	ProcessWebResponse bulkTransferGLToAccounts(BulkTransferDto bulkTransferDto);
		
	ProcessWebResponse bulkTransferAccountsToGL(BulkTransferDto bulkTransferDto);
	
	ProcessWebResponse getBulkTransferExcelReqResForGTM(Workbook workbook);

	ProcessWebResponse getBulkTransferExcelReqResForMTG(Workbook workbook);
	//added by ankit

	ProcessWebResponse getPreTransactionIdByTxnAmountpaginationData(BulkTransfer bulkTransfer, long pageno,
			long rwcount);

	ProcessWebResponse getPreTxnIdBulklistForVerifyPaginationData(BulkTransfer bulkTransfer, long pageno, long rwcount);

	ProcessWebResponse getAuthroizeByTransferAmountPaginationData(BulkTransfer bulkTransfer, long pageno, long rwcount);

	ProcessWebResponse getAuthorizePreTxnIdBulklistPaginationData(BulkTransfer bulkTransfer, long pageno, long rwcount);
}
