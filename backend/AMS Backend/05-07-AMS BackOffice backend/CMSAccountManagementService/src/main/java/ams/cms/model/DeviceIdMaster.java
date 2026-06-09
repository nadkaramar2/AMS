package ams.cms.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonAutoDetect
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
@Entity
@Table(name = "device_id_token_master")
public class DeviceIdMaster	implements Serializable 
{
		
		private static final long serialVersionUID = 1L;
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id")
		private String strID;
		
		@Column(name = "device_id")
		private String deviceId;
		
		@Column(name = "token_id")
		private String tokenId;
		
		@Column(name = "token_status")
		private String tokenStatus;

		public String getStrID() {
			return strID;
		}

		public void setStrID(String strID) {
			this.strID = strID;
		}

		public String getDeviceId() {
			return deviceId;
		}

		public void setDeviceId(String deviceId) {
			this.deviceId = deviceId;
		}

		public String getTokenId() {
			return tokenId;
		}

		public void setTokenId(String tokenId) {
			this.tokenId = tokenId;
		}

		public String getTokenStatus() {
			return tokenStatus;
		}

		public void setTokenStatus(String tokenStatus) {
			this.tokenStatus = tokenStatus;
		}
		
		
}
