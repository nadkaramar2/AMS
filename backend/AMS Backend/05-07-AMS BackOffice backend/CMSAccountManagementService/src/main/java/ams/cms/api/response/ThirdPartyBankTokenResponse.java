package ams.cms.api.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import ams.cms.api.model.ThirdPartyBankAppInfo;

@JsonAutoDetect
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThirdPartyBankTokenResponse implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private ThirdPartyBankAppInfo thirdPartyBankAppInfo;
	
	@JsonProperty("token_type")
	private String tokenType;
	
	@JsonProperty("expires_in")
	private String expiresIn;
	
	@JsonProperty("ext_expires_in")
	private String extExpiresIn;
	
	@JsonProperty("expires_on")
	private String expiresOn;
	
	@JsonProperty("not_before")
	private String notBefore;
	
	@JsonProperty("resource")
	private String resource;
	
	@JsonProperty("access_token")
	private String accessToken;

	public String getTokenType() {
		return tokenType;
	}

	public void setTokenType(String tokenType) {
		this.tokenType = tokenType;
	}

	public String getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(String expiresIn) {
		this.expiresIn = expiresIn;
	}

	public String getExtExpiresIn() {
		return extExpiresIn;
	}

	public void setExtExpiresIn(String extExpiresIn) {
		this.extExpiresIn = extExpiresIn;
	}

	public String getExpiresOn() {
		return expiresOn;
	}

	public void setExpiresOn(String expiresOn) {
		this.expiresOn = expiresOn;
	}

	public String getNotBefore() {
		return notBefore;
	}

	public void setNotBefore(String notBefore) {
		this.notBefore = notBefore;
	}

	public String getResource() {
		return resource;
	}

	public void setResource(String resource) {
		this.resource = resource;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}

	public ThirdPartyBankAppInfo getThirdPartyBankAppInfo() {
		return thirdPartyBankAppInfo;
	}

	public void setThirdPartyBankAppInfo(ThirdPartyBankAppInfo thirdPartyBankAppInfo) {
		this.thirdPartyBankAppInfo = thirdPartyBankAppInfo;
	}

	@Override
	public String toString() {
		return "ThirdPartyBankTokenResponse [tokenType=" + tokenType + ", resource=" + resource + ", accessToken="
				+ accessToken + "]";
	}
}
