package ams.cms.api.controller;

import static org.junit.jupiter.api.Assertions.*;

import javax.servlet.http.HttpServletRequest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ams.cms.api.controller.MerchantTransactionMasterController;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.encryptdecrypt.PayloadRequest;

@SpringBootTest
class MerchantTransactionMasterControllerTest {

	@Autowired
	MerchantTransactionMasterController merchantTransactionMasterController;
	
	@Test
	void test() {
		HttpServletRequest request = null;
		String iv = "D51+bZR1tcrD/qDiftIsSg==";
		String payload = "KuZ2WNmQxPCMVTMpgHHtcDZwMT9fcXJQ1ZRlmVV7hSPVEn3OUjOTKui/sgHUhNg/5yKd3eL0SnD6tOKOtywgGmszplwxtB5F3lv6BimRO8npwgOxx5xsW7Y0kExCm0Cz";
		PayloadRequest payloadRequest = new PayloadRequest();
		payloadRequest.setIv(iv);
		payloadRequest.setPayload(payload);
		merchantTransactionMasterController.viewSettledMerchantTransactionPagination(request, payloadRequest ,"1", "20");
		
		fail("Not yet implemented");
	}

}
