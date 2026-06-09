package ams.cms.controller;

import static org.junit.jupiter.api.Assertions.*;

import javax.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ams.cms.encryptdecrypt.PayloadRequest;
@SpringBootTest
class CategoryTypeControllerTest {

	@Autowired
	CategoryTypeController categoryTypeController;
	
	@Test
	void testCategorytypedata() 
	{
		HttpServletRequest request = null;
		String iv = "4LxZnEJ9eWc2afPHc0MDIg==";
		String payload = "Vs6d5+1++sYWYLidOlu41qkegBgenpoCnTv89UZuvVEGwYOaYDvjj97klqxP2cQc";
		PayloadRequest payloadRequest = new PayloadRequest();
		payloadRequest.setIv(iv);
		payloadRequest.setPayload(payload);
		categoryTypeController.Categorytypedata(request, payloadRequest);
		fail("Not yet implemented");
	}

	@Test
	void testCategoryTypedata() {
		fail("Not yet implemented");
	}

}
