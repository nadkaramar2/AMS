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
@Table(name="external_service_uri_master")
public class ExternalServiceUrlMaster implements Serializable 
{
	
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "participant_id")
    private String particiapntId;
    
    @Column(name = "service_name")
    private String serviceName;
    
    @Column(name = "service_url")
    private String serviceUrl;
    
    @Column(name = "service_descr")
    private String serviceDescr;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    @Column(name = "created_date")
    private Date createdDate;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Kolkata")
    @Column(name = "updated_date")
    private Date updatedDate;
    
    @Transient
    private double strTotalCount;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getParticiapntId() {
		return particiapntId;
	}

	public void setParticiapntId(String particiapntId) {
		this.particiapntId = particiapntId;
	}

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public String getServiceUrl() {
		return serviceUrl;
	}

	public void setServiceUrl(String serviceUrl) {
		this.serviceUrl = serviceUrl;
	}

	public String getServiceDescr() {
		return serviceDescr;
	}

	public void setServiceDescr(String serviceDescr) {
		this.serviceDescr = serviceDescr;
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
	
	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}

	@Override
	public String toString() {
		return "ExternalServiceUriMaster [id=" + id + ", particiapntId=" + particiapntId + ", serviceName="
				+ serviceName + ", serviceUrl=" + serviceUrl + ", serviceDescr=" + serviceDescr + ", createdDate="
				+ createdDate + ", updatedDate=" + updatedDate + "]";
	}
	    
}
