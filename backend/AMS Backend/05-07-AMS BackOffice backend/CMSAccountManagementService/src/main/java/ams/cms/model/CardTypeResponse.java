package ams.cms.model;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class CardTypeResponse implements Serializable
{

	private static final long serialVersionUID = 1L;
	
        private String strParticipantID;
		private String strCardType;
		private String strdescription;
		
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
		public String getStrdescription() {
			return strdescription;
		}
		public void setStrdescription(String strdescription) {
			this.strdescription = strdescription;
		}
		
		
		
		

}
