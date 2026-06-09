
package ams.cms;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.client.RestTemplate;

import ams.cms.logger.AMSLogger;

@SpringBootApplication
@EnableConfigurationProperties({ FileUploadProperties.class })
public class AMSCmsAccountManagementServiceApplication 
{
	public static void main(String[] args) 
	{
		SpringApplication.run(AMSCmsAccountManagementServiceApplication.class, args);
		
		try
		{
			String requestURL = "https://apitest.nibss-plc.com.ng/reset";
			
			Map<String, Object> requestBody = new HashMap<>();
			requestBody.put("client_id", "0b54e219-9681-47cf-bcfb-bf72315157d9");
			requestBody.put("client_secret", "uzY8Q~l1l54gZWpK4ShaqoGc.3H4TE0.deKbacZF");
			requestBody.put("grant_type", "client_credentials"); 
			requestBody.put("scope", "0b54e219-9681-47cf-bcfb-bf72315157d9/.default");
			
			//String resp = RequestResponseUtils.getExternalServerResponseWithOutToken(requestURL, requestBody);
			//String resp = RequestResponseUtils.getTokenFromExternalServer();
		}
		catch (Exception e) {
			e.printStackTrace();
		}		
	}
	
	static 
	{
		AMSLogger.deleteExistingLogFile();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() 
	{
		return new BCryptPasswordEncoder();
	}
	

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}
