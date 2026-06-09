package ams.cms.dao.impl;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import ams.cms.dao.MultiCurrencyWalletAccountDao;
import ams.cms.dao.generic.AbstractGenericDao;
import ams.cms.model.MultiCurrencyWalletAccountMaster;

@Repository
public class MultiCurrencyWalletAccountDaoImpl extends AbstractGenericDao<MultiCurrencyWalletAccountMaster> implements MultiCurrencyWalletAccountDao
{
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public int[] batchEntryOfMultiCurrecnyWalletAccountMaster(List<MultiCurrencyWalletAccountMaster> listOfCurrecnyAccountMasters) 
	{
		int[] batchResponse = null;
		try
		{
			return this.jdbcTemplate.batchUpdate("INSERT INTO multi_currency_wallet_account_master "
					+ "(account_type, account_number,currency_wallet_account_number, closing_balance, priority, "
					+ "created_date, created_by) "
					+ "values(?,?,?,?,?,?,?)", new BatchPreparedStatementSetter() 
					{
						@Override
						public void setValues(PreparedStatement psmt, int i) throws SQLException 
						{
							
							psmt.setString(1, listOfCurrecnyAccountMasters.get(i).getStrAccountType());
							psmt.setString(2, listOfCurrecnyAccountMasters.get(i).getStrAccountNumber());
							psmt.setString(3, listOfCurrecnyAccountMasters.get(i).getStrCurrencyWalletAccountNumber());
							psmt.setBigDecimal(4, listOfCurrecnyAccountMasters.get(i).getStrClosingBalance());
							psmt.setString(5, listOfCurrecnyAccountMasters.get(i).getStrPriority());
							psmt.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
							psmt.setString(7, listOfCurrecnyAccountMasters.get(i).getStrCreatedBy());
						}
						@Override
						public int getBatchSize() 
						{
							return listOfCurrecnyAccountMasters.size();
						}
					});
		}
		catch (Exception e) 
		{
			System.out.println("MultiCurrencyWalletAccountDaoImpl.batchEntryOfMultiCurrecnyWalletAccountMaster()"+e);
			e.printStackTrace();
		}
		return batchResponse;
	}

}
