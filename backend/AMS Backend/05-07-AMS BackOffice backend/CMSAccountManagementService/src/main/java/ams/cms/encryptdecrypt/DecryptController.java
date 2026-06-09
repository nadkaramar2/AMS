package ams.cms.encryptdecrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/decrypt")
public class DecryptController {
	
	@Autowired
	DecryptPayloadData DecryptPayloadData;
	
	@PostMapping("/getDecryptedString")
	public ResponseEntity<?> getDecryptedRequestData(@RequestBody PayloadRequest request) throws Exception
	{
		String decryptPayloadReq = null;
		try
		{
			decryptPayloadReq = DecryptPayloadData.decryptPayloadReq(request);
			return ResponseEntity.ok(new DecryptedResponse(decryptPayloadReq).getData());	
		}
		catch(Exception e)
		{
			e.printStackTrace();
			decryptPayloadReq = "Request Payload Is Not Properly Encrypted. Reason :"+e.getMessage();
		}
		return ResponseEntity.ok(new DecryptedResponse(decryptPayloadReq).getData());
	}
}
