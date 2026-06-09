package ams.cms.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;

import ams.cms.encryptdecrypt.DecryptPayloadData;
import ams.cms.encryptdecrypt.EncryptProcessResponse;
import ams.cms.encryptdecrypt.EncryptedResponse;
import ams.cms.encryptdecrypt.PayloadRequest;
import ams.cms.model.MultiCurrencyFeeTypeMaster;
import ams.cms.services.MultiCurrencyFeeTypeMasterService;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/multiCurrencyFeeType_Master")
public class MultiCurrencyFeeTypeMasterController 
{
	@Autowired
	MultiCurrencyFeeTypeMasterService multiCurrencyFeeTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;

	@RequestMapping(value = "/addMulticurrencyFeeTypeMaster", method = RequestMethod.POST)
	public ResponseEntity<?> addMulticurrencyFeeTypeMasterData(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> addMulticurrencyFeeTypeMasterData(@RequestBody MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster) 
	{
		ProcessWebResponse processWebResponse = new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			MultiCurrencyFeeTypeMaster multiCurrencyFeeTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, MultiCurrencyFeeTypeMaster.class);

			boolean isfeetypeexit = multiCurrencyFeeTypeMasterService.isFeeTypeAlreadyExit(multiCurrencyFeeTypeMaster);
			if (!isfeetypeexit) 
			{
				if (multiCurrencyFeeTypeMaster.getGlAccountType() != null && multiCurrencyFeeTypeMaster.getGlAccountType().indexOf("-") != -1) 
				{
					String glAccType[] = multiCurrencyFeeTypeMaster.getGlAccountType().split("-");
					multiCurrencyFeeTypeMaster.setGlAccountType(glAccType[0].trim());
					multiCurrencyFeeTypeMaster.setGlAccountNumber(glAccType[1].trim());
					
					boolean IsGlAccountTypeExist = multiCurrencyFeeTypeMasterService.IsGLAccTypeAlreadyExistOnFeeType(multiCurrencyFeeTypeMaster);
					if (!IsGlAccountTypeExist)
					{
						MultiCurrencyFeeTypeMaster addData = multiCurrencyFeeTypeMasterService.addData(multiCurrencyFeeTypeMaster);
						processWebResponse.setCode("S0000");
						processWebResponse.setStatus("success");
						processWebResponse.setMessage("FeeType Saved Successfully ");
					}
					else 
					{
						processWebResponse.setCode("E0000");
						processWebResponse.setStatus("Failed");
						processWebResponse.setMessage("GL Account Already Link to Another Fee Type ");
					}
					
				}
			}
			else 
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage(" FeeType Already Exists! ");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
	    return ResponseEntity.ok(encryptProcessResponse);
	}
}

