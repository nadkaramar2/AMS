package ams.cms.encryptdecrypt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EncryptProcessResponse {

	@Autowired
	AESEncryptionUtil AESEncryptionUtil;
	
	public EncryptedResponse encryptObject(Object object) {
		String convertJsonToString = JsonToStringConverter.convertJsonToString(object);
		EncryptedResponse encryptResponseData = null;
		try {
			encryptResponseData = AESEncryptionUtil.encryptResponseData(convertJsonToString);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return encryptResponseData;
	}
	
}
