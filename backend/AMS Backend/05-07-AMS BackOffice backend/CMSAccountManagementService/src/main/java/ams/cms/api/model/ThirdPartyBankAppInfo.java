package ams.cms.api.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import ams.cms.util.JsonDateDeserializer;
import ams.cms.util.JsonDateSerializer;

@JsonAutoDetect
@Entity
@Table(name = "third_party_bank_app_info")
public class ThirdPartyBankAppInfo implements Serializable 
{
	private static final long serialVersionUID = 1L; 

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strId;
	
	@Column(name = "participant_id")
	private String strParticipantId;	
	
	@Column(name = "app_id")
	private String appId;
	
	@Column(name = "app_name")
	private String appName;
	
	@Column(name = "client_secret")
	private String clientSecret;
	
	@Column(name = "resource")
	private String resource;
	
	@Column(name = "grant_type")
	private String grantType;
	
	@Column(name = "ocp_apim_subscription_key")
	private String ocpApimSubscriptionKey;
	
	@Column(name = "created_by")
	private String createdBy;
	
	@Column(name = "audit_id")
	private String auditId;
	
	@Column(name = "initial_value")
	private String initialValue;
	
	@Column(name = "year")
	private String year;
	
	@Column(name = "julian_date")
	private String julianDate;
	
	@Column(name = "last_audit_ser_no")
	private String lastAuditSerNo;
	
	@JsonSerialize(using = JsonDateSerializer.class)
	@JsonDeserialize(using = JsonDateDeserializer.class)
	@Column(name = "created_date")
	private Date createdDate;

	public String getStrId() {
		return strId;
	}

	public void setStrId(String strId) {
		this.strId = strId;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getAppName() {
		return appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public String getClientSecret() {
		return clientSecret;
	}

	public void setClientSecret(String clientSecret) {
		this.clientSecret = clientSecret;
	}

	public String getResource() {
		return resource;
	}

	public void setResource(String resource) {
		this.resource = resource;
	}

	public String getGrantType() {
		return grantType;
	}

	public void setGrantType(String grantType) {
		this.grantType = grantType;
	}

	public String getOcpApimSubscriptionKey() {
		return ocpApimSubscriptionKey;
	}

	public void setOcpApimSubscriptionKey(String ocpApimSubscriptionKey) {
		this.ocpApimSubscriptionKey = ocpApimSubscriptionKey;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getAuditId() {
		return auditId;
	}

	public void setAuditId(String auditId) {
		this.auditId = auditId;
	}

	public String getInitialValue() {
		return initialValue;
	}

	public void setInitialValue(String initialValue) {
		this.initialValue = initialValue;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getJulianDate() {
		return julianDate;
	}

	public void setJulianDate(String julianDate) {
		this.julianDate = julianDate;
	}

	public String getLastAuditSerNo() {
		return lastAuditSerNo;
	}

	public void setLastAuditSerNo(String lastAuditSerNo) {
		this.lastAuditSerNo = lastAuditSerNo;
	}

	@Override
	public String toString() {
		return "ThirdPartyBankAppInfo [strParticipantId=" + strParticipantId + ", appId=" + appId + ", auditId="
				+ auditId + ", initialValue=" + initialValue + ", year=" + year + ", julianDate=" + julianDate
				+ ", lastAuditSerNo=" + lastAuditSerNo + "]";
	}
}
