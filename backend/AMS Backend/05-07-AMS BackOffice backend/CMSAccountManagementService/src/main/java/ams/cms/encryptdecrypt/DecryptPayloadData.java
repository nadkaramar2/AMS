package ams.cms.encryptdecrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DecryptPayloadData {

	@Autowired
	private AESDecryptionUtil AESDecryptionUtil;
	
	public String decryptPayloadReq(PayloadRequest req) throws Exception
	{
		return AESDecryptionUtil.decryptPayloadData(req);
	}

}
