package ams.cms.api.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;

@JsonAutoDetect
@Entity
@Table(name = "api_end_point_log_config")
public class ApiEndPointLogConfig implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "api_endpoint")
	private String apiEndpoint;
	
	@Column(name = "api_endpoint_module")
	private String apiEndpointModule;
	
	@Column(name = "api_name")
	private String apiName;
	
	@Column(name = "api_description")
	private String apiDescription;
	
	@Column(name = "log_enabled")
	private String logEnabled = "Y";
	
	@Column(name = "log_enabled_count")
	private int logEnabledCount; 
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	@Column(name = "created_date")
	private Date createdDate;
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	@Column(name = "updated_date")
	private Date updatedDate;
	
	@Transient
	private double StrTotalCount;
	
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getApiEndpoint() {
		return apiEndpoint;
	}

	public void setApiEndpoint(String apiEndpoint) {
		this.apiEndpoint = apiEndpoint;
	}

	public String getApiEndpointModule() {
		return apiEndpointModule;
	}

	public void setApiEndpointModule(String apiEndpointModule) {
		this.apiEndpointModule = apiEndpointModule;
	}

	public String getApiName() {
		return apiName;
	}

	public void setApiName(String apiName) {
		this.apiName = apiName;
	}

	public String getApiDescription() {
		return apiDescription;
	}

	public void setApiDescription(String apiDescription) {
		this.apiDescription = apiDescription;
	}

	public String getLogEnabled() {
		return logEnabled;
	}

	public void setLogEnabled(String logEnabled) {
		this.logEnabled = logEnabled;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}

	public int getLogEnabledCount() {
		return logEnabledCount;
	}

	public void setLogEnabledCount(int logEnabledCount) {
		this.logEnabledCount = logEnabledCount;
	}

	public double getStrTotalCount() {
		return StrTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		StrTotalCount = strTotalCount;
	}
	
	@Override
	public String toString() {
		return "ApiEndPointLogConfig [id=" + id + ", participantId=" + participantId + ", apiEndpoint=" + apiEndpoint
				+ ", apiEndpointModule=" + apiEndpointModule + ", apiName=" + apiName + ", apiDescription="
				+ apiDescription + ", logEnabled=" + logEnabled + ", logEnabledCount=" + logEnabledCount
				+ ", createdDate=" + createdDate + ", updatedDate=" + updatedDate + "]";
	}

	
}
