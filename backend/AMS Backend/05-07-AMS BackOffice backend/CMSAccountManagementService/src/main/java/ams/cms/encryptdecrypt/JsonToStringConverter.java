package ams.cms.encryptdecrypt;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonToStringConverter {

	
	public static String convertJsonToString(Object obj) 
	{
		ObjectMapper mapper = new ObjectMapper();
		
		String reqres = "";
		try
		{
			reqres = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
		} 
		catch (JsonProcessingException e) 
		{
			e.printStackTrace();
		}

		return reqres;
	}
}
