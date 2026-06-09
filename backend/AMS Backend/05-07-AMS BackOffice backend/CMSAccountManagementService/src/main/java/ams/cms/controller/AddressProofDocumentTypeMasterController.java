package ams.cms.controller;

import java.util.List;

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
import ams.cms.model.AcTypeLrsTcsMaster;
import ams.cms.model.AddressProofDocumentTypeMaster;
import ams.cms.services.AddressProofDocumentTypeMasterService;
import ams.cms.util.ProcessResponse;
import ams.cms.util.ProcessWebResponse;

@RestController
@RequestMapping("/address_proof_document_type")
public class AddressProofDocumentTypeMasterController
{
	
	@Autowired
	AddressProofDocumentTypeMasterService addressProofDocumentTypeMasterService;
	
	@Autowired
	private DecryptPayloadData DecryptPayloadData;
		
	@Autowired
	private EncryptProcessResponse EncryptProcessResponse;
	
	@RequestMapping(value = "/documentList", method = RequestMethod.POST)
	public ResponseEntity<?> getAddressProofDocumentTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAddressProofDocumentTypeList(@RequestBody AddressProofDocumentTypeMaster addressProofDocumentTypeMaster)
	{
		String result = null;
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AddressProofDocumentTypeMaster addressProofDocumentTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AddressProofDocumentTypeMaster.class);
			
			List<AddressProofDocumentTypeMaster> addressProofDocumentTypeMasters = addressProofDocumentTypeMasterService.getAddressProofDocumentTypeMasterList(addressProofDocumentTypeMaster);
			if (addressProofDocumentTypeMasters != null && addressProofDocumentTypeMasters.size() > 0)
			{
				EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(addressProofDocumentTypeMasters);
		  		return ResponseEntity.ok(encryptProcessResponse);
			}			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(result);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
	
	@RequestMapping(value = "/documentLst", method = RequestMethod.POST)
	public ResponseEntity<?> getAddresProofDocumentTypeList(HttpServletRequest request, @RequestBody PayloadRequest req)
//	public ResponseEntity<?> getAddresProofDocumentTypeList(@RequestBody AddressProofDocumentTypeMaster addressProofDocumentTypeMaster)
	{
		String result = null;
		ProcessWebResponse processWebResponse=new ProcessWebResponse();
		try 
		{
			String decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(req);
			AddressProofDocumentTypeMaster addressProofDocumentTypeMaster = new ObjectMapper().readValue(decryptPayloadReq, AddressProofDocumentTypeMaster.class);
			
			List<AddressProofDocumentTypeMaster> addressProofDocumentTypeMasters = addressProofDocumentTypeMasterService.getAddressProofDocumentTypeMasterList(addressProofDocumentTypeMaster);
			if (addressProofDocumentTypeMasters != null && addressProofDocumentTypeMasters.size() > 0)
			{
				processWebResponse.setCode("S0000");
				processWebResponse.setStatus("Success");
				processWebResponse.setMessage("Successfully Retrieved.");
				processWebResponse.setAddressProofDocumentTypeMasters(addressProofDocumentTypeMasters);
			}	
			else
			{
				processWebResponse.setCode("E0000");
				processWebResponse.setStatus("Failed");
				processWebResponse.setMessage("Data not Found ");
			}
		}
		catch (Exception e) {
			processWebResponse.setCode("E0000");
			processWebResponse.setStatus("Failed");
			processWebResponse.setMessage("Internal Server Error ");
			e.printStackTrace();
		}
		EncryptedResponse encryptProcessResponse = EncryptProcessResponse.encryptObject(processWebResponse);
  		return ResponseEntity.ok(encryptProcessResponse);
	}
}
