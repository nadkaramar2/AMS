package ams.cms.config;

import java.text.DateFormat;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdMap;
import ams.cms.services.CustomerIDCreationService;
import ams.cms.utility.Utils;


@Component
public class CustomerIdCreationConfig implements CustomerIdCreationConfigIF
{
	@Autowired
	CustomerIDCreationService customerIDCreationService;
	
	@Override
	public CustomerIdMap getCustId() {

		String customerID = null;
		
		Map<String, String> CustomerIdMapValues = new HashMap<String, String>(); 
		
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		try 
		{
			
			String year = String.valueOf((LocalDateTime.now().getYear()) % 100);//23
			String dayOfCurrentYearinStr = String.valueOf(LocalDateTime.now().getDayOfYear());//37
			
			StringBuilder julianDayFormatSb = new StringBuilder("");
			
			if (dayOfCurrentYearinStr.length() == 1) {
				julianDayFormatSb.append("00").append(dayOfCurrentYearinStr);
			}
			else if (dayOfCurrentYearinStr.length() == 2) {
				julianDayFormatSb.append("0").append(dayOfCurrentYearinStr);
			}
			else
			{
				julianDayFormatSb.append(dayOfCurrentYearinStr);
			}
			String julianDayFormat = julianDayFormatSb.toString();
			
			CustomerIdMapValues.put("julianYear", year);
			CustomerIdMapValues.put("julianDate", julianDayFormat);
			
			CustomerIdMap CustomerIdMap = new CustomerIdMap();
			CustomerIdMap.setStrYear(year);
			CustomerIdMap.setStrJulianDate(julianDayFormat);
			
			
			String Date = dateFormat.format(new Date());
			
			String custIdvalue = customerIDCreationService.getCustId(year, julianDayFormat);
			
			//if(custIdvalue == null) 
			if(custIdvalue != null && custIdvalue.trim().length() > 0)
			{
				//String customerIdIncremnt = (custIdvalue.substring(2, (custIdvalue.length() - 3))); //000001 --2
				
				//int lastindexValue = customerIdIncremnt.lastIndexOf("0");
				
				//int customerIdValue = Integer.parseInt(customerIdIncremnt.substring(lastindexValue)); //1				
				//customerIdValue++;
				
				//String numbrofZeros = customerIdIncremnt.substring(0, lastindexValue + 1);
				
				//customerID = year + numbrofZeros + customerIdValue + julianDayFormat;
				String getIncrementalSerialNo = custIdvalue.substring(0, custIdvalue.length() - julianDayFormat.length());
				System.out.println("IncrementalSerialNo in str::"+getIncrementalSerialNo);
				
				int incrementalSerialNo = Integer.parseInt(getIncrementalSerialNo);			
				System.out.println("incrementalSerialNo::"+incrementalSerialNo);
				
				incrementalSerialNo = incrementalSerialNo + 1;
				System.out.println("New incrementalSerialNo::"+incrementalSerialNo);
				
				customerID = String.valueOf(incrementalSerialNo).concat(julianDayFormat);
				System.out.println("Updated lastSerialNo::"+customerID);
				
				CustomerIdMapValues.put("action", "U");
				CustomerIdMapValues.put("cust_id", customerID);
				CustomerIdMap.setStrAction("U");
			}
			else 
			{ 
				customerID = year + "000001" + julianDayFormat;
				CustomerIdMapValues.put("action", "A");
				CustomerIdMapValues.put("cust_id", customerID);
				CustomerIdMap.setStrAction("A");
			}	   
			 
			CustomerIdMap.setStrCustID(customerID);
			CustomerIdMapValues.put("cust_id", customerID );
			return CustomerIdMap;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return null;
		

	}

	@Override
	public int updateCustId(CustomerIdCreation customerIdCreation)
	{
		try 
		{
			Date birthDate = Utils.simpleDateFormat.parse(customerIdCreation.getStrDOB());
			customerIdCreation.setBirthDate(birthDate);
		}
		catch (Exception e) {
			e.printStackTrace();
		}		
		return customerIDCreationService.insertCustId(customerIdCreation);
	}

	@Override
	public List<CustomerIdCreation> getcustomerdetailsbyId(CustomerIdCreation customerIdCreation) {
		
		return customerIDCreationService.getcustomerdetailsbyId(customerIdCreation);
	}

	
	

}
