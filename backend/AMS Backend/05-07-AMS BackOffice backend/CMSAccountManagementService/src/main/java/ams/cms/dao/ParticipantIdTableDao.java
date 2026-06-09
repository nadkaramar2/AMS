package ams.cms.dao;

import java.util.List;

import ams.cms.model.ParticipantIdTable;
import ams.cms.model.TransactionIdTable;

public interface ParticipantIdTableDao extends GenericDao<ParticipantIdTable>
{
	public List<ParticipantIdTable> getTransactionIdList(String year, String julianDate) ;
	
	public int updateTransactionIdDetails(ParticipantIdTable participantIdTable) ;
}
