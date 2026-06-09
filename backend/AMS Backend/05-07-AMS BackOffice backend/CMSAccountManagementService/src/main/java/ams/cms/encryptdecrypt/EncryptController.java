package ams.cms.encryptdecrypt;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/encrypt")
public class EncryptController {

	
	@Autowired
	private AESEncryptionUtil aesEncryptionUtil;
	
	private static final String key = "76849f90acecd0ba54478ff1055f5d2f";
	
	@PostMapping("/getEncryptedString")
	public ResponseEntity<?> getEncryptedRequestData(HttpServletRequest request) throws Exception
	{
		CachedBodyHttpServletRequestWrapper requestWrapper = new CachedBodyHttpServletRequestWrapper(request);
		String requestBody = getRequestBody(requestWrapper);

//		EncryptedResponse encryptResponseData = AESEncryptionUtil.encryptResponseData(requestBody);
		
		EncryptedResponse encryptResponseData = aesEncryptionUtil.encryptResponseData(requestBody);
		
		return ResponseEntity.ok(encryptResponseData);
	}
	
	
	
	//added by ankit to get the request body as string 
	private String getRequestBody(HttpServletRequest request) throws IOException {
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = null;

        try {
            if (request.getInputStream() != null) {
                bufferedReader = new BufferedReader(new InputStreamReader(request.getInputStream()));
                char[] charBuffer = new char[128];
                int bytesRead;
                while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
                    stringBuilder.append(charBuffer, 0, bytesRead);
                }
            }
        } finally {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
        }

        return stringBuilder.toString();
    }
	//added by ankit to get the request body as string 
	
}
