package ams.cms.encryptdecrypt;

import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AESEncryptionUtil {

	@Autowired
    private KeysSetter keysSetter;
	
    private static final String AES = "AES";
    private static final String AES_CBC_PKCS5_PADDING = "AES/CBC/PKCS5Padding";

    private String dbKey;
    
    public void useSecretKey() {
    	dbKey = keysSetter.getSecretKey();
    }
    
    
    private static byte[] generateIv() throws NoSuchAlgorithmException {
        SecureRandom secureRandom = SecureRandom.getInstance("SHA1PRNG");
        byte[] iv = new byte[16];
        secureRandom.nextBytes(iv);
        return iv;
    }
    
    /*In Use For Encryption And Decryption */
	public EncryptedResponse encryptResponseData(String data) throws Exception {
	    	
	        Cipher cipher = Cipher.getInstance(AES_CBC_PKCS5_PADDING);
	        useSecretKey();
	        String key = dbKey;
	        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
	        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, AES);
	        
	        
	        byte[] iv = generateIv();
	        IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);
	        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivParameterSpec);
	        
	        
	        byte[] encryptedData = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
	        
	        String encodedIV = Base64.getEncoder().encodeToString(iv);
	        
	        String encodedEncryptedData = Base64.getEncoder().encodeToString(encryptedData);
	        
	        return new EncryptedResponse(encodedEncryptedData,encodedIV);
	    }
}
