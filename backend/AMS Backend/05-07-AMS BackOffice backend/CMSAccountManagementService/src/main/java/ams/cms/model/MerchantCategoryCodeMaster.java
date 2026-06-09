package ams.cms.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect
@Entity
@Table(name = "merchant_category_code_master")
public class MerchantCategoryCodeMaster implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	@Column(name = "id")
	private String strID;
	@Column(name = "mcc_code")
	private String strMccCode;
	
	@Column(name = "mcc_desc")
	private String strMccCodeDesc;
	
	@Transient
	private String strParticipantID;
	
	@Transient
	private double strTotalCount;
	
	public String getStrMccCode() {
		return strMccCode;
	}

	public void setStrMccCode(String strMccCode) {
		this.strMccCode = strMccCode;
	}

	public String getStrMccCodeDesc() {
		return strMccCodeDesc;
	}

	public void setStrMccCodeDesc(String strMccCodeDesc) {
		this.strMccCodeDesc = strMccCodeDesc;
	}

	public String getStrParticipantID() {
		return strParticipantID;
	}
	
	public void setStrParticipantID(String strParticipantID) {
		this.strParticipantID = strParticipantID;
	}

	public String getStrID() {
		return strID;
	}

	public void setStrID(String strID) {
		this.strID = strID;
	}

	public double getStrTotalCount() {
		return strTotalCount;
	}

	public void setStrTotalCount(double strTotalCount) {
		this.strTotalCount = strTotalCount;
	}


	
	
}
