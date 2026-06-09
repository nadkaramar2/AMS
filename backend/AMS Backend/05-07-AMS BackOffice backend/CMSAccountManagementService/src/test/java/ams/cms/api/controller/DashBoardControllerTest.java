package ams.cms.api.controller;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import ams.cms.api.controller.DashBoardController;
import ams.cms.encryptdecrypt.PayloadRequest;

@SpringBootTest
class DashBoardControllerTest {

	@Autowired
	DashBoardController dashboardController;
	
	@Test
	void testGetTransactingTransactionTypesNew() {
		fail("Not yet implemented");
	}

	@Test
	void testGetNonTransactingTransactionTypesV2() {
		String iv = "xfUhO9LllRDOqU26DFrPcw==";
		String payload = "izKaRWlTeI+oAxvM4XTJoT3OjhARYto96IWfOOmqZfvgJoyMCb0ChsjjavT4HDm4o3KimiilUmwGJTZHdbdz8vrSiGfqTqC6R7NS4klPyHE=";
		PayloadRequest payloadRequest = new PayloadRequest();
		payloadRequest.setIv(iv);
		payloadRequest.setPayload(payload);
		dashboardController.getNonTransactingTransactionTypesV2(payloadRequest);
		fail("Not yet implemented");
	}

	@Test
	void testGetTransactingTransactionTypesV3() {
		fail("Not yet implemented");
	}

	@Test
	void testGetTransactingTransactionTypesV4() {
		fail("Not yet implemented");
	}

}
