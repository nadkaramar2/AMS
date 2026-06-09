package ams.cms.encryptdecrypt;

public class EncryptedResponse {

	private String payload;
	private String iv;
	
	public EncryptedResponse() {
		super();
	}
	
	public EncryptedResponse(String payload, String iv) {
		super();
		this.payload = payload;
		this.iv = iv;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public String getIv() {
		return iv;
	}
	public void setIv(String iv) {
		this.iv = iv;
	}
	
}

