package ams.cms.api.utitlity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.api.dao.ComplaintDao;
import ams.cms.api.model.ComplaintIdTable;
import ams.cms.api.model.TransactionIdTable;
import ams.cms.api.service.ComplaintIdTableService;
import ams.cms.api.service.TransactionIdTableService;
import ams.cms.utility.RandomString;
//created By ankit 
/*
 * Note - Two object initialization was throwing error so will have to create a Seprate Utils
 * 	      for Complaint and Transaction
 * */
@Component
public class Utils {
	
	public static String deviceId;
	public static SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd");
	public static DateTimeFormatter dateformatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	public static DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
	private static ComplaintIdTableService complaintIdTableService;
	
	@Autowired
	public Utils(ComplaintIdTableService complaintIdTableServiceObj) {
		Utils.complaintIdTableService = complaintIdTableServiceObj;
	}
	
	public static String DateAndHoursFormat() 
	{
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		String formattedDate = dateFormat.format(date);
		return formattedDate;
	}

	public static Date getCurrentDateFormat() {
		Date date = new Date();
		return date;
	}
	
	public static Date getCurrentDate() 
	{
		return new Date();
	}
	
	public static BigDecimal additionValueResult(BigDecimal value1, BigDecimal value12) 
	{
		return value1.add(value12).setScale(2, RoundingMode.HALF_UP);
	}
	
	public static BigDecimal subtractValueResult(BigDecimal value1, BigDecimal value12) 
	{
		return value1.subtract(value12).setScale(2, RoundingMode.HALF_UP);
	}
	
	
	public static String generateComplaintId(int num) {
		String complaintFormat = String.format("%05d", num);
		String complaintId = ("C" + complaintFormat);
		return complaintId;
	}
	
	public static Timestamp  getCurrentTimestamp() {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		return timestamp;
	}
	
	public static Time getFormattedCurrentTime() throws Exception 
	{
		SimpleDateFormat timeFormat = new SimpleDateFormat();
		Date curretDate = new Date();
		String timeFormatdate = timeFormat.format(curretDate);
		return new java.sql.Time(timeFormat.parse(timeFormatdate).getTime());
	}
	
	public static String getGeneratedComplaintId() 
	{
		String complaintId = null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try 
		{
			String year = String.valueOf((LocalDateTime.now().getYear()) % 100);
			String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());
			StringBuilder julianDayFormatSb = new StringBuilder("");
			
			if (dayOfCurrentYearinStr.length() == 1) {
				julianDayFormatSb.append("00").append(dayOfCurrentYearinStr);
			}
			else if (dayOfCurrentYearinStr.length() == 2) {
				julianDayFormatSb.append("0").append(dayOfCurrentYearinStr);
			}
			else {
				julianDayFormatSb.append(dayOfCurrentYearinStr);
			}
			String julianDayFormat = julianDayFormatSb.toString();
			
			String Date = dateFormat.format(new Date());
			
			List<ComplaintIdTable> complaintIdTables = complaintIdTableService.getComplaintIdList(year, julianDayFormat);
			ComplaintIdTable complaintIdTable = null;
			
			if(complaintIdTables.isEmpty()) 
			{
				String yearJulianDateFormatData = year + julianDayFormat;
				complaintIdTable = new ComplaintIdTable();
				complaintId = yearJulianDateFormatData + "0000001";
				complaintIdTable.setStrYear(year);
				complaintIdTable.setStrJulianDate(julianDayFormat);
				complaintIdTable.setStrLastComplaintSerialNo(complaintId);
				complaintIdTable.setStrCreatedDate(Date);
				complaintIdTable.setStrCreatedBy("System"); 
				complaintIdTableService.saveComplaintIdDetails(complaintIdTable);
			}
			else 
			{
				complaintIdTable = complaintIdTables.get(0); 
				complaintId = String.valueOf(Long.parseLong(complaintIdTable.getStrLastComplaintSerialNo()) + 1);
				complaintIdTable.setStrLastComplaintSerialNo(complaintId);
				complaintIdTable.setStrCreatedDate(Date);
				complaintIdTableService.updateComplaintIdDetails(complaintIdTable);
			}	   
			return complaintId;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return complaintId;
	}
	public static String getTranCategoryType(String tranType)
	{
		String tranCategory = "";
		if ("P2P".equals(tranType)) 
		{
			tranCategory = "P";
		}
		else if ("P2M".equals(tranType)) {
			tranCategory = "M";
		}
		else if ("M2M".equals(tranType)) {
			tranCategory = "M";
		}
		else {
			tranCategory = "NA";
		}
		return tranCategory;
	}
	
	public static int getOffsetValue(String pageSize, String pageNumber) 
	{
		int offset = 0;
		try 
		{
			int recordPerSize = Integer.parseInt(pageSize);
			int pageNo = Integer.parseInt(pageNumber);
			
			offset = (pageNo - 1) * recordPerSize;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return offset;
	}
	
	public static String getExpiryDateStr(String dbExpiryDateStr) 
	{
			try 
			{
				if (dbExpiryDateStr!=null && dbExpiryDateStr.trim().length() > 0)
				{
					SimpleDateFormat sdf = new SimpleDateFormat("MM/YY");				
					SimpleDateFormat parsingSdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss");				
					
					Date parsedDate = parsingSdf.parse(dbExpiryDateStr);				
					System.out.println("parsedDate::"+parsedDate);
					
					String expiryDateStr = sdf.format(parsedDate);				
					System.out.println("expiryDateStr::"+expiryDateStr);
					
					return expiryDateStr;
				}
			}
			catch (Exception e) 
			{
				e.printStackTrace();
			}
			return "";
	}
	public static java.sql.Date getCurrentSqlDate() 
	{
		return new java.sql.Date(new Date().getTime());
	}
	
	public static BigDecimal stringToBigDecimal(String txnAmount) 
	{
		return new BigDecimal(txnAmount).setScale(2, RoundingMode.HALF_UP);
	}
	
	public static String getCurrentDbDateStr() 
	{
		String strCurrentDate = null;
		try 
		{
			Date curreDate = new Date();
			strCurrentDate = simpleDateFormat3.format(curreDate);
			System.out.println("strCurrentDate::"+strCurrentDate);
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return strCurrentDate;
	}
	//added for ThiredParty Pool Account Balance Fetching
	public static boolean isTimeDifferenceInNegative(String tokenExpireTimeInMillisecond) 
	{
		boolean isNegativeDiffer = false;
		try 
		{
			long tokenExpireTimeInMillisec = Long.parseLong(tokenExpireTimeInMillisecond);
			long currentTimeInMillisec = System.currentTimeMillis()/1000;
			
			long difference = tokenExpireTimeInMillisec - currentTimeInMillisec;
			if(difference < 0) 
			{
				isNegativeDiffer = true;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return isNegativeDiffer;
	}
	
	public static String getJulianYear() {
		return String.valueOf((LocalDateTime.now().getYear()) % 100);
	}
	
	public static String getJulianDate() 
	{
		String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());		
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
		return julianDayFormatSb.toString();
	}
	
	public static String getIncrementedValue(String value) 
	{
		String result = "";
		int valLen = value.length();
		
		long val = Long.parseLong(value);	//0000	
		val = val + 1;//12
		
		String incrementedValStr = String.valueOf(val);
		int incrementedValLength = incrementedValStr.length();
		
		int remainingLen = value.length();
		if (valLen > incrementedValLength) 
		{
			remainingLen = value.length() - incrementedValStr.length();
			result = value.substring(0, remainingLen) + incrementedValStr;
		}
		else
		{
			result = incrementedValStr;
		}
		return result;
	}
	
	public static String getAlphaNumericAuditId(int length) 
	{
		String alphaNumericResult = null;
		try 
		{
			RandomString randomString = new RandomString(length);
			alphaNumericResult = randomString.nextString();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return alphaNumericResult;
	}
	
	
	public static String bigDecimalToString(BigDecimal bigDecimal) 
	{
		return bigDecimal.toPlainString();
	}

	public static Double stringToDouble(String value) {
		double convertValue = Double.parseDouble(value);
		return convertValue;
	}
}
