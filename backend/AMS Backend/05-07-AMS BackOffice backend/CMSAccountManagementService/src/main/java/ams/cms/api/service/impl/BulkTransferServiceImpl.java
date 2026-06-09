package ams.cms.api.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.api.dao.BulkTransferDao;
import ams.cms.api.model.BulkTransfer;
import ams.cms.api.response.CustomerByAccountResponse;
import ams.cms.api.service.BulkTransferService;

@Service
public class BulkTransferServiceImpl implements BulkTransferService 
{
	@Autowired
	BulkTransferDao bulkTransferDao;

	@Override
	public List<CustomerByAccountResponse> getFromAccountBulkDataList(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getFromAccountBulkDataList(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getToAccountBulkDataList(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getToAccountBulkDataList(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getToAccountBulkDataListForNonNigeria(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getToAccountBulkDataListForNonNigeria(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getFromAccountBulkDataListForNonNigeria(BulkTransfer bulkTransfer) 
	{
		return bulkTransferDao.getFromAccountBulkDataListForNonNigeria(bulkTransfer);
	}

	@Override
	public int[] batchEntryOfToAccountUpdateBulkTransfer(List<BulkTransfer> updatableBulkTransferList) 
	{
		return bulkTransferDao.batchEntryOfToAccountUpdateBulkTransfer(updatableBulkTransferList);
	}

	@Override
	public int[] batchEntryOfRjectedToAccountBulkTransfer(List<BulkTransfer> updatableBulkTransferList) 
	{
		return bulkTransferDao.batchEntryOfRjectedToAccountBulkTransfer(updatableBulkTransferList);
	}

	@Override
	public int updateRejectReason(BulkTransfer bulkTransferObject) 
	{
		return bulkTransferDao.updateRejectReason(bulkTransferObject);
	}

	@Override
	public int[] batchEntryOfFromAccountUpdateBulkTransfer(List<BulkTransfer> updatableBulkTransferList) 
	{
		return bulkTransferDao.batchEntryOfFromAccountUpdateBulkTransfer(updatableBulkTransferList);
	}

	@Override
	public int[] batchEntryOfRjectedFromAccountBulkTransfer(List<BulkTransfer> updatableBulkTransferList) 
	{
		return bulkTransferDao.batchEntryOfRjectedFromAccountBulkTransfer(updatableBulkTransferList);
	}

	@Override
	public int[] batchEntryOfApprovedStatusOfBulkTransferData(List<BulkTransfer> updatableBulkTransferList) 
	{
		return bulkTransferDao.batchEntryOfApprovedStatusOfBulkTransferData(updatableBulkTransferList);
	}

	@Override
	public int[] batchEntryOfRejectedStatusOfBulkTransferData(List<BulkTransfer> updatableBulkTransferList) {
		return bulkTransferDao.batchEntryOfRejectedStatusOfBulkTransferData(updatableBulkTransferList);
	}

	@Override
	public int[] batchEntryOfBulkTransfer(List<BulkTransfer> bulkTransfers) throws Exception 
	{
		//bulkTransferDao.saveAll(bulkTransfers);
		return bulkTransferDao.batchEntryOfBulkTransfer(bulkTransfers);
		
 	}
	@Override
	public List<CustomerByAccountResponse> getGLToAccountBulkDataList(BulkTransfer bulkTransfer) {
			//bulkTransferDao.getToAccountBulkDataList(bulkTransfer);
			return bulkTransferDao.getGLToAccountBulkDataList(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getGLToAccountBulkDataListForNonNigeria(BulkTransfer bulkTransfer) {
			//bulkTransferDao.getToAccountBulkDataListForNonNigeria(bulkTransfer);
		return bulkTransferDao.getGLToAccountBulkDataListForNonNigeria(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getFromAccountBulkDataListToGL(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getFromAccountBulkDataListToGL(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getFromAccountBulkDataListToGLForNonNigeria(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getFromAccountBulkDataListToGLForNonNigeria(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getFromAccountToGLBulkDataList(BulkTransfer bulkTransfer) {
			return bulkTransferDao.getFromAccountToGLBulkDataList(bulkTransfer);
	}

	@Override
	public List<CustomerByAccountResponse> getFromAccountToGLBulkDataListForNonNigeria(BulkTransfer bulkTransfer) {
		return bulkTransferDao.getFromAccountToGLBulkDataListForNonNigeria(bulkTransfer);
	}

	@Override
	public int[] batchEntryOfApprovedStatusOfGLToAccountsBulkTransferData(
			List<BulkTransfer> updatableBulkTransferDataList) {
		return bulkTransferDao.batchEntryOfApprovedStatusOfGLToAccountsBulkTransferData(updatableBulkTransferDataList);
	}

	@Override
	public int[] batchEntryOfApprovedStatusOfFromAccountsToGLBulkTransferData(
			List<BulkTransfer> updatableBulkTransferDataList) {
		return bulkTransferDao.batchEntryOfApprovedStatusOfFromAccountsToGLBulkTransferData(updatableBulkTransferDataList);
	}
}
