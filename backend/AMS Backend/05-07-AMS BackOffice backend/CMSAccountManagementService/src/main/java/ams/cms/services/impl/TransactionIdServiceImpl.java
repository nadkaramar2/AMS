package ams.cms.services.impl;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.TransactionIdDao;
import ams.cms.model.TransactionIdTable;
import ams.cms.services.TransactionIdService;
import ams.cms.utility.Utils;

@Service
public class TransactionIdServiceImpl implements TransactionIdService
{
	@Autowired
	TransactionIdDao transactionIdDao;
	
	@Override
	public List<TransactionIdTable> getTransactionIdList(String year, String julianDayFormat) {
		return transactionIdDao.getTransactionIdList( year, julianDayFormat);
	}

	@Override
	public void saveTransactionIdDetails(TransactionIdTable transactionIdTable) {
		transactionIdDao.save(transactionIdTable);
	}

	@Override
	public int updateTransactionIdDetails(TransactionIdTable transactionIdTable) {
		return transactionIdDao.updateTransactionIdDetails(transactionIdTable);		
	}

	@Override
	public void savePreTransactionIdDetails(TransactionIdTable transactionIdTable) 
	{
		transactionIdDao.savePreTransactionIdDetails(transactionIdTable);		
	}

	@Override
	public int updatePreTransactionIdDetails(TransactionIdTable transactionIdTable) 
	{
		return transactionIdDao.updatePreTransactionIdDetails(transactionIdTable);
	}

	@Override
	public List<TransactionIdTable> getPreTransactionIdList(String year, String julianDate) {
		return transactionIdDao.getPreTransactionIdList(year, julianDate);
	}
	
	@Override
	public String getNewTransactionId() 
	{
		String newTxnId = null;
		try 
		{
			String year = String.valueOf((LocalDateTime.now().getYear()) % 100);//23
			String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());//37
			
			StringBuilder julianDayFormatSb = new StringBuilder("");
			
			if (dayOfCurrentYearinStr.length() == 1) 
			{
				julianDayFormatSb.append("00").append(dayOfCurrentYearinStr);
			}
			else if (dayOfCurrentYearinStr.length() == 2) 
			{
				julianDayFormatSb.append("0").append(dayOfCurrentYearinStr);
			}
			else
			{
				julianDayFormatSb.append(dayOfCurrentYearinStr);
			}
			String julianDayFormat = julianDayFormatSb.toString();
			
			//SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSSSSS");
			
			//String currentStrDate = sdf.format(new Date()); 
			
			//Date currentDate = sdf.parse(currentStrDate);
			//long currentNanoSec = currentDate.getTime();			
			
			//newTxnId = year + julianDayFormat + currentNanoSec + Utils.nDigitRandomNo(7);
			newTxnId = year + julianDayFormat + Utils.nDigitRandomNo(7) + Utils.getDateTimeInMilliseconds();			
		}
		catch (Exception e) 
		{
			e.getMessage();
		}				
		return newTxnId;
	}
	
	public static Long getDateTimeInMilliseconds() 
	{
		try 
		{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SS");
			
			String currentDateStr = sdf.format(new Date());
			System.out.println("currentDateStr::"+currentDateStr);
			
			Date crDate = sdf.parse(currentDateStr);
			System.out.println("crDate::"+crDate);
			
			Long milliSeconds = crDate.getTime();
			System.out.println("milliSeconds::"+milliSeconds);
			
			return milliSeconds;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	

}
