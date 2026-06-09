package ams.cms.util;

public enum DeclineErrorCodeDescr 
{
	SEC00001("Account Not Found !"), 
	SEC00002("Entity Number key not found !"),
	
	SEC00003("Entity info can not be blank or null !"),
	SEC00004("No Request Found !"),
	SEC00005("Montra txn id can not be Blank !"),	
	
	SEC00008("Suspense GL Not Found !"),
	SEC00009("Suspense GL Not Configured !"),	
	
	SEC00012("GL Not Configured !"),
	SEC00013("GL Not Found !"),
	
	SEC00014("Invalid api-key !"),
	SEC00015("Duplicate Record !"),
	SEC00016("Amount can not be blank !"),
	SEC00017("BeneficiaryAccountNumber can not be blank !"),
	
	SEC00018("CustId not found in request !"),
	SEC00019("Parking GL Account Not Found !"),	
	
	SEC00024("Account Number not found in request !"),
	SEC00025("Transaction Id not found in request !"),
	
	SEC00026("Transaction Already Completed !"),
	SEC00027("Invalid Transaction Id !"),
	SEC00028("Invalid Transaction Type Request !"),
	SEC00029("No Transaction Records found !"),
	
	SEC00030("Transaction Already Reversed !"),
	SEC00031("Data Not Found !"),
	SEC00032("Transaction type based GL not configured !"),
	SEC00033("Control Account Not Found !"),
	
	SEC00034("Third Party GL Account Not Found !"),	
	SEC00035("Transaction Not Allowed for Same Account Number !"),
	
	SEC00036("Duplicate Montra txn id !"),
	SEC00037("Entity Info key not found!"),
	
	SEC00038("Transaction Amount should be greater than 0 !"),
	SEC00039("Transaction Amount should be number not an string !"),
	SEC00040("Internal Server Error !"),
	SEC00041("Invalid Vat Value !"),
	SEC00042("Invalid Fee Value !"),
	SEC00043("Vat Details are not available !"),
	SEC00044("Fee Details are not available !"),
	SEC00045("Fee Applicable To Details are not available !"),
	SEC00046("Fee GL Account Type Not Found !"),
	SEC00047("Vat GL Account Type Not Found !"),
	SEC00049("Active Tier Not Found !"),
	SEC00053("Parking GL Account Not Found !"),
	
	SEC00006("Recipent Account Not Active !"),
	SEC00007("Recipent Account Not Found !"),
	
	SEC00010("Sender Account Not Active !"),
	SEC00011("Sender Account Not Found !"),
	
	SEC00022("Agent Account Not Active !"),
	SEC00023("Agent Account Not Found !"),
	
	SEC00048("Insufficient Balance !"),
	SEC00050("Daily Transaction Limit Breached !"),
	SEC00051("Available Daily Transaction Limit Breached !"),
	SEC00052("Commulative Balance Breached !"),	
	;	
	
	public String value;  	
	DeclineErrorCodeDescr(String value)
	{  
		this.value = value;  
	}
}
