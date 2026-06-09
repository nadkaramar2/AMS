package ams.cms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect
@Entity
@Table(name = "middleware_app_info")
public class MiddlewareAppInfo
{
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "participant_id")
	private String strParticipantId;
	
	@Column(name = "app_id")
	private String strAppId;
	
	@Column(name = "audit_id")
	private String strAuditId;
	
	@Column(name = "channel_code")
	private String strChannelCode;
	
	@Column(name = "user_loginid")
	private String strUser;
	
	@Column(name = "initial_value")
	private String strInitialValue;
	
	@Column(name = "year")
	private String strYear;
	
	@Column(name = "julian_date")
	private String strJulianDate;
	
	@Column(name = "last_audit_ser_no")
	private String strLastAuditNo;
	
	@Column(name = "created_date")
	private Date strCreatedDate;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrParticipantId() {
		return strParticipantId;
	}

	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}

	public String getStrAppId() {
		return strAppId;
	}

	public void setStrAppId(String strAppId) {
		this.strAppId = strAppId;
	}

	public String getStrAuditId() {
		return strAuditId;
	}

	public void setStrAuditId(String strAuditId) {
		this.strAuditId = strAuditId;
	}

	public String getStrChannelCode() {
		return strChannelCode;
	}

	public void setStrChannelCode(String strChannelCode) {
		this.strChannelCode = strChannelCode;
	}

	public String getStrUser() {
		return strUser;
	}

	public void setStrUser(String strUser) {
		this.strUser = strUser;
	}

	public String getStrInitialValue() {
		return strInitialValue;
	}

	public void setStrInitialValue(String strInitialValue) {
		this.strInitialValue = strInitialValue;
	}

	public String getStrYear() {
		return strYear;
	}

	public void setStrYear(String strYear) {
		this.strYear = strYear;
	}

	public String getStrJulianDate() {
		return strJulianDate;
	}

	public void setStrJulianDate(String strJulianDate) {
		this.strJulianDate = strJulianDate;
	}

	public String getStrLastAuditNo() {
		return strLastAuditNo;
	}

	public void setStrLastAuditNo(String strLastAuditNo) {
		this.strLastAuditNo = strLastAuditNo;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

}
