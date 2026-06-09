package ams.cms.controller;

import static org.junit.jupiter.api.Assertions.*;

import javax.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ams.cms.encryptdecrypt.PayloadRequest;

@SpringBootTest
class FeeTypeMasterControllerTest {

	@Autowired
	FeeTypeMasterController feeTypeMasterController;
	
	@Test
	void testAddFeeTypeMapping() {
		HttpServletRequest request = null;
		String iv = "Scq/boEfh+qX87xPOaq2MA==";
		String payload = "u/spqVbFdmIcSwER91vMQInGYSTPqDM2T7gLSlwCkcpi6kdkkSOptQur8cG5D2W8LNiwBWPERkG2XjOH6OaVD2r+28WwQ6P+NqTZpYS7baUoUUU729mPe7qKXZifRiFTGkucP8Zqwa3x9Ex5BSeIv3KtRtr59LF/r/zG0oyWwlnuMW7+jlgFbUQYvyaDhDXjkLNtKC/X4tBjru0twKtiz7BXDN8QZw9/unoT000ZCJ2xD2i4yefDKVeaDgsS1Gb3N2WGICTZMvcyTj+paRRDc/qDdpD0O1IGepWDVwc3DxSQjtmCCg6Vy1UKvzRTutSFNFGeniRVLLkiLdEcHQzB519vOUFg3OB0vVpt/fMsacw=";
		PayloadRequest payloadRequest = new PayloadRequest();
		payloadRequest.setIv(iv);
		payloadRequest.setPayload(payload);
		feeTypeMasterController.addFeeTypeMapping(request, payloadRequest);
		
	}

}
