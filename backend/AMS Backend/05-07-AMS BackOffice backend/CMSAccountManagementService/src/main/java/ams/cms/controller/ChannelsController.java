package ams.cms.controller;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.Channels;
import ams.cms.services.ChannelsService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/channels")
public class ChannelsController
{
	@Autowired
	ChannelsService channelsService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/getChannelList", method = RequestMethod.POST)
	public ResponseEntity<?> getChannelList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChannelList(@RequestBody Channels channels)
	{
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Channels channels = new ObjectMapper().readValue(decryptPayloadReq, Channels.class);
			
			List<Channels> channelList = channelsService.getChannelsList(channels);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(channelList);
		  	return ResponseEntity.ok(encryptProcessResponse);
							
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(null);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
	
	@RequestMapping(value = "/getChanelList", method = RequestMethod.POST)
	public ResponseEntity<?> getCardTypeBasedOnParticipantId(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getChanelList(@RequestBody Channels channels)
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Channels channels = new ObjectMapper().readValue(decryptPayloadReq, Channels.class);
			
			List<Channels> channelList = channelsService.getChannelsList(channels);
			if(channelList != null && channelList.size() > 0)
			{
			processWebResponse.setCode("S0000");
			processWebResponse.setStatus("Success");
			processWebResponse.setMessage("Successfully Retrieved.");
			processWebResponse.setChannelList(channelList);
			}
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		} 
		catch (Exception e) 
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	  	return ResponseEntity.ok(encryptProcessResponse);
		
	}
/*	
	@RequestMapping(value = "/addChannel", method = RequestMethod.POST)
	public ResponseEntity<?> addChannel(@RequestBody Channels channels) {
	    ProcessWebResponse processWebResponse = new ProcessWebResponse();
	    try {
	        Boolean isAlreadyExists = channelsService.isAlreadyExists(channels);
	        if (!isAlreadyExists) {
	            if (channels.getGlAccountType() != null && channels.getGlAccountType().contains("-")) {
	                String[] glAccType = channels.getGlAccountType().split("-");
	                channels.setGlAccountType(glAccType[1].trim());
	                channels.setGlAccountNumber(glAccType[0].trim());  
	                boolean isGlAccountTypeExist = channelsService.IsGLAccTypeAlreadyExistOnchnnel(channels);
	                if (!isGlAccountTypeExist) {
	                    channels = channelsService.addChannel(channels);
	                    processWebResponse.setCode("S0000");
	                    processWebResponse.setStatus("Success");
	                    processWebResponse.setMessage("Successfully Added.");
	                } else {
	                    processWebResponse.setCode("E0000");
	                    processWebResponse.setStatus("Failed");
	                    processWebResponse.setMessage("GL Account Already Linked to Another channel");
	                }
	            } else {
	                processWebResponse.setCode("E0000");
	                processWebResponse.setStatus("Failed");
	                processWebResponse.setMessage("Invalid GL Account Type.");
	            }
	        } else {
	            processWebResponse.setCode("E0000");
	            processWebResponse.setStatus("Failed");
	            processWebResponse.setMessage("Channel Already Exists.");
	        }
	        return ResponseEntity.ok(processWebResponse);
	    } catch (Exception e) {
	        e.printStackTrace();
	        processWebResponse.setCode("E0000");
	        processWebResponse.setStatus("Failed");
	        processWebResponse.setMessage("An error occurred.");
	        return ResponseEntity.ok(processWebResponse);
	    }
	}
	
	*/
	
	//Create API for Channel Search Data Filter SEARCH Based Keyword
	@RequestMapping(value = "/ChannelSearchList/pagination/{pageno}/{rwcount}", method = RequestMethod.POST)
	public ResponseEntity<?> getChannelSearchList(HttpServletRequest request, @RequestBody PayloadRequest req,@PathVariable String pageno,@PathVariable String rwcount)
//	public ResponseEntity<?> getChannelSearchList(@RequestBody Map<String, String> requestBody,@PathVariable String pageno,@PathVariable String rwcount) 
	{
		ProcessWebResponse processWebResponse  = new ProcessWebResponse();
		try
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			Map<String,String> requestBody = new ObjectMapper().readValue(decryptPayloadReq, Map.class);
			
			String keyword = requestBody.get("keyword");
			if (keyword == null || keyword.isEmpty())
			{
				return ResponseEntity.badRequest().body(null); 
			}
			processWebResponse  = channelsService.getChannelSearchList(keyword,pageno, rwcount);
			EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		  	return ResponseEntity.ok(encryptProcessResponse);
		}
		catch(Exception e)
		{
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
		return ResponseEntity.ok(encryptProcessResponse);
	}
}
