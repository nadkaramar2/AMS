package ams.cms.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

import ams.cms.api.model.AccountMaster;
import ams.cms.api.model.AccountStatementHeader;
import ams.cms.api.model.AccountsInfoMaster;
import ams.cms.api.model.ApiEndPointLogConfig;
import ams.cms.api.model.ApiEndPointModule;
import ams.cms.api.model.BankListResponse;
import ams.cms.api.model.BulkTransfer;
import ams.cms.api.model.BulkTransferExcelReqRes;
import ams.cms.api.model.BulkTransferFromAccounts;
import ams.cms.api.model.BulkTransferToAccounts;
import ams.cms.api.model.CashbackAccountStatement;
import ams.cms.api.model.CashbackTypeMaster;
import ams.cms.api.model.City_MasterDto;
import ams.cms.api.model.CountryCodeMaster;
import ams.cms.api.model.Country_MasterDto;
import ams.cms.api.model.CumulativelimitResponse;
import ams.cms.api.model.CurrencyMaster;
import ams.cms.api.model.DenominationMaster;
import ams.cms.api.model.EmailStatementMaster;
import ams.cms.api.model.ExternalServiceUrlMaster;
import ams.cms.api.model.FeeTypeMaster;
import ams.cms.api.model.MerchantTransactionMaster;
import ams.cms.api.model.NUBANAccountDto;
import ams.cms.api.model.NubanCodeConfig;
import ams.cms.api.model.NubanTypeConfig;
import ams.cms.api.model.PreAccountMaster;
import ams.cms.api.model.PreSubAccountMaster;
import ams.cms.api.model.RewardPointAccountMaster;
import ams.cms.api.model.RewardPointAccountStatement;
import ams.cms.api.model.RewardPointTypeMaster;
import ams.cms.api.model.State_MasterDto;
import ams.cms.api.model.TillManager;
import ams.cms.api.model.VatTypeMaster;
import ams.cms.api.response.AccountStatementObj;
import ams.cms.api.response.DashboardAccountTypeResponse;
import ams.cms.api.response.DashboardResponse;
import ams.cms.api.response.TransactionTallyDTO;
import ams.cms.model.APIDataRecord;
import ams.cms.model.AccountCreation;
import ams.cms.model.AccountCreditCardTransactionModel;
import ams.cms.model.AccountCreditLimitCategory;
import ams.cms.model.AccountInterestMaster;
import ams.cms.model.AccountKycDetails;
import ams.cms.model.AccountLoadMaster;
import ams.cms.model.AccountStatement;
import ams.cms.model.AccountTranMaster;
import ams.cms.model.AccountTransactionLimitation;
import ams.cms.model.AccountTypeCategory;
import ams.cms.model.AccountTypeCharges;
import ams.cms.model.AccountTypeMaster;
import ams.cms.model.AccountTypeWiseBlockedMccMaster;
import ams.cms.model.AccountTypeWiseWalletMaster;
import ams.cms.model.AccountWiseCharges;
import ams.cms.model.AddressProofDocumentTypeMaster;
import ams.cms.model.ApproveUpgradeTier;
import ams.cms.model.BankDetailsInfo;
import ams.cms.model.BankGLAccountTypeMaster;
import ams.cms.model.BatchTransactionMaster;
import ams.cms.model.CardAccountLinkage;
import ams.cms.model.CardTypeModel;
import ams.cms.model.CardTypeResponse;
import ams.cms.model.CategoryListModel;
import ams.cms.model.Categorytype;
import ams.cms.model.Channels;
import ams.cms.model.ChargeMaster;
import ams.cms.model.ChargeRelatedMaster;
import ams.cms.model.CloseAccountMaster;
import ams.cms.model.CloseAccountResponse;
import ams.cms.model.ConvenienceFeeMaster;
import ams.cms.model.ConvenienceVatTypeMaster;
import ams.cms.model.CustomerIdCreation;
import ams.cms.model.CustomerIdMap;
import ams.cms.model.FundTransferResponse;
import ams.cms.model.GLAccountCreation;
import ams.cms.model.GLAccountLoadingMaster;
import ams.cms.model.GLAccountStatement;
import ams.cms.model.GLAccountTypeMaster;
import ams.cms.model.IdentityProofDocumentTypeMaster;
import ams.cms.model.JournalTransfer;
import ams.cms.model.LevyfeeTypeMaster;
import ams.cms.model.MccWiseInterestModel;
import ams.cms.model.MenuListResponse;
import ams.cms.model.MenuMaster;
import ams.cms.model.MenuResponse;
import ams.cms.model.MerchantCategoryCodeMaster;
import ams.cms.model.MiddlewareAppInfo;
import ams.cms.model.MscVatTypeMaster;
import ams.cms.model.ParticipantAppInfoMaster;
import ams.cms.model.ParticipantMaster;
import ams.cms.model.ParticipantWiseWalletMaster;
import ams.cms.model.PoolAccountMaster;
import ams.cms.model.ProcessorBatchIdMaster;
import ams.cms.model.ProcessorBatchSummaryMaster;
import ams.cms.model.ProcessorTypeMaster;
import ams.cms.model.ResponseCodeDescrptionMaster;
import ams.cms.model.ResponseCodeMaster;
import ams.cms.model.RevolvingCreditCardTxnMaster;
import ams.cms.model.RevolvingCreditInterestTxn;
import ams.cms.model.RoleMaster;
import ams.cms.model.TaxConfigModel;
import ams.cms.model.TierAccountMaster;
import ams.cms.model.TransactionBatchIdMaster;
import ams.cms.model.TransactionBatchSummaryMaster;
import ams.cms.model.TransactionTypeModel;
import ams.cms.model.TxnReqRes;
import ams.cms.model.TxnReqRespLogMaster;
import ams.cms.model.UserAccessMenuMaster;
import ams.cms.model.UserMaster;
import ams.cms.model.WalletAccountMaster;
import ams.cms.services.impl.DormantAccountResponse;
import ams.cms.utility.BankDetailsResponse;
import ams.cms.utility.BankInfoResponseModel;
import ams.cms.utility.ExternalServerRequestResponseModel;
import ams.cms.utility.SignInResponseParam;
@JsonInclude(value = JsonInclude.Include.NON_EMPTY)
public class ProcessWebResponse implements Serializable
{
	private static final long serialVersionUID = 1L;
	private String code;
	private String desc;
	private String status;
	private String message;
	private String result;
	private String count;
	
	private String strParticipantId;
	private String activeTier;
	private String categorytypeExit;
	private String isGLAccountTypeExist;
	private String isGLAccountNumberExistcheck;
	private String isAccountExist;
	private String isCreditTypeExist;
	private String validateChargeRelated;
	private String strID;
	private String balanceAmtStr;
	private String  isAccountTypeExist;
	private String isDataExist;
	private String revolvingCreditCardMastersValidate;
	private String mccWiseInterestValidate;
	private String participantMaster;
	private String userMaster;
	private String accountNoPrefix;
	private String accountHolderName;  
	private String accountNumber;
	private String isCreditTypeAccount;
	private String strName;
	private String strDob;
	private String strGender;
	private String strEmail;
	private String strMobileNumber;
	private String cust_id;
	private String userId;
	private String account_Type;
	private String isAccountLinkedWithCustId;
	private String strUserName;
	private String strSessionId;
	private Date strLastLoginDate;
	private String configCodeExists;
	private String isParticipantListEmpty;
	private CloseAccountMaster listOfAccountClouser;
	private String tcsTypeMaster;
	
	private CloseAccountMaster closeAccountResponse;
	private CloseAccountResponse closeAccountResponses;
	private TransactionTypeModel transactionTypeModelData;
	private AccountsInfoMaster AccountInfoData;
	
	private Double totalElementsSize;
	private Double pageCount;
	
	private String parentMenuId;
	private String parentMenuName;

	private List<UserAccessMenuMaster> menuList = new ArrayList<UserAccessMenuMaster>();
	
	private List<String> accountType = new ArrayList<String>();
	private List<String> addressType = new ArrayList<String>();
	private List<String> identityType = new ArrayList<String>();
	private List<String> feeTypeList = new ArrayList<String>();
	private List<String> gstTypeList = new ArrayList<String>();  
	private List<String> networkTypeList = new ArrayList<String>();
	private List<String> tcsTypeList = new ArrayList<String>();
	private List<String> currencyMaster = new ArrayList<String>();
	private List<String> chargeTypeList = new ArrayList<String>();
	private List<String> bankGLlistData = new ArrayList<String>();
	private List<String> allMscTypeMaster = new ArrayList<String>();

	
	private AccountCreation accountCreation;
	private AccountStatement accountStatement;
	private GLAccountCreation isGLAccountNumberExist;
	private CategoryListModel categoryListModel;
	private TransactionTypeModel txnTypeMaster ;
	private AccountCreditLimitCategory accountCreditLimitCategory;
	private AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster;
	private AccountTypeCharges accountTypeCharges;
	private AccountTransactionLimitation accountTransactionLimitationObj ;
	private AccountLoadMaster accountLoadMaster;
	private  AccountTypeWiseWalletMaster accountTypeWiseWalletMaster;
	private AccountWiseCharges accountWiseCharges;
	private CardAccountLinkage cardAccountLinkageDta ;
	private GLAccountLoadingMaster glAccountLoadingMaster;
	private TxnReqRes txnReqResponse;
	private  RevolvingCreditInterestTxn revolvingCreditInterestTxn;
	private RevolvingCreditCardTxnMaster revolvingCreditCardTxnMaster;
	private PreAccountMaster preAccountMaster;
	private ParticipantWiseWalletMaster participantWiseWalletMaster;
	private MccWiseInterestModel mccWiseInterestModel;
	private JournalTransfer journalTransfer;
	private GLAccountStatement glAccountStatement;
	private GLAccountCreation glAccountCreation;
	private CustomerIdMap custIdMapData ;
	private CustomerIdCreation customerIdCreation;
	private UserMaster userMasterObj;
	private NubanCodeConfig nubanCodeConfigObject;
	private NUBANAccountDto nUBANAccountDto;
	private NubanTypeConfig nubanTypeConfig;
	private AccountKycDetails accountKycDetails;
	private RoleMaster roleMaster;
	private UserAccessMenuMaster userAccessMenuMaster;
	private MenuResponse menuResponse;
	private TxnReqRes txnReqRes;
	private Categorytype categorytype;
	private MerchantCategoryCodeMaster merchantCategoryCodeMaster;
	private ParticipantAppInfoMaster participantAppInfoMaster;
	
	
	private List<ParticipantWiseWalletMaster> participantWiseWalletMasterlist = new ArrayList<ParticipantWiseWalletMaster>();
	private List<Categorytype> category = new ArrayList<Categorytype>();
	private List<GLAccountTypeMaster>glAccountviewModels = new ArrayList<GLAccountTypeMaster>();
	private List<CategoryListModel> categoryListModelsList = new ArrayList<CategoryListModel>();
	private List<TaxConfigModel> categoryListModelsListByTaxConfig = new ArrayList<TaxConfigModel>();
	private List<GLAccountCreation> gLAccountCreationlist = new ArrayList<GLAccountCreation>();
	private List<AccountTypeMaster> AccountTypeMasterlistData = new ArrayList<AccountTypeMaster>();
	private List<AccountCreditLimitCategory> accountCreditLimitCategoriesList = new ArrayList<AccountCreditLimitCategory>();
	private List<AccountTypeMaster> accountTypeMaster2 = new ArrayList<AccountTypeMaster>();
	private List<MerchantCategoryCodeMaster> mccListData = new ArrayList<MerchantCategoryCodeMaster>();
	private List<ParticipantWiseWalletMaster> mccParticipantListData = new ArrayList<ParticipantWiseWalletMaster>();
	private List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters = new ArrayList<AccountTypeWiseBlockedMccMaster>();
	private List<ChargeRelatedMaster> chargeRelatedList =  new ArrayList<ChargeRelatedMaster>();
	private List<ChargeMaster> chargeMasters = new ArrayList<ChargeMaster>();
	private List<AccountTypeCharges> accTypeCharges = new ArrayList<AccountTypeCharges>();
	private List<AddressProofDocumentTypeMaster> addressProofDocumentTypeMasters = new ArrayList<AddressProofDocumentTypeMaster>();
	private List<IdentityProofDocumentTypeMaster> identityProofDocumentTypeMasters = new ArrayList<IdentityProofDocumentTypeMaster>();
	private List<PreAccountMaster> preAccountMasters = new  ArrayList<PreAccountMaster>();
	private List<AccountCreation> accountInfoList = new ArrayList<AccountCreation>();
	private List<AccountCreditCardTransactionModel> AccountCreditCardTransactionList = new ArrayList<AccountCreditCardTransactionModel>();
	private List<AccountInterestMaster> accountInterestMasters = new ArrayList<AccountInterestMaster>();
	private List<AccountStatement> accountStatementList = new ArrayList<AccountStatement>();
	private List<AccountTranMaster> accountTranMaster = new ArrayList<AccountTranMaster>();
	private List<JournalTransfer> journalTxnlist = new ArrayList<JournalTransfer>();
	private List<TransactionTypeModel> txnReportlist = new ArrayList<TransactionTypeModel>();
	private List<AccountTypeCharges> acountTypeChargesList = new ArrayList<AccountTypeCharges>();
	private List<ApproveUpgradeTier> approveUpgradeList = new ArrayList<ApproveUpgradeTier>();	
	private List<CardAccountLinkage> cardAccountLinkagelist = new ArrayList<CardAccountLinkage>();	
	private List<Channels> channelList = new ArrayList<Channels>();	
	private List<CountryCodeMaster> countryCodeMaster =  new ArrayList<CountryCodeMaster>();	
	private List<DenominationMaster> denominationMasterResp =  new ArrayList<DenominationMaster>();	
	private List<WalletAccountMaster> walletAccountMasters = new ArrayList<WalletAccountMaster>();	
	private List<PreSubAccountMaster> preSubAccountMaster = new ArrayList<PreSubAccountMaster>();
	private List<MccWiseInterestModel> mccWiseInterestModels =  new ArrayList<MccWiseInterestModel>();
	private List<JournalTransfer> JournalTransferList = new ArrayList<JournalTransfer>();
	private List<GLAccountStatement> gLAccountStatementList = new ArrayList<GLAccountStatement>();
	private List<AccountStatementHeader> accountStatementHeader =  new ArrayList<AccountStatementHeader>();
	private List<CustomerIdCreation> CustomerIdCreationlist = new ArrayList<CustomerIdCreation>();
	private List<UserAccessMenuMaster> userAccessMenuMasters = new ArrayList<UserAccessMenuMaster>(); 
	private List<MenuMaster> menuMasters = new ArrayList<MenuMaster>(); 
	private List<MenuListResponse> menuMastersList =  new ArrayList<MenuListResponse>(); 
	private List<ParticipantMaster> participantMasterObj = new ArrayList<ParticipantMaster>();
	private List<SignInResponseParam> signInDatalist = new ArrayList<SignInResponseParam>();
	private List<CardTypeResponse> cardtypelistData = new ArrayList<CardTypeResponse>();
	private List<AccountTypeWiseWalletMaster> accountTypeWiseWalletMasters = new ArrayList<AccountTypeWiseWalletMaster>();
	private List<NubanCodeConfig> nubanCodeConfig =  new ArrayList<NubanCodeConfig>();
	private List<NubanTypeConfig> nubanTypes = new ArrayList<NubanTypeConfig>();
	private List<RoleMaster> roleList = new ArrayList<RoleMaster>();
	private List<MenuResponse> menuResponseList = new ArrayList<MenuResponse>();
	private List<MiddlewareAppInfo> middlewareAppInfoList = new ArrayList<MiddlewareAppInfo>();
	private List<TransactionTypeModel> transactionTypeModel = new ArrayList<TransactionTypeModel>();
	private List<CardTypeModel> cardTypeList = new ArrayList<CardTypeModel>();  
	private List<CardAccountLinkage> cardAccountLinkagePaginationData = new ArrayList<CardAccountLinkage>();
	
    private List<TierAccountMaster> viewLimitTierAccountMaster = new ArrayList<TierAccountMaster>();
    private List<CustomerIdCreation> viewCustomerAccount = new ArrayList<CustomerIdCreation>();
    private List<CustomerIdCreation> viewPreviousTierLimit = new ArrayList<CustomerIdCreation>();


//	private TierAccountMaster viewLimitTierAccountMaster = new TierAccountMaster();
    private List<TillManager> TillManagerMasterList = new ArrayList<TillManager>(); 
    private List<APIDataRecord> apiRecordList = new ArrayList<APIDataRecord>(); 
    private List<APIDataRecord> txnApiRecordList = new ArrayList<APIDataRecord>();
    private List<APIDataRecord> getApiRecordTallyList = new ArrayList<APIDataRecord>();
    private List<APIDataRecord> getApiRecordByTranId = new ArrayList<APIDataRecord>();
    private List<TransactionTallyDTO> viewApiRecordTxnId = new ArrayList<TransactionTallyDTO>();
    
	List<State_MasterDto> stateList = new ArrayList<State_MasterDto>();	
	List<Country_MasterDto> countryList = new ArrayList<Country_MasterDto>();	
	List<City_MasterDto> cityList = new ArrayList<City_MasterDto>();	
	private List<JournalTransfer> viewJournallist = new ArrayList<JournalTransfer>();
	
	private List<BankDetailsInfo> bankDetailsInfo = new ArrayList<BankDetailsInfo>();
	private List<BankInfoResponseModel> bankListResponses = new ArrayList<BankInfoResponseModel>();
	private List<BankGLAccountTypeMaster> viewBankGLTypelist = new ArrayList<BankGLAccountTypeMaster>();
	private List<ProcessorTypeMaster> viewProcessorTypelist = new ArrayList<ProcessorTypeMaster>();
	private List<TransactionBatchIdMaster> txnBatchIdlist = new ArrayList<TransactionBatchIdMaster>();
	private List<BankGLAccountTypeMaster> bankGlTypeMaster = new ArrayList<BankGLAccountTypeMaster>();
	private List<BankGLAccountTypeMaster> bankGLlist = new ArrayList<BankGLAccountTypeMaster>();

	private List<String> bankNames = new ArrayList<String>();
	private BankDetailsResponse bankDetails;
	
	private List<BankListResponse> banksList = new ArrayList<BankListResponse>();
	private ExternalServerRequestResponseModel beneficiaryDetails;
	private List<CumulativelimitResponse> cumulativeLimitlist = new ArrayList<CumulativelimitResponse>();
	
	private List<BulkTransferFromAccounts> bulkTrasnsferFromResponse = new ArrayList<BulkTransferFromAccounts>();	
	private List<BulkTransferToAccounts> bulkTransferToResponse = new ArrayList<BulkTransferToAccounts>();
	private List<BulkTransferExcelReqRes> bulkTransferExcelReqRes = new ArrayList<BulkTransferExcelReqRes>();
	private List<BulkTransfer> bulkTransferData = new ArrayList<BulkTransfer>();
	private FundTransferResponse accountObj;
	
	private List<FeeTypeMaster> feeCollectedList = new ArrayList<FeeTypeMaster>();
	private List<VatTypeMaster> vatCollectedList = new ArrayList<VatTypeMaster>();
	private List<AccountCreation> accountBalanceList = new ArrayList<>();
	
	private List<CurrencyMaster> currencyMasterList = new ArrayList<CurrencyMaster>();
	private List<AccountTypeCategory> accountTypeCategoryList = new  ArrayList<AccountTypeCategory>();
	private List<TxnReqRespLogMaster> getTxnReqResLogsList = new ArrayList<TxnReqRespLogMaster>();
	private List<AccountCreation> accountCreationList = new ArrayList<AccountCreation>();
	
	private List<AccountTypeMaster> accountTypeMasters = new ArrayList<AccountTypeMaster>();
	private List<PoolAccountMaster> PoolAccountMasterList = new ArrayList<PoolAccountMaster>();
	private List<DormantAccountResponse> dormantAccountResponses = new ArrayList<DormantAccountResponse>();
	private List<ResponseCodeDescrptionMaster> responseCodeList = new ArrayList<ResponseCodeDescrptionMaster>();
	private List<ResponseCodeMaster> responseCodeMasterList= new ArrayList<ResponseCodeMaster>();
	private List<AccountTranMaster> accountTranMasterDataList= new ArrayList<AccountTranMaster>();
	private List<CloseAccountMaster> listOfAccountClousers= new ArrayList<CloseAccountMaster>();
	
	private List<ResponseCodeMaster> responseCode = new ArrayList<ResponseCodeMaster>();
	private List<GLAccountTypeMaster> listData = new ArrayList<GLAccountTypeMaster>();
	private List<AccountMaster> accountList = new ArrayList<AccountMaster>();
	
	private List<BatchTransactionMaster> viewTxnMaster = new ArrayList<BatchTransactionMaster>();
	private List<ProcessorBatchSummaryMaster> viewPrcessorBatchSummaryMaster = new ArrayList<ProcessorBatchSummaryMaster>();
	private List<TransactionBatchIdMaster> viewTxnBatchIdMaster = new ArrayList<TransactionBatchIdMaster>(); 
	private List<ProcessorBatchIdMaster> viewProcessorBatchIdMaster = new ArrayList<ProcessorBatchIdMaster>();  
	private List<TransactionBatchSummaryMaster> viewTxnBatchSummaryMaster = new ArrayList<TransactionBatchSummaryMaster>();
	
	private List<MscVatTypeMaster> mscVatTypeList = new ArrayList<MscVatTypeMaster>();
	private List<ConvenienceVatTypeMaster> ConvenienceVatTypeList = new ArrayList<ConvenienceVatTypeMaster>();
	
	private List<ConvenienceFeeMaster> ConvenienceFeeTypeList = new ArrayList<ConvenienceFeeMaster>();
	
	private List<LevyfeeTypeMaster> levyFeeTypeList = new ArrayList<LevyfeeTypeMaster>();
	
	private List<AccountsInfoMaster> accountInfoMasterList = new ArrayList<AccountsInfoMaster>();
	
	private List<TillManager> tillManagerList = new ArrayList<TillManager>();
	
	private List<GLAccountTypeMaster>glAccountTypeMasters = new ArrayList<GLAccountTypeMaster>();
	
	private List<EmailStatementMaster> emailStatementStrIdList = new ArrayList<EmailStatementMaster>();
	
	private List<EmailStatementMaster> emailStatementMasterList = new ArrayList<EmailStatementMaster>();
	
	private EmailStatementMaster emailStatement ;
	
	private List<String> mscType = new ArrayList<String>(); 
	
	private List<ApiEndPointLogConfig> apiEndPointLogConfigs = new ArrayList<ApiEndPointLogConfig>();
	
	private List<ApiEndPointModule> apiEndPointsModuleList = new ArrayList<ApiEndPointModule>();
	
	private ApiEndPointLogConfig apiEndPointLogConfig;
	
	private List<ExternalServiceUrlMaster> externalServiceUrl = new ArrayList<ExternalServiceUrlMaster>();
	
	List<RewardPointAccountStatement> rewardPointAccountStatement = new ArrayList<>();
	
	List<CashbackAccountStatement> cashbackAccountStatement = new ArrayList<>();
	
	List<TransactionBatchIdMaster> transactionBatchIdMaster = new ArrayList<>();
	
	List<ProcessorBatchIdMaster> processorBatchIdMaster = new ArrayList<>();
	
	List<ProcessorBatchSummaryMaster> processorBatchSummaryMaster = new ArrayList<>();
	
	List<MerchantTransactionMaster> merchantTransactionMasterList = new ArrayList<>();
	
	private ExternalServiceUrlMaster externalServiceUrlMaster;
	
	//Serach Pagination
	private List<AccountStatement> serachAcctStatementlist = new ArrayList<AccountStatement>();
	private List<GLAccountTypeMaster> chartAccountList = new ArrayList<GLAccountTypeMaster>();
	private List<GLAccountStatement> glAccountSearchList = new ArrayList<GLAccountStatement>();
	private List<JournalTransfer> journalTxnResportSearchlist = new ArrayList<JournalTransfer>();
	private List<AccountCreation> acctBalanceSearchList = new ArrayList<AccountCreation>();
	private List<DenominationMaster> cashDptSearchlist =  new ArrayList<DenominationMaster>();	
	private List<RewardPointAccountMaster> rewardPointSearchlist = new ArrayList<RewardPointAccountMaster>();
	private List<PreAccountMaster> registerCustomerSearchlist = new  ArrayList<PreAccountMaster>();
	private List<PreSubAccountMaster> registerLinkedSearchlist = new  ArrayList<PreSubAccountMaster>();
	private List<AccountsInfoMaster> accountInfoSearchlist = new  ArrayList<AccountsInfoMaster>();
	private List<TransactionBatchIdMaster> txnBatxhIdSearchlist = new  ArrayList<TransactionBatchIdMaster>();
	private List<APIDataRecord> txnTallySearchlist = new  ArrayList<APIDataRecord>();
	private List<BatchTransactionMaster> batchTxnMasterSearch = new  ArrayList<BatchTransactionMaster>();
	private List<ApiEndPointLogConfig> apiEndPointLogConfigSearch = new  ArrayList<ApiEndPointLogConfig>();
	private List<GLAccountTypeMaster> viewGLAcctSearch = new  ArrayList<GLAccountTypeMaster>();
	private List<AccountTypeMaster> viewAccountTypeSearch = new  ArrayList<AccountTypeMaster>();
	private List<CurrencyMaster> currencySearchList = new  ArrayList<CurrencyMaster>();
	private List<Channels> channelSearchlist = new  ArrayList<Channels>();
    private List<VatTypeMaster> vatTypeMasterList = new ArrayList<VatTypeMaster>();
    private List<TransactionTypeModel> txnResportSearchlist = new ArrayList<TransactionTypeModel>();
    private List<FeeTypeMaster> feeTypeMasterSearchlist = new ArrayList<FeeTypeMaster>();
    private List<TransactionBatchSummaryMaster> txnBatchSummarySearchlist = new ArrayList<TransactionBatchSummaryMaster>();
    private List<TransactionTypeModel> txnTypeModelSearchlist = new ArrayList<TransactionTypeModel>();
    private List<AccountTranMaster> responseCodeDecrpSearchlist = new ArrayList<AccountTranMaster>();
    private List<MerchantCategoryCodeMaster> mccDataList = new ArrayList<MerchantCategoryCodeMaster>();
    private List<JournalTransfer> authJournalTransferSearch = new ArrayList<JournalTransfer>();
    private List<AccountCreation> viewInstantAcct = new ArrayList<AccountCreation>();
    private List<MerchantTransactionMaster> viewMerchantSearch = new ArrayList<MerchantTransactionMaster>();
    private List<CashbackTypeMaster> cashbackTypeSearch = new ArrayList<CashbackTypeMaster>();
    private List<RewardPointTypeMaster> rewardPointSearchList = new ArrayList<RewardPointTypeMaster>();
    private List<MerchantTransactionMaster> viewMerchantSearchPaigition = new ArrayList<MerchantTransactionMaster>();
    private List<UserMaster> userList = new ArrayList<UserMaster>();
    //-for dashboard start -
	Map<String, Object> map = new HashMap<>();
	
	Map<String, Object> data = new HashMap<>();
	
	List<Map<String, Object>> allAccountsCount = new ArrayList<>();
	
	List<DashboardAccountTypeResponse> dashboardAccountTypeResponseList = new ArrayList<>();
	
	List<AccountsInfoMaster> accountInfoMaster = new ArrayList<>();
	
    public String totalTxnKeywordCount;
    private AccountStatementObj accountStatementObj;
    private APIDataRecord apiDataRecord;
	
	
	public String getTotalTxnKeywordCount() {
		return totalTxnKeywordCount;
	}

	public void setTotalTxnKeywordCount(String totalTxnKeywordCount) {
		this.totalTxnKeywordCount = totalTxnKeywordCount;
	}

	List<Map<String,Object>> dataList = new ArrayList<>();
	
	public List<Map<String, Object>> getDataList() {
		return dataList;
	}

	public void setDataList(List<Map<String, Object>> dataList) {
		this.dataList = dataList;
	}
	
	
		
		List<DashboardResponse> dashboardResponse = new ArrayList<>();
		
		
		
		public List<DashboardResponse> getDashboardResponse() {
			return dashboardResponse;
		}

		public void setDashboardResponse(List<DashboardResponse> dashboardResponse) {
			this.dashboardResponse = dashboardResponse;
		}
	
	public UserMaster getUserMasterObj() {
		return userMasterObj;
	}
	
	public List<LevyfeeTypeMaster> getLevyFeeTypeList() {
		return levyFeeTypeList;
	}

	public void setLevyFeeTypeList(List<LevyfeeTypeMaster> levyFeeTypeList) {
		this.levyFeeTypeList = levyFeeTypeList;
	}

	public List<MscVatTypeMaster> getMscVatTypeList() {
		return mscVatTypeList;
	}

	public void setMscVatTypeList(List<MscVatTypeMaster> mscVatTypeList) {
		this.mscVatTypeList = mscVatTypeList;
	}
	
	public List<ConvenienceFeeMaster> getConvenienceFeeTypeList() {
		return ConvenienceFeeTypeList;
	}

	public void setConvenienceFeeTypeList(List<ConvenienceFeeMaster> convenienceFeeTypeList) {
		ConvenienceFeeTypeList = convenienceFeeTypeList;
	}

	public List<ConvenienceVatTypeMaster> getConvenienceVatTypeList() {
		return ConvenienceVatTypeList;
	}

	public void setConvenienceVatTypeList(List<ConvenienceVatTypeMaster> convenienceVatTypeList) {
		ConvenienceVatTypeList = convenienceVatTypeList;
	}

	public List<MerchantTransactionMaster> getViewMerchantSearchPaigition() {
		return viewMerchantSearchPaigition;
	}

	public void setViewMerchantSearchPaigition(List<MerchantTransactionMaster> viewMerchantSearchPaigition) {
		this.viewMerchantSearchPaigition = viewMerchantSearchPaigition;
	}

	public void setUserMasterObj(UserMaster userMasterObj) {
		this.userMasterObj = userMasterObj;
	}
	public TxnReqRes getTxnReqRes() {
		return txnReqRes;
	}
	public void setTxnReqRes(TxnReqRes txnReqRes) {
		this.txnReqRes = txnReqRes;
	}
	public String getParentMenuId() {
		return parentMenuId;
	}
	public void setParentMenuId(String parentMenuId) {
		this.parentMenuId = parentMenuId;
	}
	public String getParentMenuName() {
		return parentMenuName;
	}
	public void setParentMenuName(String parentMenuName) {
		this.parentMenuName = parentMenuName;
	}
	public List<UserAccessMenuMaster> getMenuList() {
		return menuList;
	}
	public void setMenuList(List<UserAccessMenuMaster> menuList) {
		this.menuList = menuList;
	}
	public UserAccessMenuMaster getUserAccessMenuMaster() {
		return userAccessMenuMaster;
	}
	public void setUserAccessMenuMaster(UserAccessMenuMaster userAccessMenuMaster) {
		this.userAccessMenuMaster = userAccessMenuMaster;
	}
	public RoleMaster getRoleMaster() {
		return roleMaster;
	}
	public void setRoleMaster(RoleMaster roleMaster) {
		this.roleMaster = roleMaster;
	}
	public List<RoleMaster> getRoleList() {
		return roleList;
	}
	public void setRoleList(List<RoleMaster> roleList) {
		this.roleList = roleList;
	}
	public AccountKycDetails getAccountKycDetails() {
		return accountKycDetails;
	}
	public void setAccountKycDetails(AccountKycDetails accountKycDetails) {
		this.accountKycDetails = accountKycDetails;
	}
	public String getConfigCodeExists() {
		return configCodeExists;
	}
	public void setConfigCodeExists(String configCodeExists) {
		this.configCodeExists = configCodeExists;
	}
	public NubanTypeConfig getNubanTypeConfig() {
		return nubanTypeConfig;
	}
	public void setNubanTypeConfig(NubanTypeConfig nubanTypeConfig) {
		this.nubanTypeConfig = nubanTypeConfig;
	}
	public List<NubanTypeConfig> getNubanTypes() {
		return nubanTypes;
	}
	public void setNubanTypes(List<NubanTypeConfig> nubanTypes) {
		this.nubanTypes = nubanTypes;
	}
	public NUBANAccountDto getnUBANAccountDto() {
		return nUBANAccountDto;
	}
	public void setnUBANAccountDto(NUBANAccountDto nUBANAccountDto) {
		this.nUBANAccountDto = nUBANAccountDto;
	}
	public NubanCodeConfig getNubanCodeConfigObject() {
		return nubanCodeConfigObject;
	}
	public void setNubanCodeConfigObject(NubanCodeConfig nubanCodeConfigObject) {
		this.nubanCodeConfigObject = nubanCodeConfigObject;
	}
	public List<NubanCodeConfig> getNubanCodeConfig() {
		return nubanCodeConfig;
	}
	public void setNubanCodeConfig(List<NubanCodeConfig> nubanCodeConfig) {
		this.nubanCodeConfig = nubanCodeConfig;
	}
	public List<AccountTypeWiseWalletMaster> getAccountTypeWiseWalletMasters() {
		return accountTypeWiseWalletMasters;
	}
	public void setAccountTypeWiseWalletMasters(List<AccountTypeWiseWalletMaster> accountTypeWiseWalletMasters) {
		this.accountTypeWiseWalletMasters = accountTypeWiseWalletMasters;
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
	public List<CardTypeResponse> getCardtypelistData() {
		return cardtypelistData;
	}
	public void setCardtypelistData(List<CardTypeResponse> cardtypelistData) {
		this.cardtypelistData = cardtypelistData;
	}
	public String getStrSessionId() {
		return strSessionId;
	}
	public void setStrSessionId(String strSessionId) {
		this.strSessionId = strSessionId;
	}
	public Date getStrLastLoginDate() {
		return strLastLoginDate;
	}
	public void setStrLastLoginDate(Date strLastLoginDate) {
		this.strLastLoginDate = strLastLoginDate;
	}
	public String getStrParticipantId() {
		return strParticipantId;
	}
	public void setStrParticipantId(String strParticipantId) {
		this.strParticipantId = strParticipantId;
	}
	public String getStrUserName() {
		return strUserName;
	}
	public void setStrUserName(String strUserName) {
		this.strUserName = strUserName;
	}
	public List<SignInResponseParam> getSignInDatalist() {
		return signInDatalist;
	}
	public void setSignInDatalist(List<SignInResponseParam> signInDatalist) {
		this.signInDatalist = signInDatalist;
	}
	public List<ParticipantMaster> getParticipantMasterObj() {
		return participantMasterObj;
	}
	public void setParticipantMasterObj(List<ParticipantMaster> participantMasterObj) {
		this.participantMasterObj = participantMasterObj;
	}
	public List<MenuListResponse> getMenuMastersList() {
		return menuMastersList;
	}
	public void setMenuMastersList(List<MenuListResponse> menuMastersList) {
		this.menuMastersList = menuMastersList;
	}
	public List<MenuMaster> getMenuMasters() {
		return menuMasters;
	}
	public void setMenuMasters(List<MenuMaster> menuMasters) {
		this.menuMasters = menuMasters;
	}
	public String getAccountNoPrefix() {
		return accountNoPrefix;
	}
	public void setAccountNoPrefix(String accountNoPrefix) {
		this.accountNoPrefix = accountNoPrefix;
	}
	public List<UserAccessMenuMaster> getUserAccessMenuMasters() {
		return userAccessMenuMasters;
	}
	public void setUserAccessMenuMasters(List<UserAccessMenuMaster> userAccessMenuMasters) {
		this.userAccessMenuMasters = userAccessMenuMasters;
	}
	public String getCount() {
		return count;
	}
	public void setCount(String count) {
		this.count = count;
	}
	public List<CustomerIdCreation> getCustomerIdCreationlist() {
		return CustomerIdCreationlist;
	}
	public void setCustomerIdCreationlist(List<CustomerIdCreation> customerIdCreationlist) {
		CustomerIdCreationlist = customerIdCreationlist;
	}
	public CustomerIdCreation getCustomerIdCreation() {
		return customerIdCreation;
	}
	public void setCustomerIdCreation(CustomerIdCreation customerIdCreation) {
		this.customerIdCreation = customerIdCreation;
	}
	public CustomerIdMap getCustIdMapData() {
		return custIdMapData;
	}
	public void setCustIdMapData(CustomerIdMap custIdMapData) {
		this.custIdMapData = custIdMapData;
	}
	public GLAccountCreation getGlAccountCreation() {
		return glAccountCreation;
	}
	public void setGlAccountCreation(GLAccountCreation glAccountCreation) {
		this.glAccountCreation = glAccountCreation;
	}
	public List<AccountStatementHeader> getAccountStatementHeader() {
		return accountStatementHeader;
	}
	public void setAccountStatementHeader(List<AccountStatementHeader> accountStatementHeader) {
		this.accountStatementHeader = accountStatementHeader;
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
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public GLAccountCreation getIsGLAccountNumberExist() {
		return isGLAccountNumberExist;
	}
	public void setIsGLAccountNumberExist(GLAccountCreation isGLAccountNumberExist) {
		this.isGLAccountNumberExist = isGLAccountNumberExist;
	}
	public List<Categorytype> getCategory() {
		return category;
	}
	public void setCategory(List<Categorytype> category) {
		this.category = category;
	}
	public CategoryListModel getCategoryListModel() {
		return categoryListModel;
	}
	public void setCategoryListModel(CategoryListModel categoryListModel) {
		this.categoryListModel = categoryListModel;
	}
	public List<GLAccountTypeMaster> getGlAccountviewModels() {
		return glAccountviewModels;
	}
	public void setGlAccountviewModels(List<GLAccountTypeMaster> glAccountviewModels) {
		this.glAccountviewModels = glAccountviewModels;
	}
	public List<CategoryListModel> getCategoryListModelsList() {
		return categoryListModelsList;
	}
	public void setCategoryListModelsList(List<CategoryListModel> categoryListModelsList) {
		this.categoryListModelsList = categoryListModelsList;
	}
	public List<TaxConfigModel> getCategoryListModelsListByTaxConfig() {
		return categoryListModelsListByTaxConfig;
	}
	public void setCategoryListModelsListByTaxConfig(List<TaxConfigModel> categoryListModelsListByTaxConfig) {
		this.categoryListModelsListByTaxConfig = categoryListModelsListByTaxConfig;
	}
	public List<GLAccountCreation> getgLAccountCreationlist() {
		return gLAccountCreationlist;
	}
	public void setgLAccountCreationlist(List<GLAccountCreation> gLAccountCreationlist) {
		this.gLAccountCreationlist = gLAccountCreationlist;
	}
	public List<AccountTypeMaster> getAccountTypeMasterlistData() {
		return AccountTypeMasterlistData;
	}
	public void setAccountTypeMasterlistData(List<AccountTypeMaster> accountTypeMasterlistData) {
		AccountTypeMasterlistData = accountTypeMasterlistData;
	}
	public String getCategorytypeExit() {
		return categorytypeExit;
	}
	public void setCategorytypeExit(String categorytypeExit) {
		this.categorytypeExit = categorytypeExit;
	}
	public String getIsGLAccountTypeExist() {
		return isGLAccountTypeExist;
	}
	
	
	
	public List<VatTypeMaster> getVatTypeMasterList() {
		return vatTypeMasterList;
	}

	public void setVatTypeMasterList(List<VatTypeMaster> vatTypeMasterList) {
		this.vatTypeMasterList = vatTypeMasterList;
	}

	public void setIsGLAccountTypeExist(String isGLAccountTypeExist) {
		this.isGLAccountTypeExist = isGLAccountTypeExist;
	}
	public String getIsGLAccountNumberExistcheck() {
		return isGLAccountNumberExistcheck;
	}
	public void setIsGLAccountNumberExistcheck(String isGLAccountNumberExistcheck) {
		this.isGLAccountNumberExistcheck = isGLAccountNumberExistcheck;
	}
	public String getIsAccountExist() {
		return isAccountExist;
	}
	public void setIsAccountExist(String isAccountExist) {
		this.isAccountExist = isAccountExist;
	}
	public TransactionTypeModel getTxnTypeMaster() {
		return txnTypeMaster;
	}
	public void setTxnTypeMaster(TransactionTypeModel txnTypeMaster) {
		this.txnTypeMaster = txnTypeMaster;
	}
	public List<AccountCreditLimitCategory> getAccountCreditLimitCategoriesList() {
		return accountCreditLimitCategoriesList;
	}
	public void setAccountCreditLimitCategoriesList(List<AccountCreditLimitCategory> accountCreditLimitCategoriesList) {
		this.accountCreditLimitCategoriesList = accountCreditLimitCategoriesList;
	}
	public String getIsCreditTypeExist() {
		return isCreditTypeExist;
	}
	public void setIsCreditTypeExist(String isCreditTypeExist) {
		this.isCreditTypeExist = isCreditTypeExist;
	}
	public AccountCreditLimitCategory getAccountCreditLimitCategory() {
		return accountCreditLimitCategory;
	}
	public void setAccountCreditLimitCategory(AccountCreditLimitCategory accountCreditLimitCategory) {
		this.accountCreditLimitCategory = accountCreditLimitCategory;
	}
	public List<AccountTypeMaster> getAccountTypeMaster2() {
		return accountTypeMaster2;
	}
	public void setAccountTypeMaster2(List<AccountTypeMaster> accountTypeMaster2) {
		this.accountTypeMaster2 = accountTypeMaster2;
	}
	public List<MerchantCategoryCodeMaster> getMccListData() {
		return mccListData;
	}
	public void setMccListData(List<MerchantCategoryCodeMaster> mccListData) {
		this.mccListData = mccListData;
	}
	public AccountTypeWiseBlockedMccMaster getAccountTypeWiseBlockedMccMaster() {
		return accountTypeWiseBlockedMccMaster;
	}
	public void setAccountTypeWiseBlockedMccMaster(AccountTypeWiseBlockedMccMaster accountTypeWiseBlockedMccMaster) {
		this.accountTypeWiseBlockedMccMaster = accountTypeWiseBlockedMccMaster;
	}
	public List<ParticipantWiseWalletMaster> getMccParticipantListData() {
		return mccParticipantListData;
	}
	public void setMccParticipantListData(List<ParticipantWiseWalletMaster> mccParticipantListData) {
		this.mccParticipantListData = mccParticipantListData;
	}
	public List<AccountTypeWiseBlockedMccMaster> getAccountTypeWiseBlockedMccMasters() {
		return accountTypeWiseBlockedMccMasters;
	}
	public void setAccountTypeWiseBlockedMccMasters(
			List<AccountTypeWiseBlockedMccMaster> accountTypeWiseBlockedMccMasters) {
		this.accountTypeWiseBlockedMccMasters = accountTypeWiseBlockedMccMasters;
	}
	public String getValidateChargeRelated() {
		return validateChargeRelated;
	}
	public void setValidateChargeRelated(String validateChargeRelated) {
		this.validateChargeRelated = validateChargeRelated;
	}
	public String getStrID() {
		return strID;
	}
	public void setStrID(String strID) {
		this.strID = strID;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public List<ChargeRelatedMaster> getChargeRelatedList() {
		return chargeRelatedList;
	}
	public void setChargeRelatedList(List<ChargeRelatedMaster> chargeRelatedList) {
		this.chargeRelatedList = chargeRelatedList;
	}
	public List<ChargeMaster> getChargeMasters() {
		return chargeMasters;
	}
	public void setChargeMasters(List<ChargeMaster> chargeMasters) {
		this.chargeMasters = chargeMasters;
	}
	public List<AccountTypeCharges> getAccTypeCharges() {
		return accTypeCharges;
	}
	public void setAccTypeCharges(List<AccountTypeCharges> accTypeCharges) {
		this.accTypeCharges = accTypeCharges;
	}
	public AccountTypeCharges getAccountTypeCharges() {
		return accountTypeCharges;
	}
	public void setAccountTypeCharges(AccountTypeCharges accountTypeCharges) {
		this.accountTypeCharges = accountTypeCharges;
	}
	public List<AddressProofDocumentTypeMaster> getAddressProofDocumentTypeMasters() {
		return addressProofDocumentTypeMasters;
	}
	public void setAddressProofDocumentTypeMasters(List<AddressProofDocumentTypeMaster> addressProofDocumentTypeMasters) {
		this.addressProofDocumentTypeMasters = addressProofDocumentTypeMasters;
	}
	public List<IdentityProofDocumentTypeMaster> getIdentityProofDocumentTypeMasters() {
		return identityProofDocumentTypeMasters;
	}
	public void setIdentityProofDocumentTypeMasters(
			List<IdentityProofDocumentTypeMaster> identityProofDocumentTypeMasters) {
		this.identityProofDocumentTypeMasters = identityProofDocumentTypeMasters;
	}
	public AccountTransactionLimitation getAccountTransactionLimitationObj() {
		return accountTransactionLimitationObj;
	}
	public void setAccountTransactionLimitationObj(AccountTransactionLimitation accountTransactionLimitationObj) {
		this.accountTransactionLimitationObj = accountTransactionLimitationObj;
	}
	public List<PreAccountMaster> getPreAccountMasters() {
		return preAccountMasters;
	}
	public void setPreAccountMasters(List<PreAccountMaster> preAccountMasters) {
		this.preAccountMasters = preAccountMasters;
	}
	public List<AccountCreation> getAccountInfoList() {
		return accountInfoList;
	}
	public void setAccountInfoList(List<AccountCreation> accountInfoList) {
		this.accountInfoList = accountInfoList;
	}
	public List<AccountCreditCardTransactionModel> getAccountCreditCardTransactionList() {
		return AccountCreditCardTransactionList;
	}
	public void setAccountCreditCardTransactionList(
			List<AccountCreditCardTransactionModel> accountCreditCardTransactionList) {
		AccountCreditCardTransactionList = accountCreditCardTransactionList;
	}
	public List<AccountInterestMaster> getAccountInterestMasters() {
		return accountInterestMasters;
	}
	public void setAccountInterestMasters(List<AccountInterestMaster> accountInterestMasters) {
		this.accountInterestMasters = accountInterestMasters;
	}
	public AccountLoadMaster getAccountLoadMaster() {
		return accountLoadMaster;
	}
	public void setAccountLoadMaster(AccountLoadMaster accountLoadMaster) {
		this.accountLoadMaster = accountLoadMaster;
	}
	public String getBalanceAmtStr() {
		return balanceAmtStr;
	}
	public void setBalanceAmtStr(String balanceAmtStr) {
		this.balanceAmtStr = balanceAmtStr;
	}
	public AccountCreation getAccountCreation() {
		return accountCreation;
	}
	public void setAccountCreation(AccountCreation accountCreation) {
		this.accountCreation = accountCreation;
	}
	public String getIsAccountTypeExist() {
		return isAccountTypeExist;
	}
	public void setIsAccountTypeExist(String isAccountTypeExist) {
		this.isAccountTypeExist = isAccountTypeExist;
	}
	public AccountStatement getAccountStatement() {
		return accountStatement;
	}
	public void setAccountStatement(AccountStatement accountStatement) {
		this.accountStatement = accountStatement;
	}
	public List<AccountStatement> getAccountStatementList() {
		return accountStatementList;
	}
	public void setAccountStatementList(List<AccountStatement> accountStatementList) {
		this.accountStatementList = accountStatementList;
	}
	public List<AccountTranMaster> getAccountTranMaster() {
		return accountTranMaster;
	}
	public void setAccountTranMaster(List<AccountTranMaster> accountTranMaster) {
		this.accountTranMaster = accountTranMaster;
	}
	public List<JournalTransfer> getJournalTxnlist() {
		return journalTxnlist;
	}
	public void setJournalTxnlist(List<JournalTransfer> journalTxnlist) {
		this.journalTxnlist = journalTxnlist;
	}
	public List<TransactionTypeModel> getTxnReportlist() {
		return txnReportlist;
	}
	public void setTxnReportlist(List<TransactionTypeModel> txnReportlist) {
		this.txnReportlist = txnReportlist;
	}
	public List<AccountTypeCharges> getAcountTypeChargesList() {
		return acountTypeChargesList;
	}
	public void setAcountTypeChargesList(List<AccountTypeCharges> acountTypeChargesList) {
		this.acountTypeChargesList = acountTypeChargesList;
	}
	public AccountTypeWiseWalletMaster getAccountTypeWiseWalletMaster() {
		return accountTypeWiseWalletMaster;
	}
	public void setAccountTypeWiseWalletMaster(AccountTypeWiseWalletMaster accountTypeWiseWalletMaster) {
		this.accountTypeWiseWalletMaster = accountTypeWiseWalletMaster;
	}
	public AccountWiseCharges getAccountWiseCharges() {
		return accountWiseCharges;
	}
	public void setAccountWiseCharges(AccountWiseCharges accountWiseCharges) {
		this.accountWiseCharges = accountWiseCharges;
	}
	public List<ApproveUpgradeTier> getApproveUpgradeList() {
		return approveUpgradeList;
	}
	public void setApproveUpgradeList(List<ApproveUpgradeTier> approveUpgradeList) {
		this.approveUpgradeList = approveUpgradeList;
	}
	public CardAccountLinkage getCardAccountLinkageDta() {
		return cardAccountLinkageDta;
	}
	public void setCardAccountLinkageDta(CardAccountLinkage cardAccountLinkageDta) {
		this.cardAccountLinkageDta = cardAccountLinkageDta;
	}
	public List<CardAccountLinkage> getCardAccountLinkagelist() {
		return cardAccountLinkagelist;
	}
	public void setCardAccountLinkagelist(List<CardAccountLinkage> cardAccountLinkagelist) {
		this.cardAccountLinkagelist = cardAccountLinkagelist;
	}
	public String getIsDataExist() {
		return isDataExist;
	}
	public void setIsDataExist(String isDataExist) {
		this.isDataExist = isDataExist;
	}
	public List<Channels> getChannelList() {
		return channelList;
	}
	public void setChannelList(List<Channels> channelList) {
		this.channelList = channelList;
	}
	public List<CountryCodeMaster> getCountryCodeMaster() {
		return countryCodeMaster;
	}
	public void setCountryCodeMaster(List<CountryCodeMaster> countryCodeMaster) {
		this.countryCodeMaster = countryCodeMaster;
	}
	public List<DenominationMaster> getDenominationMasterResp() {
		return denominationMasterResp;
	}
	public void setDenominationMasterResp(List<DenominationMaster> denominationMasterResp) {
		this.denominationMasterResp = denominationMasterResp;
	}
	public GLAccountLoadingMaster getGlAccountLoadingMaster() {
		return glAccountLoadingMaster;
	}
	public void setGlAccountLoadingMaster(GLAccountLoadingMaster glAccountLoadingMaster) {
		this.glAccountLoadingMaster = glAccountLoadingMaster;
	}
	public List<WalletAccountMaster> getWalletAccountMasters() {
		return walletAccountMasters;
	}
	public void setWalletAccountMasters(List<WalletAccountMaster> walletAccountMasters) {
		this.walletAccountMasters = walletAccountMasters;
	}
	public TxnReqRes getTxnReqResponse() {
		return txnReqResponse;
	}
	public void setTxnReqResponse(TxnReqRes txnReqResponse) {
		this.txnReqResponse = txnReqResponse;
	}
	public RevolvingCreditInterestTxn getRevolvingCreditInterestTxn() {
		return revolvingCreditInterestTxn;
	}
	public void setRevolvingCreditInterestTxn(RevolvingCreditInterestTxn revolvingCreditInterestTxn) {
		this.revolvingCreditInterestTxn = revolvingCreditInterestTxn;
	}
	public RevolvingCreditCardTxnMaster getRevolvingCreditCardTxnMaster() {
		return revolvingCreditCardTxnMaster;
	}
	public void setRevolvingCreditCardTxnMaster(RevolvingCreditCardTxnMaster revolvingCreditCardTxnMaster) {
		this.revolvingCreditCardTxnMaster = revolvingCreditCardTxnMaster;
	}
	public String getRevolvingCreditCardMastersValidate() {
		return revolvingCreditCardMastersValidate;
	}
	public void setRevolvingCreditCardMastersValidate(String revolvingCreditCardMastersValidate) {
		this.revolvingCreditCardMastersValidate = revolvingCreditCardMastersValidate;
	}
	public List<PreSubAccountMaster> getPreSubAccountMaster() {
		return preSubAccountMaster;
	}
	public void setPreSubAccountMaster(List<PreSubAccountMaster> preSubAccountMaster) {
		this.preSubAccountMaster = preSubAccountMaster;
	}
	public PreAccountMaster getPreAccountMaster() {
		return preAccountMaster;
	}
	public void setPreAccountMaster(PreAccountMaster preAccountMaster) {
		this.preAccountMaster = preAccountMaster;
	}
	public ParticipantWiseWalletMaster getParticipantWiseWalletMaster() {
		return participantWiseWalletMaster;
	}
	public void setParticipantWiseWalletMaster(ParticipantWiseWalletMaster participantWiseWalletMaster) {
		this.participantWiseWalletMaster = participantWiseWalletMaster;
	}
	public MccWiseInterestModel getMccWiseInterestModel() {
		return mccWiseInterestModel;
	}
	public void setMccWiseInterestModel(MccWiseInterestModel mccWiseInterestModel) {
		this.mccWiseInterestModel = mccWiseInterestModel;
	}
	public List<MccWiseInterestModel> getMccWiseInterestModels() {
		return mccWiseInterestModels;
	}
	public void setMccWiseInterestModels(List<MccWiseInterestModel> mccWiseInterestModels) {
		this.mccWiseInterestModels = mccWiseInterestModels;
	}
	public String getMccWiseInterestValidate() {
		return mccWiseInterestValidate;
	}
	public void setMccWiseInterestValidate(String mccWiseInterestValidate) {
		this.mccWiseInterestValidate = mccWiseInterestValidate;
	}
	public List<JournalTransfer> getJournalTransferList() {
		return JournalTransferList;
	}
	public void setJournalTransferList(List<JournalTransfer> journalTransferList) {
		JournalTransferList = journalTransferList;
	}
	public JournalTransfer getJournalTransfer() {
		return journalTransfer;
	}
	public void setJournalTransfer(JournalTransfer journalTransfer) {
		this.journalTransfer = journalTransfer;
	}
	public GLAccountStatement getGlAccountStatement() {
		return glAccountStatement;
	}
	public void setGlAccountStatement(GLAccountStatement glAccountStatement) {
		this.glAccountStatement = glAccountStatement;
	}
	public List<GLAccountStatement> getgLAccountStatementList() {
		return gLAccountStatementList;
	}
	public void setgLAccountStatementList(List<GLAccountStatement> gLAccountStatementList) {
		this.gLAccountStatementList = gLAccountStatementList;
	}
	
	public String getUserMaster() {
		return userMaster;
	}
	public void setUserMaster(String userMaster) {
		this.userMaster = userMaster;
	}
	
	public String getParticipantMaster() {
		return participantMaster;
	}
	public void setParticipantMaster(String participantMaster) {
		this.participantMaster = participantMaster;
	}
	public String getAccountHolderName() {
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getIsCreditTypeAccount() {
		return isCreditTypeAccount;
	}
	public void setIsCreditTypeAccount(String isCreditTypeAccount) {
		this.isCreditTypeAccount = isCreditTypeAccount;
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
	public List<String> getAccountType() {
		return accountType;
	}
	public void setAccountType(List<String> accountType) {
		this.accountType = accountType;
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
	public String getCust_id() {
		return cust_id;
	}
	public void setCust_id(String cust_id) {
		this.cust_id = cust_id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getAccount_Type() {
		return account_Type;
	}
	public void setAccount_Type(String account_Type) {
		this.account_Type = account_Type;
	}
	public String getIsAccountLinkedWithCustId() {
		return isAccountLinkedWithCustId;
	}
	public void setIsAccountLinkedWithCustId(String isAccountLinkedWithCustId) {
		this.isAccountLinkedWithCustId = isAccountLinkedWithCustId;
	}
	public String getActiveTier() {
		return activeTier;
	}
	public void setActiveTier(String activeTier) {
		this.activeTier = activeTier;
	}
	
	public List<BankDetailsInfo> getBankDetailsInfo() {
		return bankDetailsInfo;
	}
	public void setBankDetailsInfo(List<BankDetailsInfo> bankDetailsInfo) {
		this.bankDetailsInfo = bankDetailsInfo;
	}
	public List<BankInfoResponseModel> getBankListResponses() {
		return bankListResponses;
	}
	public void setBankListResponses(List<BankInfoResponseModel> bankListResponses) {
		this.bankListResponses = bankListResponses;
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
	public List<BulkTransferToAccounts> getBulkTransferToResponse() {
		return bulkTransferToResponse;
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
	
	public MenuResponse getMenuResponse() {
		return menuResponse;
	}
	public void setMenuResponse(MenuResponse menuResponse) {
		this.menuResponse = menuResponse;
	}
	public List<MenuResponse> getMenuResponseList() {
		return menuResponseList;
	}
	public void setMenuResponseList(List<MenuResponse> menuResponseList) {
		this.menuResponseList = menuResponseList;
	}
	public String getIsParticipantListEmpty() {
		return isParticipantListEmpty;
	}
	public void setIsParticipantListEmpty(String isParticipantListEmpty) {
		this.isParticipantListEmpty = isParticipantListEmpty;
	}
	public List<FeeTypeMaster> getFeeCollectedList() {
		return feeCollectedList;
	}
	public void setFeeCollectedList(List<FeeTypeMaster> feeCollectedList) {
		this.feeCollectedList = feeCollectedList;
	}
	public List<VatTypeMaster> getVatCollectedList() {
		return vatCollectedList;
	}
	public void setVatCollectedList(List<VatTypeMaster> vatCollectedList) {
		this.vatCollectedList = vatCollectedList;
	}
	public List<AccountCreation> getAccountBalanceList() {
		return accountBalanceList;
	}
	public void setAccountBalanceList(List<AccountCreation> accountBalanceList) {
		this.accountBalanceList = accountBalanceList;
	}
	public List<CurrencyMaster> getCurrencyMasterList() {
		return currencyMasterList;
	}
	public void setCurrencyMasterList(List<CurrencyMaster> currencyMasterList) {
		this.currencyMasterList = currencyMasterList;
	}
	public List<AccountTypeCategory> getAccountTypeCategoryList() {
		return accountTypeCategoryList;
	}
	public void setAccountTypeCategoryList(List<AccountTypeCategory> accountTypeCategoryList) {
		this.accountTypeCategoryList = accountTypeCategoryList;
	}
	public List<TxnReqRespLogMaster> getGetTxnReqResLogsList() {
		return getTxnReqResLogsList;
	}
	public void setGetTxnReqResLogsList(List<TxnReqRespLogMaster> getTxnReqResLogsList) {
		this.getTxnReqResLogsList = getTxnReqResLogsList;
	}
	public Categorytype getCategorytype() {
		return categorytype;
	}
	public void setCategorytype(Categorytype categorytype) {
		this.categorytype = categorytype;
	}
	public MerchantCategoryCodeMaster getMerchantCategoryCodeMaster() {
		return merchantCategoryCodeMaster;
	}
	public void setMerchantCategoryCodeMaster(MerchantCategoryCodeMaster merchantCategoryCodeMaster) {
		this.merchantCategoryCodeMaster = merchantCategoryCodeMaster;
	}
	public List<BulkTransfer> getBulkTransferData() {
		return bulkTransferData;
	}
	public void setBulkTransferData(List<BulkTransfer> bulkTransferData) {
		this.bulkTransferData = bulkTransferData;
	}
	public List<AccountCreation> getAccountCreationList() {
		return accountCreationList;
	}
	public void setAccountCreationList(List<AccountCreation> accountCreationList) {
		this.accountCreationList = accountCreationList;
	}
	public List<ParticipantWiseWalletMaster> getParticipantWiseWalletMasterlist() {
		return participantWiseWalletMasterlist;
	}
	public void setParticipantWiseWalletMasterlist(List<ParticipantWiseWalletMaster> participantWiseWalletMasterlist) {
		this.participantWiseWalletMasterlist = participantWiseWalletMasterlist;
	}
	public Double getTotalElementsSize() {
		return totalElementsSize;
	}
	public void setTotalElementsSize(Double totalElementsSize) {
		this.totalElementsSize = totalElementsSize;
	}
	public Double getPageCount() {
		return pageCount;
	}
	public void setPageCount(Double pageCount) {
		this.pageCount = pageCount;
	}
	public List<AccountTypeMaster> getAccountTypeMasters() {
		return accountTypeMasters;
	}
	public void setAccountTypeMasters(List<AccountTypeMaster> accountTypeMasters) {
		this.accountTypeMasters = accountTypeMasters;
	}
	public List<MiddlewareAppInfo> getMiddlewareAppInfoList() {
		return middlewareAppInfoList;
	}
	public void setMiddlewareAppInfoList(List<MiddlewareAppInfo> middlewareAppInfoList) {
		this.middlewareAppInfoList = middlewareAppInfoList;
	}
	public List<PoolAccountMaster> getPoolAccountMasterList() {
		return PoolAccountMasterList;
	}
	public void setPoolAccountMasterList(List<PoolAccountMaster> poolAccountMasterList) {
		PoolAccountMasterList = poolAccountMasterList;
	}
	public List<JournalTransfer> getViewJournallist() {
		return viewJournallist;
	}
	public void setViewJournallist(List<JournalTransfer> viewJournallist) {
		this.viewJournallist = viewJournallist;
	}
	
	public List<TransactionTypeModel> getTransactionTypeModel() {
		return transactionTypeModel;
	}
	public void setTransactionTypeModel(List<TransactionTypeModel> transactionTypeModel) {
		this.transactionTypeModel = transactionTypeModel;
	}
	
	public List<DormantAccountResponse> getDormantAccountResponses() {
		return dormantAccountResponses;
	}
	public void setDormantAccountResponses(List<DormantAccountResponse> dormantAccountResponses) {
		this.dormantAccountResponses = dormantAccountResponses;
	}
	public List<ResponseCodeDescrptionMaster> getResponseCodeList() {
		return responseCodeList;
	}
	public void setResponseCodeList(List<ResponseCodeDescrptionMaster> responseCodeList) {
		this.responseCodeList = responseCodeList;
	}
	public List<ResponseCodeMaster> getResponseCodeMasterList() {
		return responseCodeMasterList;
	}
	public void setResponseCodeMasterList(List<ResponseCodeMaster> responseCodeMasterList) {
		this.responseCodeMasterList = responseCodeMasterList;
	}
	
	public List<AccountTranMaster> getAccountTranMasterDataList() {
		return accountTranMasterDataList;
	}
	public void setAccountTranMasterDataList(List<AccountTranMaster> accountTranMasterDataList) {
		this.accountTranMasterDataList = accountTranMasterDataList;
	}
	
	
	public CloseAccountMaster getListOfAccountClouser() {
		return listOfAccountClouser;
	}
	public void setListOfAccountClouser(CloseAccountMaster listOfAccountClouser) {
		this.listOfAccountClouser = listOfAccountClouser;
	}
	
	public List<CloseAccountMaster> getListOfAccountClousers() {
		return listOfAccountClousers;
	}
	public void setListOfAccountClousers(List<CloseAccountMaster> listOfAccountClousers) {
		this.listOfAccountClousers = listOfAccountClousers;
	}
	
	public CloseAccountMaster getCloseAccountResponse() {
		return closeAccountResponse;
	}
	public void setCloseAccountResponse(CloseAccountMaster closeAccountResponse) {
		this.closeAccountResponse = closeAccountResponse;
	}
	
	public CloseAccountResponse getCloseAccountResponses() {
		return closeAccountResponses;
	}
	public void setCloseAccountResponses(CloseAccountResponse closeAccountResponses) {
		this.closeAccountResponses = closeAccountResponses;
	}
	
	public List<ResponseCodeMaster> getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(List<ResponseCodeMaster> responseCode) {
		this.responseCode = responseCode;
	}
	public List<String> getFeeTypeList() {
		return feeTypeList;
	}
	public void setFeeTypeList(List<String> feeTypeList) {
		this.feeTypeList = feeTypeList;
	}
	public List<String> getGstTypeList() {
		return gstTypeList;
	}
	public void setGstTypeList(List<String> gstTypeList) {
		this.gstTypeList = gstTypeList;
	}
	public List<String> getNetworkTypeList() {
		return networkTypeList;
	}
	public void setNetworkTypeList(List<String> networkTypeList) {
		this.networkTypeList = networkTypeList;
	}
	
	public List<String> getTcsTypeList() {
		return tcsTypeList;
	}
	public void setTcsTypeList(List<String> tcsTypeList) {
		this.tcsTypeList = tcsTypeList;
	}

	public List<String> getCurrencyMaster() {
		return currencyMaster;
	}
	public void setCurrencyMaster(List<String> currencyMaster) {
		this.currencyMaster = currencyMaster;
	}
	
	
	public List<GLAccountTypeMaster> getListData() {
		return listData;
	}
	public void setListData(List<GLAccountTypeMaster> listData) {
		this.listData = listData;
	}
	
	public String getTcsTypeMaster() {
		return tcsTypeMaster;
	}
	public void setTcsTypeMaster(String tcsTypeMaster) {
		this.tcsTypeMaster = tcsTypeMaster;
	}
	
	public List<String> getChargeTypeList() {
		return chargeTypeList;
	}
	public void setChargeTypeList(List<String> chargeTypeList) {
		this.chargeTypeList = chargeTypeList;
	}
	
	public List<CardTypeModel> getCardTypeList() {
		return cardTypeList;
	}
	public void setCardTypeList(List<CardTypeModel> cardTypeList) {
		this.cardTypeList = cardTypeList;
	}
	
	public List<BankGLAccountTypeMaster> getViewBankGLTypelist() {
		return viewBankGLTypelist;
	}
	public void setViewBankGLTypelist(List<BankGLAccountTypeMaster> viewBankGLTypelist) {
		this.viewBankGLTypelist = viewBankGLTypelist;
	}
	
	public List<ProcessorTypeMaster> getViewProcessorTypelist() {
		return viewProcessorTypelist;
	}
	public void setViewProcessorTypelist(List<ProcessorTypeMaster> viewProcessorTypelist) {
		this.viewProcessorTypelist = viewProcessorTypelist;
	}
	
	public List<TransactionBatchIdMaster> getTxnBatchIdlist() {
		return txnBatchIdlist;
	}
	public void setTxnBatchIdlist(List<TransactionBatchIdMaster> txnBatchIdlist) {
		this.txnBatchIdlist = txnBatchIdlist;
	}
	
	public List<BankGLAccountTypeMaster> getBankGlTypeMaster() {
		return bankGlTypeMaster;
	}
	public void setBankGlTypeMaster(List<BankGLAccountTypeMaster> bankGlTypeMaster) {
		this.bankGlTypeMaster = bankGlTypeMaster;
	}
	
	public List<CardAccountLinkage> getCardAccountLinkagePaginationData() {
		return cardAccountLinkagePaginationData;
	}
	public void setCardAccountLinkagePaginationData(List<CardAccountLinkage> cardAccountLinkagePaginationData) {
		this.cardAccountLinkagePaginationData = cardAccountLinkagePaginationData;
	}
	
	public List<AccountMaster> getAccountList() {
		return accountList;
	}
	public void setAccountList(List<AccountMaster> accountList) {
		this.accountList = accountList;
	}
	
	public List<BankGLAccountTypeMaster> getBankGLlist() {
		return bankGLlist;
	}
	public void setBankGLlist(List<BankGLAccountTypeMaster> bankGLlist) {
		this.bankGLlist = bankGLlist;
	}
	
	public List<String> getBankGLlistData() {
		return bankGLlistData;
	}
	public void setBankGLlistData(List<String> bankGLlistData) {
		this.bankGLlistData = bankGLlistData;
	}
	
	public List<String> getAllMscTypeMaster() {
		return allMscTypeMaster;
	}
	public void setAllMscTypeMaster(List<String> allMscTypeMaster) {
		this.allMscTypeMaster = allMscTypeMaster;
	}
	
	public List<String> getMscType() {
		return mscType;
	}
	public void setMscType(List<String> mscType) {
		this.mscType = mscType;
	}
	
	public List<BatchTransactionMaster> getViewTxnMaster() {
		return viewTxnMaster;
	}
	public void setViewTxnMaster(List<BatchTransactionMaster> viewTxnMaster) {
		this.viewTxnMaster = viewTxnMaster;
	}
	
	public List<ProcessorBatchSummaryMaster> getViewPrcessorBatchSummaryMaster() {
		return viewPrcessorBatchSummaryMaster;
	}
	public void setViewPrcessorBatchSummaryMaster(List<ProcessorBatchSummaryMaster> viewPrcessorBatchSummaryMaster) {
		this.viewPrcessorBatchSummaryMaster = viewPrcessorBatchSummaryMaster;
	}
	
	public List<TransactionBatchIdMaster> getViewTxnBatchIdMaster() {
		return viewTxnBatchIdMaster;
	}
	public void setViewTxnBatchIdMaster(List<TransactionBatchIdMaster> viewTxnBatchIdMaster) {
		this.viewTxnBatchIdMaster = viewTxnBatchIdMaster;
	}
	
	
	public TransactionTypeModel getTransactionTypeModelData() {
		return transactionTypeModelData;
	}
	public void setTransactionTypeModelData(TransactionTypeModel transactionTypeModelData) {
		this.transactionTypeModelData = transactionTypeModelData;
	}

	public List<ProcessorBatchIdMaster> getViewProcessorBatchIdMaster() {
		return viewProcessorBatchIdMaster;
	}
	public void setViewProcessorBatchIdMaster(List<ProcessorBatchIdMaster> viewProcessorBatchIdMaster) {
		this.viewProcessorBatchIdMaster = viewProcessorBatchIdMaster;
	}
	
	public List<TransactionBatchSummaryMaster> getViewTxnBatchSummaryMaster() {
		return viewTxnBatchSummaryMaster;
	}
	public void setViewTxnBatchSummaryMaster(List<TransactionBatchSummaryMaster> viewTxnBatchSummaryMaster) {
		this.viewTxnBatchSummaryMaster = viewTxnBatchSummaryMaster;
	}

	public List<AccountsInfoMaster> getAccountInfoMasterList() {
		return accountInfoMasterList;
	}

	public void setAccountInfoMasterList(List<AccountsInfoMaster> accountInfoMasterList) {
		this.accountInfoMasterList = accountInfoMasterList;
	}
	
	public AccountsInfoMaster getAccountInfoData() {
		return AccountInfoData;
	}

	public void setAccountInfoData(AccountsInfoMaster accountInfoData) {
		AccountInfoData = accountInfoData;
	}
	
	public List<GLAccountTypeMaster> getGlAccountTypeMasters() {
		return glAccountTypeMasters;
	}

	public void setGlAccountTypeMasters(List<GLAccountTypeMaster> glAccountTypeMasters) {
		this.glAccountTypeMasters = glAccountTypeMasters;
	}
	
	public List<EmailStatementMaster> getEmailStatementStrIdList() {
		return emailStatementStrIdList;
	}

	public void setEmailStatementStrIdList(List<EmailStatementMaster> emailStatementStrIdList) {
		this.emailStatementStrIdList = emailStatementStrIdList;
	}
	
	public EmailStatementMaster getEmailStatement() {
		return emailStatement;
	}

	public void setEmailStatement(EmailStatementMaster emailStatement) {
		this.emailStatement = emailStatement;
	}
	
	public List<TillManager> getTillManagerList() {
		return tillManagerList;
	}

	public void setTillManagerList(List<TillManager> tillManagerList) {
		this.tillManagerList = tillManagerList;
	}
	
	public List<EmailStatementMaster> getEmailStatementMasterList() {
		return emailStatementMasterList;
	}

	public void setEmailStatementMasterList(List<EmailStatementMaster> emailStatementMasterList) {
		this.emailStatementMasterList = emailStatementMasterList;
	}
	
	public Map<String, Object> getMap() {
		return map;
	}
	public void setMap(Map<String, Object> map) {
		this.map = map;
	}
	
	public List<DashboardAccountTypeResponse> getDashboardAccountTypeResponseList() {
		return dashboardAccountTypeResponseList;
	}

	public void setDashboardAccountTypeResponseList(List<DashboardAccountTypeResponse> dashboardAccountTypeResponseList) {
		this.dashboardAccountTypeResponseList = dashboardAccountTypeResponseList;
	}
	
	public List<TierAccountMaster> getViewLimitTierAccountMaster() {
		return viewLimitTierAccountMaster;
	}

	public void setViewLimitTierAccountMaster(List<TierAccountMaster> viewLimitTierAccountMaster) {
		this.viewLimitTierAccountMaster = viewLimitTierAccountMaster;
	}
	
	public List<ProcessorBatchIdMaster> getProcessorBatchIdMaster() {
		return processorBatchIdMaster;
	}

	public void setProcessorBatchIdMaster(List<ProcessorBatchIdMaster> processorBatchIdMaster) {
		this.processorBatchIdMaster = processorBatchIdMaster;
	}

	public List<Map<String, Object>> getAllAccountsCount() {
		return allAccountsCount;
	}

	public void setAllAccountsCount(List<Map<String, Object>> allAccountsCount) {
		this.allAccountsCount = allAccountsCount;
	}
	
	public Map<String, Object> getData() {
		return data;
	}

	public void setData(Map<String, Object> data) {
		this.data = data;
	}

	
	public List<CustomerIdCreation> getViewCustomerAccount() {
		return viewCustomerAccount;
	}

	public void setViewCustomerAccount(List<CustomerIdCreation> viewCustomerAccount) {
		this.viewCustomerAccount = viewCustomerAccount;
	}

	public List<TillManager> getTillManagerMasterList() {
		return TillManagerMasterList;
	}

	public void setTillManagerMasterList(List<TillManager> tillManagerMasterList) {
		TillManagerMasterList = tillManagerMasterList;
	}
	public List<CustomerIdCreation> getViewPreviousTierLimit() {
		return viewPreviousTierLimit;
	}

	public void setViewPreviousTierLimit(List<CustomerIdCreation> viewPreviousTierLimit) {
		this.viewPreviousTierLimit = viewPreviousTierLimit;
	}
	
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigs() {
		return apiEndPointLogConfigs;
	}

	public void setApiEndPointLogConfigs(List<ApiEndPointLogConfig> apiEndPointLogConfigs) {
		this.apiEndPointLogConfigs = apiEndPointLogConfigs;
	}
	
	public List<ApiEndPointModule> getApiEndPointsModuleList() {
		return apiEndPointsModuleList;
	}

	public void setApiEndPointsModuleList(List<ApiEndPointModule> apiEndPointsModuleList) {
		this.apiEndPointsModuleList = apiEndPointsModuleList;
	}

	public ApiEndPointLogConfig getApiEndPointLogConfig() {
		return apiEndPointLogConfig;
	}

	public void setApiEndPointLogConfig(ApiEndPointLogConfig apiEndPointLogConfig) {
		this.apiEndPointLogConfig = apiEndPointLogConfig;
	}

	public List<APIDataRecord> getApiRecordList() {
		return apiRecordList;
	}

	public void setApiRecordList(List<APIDataRecord> apiRecordList) {
		this.apiRecordList = apiRecordList;
	}
	
	public List<APIDataRecord> getTxnApiRecordList() {
		return txnApiRecordList;
	}

	public void setTxnApiRecordList(List<APIDataRecord> txnApiRecordList) {
		this.txnApiRecordList = txnApiRecordList;
	}
	
	public List<APIDataRecord> getGetApiRecordTallyList() {
		return getApiRecordTallyList;
	}

	public void setGetApiRecordTallyList(List<APIDataRecord> getApiRecordTallyList) {
		this.getApiRecordTallyList = getApiRecordTallyList;
	}
	public List<APIDataRecord> getGetApiRecordByTranId() {
		return getApiRecordByTranId;
	}

	public void setGetApiRecordByTranId(List<APIDataRecord> getApiRecordByTranId) {
		this.getApiRecordByTranId = getApiRecordByTranId;
	}
	public List<TransactionTallyDTO> getViewApiRecordTxnId() {
		return viewApiRecordTxnId;
	}

	public void setViewApiRecordTxnId(List<TransactionTallyDTO> viewApiRecordTxnId) {
		this.viewApiRecordTxnId = viewApiRecordTxnId;
	}
	
	public AccountStatementObj getAccountStatementObj() {
		return accountStatementObj;
	}

	public void setAccountStatementObj(AccountStatementObj accountStatementObj) {
		this.accountStatementObj = accountStatementObj;
	}
	
	public APIDataRecord getApiDataRecord() {
		return apiDataRecord;
	}

	public void setApiDataRecord(APIDataRecord apiDataRecord) {
		this.apiDataRecord = apiDataRecord;
	}

	public List<ExternalServiceUrlMaster> getExternalServiceUrl() {
		return externalServiceUrl;
	}

	public void setExternalServiceUrl(List<ExternalServiceUrlMaster> externalServiceUrl) {
		this.externalServiceUrl = externalServiceUrl;
	}

	public ExternalServiceUrlMaster getExternalServiceUrlMaster() {
		return externalServiceUrlMaster;
	}

	public void setExternalServiceUrlMaster(ExternalServiceUrlMaster externalServiceUrlMaster) {
		this.externalServiceUrlMaster = externalServiceUrlMaster;
	}

	

	public List<RewardPointAccountStatement> getRewardPointAccountStatement() {
		return rewardPointAccountStatement;
	}

	public void setRewardPointAccountStatement(List<RewardPointAccountStatement> rewardPointAccountStatement) {
		this.rewardPointAccountStatement = rewardPointAccountStatement;
	}

	public List<CashbackAccountStatement> getCashbackAccountStatement() {
		return cashbackAccountStatement;
	}

	public void setCashbackAccountStatement(List<CashbackAccountStatement> cashbackAccountStatement) {
		this.cashbackAccountStatement = cashbackAccountStatement;
	}
	
	public List<TransactionBatchIdMaster> getTransactionBatchIdMaster() {
		return transactionBatchIdMaster;
	}

	public void setTransactionBatchIdMaster(List<TransactionBatchIdMaster> transactionBatchIdMaster) {
		this.transactionBatchIdMaster = transactionBatchIdMaster;
	}
	
	public List<ProcessorBatchSummaryMaster> getProcessorBatchSummaryMaster() {
		return processorBatchSummaryMaster;
	}

	public void setProcessorBatchSummaryMaster(List<ProcessorBatchSummaryMaster> processorBatchSummaryMaster) {
		this.processorBatchSummaryMaster = processorBatchSummaryMaster;
	}
	
	public List<AccountsInfoMaster> getAccountInfoMaster() {
		return accountInfoMaster;
	}

	public void setAccountInfoMaster(List<AccountsInfoMaster> accountInfoMaster) {
		this.accountInfoMaster = accountInfoMaster;
	}
	
	public List<MerchantTransactionMaster> getMerchantTransactionMasterList() {
		return merchantTransactionMasterList;
	}

	public void setMerchantTransactionMasterList(List<MerchantTransactionMaster> merchantTransactionMasterList) {
		this.merchantTransactionMasterList = merchantTransactionMasterList;
	}
	
	public List<AccountStatement> getSerachAcctStatementlist() {
		return serachAcctStatementlist;
	}

	public void setSerachAcctStatementlist(List<AccountStatement> serachAcctStatementlist) {
		this.serachAcctStatementlist = serachAcctStatementlist;
	}

	public List<GLAccountTypeMaster> getChartAccountList() {
		return chartAccountList;
	}

	public void setChartAccountList(List<GLAccountTypeMaster> chartAccountList) {
		this.chartAccountList = chartAccountList;
	}

	public List<GLAccountStatement> getGlAccountSearchList() {
		return glAccountSearchList;
	}

	public void setGlAccountSearchList(List<GLAccountStatement> glAccountSearchList) {
		this.glAccountSearchList = glAccountSearchList;
	}

	public List<JournalTransfer> getJournalTxnResportSearchlist() {
		return journalTxnResportSearchlist;
	}

	public void setJournalTxnResportSearchlist(List<JournalTransfer> journalTxnResportSearchlist) {
		this.journalTxnResportSearchlist = journalTxnResportSearchlist;
	}

	public List<AccountCreation> getAcctBalanceSearchList() {
		return acctBalanceSearchList;
	}

	public void setAcctBalanceSearchList(List<AccountCreation> acctBalanceSearchList) {
		this.acctBalanceSearchList = acctBalanceSearchList;
	}

	public List<DenominationMaster> getCashDptSearchlist() {
		return cashDptSearchlist;
	}

	public void setCashDptSearchlist(List<DenominationMaster> cashDptSearchlist) {
		this.cashDptSearchlist = cashDptSearchlist;
	}
	
	public List<PreAccountMaster> getRegisterCustomerSearchlist() {
		return registerCustomerSearchlist;
	}

	public void setRegisterCustomerSearchlist(List<PreAccountMaster> registerCustomerSearchlist) {
		this.registerCustomerSearchlist = registerCustomerSearchlist;
	}

  
	public List<PreSubAccountMaster> getRegisterLinkedSearchlist() {
		return registerLinkedSearchlist;
	}

	public void setRegisterLinkedSearchlist(List<PreSubAccountMaster> registerLinkedSearchlist) {
		this.registerLinkedSearchlist = registerLinkedSearchlist;
	}
    
	public List<RewardPointAccountMaster> getRewardPointSearchlist() {
		return rewardPointSearchlist;
	}

	public void setRewardPointSearchlist(List<RewardPointAccountMaster> rewardPointSearchlist) {
		this.rewardPointSearchlist = rewardPointSearchlist;
	}

	public List<AccountsInfoMaster> getAccountInfoSearchlist() {
		return accountInfoSearchlist;
	}

	public void setAccountInfoSearchlist(List<AccountsInfoMaster> accountInfoSearchlist) {
		this.accountInfoSearchlist = accountInfoSearchlist;
	}
    
	public List<TransactionBatchIdMaster> getTxnBatxhIdSearchlist() {
		return txnBatxhIdSearchlist;
	}

	public void setTxnBatxhIdSearchlist(List<TransactionBatchIdMaster> txnBatxhIdSearchlist) {
		this.txnBatxhIdSearchlist = txnBatxhIdSearchlist;
	}

	public List<APIDataRecord> getTxnTallySearchlist() {
		return txnTallySearchlist;
	}

	public void setTxnTallySearchlist(List<APIDataRecord> txnTallySearchlist) {
		this.txnTallySearchlist = txnTallySearchlist;
	}
	
	public List<BatchTransactionMaster> getBatchTxnMasterSearch() {
		return batchTxnMasterSearch;
	}

	public void setBatchTxnMasterSearch(List<BatchTransactionMaster> batchTxnMasterSearch) {
		this.batchTxnMasterSearch = batchTxnMasterSearch;
	}
	
	public List<ApiEndPointLogConfig> getApiEndPointLogConfigSearch() {
		return apiEndPointLogConfigSearch;
	}

	public void setApiEndPointLogConfigSearch(List<ApiEndPointLogConfig> apiEndPointLogConfigSearch) {
		this.apiEndPointLogConfigSearch = apiEndPointLogConfigSearch;
	}
    
	public List<GLAccountTypeMaster> getViewGLAcctSearch() {
		return viewGLAcctSearch;
	}

	public void setViewGLAcctSearch(List<GLAccountTypeMaster> viewGLAcctSearch) {
		this.viewGLAcctSearch = viewGLAcctSearch;
	}
    
	public List<AccountTypeMaster> getViewAccountTypeSearch() {
		return viewAccountTypeSearch;
	}

	public void setViewAccountTypeSearch(List<AccountTypeMaster> viewAccountTypeSearch) {
		this.viewAccountTypeSearch = viewAccountTypeSearch;
	}

	public List<CurrencyMaster> getCurrencySearchList() {
		return currencySearchList;
	}

	public void setCurrencySearchList(List<CurrencyMaster> currencySearchList) {
		this.currencySearchList = currencySearchList;
	}
   
	
	public List<Channels> getChannelSearchlist() {
		return channelSearchlist;
	}

	public void setChannelSearchlist(List<Channels> channelSearchlist) {
		this.channelSearchlist = channelSearchlist;
	}
	public List<TransactionTypeModel> getTxnResportSearchlist() {
		return txnResportSearchlist;
	}

	public void setTxnResportSearchlist(List<TransactionTypeModel> txnResportSearchlist) {
		this.txnResportSearchlist = txnResportSearchlist;
	}
	
	public List<FeeTypeMaster> getFeeTypeMasterSearchlist() {
		return feeTypeMasterSearchlist;
	}

	public void setFeeTypeMasterSearchlist(List<FeeTypeMaster> feeTypeMasterSearchlist) {
		this.feeTypeMasterSearchlist = feeTypeMasterSearchlist;
	}
    
	public List<TransactionBatchSummaryMaster> getTxnBatchSummarySearchlist() {
		return txnBatchSummarySearchlist;
	}

	public void setTxnBatchSummarySearchlist(List<TransactionBatchSummaryMaster> txnBatchSummarySearchlist) {
		this.txnBatchSummarySearchlist = txnBatchSummarySearchlist;
	}
	
	public List<TransactionTypeModel> getTxnTypeModelSearchlist() {
		return txnTypeModelSearchlist;
	}

	public void setTxnTypeModelSearchlist(List<TransactionTypeModel> txnTypeModelSearchlist) {
		this.txnTypeModelSearchlist = txnTypeModelSearchlist;
	}
	
	public List<AccountTranMaster> getResponseCodeDecrpSearchlist() {
		return responseCodeDecrpSearchlist;
	}

	public void setResponseCodeDecrpSearchlist(List<AccountTranMaster> responseCodeDecrpSearchlist) {
		this.responseCodeDecrpSearchlist = responseCodeDecrpSearchlist;
	}
	
	public List<MerchantCategoryCodeMaster> getMccDataList() {
		return mccDataList;
	}

	public void setMccDataList(List<MerchantCategoryCodeMaster> mccDataList) {
		this.mccDataList = mccDataList;
	}
	
	public ParticipantAppInfoMaster getParticipantAppInfoMaster() {
		return participantAppInfoMaster;
	}

	public void setParticipantAppInfoMaster(ParticipantAppInfoMaster participantAppInfoMaster) {
		this.participantAppInfoMaster = participantAppInfoMaster;
	}
	
	public List<JournalTransfer> getAuthJournalTransferSearch() {
		return authJournalTransferSearch;
	}

	public void setAuthJournalTransferSearch(List<JournalTransfer> authJournalTransferSearch) {
		this.authJournalTransferSearch = authJournalTransferSearch;
	}

	public List<AccountCreation> getViewInstantAcct() {
		return viewInstantAcct;
	}

	public void setViewInstantAcct(List<AccountCreation> viewInstantAcct) {
		this.viewInstantAcct = viewInstantAcct;
	}

	public List<MerchantTransactionMaster> getViewMerchantSearch() {
		return viewMerchantSearch;
	}

	public void setViewMerchantSearch(List<MerchantTransactionMaster> viewMerchantSearch) {
		this.viewMerchantSearch = viewMerchantSearch;
	}

	
	public List<CashbackTypeMaster> getCashbackTypeSearch() {
		return cashbackTypeSearch;
	}

	public void setCashbackTypeSearch(List<CashbackTypeMaster> cashbackTypeSearch) {
		this.cashbackTypeSearch = cashbackTypeSearch;
	}
	
	public List<RewardPointTypeMaster> getRewardPointSearchList() {
		return rewardPointSearchList;
	}

	public void setRewardPointSearchList(List<RewardPointTypeMaster> rewardPointSearchList) {
		this.rewardPointSearchList = rewardPointSearchList;
	}

	public List<UserMaster> getUserList() {
		return userList;
	}

	public void setUserList(List<UserMaster> userList) {
		this.userList = userList;
	}

	@Override
	public String toString() {
		return "ProcessResponse [code=" + code + ", status=" + status + ", message=" + message + "]";
	}
	
}
