package ams.cms.controller;

import static org.junit.jupiter.api.Assertions.*;

import javax.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import ams.cms.encryptdecrypt.PayloadRequest;

@SpringBootTest
class UserMasterControllerTest {

	@Autowired
	UserMasterController userMasterController;
	
	@Test
	void test() {
		
		String pageno = "20";
		String rwcount = "1";
		HttpServletRequest request = null;
		
		
		//"payload": "VZU8PsTqTKs1+04K6GRJ+ijYfGKMs53GHa7ygcwxAmNFgR6vq+NrprK3Em4Zh0MrftYZxNCoL8mVFyxhuAIAglrVmTUbS8VRDObgd9vnJCU=",
		//"iv": "/ukpcRorTt5hI4HxWgobOw=="
		
		
		PayloadRequest req = new PayloadRequest();
//		req.setPayload("HHbqfGQktlcuvkyNiEahvfmTXreomxFpWkPuxpolo5HVwjtLyVgDd5HOKVKTF6FsWTlGoYoM4QWbkpyNYojHVkAwLCp3BmC0JlX8nqOWPSF1kfsJx9j+MP4HBsD4inacqjEJmYKTZP6C0lTmKQTFa943TcbWRgd6UiblhTBcJQI=");
//		req.setIv("drOfr4RRJiwyv6nJxoKo+Q==");
		req.setPayload("IPs/rnZM1PQr1OuA4kTbj/LvDPFw6zhtAKo0+GumQu8QxESy0girdacxU1maAxJW43VwTH2bFNO8r9Qho+J19saDAnvdMgRJ9zLfOT2ruelDiOQSnZruuVSNKBeoVZnDfbpZvPuSYuiQAqrF/GtcUAtOCM4xCx617SSI9dNWFdU=");
		req.setIv("d3H3LVO14SS1w+L5HS9Z7w==");
		ResponseEntity<?> processToViewUserReport = userMasterController.processToViewUserReport(request, req, pageno, rwcount);
		fail("Not yet implemented");
	}

}
