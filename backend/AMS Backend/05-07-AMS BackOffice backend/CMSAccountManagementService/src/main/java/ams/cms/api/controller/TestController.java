package ams.cms.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

//added by ankit for testing og image API
@RequestMapping("/test")
@RestController
public class TestController {

	@RequestMapping(path = "/addImage", method = RequestMethod.POST)
	public ResponseEntity<?> addImage(@RequestParam("image") MultipartFile image,
			@RequestParam("mobileNo") String mobileNo) {
		return ResponseEntity.ok("Nothing");
	}
	
	@RequestMapping(path = "/testStr", method = RequestMethod.GET)
	public ResponseEntity<?> testStr() {
		return ResponseEntity.ok("Hello World!!!");
	}
	
}
