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
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "cfg_card_type")
public class CardTypeModel implements Serializable 
{

private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "participant_id")
	private String strParticipantID;
	
	@Column(name = "card_type")
	private String strCardType;
	
	@Column(name = "description")
	private String strDescription;
	
	@Column(name = "bin")
	private String strBin;
	
	@Column(name = "bin_suffix")
	private String strBinSuffix;
	
	@Column(name = "card_template_id")
	private String strCardTemplateId;
	
	@Column(name = "card_plastic_id")
	private String strCardPlasticId;
	
	@Column(name = "cvn_method_id")
	private String strCvnMethodId;
	
	@Column(name = "pinmailer_format")
	private String strPinMailerFormat;
	
	@Column(name = "decimalization_table")
	private String strDecimalizationFormat;
	
	@Column(name = "ncmc_flag")
	private String strNcmcFlag;
	
	@Column(name = "endpoint")
	private String strEndPoint;
	
	@Column(name = "card_gen_type")
	private String strCardGenType;
	
	@Column(name = "card_token")
	private String strCardToken;
	
	@Transient
	private String strCardNumber;
	
	@Transient
	private String strTokenCard;
	
	@Transient
	private String strCardEncCard;
	@Transient
	private String strCardDescr;
	@Transient
	private String strCardHolderName;
	@Transient
	private String strCardTypeData;
	@Transient
	private String strCardId;
	@Transient
	private String strCardExpDate;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStrParticipantID() {
		return strParticipantID;
	}

	public void setStrParticipantID(String strParticipantID) {
		this.strParticipantID = strParticipantID;
	}

	public String getStrCardType() {
		return strCardType;
	}

	public void setStrCardType(String strCardType) {
		this.strCardType = strCardType;
	}

	public String getStrDescription() {
		return strDescription;
	}

	public void setStrDescription(String strDescription) {
		this.strDescription = strDescription;
	}

	public String getStrBin() {
		return strBin;
	}

	public void setStrBin(String strBin) {
		this.strBin = strBin;
	}

	public String getStrBinSuffix() {
		return strBinSuffix;
	}

	public void setStrBinSuffix(String strBinSuffix) {
		this.strBinSuffix = strBinSuffix;
	}

	public String getStrCardTemplateId() {
		return strCardTemplateId;
	}

	public void setStrCardTemplateId(String strCardTemplateId) {
		this.strCardTemplateId = strCardTemplateId;
	}

	public String getStrCardPlasticId() {
		return strCardPlasticId;
	}

	public void setStrCardPlasticId(String strCardPlasticId) {
		this.strCardPlasticId = strCardPlasticId;
	}

	public String getStrCvnMethodId() {
		return strCvnMethodId;
	}

	public void setStrCvnMethodId(String strCvnMethodId) {
		this.strCvnMethodId = strCvnMethodId;
	}

	public String getStrPinMailerFormat() {
		return strPinMailerFormat;
	}

	public void setStrPinMailerFormat(String strPinMailerFormat) {
		this.strPinMailerFormat = strPinMailerFormat;
	}

	public String getStrDecimalizationFormat() {
		return strDecimalizationFormat;
	}

	public void setStrDecimalizationFormat(String strDecimalizationFormat) {
		this.strDecimalizationFormat = strDecimalizationFormat;
	}

	public String getStrNcmcFlag() {
		return strNcmcFlag;
	}

	public void setStrNcmcFlag(String strNcmcFlag) {
		this.strNcmcFlag = strNcmcFlag;
	}

	public String getStrEndPoint() {
		return strEndPoint;
	}

	public void setStrEndPoint(String strEndPoint) {
		this.strEndPoint = strEndPoint;
	}

	public String getStrCardGenType() {
		return strCardGenType;
	}

	public void setStrCardGenType(String strCardGenType) {
		this.strCardGenType = strCardGenType;
	}

	public String getStrCardToken() {
		return strCardToken;
	}

	public void setStrCardToken(String strCardToken) {
		this.strCardToken = strCardToken;
	}

	public String getStrCardNumber() {
		return strCardNumber;
	}

	public void setStrCardNumber(String strCardNumber) {
		this.strCardNumber = strCardNumber;
	}

	public String getStrTokenCard() {
		return strTokenCard;
	}

	public void setStrTokenCard(String strTokenCard) {
		this.strTokenCard = strTokenCard;
	}

	public String getStrCardEncCard() {
		return strCardEncCard;
	}

	public void setStrCardEncCard(String strCardEncCard) {
		this.strCardEncCard = strCardEncCard;
	}

	public String getStrCardDescr() {
		return strCardDescr;
	}

	public void setStrCardDescr(String strCardDescr) {
		this.strCardDescr = strCardDescr;
	}

	public String getStrCardHolderName() {
		return strCardHolderName;
	}

	public void setStrCardHolderName(String strCardHolderName) {
		this.strCardHolderName = strCardHolderName;
	}

	public String getStrCardTypeData() {
		return strCardTypeData;
	}

	public void setStrCardTypeData(String strCardTypeData) {
		this.strCardTypeData = strCardTypeData;
	}

	public String getStrCardId() {
		return strCardId;
	}

	public void setStrCardId(String strCardId) {
		this.strCardId = strCardId;
	}

	public String getStrCardExpDate() {
		return strCardExpDate;
	}

	public void setStrCardExpDate(String strCardExpDate) {
		this.strCardExpDate = strCardExpDate;
	}
	
	
}
