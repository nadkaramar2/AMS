package ams.cms.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@Table(name = "response_code_descrption_master")
public class ResponseCodeDescrptionMaster 
{
	
private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String strID;
	
	@Column(name = "resp_code")
	private String strRespCode;
	
	@Column(name = "resp_descr")
	private String strRespDescr;
	
	@Column(name = "created_date")
	private Date strCreatedDate;
	
	@Column(name = "created_by")
	private String strCreatedBy;
	
	@Transient
	private String strLinkedRespCode;
	
	@Transient
	private double strTotalCount;

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public String getStrRespCode() {
		return strRespCode;
	}

	public void setStrRespCode(String strRespCode) {
		this.strRespCode = strRespCode;
	}

	public String getStrRespDescr() {
		return strRespDescr;
	}

	public void setStrRespDescr(String strRespDescr) {
		this.strRespDescr = strRespDescr;
	}

	public Date getStrCreatedDate() {
		return strCreatedDate;
	}

	public void setStrCreatedDate(Date strCreatedDate) {
		this.strCreatedDate = strCreatedDate;
	}

	public String getStrCreatedBy() {
		return strCreatedBy;
	}

	public void setStrCreatedBy(String strCreatedBy) {
		this.strCreatedBy = strCreatedBy;
	}

	public String getStrLinkedRespCode() {
		return strLinkedRespCode;
	}

	public void setStrLinkedRespCode(String strLinkedRespCode) {
		this.strLinkedRespCode = strLinkedRespCode;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}
		
}
