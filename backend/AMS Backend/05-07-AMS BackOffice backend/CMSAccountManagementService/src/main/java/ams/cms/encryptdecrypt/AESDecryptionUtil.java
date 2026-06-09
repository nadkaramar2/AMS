package ams.cms.encryptdecrypt;



import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AESDecryptionUtil {

	@Autowired
    private KeysSetter keysSetter;
	
    private static final String AES = "AES";
    private static final String AES_CBC_PKCS5_PADDING = "AES/CBC/PKCS5Padding";
    
    private String dbKey;
    
    public void useSecretKey() {	
    	dbKey = keysSetter.getSecretKey();
    }
    
    
    /*In Use For Decryption*/
    public String decryptPayloadData(PayloadRequest data) throws Exception 
    {
    	
        Cipher cipher = Cipher.getInstance(AES_CBC_PKCS5_PADDING);
        useSecretKey();
        String secretKey = dbKey;
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, AES);
        
        String encodedIV = data.getIv();
        String encodedData = data.getPayload();
        
        byte[] decodedIv = Base64.getDecoder().decode(encodedIV);
        byte[] decodedEncryptedData = Base64.getDecoder().decode(encodedData);
        
        IvParameterSpec ivParameterSpec = new IvParameterSpec(decodedIv);
        
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivParameterSpec);
        
        byte[] decryptedData = cipher.doFinal(decodedEncryptedData);
       
        return new String(decryptedData, StandardCharsets.UTF_8);
        
    }
    
    
}