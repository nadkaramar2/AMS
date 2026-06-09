package ams.cms.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import ams.cms.api.model.AccountBalanceResponse;
import ams.cms.api.model.AccountCreationResponse;
import ams.cms.api.model.AccountCreditBalanceTxnResponse;
import ams.cms.api.model.AccountCreditCardInterestResponse;
import ams.cms.api.model.AccountCreditCardTxnResponse;
import ams.cms.api.model.AccountStatementResponse;
import ams.cms.api.model.AccountStatementSortResponse;
import ams.cms.api.model.AccountTranMasterResponse;
import ams.cms.api.model.AccountTranscationResponse;
import ams.cms.api.model.AccountTxnBalanceRequest;
import ams.cms.api.model.AccountTxnLimitResponse;
import ams.cms.api.model.AccountWiseInterestMasterResponse;
import ams.cms.api.model.BankListResponse;
import ams.cms.api.model.BulkTransferExcelReqRes;
import ams.cms.api.model.BulkTransferFromAccounts;
import ams.cms.api.model.BulkTransferToAccounts;
import ams.cms.api.model.CardAccountLinkageResponse;
import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.model.City_MasterDto;
import ams.cms.api.model.Complaint;
import ams.cms.api.model.CountryCodeMaster;
import ams.cms.api.model.Country_MasterDto;
import ams.cms.api.model.CreditAccountLimitResponse;
import ams.cms.api.model.CreditTxnLimitResponse;
import ams.cms.api.model.CumulativelimitResponse;
import ams.cms.api.model.FeeTypeMaster;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.model.PendingComplaintResponse;
import ams.cms.api.model.RefundResponse;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.api.model.State_MasterDto;
import ams.cms.api.model.TxnLimitResponse;
import ams.cms.api.model.WalletBalanceResponse;
import ams.cms.api.model.WalletBalanceShowResponse;
import ams.cms.api.response.BankAccountInfoResponse;
import ams.cms.api.response.MerchantTransactionToAccount;
import ams.cms.api.response.MerchantTxnAllResponse;
import ams.cms.api.response.MerchantTxnCollectedResponse;
import ams.cms.api.response.MerchantTxnPGResponse;
import ams.cms.api.response.MerchantTxnResponse;
import ams.cms.api.response.MerchantTxnSettledResponse;
import ams.cms.api.response.PaymentResponse;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.BankDetailsInfo;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.model.DormantAccountInformation;
import ams.cms.model.DormantAccountMaster;
import ams.cms.model.DormantToActiveMaster;
import ams.cms.model.FundTransferResponse;
import ams.cms.model.PreviousStatus;
import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.model.SummaryModel;
import ams.cms.model.TallyControlAccount;
import ams.cms.model.TallyUntallyDetails;
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.services.impl.DormantAccountResponse;
import ams.cms.utility.AccessBankDataObj;
import ams.cms.utility.BankDetailsResponse;
import ams.cms.utility.BankInfoResponseModel;
import ams.cms.utility.Data;
import ams.cms.utility.ExternalServerRequestResponseModel;
import ams.cms.utility.PayloadReqRes;
import ams.cms.utility.SignInResponseParam;

@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class ProcessResponse implements Serializable
{
	private static final long serialVersionUID = 1L;
	private String code;
	private String desc;
	private String userDefinedMessage;
	private String errorEvent;
	
	private String token;
	private long idleTimeOut;
	private String status;
	private String message;
	private String result;
	private String isAccountLinkedWithCustId;
	private String accountHolderName;  
	private String roleId;
	private String userRoleId;
	
	private List<AccountTypeMaster> getAccountTypeMasterList = new ArrayList<AccountTypeMaster>();

	private List<String> accountType = new ArrayList<String>();
	private List<String> addressType = new ArrayList<String>();
	private List<String> identityType = new ArrayList<String>();

	// Added for Sign In response Start
	private String account_Type;
	private String userId;
	private String accountNumber;
	private String isCreditTypeAccount;
	// Added for Sign In response Start
	private String strName;
	private String strDob;
	private String strGender;
	private String strEmail;
	private String strMobileNumber;
	private String strAccountType;	
	private String responseCode;
	private String fromAccount;
	private String toAccount;
	private String currentAvailableBalance;
	private String transactionId;
	private String transactionDate;
	//private Date transactionDate;
	private String transactionTime;
	private String transactionDateTime;
	// Added by prashant Tayde
	private String cust_id;
	private String lastLoginDate;
	private List<CountryCodeMaster> countryCodeMaster = new ArrayList<CountryCodeMaster>();

	// Added By Sagar Khawse Start
	private List<WalletBalanceResponse> walletBalance = new ArrayList<WalletBalanceResponse>();
	private List<AccountCreationResponse> accountProfile = new ArrayList<AccountCreationResponse>();
	private List<AccountBalanceResponse> accountBalanceView = new ArrayList<AccountBalanceResponse>();
	private List<AccountTranMasterResponse> accountTxnlist = new ArrayList<AccountTranMasterResponse>();
	private List<CardAccountLinkageResponse> cardlinkagelist = new ArrayList<CardAccountLinkageResponse>();
	private List<AccountStatementResponse> accountstatementlist = new ArrayList<AccountStatementResponse>();
	private List<WalletBalanceShowResponse> walletBalanceshow = new ArrayList<WalletBalanceShowResponse>();
	private List<AccountCreditCardTxnResponse> carditBalancelist = new ArrayList<AccountCreditCardTxnResponse>();
	private List<AccountCreditBalanceTxnResponse> carditcardtxnlist = new ArrayList<AccountCreditBalanceTxnResponse>();
	private List<AccountCreditCardInterestResponse> carditInterestlist = new ArrayList<AccountCreditCardInterestResponse>();
	private List<AccountTxnBalanceRequest> accountTxnDatelist = new ArrayList<AccountTxnBalanceRequest>();
	private List<AccountTranMasterResponse> accountTranMasterResponse = new ArrayList<AccountTranMasterResponse>();
	private List<AccountStatementSortResponse> accountstatementSortlist = new ArrayList<AccountStatementSortResponse>();
	private List<AccountTranMasterResponse> accountTransactionlist = new ArrayList<AccountTranMasterResponse>();
	private String totalWalletBalance;
	private List<AccountWiseInterestMasterResponse> carditcardInterestlist = new ArrayList<AccountWiseInterestMasterResponse>();
	// Added By Sagar Khawse End
	
	//Added by Sunny soni for getting sign in Data in list Start
	private List<SignInResponseParam> accountNoList = new ArrayList<SignInResponseParam>();
	//Added by Sunny soni for getting sign in Data in list End
	private List<CreditAccountLimitResponse> creditAccountLimitResponses = new ArrayList<CreditAccountLimitResponse>();
	private List<AccountTranscationResponse> accountTransaction = new ArrayList<AccountTranscationResponse>();
	
	private List<MerchantTxnResponse> merchantTransactionList = new ArrayList<MerchantTxnResponse>();
	private List<MerchantTransactionMaster> merchantTransactionMasterList = new ArrayList<MerchantTransactionMaster>();
	private List<MerchantTxnSettledResponse> merchantTransactionSettledList = new ArrayList<MerchantTxnSettledResponse>();
	private List<MerchantTransactionToAccount> merchantTransactionToAccount = new ArrayList<MerchantTransactionToAccount>();
	
	private List<MerchantTxnPGResponse> merchantTxnPgResponse = new ArrayList<MerchantTxnPGResponse>();
	private List<MerchantTxnCollectedResponse> merchantTransactionCollectedList = new ArrayList<MerchantTxnCollectedResponse>();	
	private List<ProcessorBatchIdMaster> allProcessorBatchIdData = new ArrayList<ProcessorBatchIdMaster>();	

	private PayloadReqRes payloadReqRes;
	
	//Added by ankit Start
	List<Complaint> complaint = new ArrayList<>();
	List<String> complaintTypes = new ArrayList<>();	
	//List<AccountLimitResponse> accountLimitResponse = new ArrayList<>();	
	List<PendingComplaintResponse> pendingComplaintResponse = new ArrayList<>();	
	private List<TxnLimitResponse> txnLimitResponse = new ArrayList<TxnLimitResponse>();	
	
	List<ProcessorBatchIdMaster> processorBatchIdMasterList = new ArrayList<>();
	List<ProcessorBatchSummaryMaster> processorBatchSummaryMasterList = new ArrayList<>();
	List<TransactionBatchIdMaster> transactionBatchIdMasterList = new ArrayList<>();
	List<TransactionBatchSummaryMaster> transactionBatchSummaryMaster = new ArrayList<>();
	List<BatchTransactionMaster> batchTransactionMaster = new ArrayList<>();
	
	//Added by ankit End
	
	//Added by Abhishek Start
	List<AccountTxnLimitResponse> accountLimitResponse = new ArrayList<AccountTxnLimitResponse>();
	private List<CreditTxnLimitResponse>  accountCreditResponse = new ArrayList<CreditTxnLimitResponse>();
	//Added by Abhishek End
	
	//added by ankit on 19-04-2023
	private RefundResponse refundResponse;
	//added by ankit on 19-04-2023
	
	//added by sagar
	private String activeTier;
	
	List<Country_MasterDto> countryList = new ArrayList<Country_MasterDto>();	
	
	List<State_MasterDto> stateList = new ArrayList<State_MasterDto>();	
	
	List<City_MasterDto> cityList = new ArrayList<City_MasterDto>();	
	//added by sagar
	
	//Added by Sunny Soni for Direct Bank API call Change on 14-Dec-2023 Start
	 private PaymentResponse payment;
	 private BankAccountInfoResponse bankAccountInfo;
	 private AccessBankDataObj accessBankResponse;
	//Added by Sunny Soni for Direct Bank API call Change on 14-Dec-2023 End
	
	
	
	private String accountStatus;
	
	private String dynamicQrCodeImgUrl;
	
	private String strClearCardNo;
	
	private String requestId;
	
	private Data data;
	
	private String success;
	
	private List<Data> dataList;
	
	private List<BankDetailsInfo> bankDetailsInfo = new ArrayList<BankDetailsInfo>();
	
	private List<BankInfoResponseModel> bankListResponses = new ArrayList<BankInfoResponseModel>();
	
	private List<String> bankNames = new ArrayList<String>();
	private BankDetailsResponse bankDetails;
	
	private List<BankListResponse> banksList = new ArrayList<BankListResponse>();
	private ExternalServerRequestResponseModel beneficiaryDetails;
	private List<CumulativelimitResponse> cumulativeLimitlist = new ArrayList<CumulativelimitResponse>();
	
	private List<BulkTransferFromAccounts> bulkTrasnsferFromResponse = new ArrayList<>();	
	private List<BulkTransferToAccounts> bulkTransferToResponse = new ArrayList<>();
	private List<BulkTransferExcelReqRes> bulkTransferExcelReqRes = new ArrayList<>();
	private FundTransferResponse accountObj;
	private List<PreviousStatus> previousStatusList = new ArrayList<>();
	
	private String poolAccountBalance;
	
	private String entityInfo;
	private String entityNumber;
	private String agentToAccountNo;
	private String customerFromAccountNo;
	
	private String transactionCount;
	private String totalCashbackWon;
	private String totalRewardPoints;
	private String pointsAvailableBalance;
	private String totalAvailableCashbackBalance;
	
	private String pgTxnId;
	private String totalsettedamount;
	private String totalCollectedAmount;
	
	private String offset;
	private String agentAccountNo;
	private String receipentAccountNo;
	private String agentAvailableBalance;
	private String customerAvailableBalance;
	
	
	public List<PreviousStatus> getPreviousStatusList() {
		return previousStatusList;
	}
	public void setPreviousStatusList(List<PreviousStatus> previousStatusList) {
		this.previousStatusList = previousStatusList;
	}

	private String rewardProgramId;

	private String rewardPointValue;
	
	//private RewardPointModel rewardPointModel;
	private SummaryModel summaryModel;
	private TallyControlAccount tallyControlAccount; 
	private List<TallyControlAccount> tallyControlAccountsList;

	//private CashBackModel cashBackModel;
	
	private List<TallyUntallyDetails> tallyUntallyDetails;
	//private List<RewardPointModel> rewardPointModelsList = new ArrayList<RewardPointModel>();
//	private List<CashBackModel> cashBackModelsList = new ArrayList<CashBackModel>();
	
	List<FeeTypeMaster> feeCollectedList = new ArrayList<FeeTypeMaster>();
	
	List<CashbackTypeMaster> cashbackTypeMasterList = new ArrayList<CashbackTypeMaster>();
	List<RewardPointTypeMaster> rewardPointTypeMastersList = new ArrayList<RewardPointTypeMaster>();

	//private DormantAccountMaster dormantAccountMaster;
	private DormantAccountInformation dormantAccountInformation;
	
	//added by ankit [START]
	private String totalAmount;
	private List<MerchantTxnAllResponse> merchantTxnAllAccount = new ArrayList<MerchantTxnAllResponse>();

	public List<MerchantTxnAllResponse> getMerchantTxnAllAccount() {
		return merchantTxnAllAccount;
	}

	public void setMerchantTxnAllAccount(List<MerchantTxnAllResponse> merchantTxnAllAccount) {
		this.merchantTxnAllAccount = merchantTxnAllAccount;
	}

	public String getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	//added by ankit [START]

	public void setDormantAccountMaster(List<DormantAccountMaster> dormantAccountMaster) {
		this.dormantAccountMaster = dormantAccountMaster;
	}

	private List<DormantAccountMaster> dormantAccountMaster;
	List<DormantToActiveMaster> dormantToActiveMasters = new ArrayList<>();
	 List<DormantAccountResponse> dormantAccountList = new ArrayList<>();
	
	public List<DormantAccountResponse> getDormantAccountList() {
		return dormantAccountList;
	}
	public void setDormantAccountList(List<DormantAccountResponse> dormantAccountList) {
		this.dormantAccountList = dormantAccountList;
	}
	public ProcessResponse() {}
	public ProcessResponse(String token, String status, String message, String result) 
	{
		this.token = token;
		this.status = status;
		this.message = message;
		this.result = result;
	}
	public static ProcessResponse constructProcessResponse(ProcessResponse res,String errorCode, String errorDesc, String exceptionError)
	{
		if (null == res)
		{
			res = new ProcessResponse();
		}
		res.setCode(errorCode);
		res.setDesc(errorDesc);
		res.setErrorEvent(exceptionError);
		return res;
	}
	
	//added by prashant T
	public List<CountryCodeMaster> getCountryCodeMaster() {
		return countryCodeMaster;
	}
	public void setCountryCodeMaster(List<CountryCodeMaster> countryCodeMaster) {
		this.countryCodeMaster = countryCodeMaster;
	}
	public List<CreditAccountLimitResponse> getCreditAccountLimitResponses() 
	{
		return creditAccountLimitResponses;
	}

	public void setCreditAccountLimitResponses(List<CreditAccountLimitResponse> creditAccountLimitResponses) {
		this.creditAccountLimitResponses = creditAccountLimitResponses;
	}

	public List<TxnLimitResponse> getTxnLimitResponse() {
		return txnLimitResponse;
	}

	public void setTxnLimitResponse(List<TxnLimitResponse> txnLimitResponse) {
		this.txnLimitResponse = txnLimitResponse;
	}
	
	public List<Complaint> getComplaint() {
		return complaint;
	}

	public void setComplaint(List<Complaint> complaint) {
		this.complaint = complaint;
	}
	
	public List<PendingComplaintResponse> getPendingComplaintResponse() {
		return pendingComplaintResponse;
	}

	public void setPendingComplaintResponse(List<PendingComplaintResponse> pendingComplaintResponse) {
		this.pendingComplaintResponse = pendingComplaintResponse;
	}

	/*
	public List<AccountLimitResponse> getAccountLimitResponse() {
		return accountLimitResponse;
	}
	public void setAccountLimitResponse(List<AccountLimitResponse> accountLimitResponse) {
		this.accountLimitResponse = accountLimitResponse;
	}
	*/

	public List<String> getComplaintTypes() {
		return complaintTypes;
	}

	public void setComplaintTypes(List<String> complaintTypes) {
		this.complaintTypes = complaintTypes;
	}

	private List<String> complaitIdList = new ArrayList<String>();

	public List<String> getComplaitIdList() {
		return complaitIdList;
	}

	public void setComplaitIdList(List<String> complaitIdList) {
		this.complaitIdList = complaitIdList;
	}
	// added by ankit

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public List<DormantAccountMaster> getDormantAccountMaster() {
		return dormantAccountMaster;
	}
	public String getUserDefinedMessage() {
		return userDefinedMessage;
	}

	public void setUserDefinedMessage(String userDefinedMessage) {
		this.userDefinedMessage = userDefinedMessage;
	}

	public String getErrorEvent() {
		return errorEvent;
	}

	public void setErrorEvent(String errorEvent) {
		this.errorEvent = errorEvent;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public List<AccountTypeMaster> getGetAccountTypeMasterList() {
		return getAccountTypeMasterList;
	}

	public void setGetAccountTypeMasterList(List<AccountTypeMaster> getAccountTypeMasterList) {
		this.getAccountTypeMasterList = getAccountTypeMasterList;
	}

	public List<String> getAccountType() {
		return accountType;
	}

	public void setAccountType(List<String> accountType) {
		this.accountType = accountType;
	}

	public String getAccount_Type() {
		return account_Type;
	}

	public void setAccount_Type(String account_Type) {
		this.account_Type = account_Type;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getStrName() {
		return strName;
	}

	public void setStrName(String strName) {
		this.strName = strName;
	}

	public String getStrDob() {
		return strDob;
	}

	public void setStrDob(String strDob) {
		this.strDob = strDob;
	}

	public String getStrGender() {
		return strGender;
	}

	public void setStrGender(String strGender) {
		this.strGender = strGender;
	}

	public String getStrEmail() {
		return strEmail;
	}

	public void setStrEmail(String strEmail) {
		this.strEmail = strEmail;
	}

	public String getStrMobileNumber() {
		return strMobileNumber;
	}

	public void setStrMobileNumber(String strMobileNumber) {
		this.strMobileNumber = strMobileNumber;
	}

	public String getStrAccountType() {
		return strAccountType;
	}

	public void setStrAccountType(String strAccountType) {
		this.strAccountType = strAccountType;
	}

	public List<String> getAddressType() {
		return addressType;
	}

	public void setAddressType(List<String> addressType) {
		this.addressType = addressType;
	}

	public List<String> getIdentityType() {
		return identityType;
	}

	public void setIdentityType(List<String> identityType) {
		this.identityType = identityType;
	}

	public List<WalletBalanceResponse> getWalletBalance() {
		return walletBalance;
	}

	public void setWalletBalance(List<WalletBalanceResponse> walletBalance) {
		this.walletBalance = walletBalance;
	}

	public List<AccountCreationResponse> getAccountProfile() {
		return accountProfile;
	}

	public void setAccountProfile(List<AccountCreationResponse> accountProfile) {
		this.accountProfile = accountProfile;
	}

	public List<AccountBalanceResponse> getAccountBalanceView() {
		return accountBalanceView;
	}

	public void setAccountBalanceView(List<AccountBalanceResponse> accountBalanceView) {
		this.accountBalanceView = accountBalanceView;
	}

	public List<AccountTranMasterResponse> getAccountTxnlist() {
		return accountTxnlist;
	}

	public void setAccountTxnlist(List<AccountTranMasterResponse> accountTxnlist) {
		this.accountTxnlist = accountTxnlist;
	}

	public List<CardAccountLinkageResponse> getCardlinkagelist() {
		return cardlinkagelist;
	}

	public void setCardlinkagelist(List<CardAccountLinkageResponse> cardlinkagelist) {
		this.cardlinkagelist = cardlinkagelist;
	}

	public List<AccountStatementResponse> getAccountstatementlist() {
		return accountstatementlist;
	}

	public void setAccountstatementlist(List<AccountStatementResponse> accountstatementlist) {
		this.accountstatementlist = accountstatementlist;
	}

	public List<WalletBalanceShowResponse> getWalletBalanceshow() {
		return walletBalanceshow;
	}

	public void setWalletBalanceshow(List<WalletBalanceShowResponse> walletBalanceshow) {
		this.walletBalanceshow = walletBalanceshow;
	}

	public List<AccountWiseInterestMasterResponse> getCarditcardInterestlist() {
		return carditcardInterestlist;
	}

	public void setCarditcardInterestlist(List<AccountWiseInterestMasterResponse> carditcardInterestlist) {
		this.carditcardInterestlist = carditcardInterestlist;
	}

	public List<AccountCreditCardTxnResponse> getCarditBalancelist() {
		return carditBalancelist;
	}

	public void setCarditBalancelist(List<AccountCreditCardTxnResponse> carditBalancelist) {
		this.carditBalancelist = carditBalancelist;
	}

	public List<AccountCreditBalanceTxnResponse> getCarditcardtxnlist() {
		return carditcardtxnlist;
	}

	public void setCarditcardtxnlist(List<AccountCreditBalanceTxnResponse> carditcardtxnlist) {
		this.carditcardtxnlist = carditcardtxnlist;
	}

	public List<AccountCreditCardInterestResponse> getCarditInterestlist() {
		return carditInterestlist;
	}

	public void setCarditInterestlist(List<AccountCreditCardInterestResponse> carditInterestlist) {
		this.carditInterestlist = carditInterestlist;
	}

	public String getIsCreditTypeAccount() {
		return isCreditTypeAccount;
	}

	public void setIsCreditTypeAccount(String isCreditTypeAccount) {
		this.isCreditTypeAccount = isCreditTypeAccount;
	}

	public List<AccountTranMasterResponse> getAccountTransactionlist() {
		return accountTransactionlist;
	}

	public void setAccountTransactionlist(List<AccountTranMasterResponse> accountTransactionlist) {
		this.accountTransactionlist = accountTransactionlist;
	}

	public List<AccountTxnBalanceRequest> getAccountTxnDatelist() {
		return accountTxnDatelist;
	}

	public void setAccountTxnDatelist(List<AccountTxnBalanceRequest> accountTxnDatelist) {
		this.accountTxnDatelist = accountTxnDatelist;
	}

	public List<AccountTranMasterResponse> getAccountTranMasterResponse() {
		return accountTranMasterResponse;
	}

	public void setAccountTranMasterResponse(List<AccountTranMasterResponse> accountTranMasterResponse) {
		this.accountTranMasterResponse = accountTranMasterResponse;
	}

	public String getTotalWalletBalance() {
		return totalWalletBalance;
	}

	public void setTotalWalletBalance(String totalWalletBalance) {
		this.totalWalletBalance = totalWalletBalance;
	}

	public List<AccountStatementSortResponse> getAccountstatementSortlist() {
		return accountstatementSortlist;
	}

	public void setAccountstatementSortlist(List<AccountStatementSortResponse> accountstatementSortlist) {
		this.accountstatementSortlist = accountstatementSortlist;
	}
	public String getIsAccountLinkedWithCustId() {
		return isAccountLinkedWithCustId;
	}
	public void setIsAccountLinkedWithCustId(String isAccountLinkedWithCustId) {
		this.isAccountLinkedWithCustId = isAccountLinkedWithCustId;
	}
	public String getCust_id() {
		return cust_id;
	}
	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public String getFromAccount() {
		return fromAccount;
	}
	public void setFromAccount(String fromAccount) {
		this.fromAccount = fromAccount;
	}
	public String getToAccount() {
		return toAccount;
	}
	public void setToAccount(String toAccount) {
		this.toAccount = toAccount;
	}
	public String getCurrentAvailableBalance() {
		return currentAvailableBalance;
	}
	public void setCurrentAvailableBalance(String currentAvailableBalance) {
		this.currentAvailableBalance = currentAvailableBalance;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	public String getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}
	
	public String getTransactionTime() {
		return transactionTime;
	}
	/*
	public Date getTransactionDate() {
		return transactionDate;
	}
	public void setTransactionDate(Date transactionDate) {
		this.transactionDate = transactionDate;
	}
	*/
	public void setTransactionTime(String transactionTime) {
		this.transactionTime = transactionTime;
	}
	//Added by Sunny soni for getting sign in Data in list Start
	public List<SignInResponseParam> getAccountNoList() {
		return accountNoList;
	}
	public void setAccountNoList(List<SignInResponseParam> accountNoList) {
		this.accountNoList = accountNoList;
	}
	//Added by Sunny soni for getting sign in Data in list End
	public List<AccountTranscationResponse> getAccountTransaction() {
		return accountTransaction;
	}
	public void setAccountTransaction(List<AccountTranscationResponse> accountTransaction) {
		this.accountTransaction = accountTransaction;
	}
	public String getDynamicQrCodeImgUrl() {
		return dynamicQrCodeImgUrl;
	}
	public void setDynamicQrCodeImgUrl(String dynamicQrCodeImgUrl) {
		this.dynamicQrCodeImgUrl = dynamicQrCodeImgUrl;
	}
	public String getStrClearCardNo() {
		return strClearCardNo;
	}
	public void setStrClearCardNo(String strClearCardNo) {
		this.strClearCardNo = strClearCardNo;
	}
	public List<AccountTxnLimitResponse> getAccountLimitResponse() {
		return accountLimitResponse;
	}
	public void setAccountLimitResponse(List<AccountTxnLimitResponse> accountLimitResponse) {
		this.accountLimitResponse = accountLimitResponse;
	}
	public String getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}
	public List<CreditTxnLimitResponse> getAccountCreditResponse() {
		return accountCreditResponse;
	}
	public void setAccountCreditResponse(List<CreditTxnLimitResponse> accountCreditResponse) {
		this.accountCreditResponse = accountCreditResponse;
	}
	public RefundResponse getRefundResponse() {
		return refundResponse;
	}
	public void setRefundResponse(RefundResponse refundResponse) {
		this.refundResponse = refundResponse;
	}
	public String getTransactionDateTime() {
		return transactionDateTime;
	}
	public void setTransactionDateTime(String transactionDateTime) {
		this.transactionDateTime = transactionDateTime;
	}
	public List<String> getBankNames() {
		return bankNames;
	}
	public void setBankNames(List<String> bankNames) {
		this.bankNames = bankNames;
	}
	public BankDetailsResponse getBankDetails() {
		return bankDetails;
	}
	public void setBankDetails(BankDetailsResponse bankDetails) {
		this.bankDetails = bankDetails;
	}
	public List<BankListResponse> getBanksList() {
		return banksList;
	}
	public void setBanksList(List<BankListResponse> banksList) {
		this.banksList = banksList;
	}
	public ExternalServerRequestResponseModel getBeneficiaryDetails() {
		return beneficiaryDetails;
	}
	public void setBeneficiaryDetails(ExternalServerRequestResponseModel beneficiaryDetails) {
		this.beneficiaryDetails = beneficiaryDetails;
	}
	public String getActiveTier() {
		return activeTier;
	}
	public void setActiveTier(String activeTier) {
		this.activeTier = activeTier;
	}
	public List<Country_MasterDto> getCountryList() {
		return countryList;
	}
	public void setCountryList(List<Country_MasterDto> countryList) {
		this.countryList = countryList;
	}
	public List<State_MasterDto> getStateList() {
		return stateList;
	}
	public void setStateList(List<State_MasterDto> stateList) {
		this.stateList = stateList;
	}
	public List<City_MasterDto> getCityList() {
		return cityList;
	}
	public void setCityList(List<City_MasterDto> cityList) {
		this.cityList = cityList;
	}
	public List<CumulativelimitResponse> getCumulativeLimitlist() {
		return cumulativeLimitlist;
	}
	public void setCumulativeLimitlist(List<CumulativelimitResponse> cumulativeLimitlist) {
		this.cumulativeLimitlist = cumulativeLimitlist;
	}
	
	public List<BulkTransferFromAccounts> getBulkTrasnsferFromResponse() {
		return bulkTrasnsferFromResponse;
	}
	public void setBulkTrasnsferFromResponse(List<BulkTransferFromAccounts> bulkTrasnsferFromResponse) {
		this.bulkTrasnsferFromResponse = bulkTrasnsferFromResponse;
	}
	public Data getData() {
		return data;
	}
	public void setData(Data data) {
		this.data = data;
	}
	
	public String getSuccess() {
		return success;
	}
	public void setSuccess(String success) {
		this.success = success;
	}
	
	public String getRequestId() {
		return requestId;
	}
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	public List<BankInfoResponseModel> getBankListResponses() {
		return bankListResponses;
	}
	public void setBankListResponses(List<BankInfoResponseModel> bankListResponses) {
		this.bankListResponses = bankListResponses;
	}
	public List<BulkTransferToAccounts> getBulkTransferToResponse() {
		return bulkTransferToResponse;
	}
	public void setBankDetailsInfo(List<BankDetailsInfo> bankDetailsInfo) {
		this.bankDetailsInfo = bankDetailsInfo;
	}
	public List<Data> getDataList() {
		return dataList;
	}
	public void setDataList(List<Data> dataList) {
		this.dataList = dataList;
	}
	
	public List<BankDetailsInfo> getBankDetailsInfo() {
		return bankDetailsInfo;
	}
	public void setBulkTransferToResponse(List<BulkTransferToAccounts> bulkTransferToResponse) {
		this.bulkTransferToResponse = bulkTransferToResponse;
	}	
	public List<BulkTransferExcelReqRes> getBulkTransferExcelReqRes() {
		return bulkTransferExcelReqRes;
	}
	public void setBulkTransferExcelReqRes(List<BulkTransferExcelReqRes> bulkTransferExcelReqRes) {
		this.bulkTransferExcelReqRes = bulkTransferExcelReqRes;
	}
	public FundTransferResponse getAccountObj() {
		return accountObj;
	}
	public void setAccountObj(FundTransferResponse accountObj) {
		this.accountObj = accountObj;
	}
	public String getRoleId() {
		return roleId;
	}
	public void setRoleId(String roleId) {
		this.roleId = roleId;
	}
	public String getLastLoginDate() {
		return lastLoginDate;
	}
	public void setLastLoginDate(String lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}
	public String getRewardProgramId() {
		return rewardProgramId;
	}
	public void setRewardProgramId(String rewardProgramId) {
		this.rewardProgramId = rewardProgramId;
	}
	public String getRewardPointValue() {
		return rewardPointValue;
	}
	public void setRewardPointValue(String rewardPointValue) {
		this.rewardPointValue = rewardPointValue;
	}
	public SummaryModel getSummaryModel() {
		return summaryModel;
	}
	public void setSummaryModel(SummaryModel summaryModel) {
		this.summaryModel = summaryModel;
	}
	public TallyControlAccount getTallyControlAccount() {
		return tallyControlAccount;
	}
	public void setTallyControlAccount(TallyControlAccount tallyControlAccount) {
		this.tallyControlAccount = tallyControlAccount;
	}
	public List<TallyUntallyDetails> getTallyUntallyDetails() {
		return tallyUntallyDetails;
	}
	public void setTallyUntallyDetails(List<TallyUntallyDetails> tallyUntallyDetails) {
		this.tallyUntallyDetails = tallyUntallyDetails;
	}
	
	public List<TallyControlAccount> getTallyControlAccountsList() {
		return tallyControlAccountsList;
	}
	public void setTallyControlAccountsList(List<TallyControlAccount> tallyControlAccountsList) {
		this.tallyControlAccountsList = tallyControlAccountsList;
	}
	
	
	public String getUserRoleId() {
		return userRoleId;
	}
	public void setUserRoleId(String userRoleId) {
		this.userRoleId = userRoleId;
	}
	public List<FeeTypeMaster> getFeeCollectedList() {
		return feeCollectedList;
	}
	public void setFeeCollectedList(List<FeeTypeMaster> feeCollectedList) {
		this.feeCollectedList = feeCollectedList;
	}
	
	public DormantAccountInformation getDormantAccountInformation() {
		return dormantAccountInformation;
	}
	public void setDormantAccountInformation(DormantAccountInformation dormantAccountInformation) {
		this.dormantAccountInformation = dormantAccountInformation;
	}
	public String getPoolAccountBalance() {
		return poolAccountBalance;
	}
	public void setPoolAccountBalance(String poolAccountBalance) {
		this.poolAccountBalance = poolAccountBalance;
	}
	
	public List<CashbackTypeMaster> getCashbackTypeMasterList() {
		return cashbackTypeMasterList;
	}
	public void setCashbackTypeMasterList(List<CashbackTypeMaster> cashbackTypeMasterList) {
		this.cashbackTypeMasterList = cashbackTypeMasterList;
	}
	public List<RewardPointTypeMaster> getRewardPointTypeMastersList() {
		return rewardPointTypeMastersList;
	}
	public void setRewardPointTypeMastersList(List<RewardPointTypeMaster> rewardPointTypeMastersList) {
		this.rewardPointTypeMastersList = rewardPointTypeMastersList;
	}
	
	public List<DormantToActiveMaster> getDormantToActiveMasters() {
		return dormantToActiveMasters;
	}
	public void setDormantToActiveMasters(List<DormantToActiveMaster> dormantToActiveMasters) {
		this.dormantToActiveMasters = dormantToActiveMasters;
	}
	public List<MerchantTxnResponse> getMerchantTransactionList() {
		return merchantTransactionList;
	}
	public void setMerchantTransactionList(List<MerchantTxnResponse> merchantTransactionList) {
		this.merchantTransactionList = merchantTransactionList;
	}
	public List<MerchantTransactionMaster> getMerchantTransactionMasterList() {
		return merchantTransactionMasterList;
	}
	public void setMerchantTransactionMasterList(List<MerchantTransactionMaster> merchantTransactionMasterList) {
		this.merchantTransactionMasterList = merchantTransactionMasterList;
	}
	public List<MerchantTxnSettledResponse> getMerchantTransactionSettledList() {
		return merchantTransactionSettledList;
	}
	public void setMerchantTransactionSettledList(List<MerchantTxnSettledResponse> merchantTransactionSettledList) {
		this.merchantTransactionSettledList = merchantTransactionSettledList;
	}
	public List<MerchantTransactionToAccount> getMerchantTransactionToAccount() {
		return merchantTransactionToAccount;
	}
	public void setMerchantTransactionToAccount(List<MerchantTransactionToAccount> merchantTransactionToAccount) {
		this.merchantTransactionToAccount = merchantTransactionToAccount;
	}
	public List<MerchantTxnPGResponse> getMerchantTxnPgResponse() {
		return merchantTxnPgResponse;
	}
	public void setMerchantTxnPgResponse(List<MerchantTxnPGResponse> merchantTxnPgResponse) {
		this.merchantTxnPgResponse = merchantTxnPgResponse;
	}
	public List<MerchantTxnCollectedResponse> getMerchantTransactionCollectedList() {
		return merchantTransactionCollectedList;
	}
	public void setMerchantTransactionCollectedList(List<MerchantTxnCollectedResponse> merchantTransactionCollectedList) {
		this.merchantTransactionCollectedList = merchantTransactionCollectedList;
	}
	public PayloadReqRes getPayloadReqRes() {
		return payloadReqRes;
	}
	public void setPayloadReqRes(PayloadReqRes payloadReqRes) {
		this.payloadReqRes = payloadReqRes;
	}
	public String getEntityInfo() {
		return entityInfo;
	}
	public void setEntityInfo(String entityInfo) {
		this.entityInfo = entityInfo;
	}
	public String getEntityNumber() {
		return entityNumber;
	}
	public void setEntityNumber(String entityNumber) {
		this.entityNumber = entityNumber;
	}
	public String getAgentToAccountNo() {
		return agentToAccountNo;
	}
	public void setAgentToAccountNo(String agentToAccountNo) {
		this.agentToAccountNo = agentToAccountNo;
	}
	public String getCustomerFromAccountNo() {
		return customerFromAccountNo;
	}
	public void setCustomerFromAccountNo(String customerFromAccountNo) {
		this.customerFromAccountNo = customerFromAccountNo;
	}
	public String getTransactionCount() {
		return transactionCount;
	}
	public void setTransactionCount(String transactionCount) {
		this.transactionCount = transactionCount;
	}
	public String getTotalCashbackWon() {
		return totalCashbackWon;
	}
	public void setTotalCashbackWon(String totalCashbackWon) {
		this.totalCashbackWon = totalCashbackWon;
	}
	public String getTotalRewardPoints() {
		return totalRewardPoints;
	}
	public void setTotalRewardPoints(String totalRewardPoints) {
		this.totalRewardPoints = totalRewardPoints;
	}
	public String getPointsAvailableBalance() {
		return pointsAvailableBalance;
	}
	public void setPointsAvailableBalance(String pointsAvailableBalance) {
		this.pointsAvailableBalance = pointsAvailableBalance;
	}
	public String getTotalAvailableCashbackBalance() {
		return totalAvailableCashbackBalance;
	}
	public void setTotalAvailableCashbackBalance(String totalAvailableCashbackBalance) {
		this.totalAvailableCashbackBalance = totalAvailableCashbackBalance;
	}
	public String getPgTxnId() {
		return pgTxnId;
	}
	public void setPgTxnId(String pgTxnId) {
		this.pgTxnId = pgTxnId;
	}
	public String getTotalsettedamount() {
		return totalsettedamount;
	}
	public void setTotalsettedamount(String totalsettedamount) {
		this.totalsettedamount = totalsettedamount;
	}
	public String getTotalCollectedAmount() {
		return totalCollectedAmount;
	}
	public void setTotalCollectedAmount(String totalCollectedAmount) {
		this.totalCollectedAmount = totalCollectedAmount;
	}
	public String getOffset() {
		return offset;
	}
	public void setOffset(String offset) {
		this.offset = offset;
	}
	public String getAgentAccountNo() {
		return agentAccountNo;
	}
	public void setAgentAccountNo(String agentAccountNo) {
		this.agentAccountNo = agentAccountNo;
	}
	public String getReceipentAccountNo() {
		return receipentAccountNo;
	}
	public void setReceipentAccountNo(String receipentAccountNo) {
		this.receipentAccountNo = receipentAccountNo;
	}
	public String getAgentAvailableBalance() {
		return agentAvailableBalance;
	}
	public void setAgentAvailableBalance(String agentAvailableBalance) {
		this.agentAvailableBalance = agentAvailableBalance;
	}
	public String getCustomerAvailableBalance() {
		return customerAvailableBalance;
	}
	public void setCustomerAvailableBalance(String customerAvailableBalance) {
		this.customerAvailableBalance = customerAvailableBalance;
	}
	
	public List<ProcessorBatchIdMaster> getProcessorBatchIdMasterList() {
		return processorBatchIdMasterList;
	}
	public void setProcessorBatchIdMasterList(List<ProcessorBatchIdMaster> processorBatchIdMasterList) {
		this.processorBatchIdMasterList = processorBatchIdMasterList;
	}
	public List<ProcessorBatchSummaryMaster> getProcessorBatchSummaryMasterList() {
		return processorBatchSummaryMasterList;
	}
	public void setProcessorBatchSummaryMasterList(List<ProcessorBatchSummaryMaster> processorBatchSummaryMasterList) {
		this.processorBatchSummaryMasterList = processorBatchSummaryMasterList;
	}
	public List<TransactionBatchIdMaster> getTransactionBatchIdMasterList() {
		return transactionBatchIdMasterList;
	}
	public void setTransactionBatchIdMasterList(List<TransactionBatchIdMaster> transactionBatchIdMasterList) {
		this.transactionBatchIdMasterList = transactionBatchIdMasterList;
	}
	public List<TransactionBatchSummaryMaster> getTransactionBatchSummaryMaster() {
		return transactionBatchSummaryMaster;
	}
	public void setTransactionBatchSummaryMaster(List<TransactionBatchSummaryMaster> transactionBatchSummaryMaster) {
		this.transactionBatchSummaryMaster = transactionBatchSummaryMaster;
	}
	public List<BatchTransactionMaster> getBatchTransactionMaster() {
		return batchTransactionMaster;
	}
	public void setBatchTransactionMaster(List<BatchTransactionMaster> batchTransactionMaster) {
		this.batchTransactionMaster = batchTransactionMaster;
	}
	
	public List<ProcessorBatchIdMaster> getAllProcessorBatchIdData() {
		return allProcessorBatchIdData;
	}
	public void setAllProcessorBatchIdData(List<ProcessorBatchIdMaster> allProcessorBatchIdData) {
		this.allProcessorBatchIdData = allProcessorBatchIdData;
	}
	
	public PaymentResponse getPayment() {
		return payment;
	}
	public void setPayment(PaymentResponse payment) {
		this.payment = payment;
	}
	public BankAccountInfoResponse getBankAccountInfo() {
		return bankAccountInfo;
	}
	public void setBankAccountInfo(BankAccountInfoResponse bankAccountInfo) {
		this.bankAccountInfo = bankAccountInfo;
	}
	public AccessBankDataObj getAccessBankResponse() {
		return accessBankResponse;
	}
	public void setAccessBankResponse(AccessBankDataObj accessBankResponse) {
		this.accessBankResponse = accessBankResponse;
	}
	public long getIdleTimeOut() {
		return idleTimeOut;
	}
	public void setIdleTimeOut(long idleTimeOut) {
		this.idleTimeOut = idleTimeOut;
	}
	@Override
	public String toString() {
		return "ProcessResponse [code=" + code + ", desc=" + desc + ", userDefinedMessage=" + userDefinedMessage
				+ ", errorEvent=" + errorEvent + ", token=" + token + ", status=" + status + ", message=" + message
				+ ", result=" + result + ", isAccountLinkedWithCustId=" + isAccountLinkedWithCustId
				+ ", accountHolderName=" + accountHolderName + ", getAccountTypeMasterList=" + getAccountTypeMasterList
				+ ", accountType=" + accountType + ", addressType=" + addressType + ", identityType=" + identityType
				+ ", account_Type=" + account_Type + ", userId=" + userId + ", accountNumber=" + accountNumber
				+ ", isCreditTypeAccount=" + isCreditTypeAccount + ", strName=" + strName + ", strDob=" + strDob
				+ ", strGender=" + strGender + ", strEmail=" + strEmail + ", strMobileNumber=" + strMobileNumber
				+ ", strAccountType=" + strAccountType + ", responseCode=" + responseCode + ", fromAccount="
				+ fromAccount + ", toAccount=" + toAccount + ", currentAvailableBalance=" + currentAvailableBalance
				+ ", transactionId=" + transactionId + ", transactionDate=" + transactionDate + ", transactionTime="
				+ transactionTime + ", transactionDateTime=" + transactionDateTime + ", cust_id=" + cust_id
				+ ", countryCodeMaster=" + countryCodeMaster + ", walletBalance=" + walletBalance + ", accountProfile="
				+ accountProfile + ", accountBalanceView=" + accountBalanceView + ", accountTxnlist=" + accountTxnlist
				+ ", cardlinkagelist=" + cardlinkagelist + ", accountstatementlist=" + accountstatementlist
				+ ", walletBalanceshow=" + walletBalanceshow + ", carditBalancelist=" + carditBalancelist
				+ ", carditcardtxnlist=" + carditcardtxnlist + ", carditInterestlist=" + carditInterestlist
				+ ", accountTxnDatelist=" + accountTxnDatelist + ", accountTranMasterResponse="
				+ accountTranMasterResponse + ", accountstatementSortlist=" + accountstatementSortlist
				+ ", accountTransactionlist=" + accountTransactionlist + ", totalWalletBalance=" + totalWalletBalance
				+ ", carditcardInterestlist=" + carditcardInterestlist + ", accountNoList=" + accountNoList
				+ ", creditAccountLimitResponses=" + creditAccountLimitResponses + ", accountTransaction="
				+ accountTransaction + ", complaint=" + complaint + ", complaintTypes=" + complaintTypes
				+ ", pendingComplaintResponse=" + pendingComplaintResponse + ", txnLimitResponse=" + txnLimitResponse
				+ ", accountLimitResponse=" + accountLimitResponse + ", accountCreditResponse=" + accountCreditResponse
				+ ", refundResponse=" + refundResponse + ", activeTier=" + activeTier + ", countryList=" + countryList
				+ ", stateList=" + stateList + ", cityList=" + cityList + ", accountStatus=" + accountStatus
				+ ", dynamicQrCodeImgUrl=" + dynamicQrCodeImgUrl + ", strClearCardNo=" + strClearCardNo + ", requestId="
				+ requestId + ", data=" + data + ", success=" + success + ", dataList=" + dataList
				+ ", bankDetailsInfo=" + bankDetailsInfo + ", bankListResponses=" + bankListResponses + ", bankNames="
				+ bankNames + ", bankDetails=" + bankDetails + ", banksList=" + banksList + ", beneficiaryDetails="
				+ beneficiaryDetails + ", cumulativeLimitlist=" + cumulativeLimitlist + ", bulkTrasnsferFromResponse="
				+ bulkTrasnsferFromResponse + ", bulkTransferToResponse=" + bulkTransferToResponse
				+ ", bulkTransferExcelReqRes=" + bulkTransferExcelReqRes + ", accountObj=" + accountObj
				+ ", complaitIdList=" + complaitIdList + ", roleId=" + roleId +"]";
	}
}
