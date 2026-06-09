package ams.cms.services.impl;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ams.cms.dao.ParticipantIdTableDao;
import ams.cms.model.ParticipantIdTable;
import ams.cms.services.ParticipantIdTableService;

@Service
public class ParticipantIdTableServiceImpl implements ParticipantIdTableService
{
	@Autowired
	ParticipantIdTableDao participantIdTableDao;

	@Override
	public ParticipantIdTable addParticipant(ParticipantIdTable participantIdTable) throws Exception 
	{
		 participantIdTableDao.save(participantIdTable);
		 return participantIdTable;
	}
	
	@Override
	public String getparticipantid(String participantName) 
	{
		String participantId= null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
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
			
			String Date = dateFormat.format(new Date());
			
			List<ParticipantIdTable> transactionIdTables = participantIdTableDao.getTransactionIdList(year, julianDayFormat);
			ParticipantIdTable participantIdTable = null;
			
			if(transactionIdTables.isEmpty()) 
			{
				String yearJulianDateFormatData = year + julianDayFormat;
				participantIdTable = new ParticipantIdTable();
				participantId =participantName + yearJulianDateFormatData + "0000001";
				participantIdTable.setStrYear(year);
				participantIdTable.setStrJulianDate(julianDayFormat);
				participantIdTable.setStrParticipantId(participantId);
				participantIdTable.setStrCreatedDate(Date);
				participantIdTable.setStrCreatedBy("System"); 
				
				addParticipant(participantIdTable);
			}
			else 
			{
				participantIdTable = transactionIdTables.get(0); 
				String updatedParticipantId = participantIdTable.getStrParticipantId();
				
				String prefixParticipant = updatedParticipantId.substring(0,3);
				
				updatedParticipantId = updatedParticipantId.substring(3,updatedParticipantId.length());
				participantId = participantName + String.valueOf(Long.parseLong(updatedParticipantId) + 1);
				
				participantIdTable.setStrParticipantId(participantId);
				participantIdTable.setStrCreatedDate(Date);
				participantIdTableDao.updateTransactionIdDetails(participantIdTable);
			}	   
			return participantId;
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return participantId;
	}
}
