package ams.cms.api.response;

import java.io.Serializable;

import org.springframework.http.MediaType;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonAutoDetect
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThirdPartyHeaderRequest implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private MediaType mediaType;
	private String ocpApimSubscriptionKey;
	private String authorization;
	
	public MediaType getMediaType() {
		return mediaType;
	}
	public void setMediaType(MediaType mediaType) {
		this.mediaType = mediaType;
	}
	public String getOcpApimSubscriptionKey() {
		return ocpApimSubscriptionKey;
	}
	public void setOcpApimSubscriptionKey(String ocpApimSubscriptionKey) {
		this.ocpApimSubscriptionKey = ocpApimSubscriptionKey;
	}
	public String getAuthorization() {
		return authorization;
	}
	public void setAuthorization(String authorization) {
		this.authorization = authorization;
	}
}
