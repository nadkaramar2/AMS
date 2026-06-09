package ams.cms.api.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonFormat;

@JsonAutoDetect
@Entity
@Table(name = "api_end_point_module")
public class ApiEndPointModule {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "participant_id")
	private String participantId;
	
	@Column(name = "api_endpoint_module")
	private String apiEndpointModule;
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
	@Column(name = "created_date")
	private Date createdDate;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getParticipantId() {
		return participantId;
	}

	public void setParticipantId(String participantId) {
		this.participantId = participantId;
	}

	public String getApiEndpointModule() {
		return apiEndpointModule;
	}

	public void setApiEndpointModule(String apiEndpointModule) {
		this.apiEndpointModule = apiEndpointModule;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	@Override
	public String toString() {
		return "ApiEndPointModule [id=" + id + ", participantId=" + participantId + ", apiEndpointModule="
				+ apiEndpointModule + ", createdDate=" + createdDate + "]";
	} 
}
