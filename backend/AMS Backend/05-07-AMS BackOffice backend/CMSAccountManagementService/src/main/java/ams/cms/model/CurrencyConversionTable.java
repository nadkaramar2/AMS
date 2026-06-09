package ams.cms.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@JsonAutoDetect
@Entity
@DynamicUpdate
@Table(name = "currency_conversion_master")
public class CurrencyConversionTable 
{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private String id;

	@Column(name = "from_currency")
	private String fromcurrency;

	@Column(name = "to_currency")
	private String tocurrency;

	@Column(name = "from_currency_value")
	private String fromcurrencyvalue;

	@Column(name = "to_currency_conversion")
	private String toCurrencyConversion;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getFromcurrency() {
		return fromcurrency;
	}

	public void setFromcurrency(String fromcurrency) {
		this.fromcurrency = fromcurrency;
	}

	public String getTocurrency() {
		return tocurrency;
	}

	public void setTocurrency(String tocurrency) {
		this.tocurrency = tocurrency;
	}

	public String getFromcurrencyvalue() {
		return fromcurrencyvalue;
	}

	public void setFromcurrencyvalue(String fromcurrencyvalue) {
		this.fromcurrencyvalue = fromcurrencyvalue;
	}

	public String getToCurrencyConversion() {
		return toCurrencyConversion;
	}

	public void setToCurrencyConversion(String toCurrencyConversion) {
		this.toCurrencyConversion = toCurrencyConversion;
	}


}
