const ApiPathName = {
    APIKY: 'apiky',

    //new user register 
    getCountryCode: 'getCountryCodeList',
    getVerifyMobileNumber: 'verifyMobileNumber',
    getReSendOtp: 'reSendOtp',
    getVerifyOtp: 'verifyOtp',
    getAccountType: 'accountCategoryList',
    getAccountTypeStore: 'accountTypeStore',
    getUserDetails: 'getBasicInformation',
    getIDProofTypes: 'identityprooftypes',
    getSubmitIDProofInfo: 'identityInfo',
    getIDProofUpload: 'upload/identityDocument',
    getAddressProofTypes: 'addressprooftypes',
    getSubmitAddressProofInfo: 'addressInfo',
    getAddressProofUpload: 'upload/addressDocument',
    getPhotoIdUpload: 'upload/tier1PassportPhoto',
    getPhotoIdUploadTier2: 'upload/tier2PassportPhoto',
    getSetPassword: 'setPassword',

    /////****************************** */
    //Signing  url

    getLogin: 'signIn',
    getForgotPassword: 'forgotPassword',
    getAccountInfo: 'getAccountInfo',
    getAccountList: 'getUpdatedAccountsList',
    getLogout: 'signOut',
    getCountryNameList: 'address/getCountry',
    getStateNameList: 'address/getState',
    getCityNameList: 'address/getCity',
    getAddressInfoSaveList: 'address/addAddress',
    getUpgradeTier: 'tier/upgradeTier',
    getUpgradeTier2SetBvn: 'tier/setBvn',

    /////****************************** */

    //pre-paid
    getWalletBalance: 'walletbalance',
    getWalletBalanceList: 'walletbalancelist',
    getAccountInfo: 'accountinfo',
    getAccountStatement: 'accountstatement',
    getAccountStatementLastFiveRecord: 'accountstatementlist',
    getAccountLinkCardList: 'accountlinkedcardlist',
    getAccountLinkClearCard: 'rest/getClearCardNo',
    getAccountBalanceView: 'accountbalanceview',
    getChangePassword: 'changePassword',
    getAccountTxnList: 'accountTransactionview',
    getAccountTxnLastFiveRecord: 'lastfivetxnlist',
    getUpdateWalletPercentage: 'walletpercentageupdate',
    getViewLimit: 'txnPrepaidLimit',
    getViewLimitNigeria: 'tierAccountTxnLimitBasedOnType',
    getUpdateViewLimit: 'updateAccountTxnLimit',
    getComplaintType: 'complaint/allTypes',
    getRaiseComplaint: 'complaint/raise',
    getViewComplaintIdList: 'complaint/getComplaintOfAccount',
    getViewComplaint: 'complaint/id',
    getAccountTypeLinkWithCustId: 'registerAccountType',
   
    /////****************************** */

    //Credit
    getOutStandingBalance: 'totalOustandingBalance',
    getOutStandingBalanceBreakup: 'oustandingbalancelist',
    getOutStandingInterest: 'totalOutstandingInterest',
    getOutStandingInterestBreakup: 'outstandinginterestlist',
    getViewCreditLimit: 'txnCreditLimit',
    getUpdateViewCreditLimit: 'updateCreditLimitAccount',

    /////****************************** */

    //payment
    getNewPin: 'pin/newPIN',
    getChangePin: 'pin/change',
    getForgotPin: 'pin/forgot',
    getForgotPinOTPVerify: 'pin/verifyOTP',
    getForgotNewPin: 'pin/replacePIN',
    getIsValidAccountNumber: 'txn/checkRecipientAccountNo',
    getIsCheckAccountBalance: 'txn/checkSenderAccountBalance',
    getMakeTransaction: 'txn/performTxn',
    getDynamicQr: 'dyamicQrCodeImgUrl',
    getIsValidCustomerAccountNumber: 'userTxn/checkUserAccount',
    getVerifyAgentPIN: 'userTxn/sendUserOTP',
    getAgentResendOtp: 'userTxn/resendUserOTP',
    getCashDplWdlPinOTPVerify: 'userTxn/PerformTransaction',
    getMerchantRefundTxnDetails: 'txn/refundTxn',
    getMerchantRefundReverseTxn: 'txn/reverseTxn',
    getBankNameList: 'thirdParty/getBankNameList',
    getBeneficiaryName: 'thirdParty/checkBenificiary',
    getCheckBankNameAndIfscCode: 'thirdParty/checkBankIFSC',
    getThirdPartyTxn: 'thirdParty/processTxn',
    getThirdPartyTxnVpa: 'thirdParty/processTxn',
    getBankNameListMiddleware: 'middleWare/bankList',
    getBeneficiaryNameMiddleware: 'middleWare/nameEnquiry',
    getThirdPartyTxnMiddleware: 'middleWare/sendMoney',
    getReqDormancy:'dormancy/requestprocessmobile',

    /******************************************************************************** */
      ////multi Currency priority list
      getWalletPriorityList:'currencywalletaccount/getWalletPriorityList',
       ////multi Currency Change priority list
       getWalletChangePriorityList:'currencywalletaccount/updateWalletPriorityList',
    ////multi Currency
    getMultiCurrencyViewWalletList:'currencywalletaccount/viewcurrencywallet',
            ///LRS limit

     getLrsLimit:'accountlrstcsmaster/checklrslimit',       
       //load money
    getCurrencyTypeList:'currencywalletaccount/getCurrencyCode',
    getLoadMoneyConfirmation:'loadmoney/getloadmoneypaystructure',
    getLoadMoneyPerformTxn:'loadmoney/wallettransactionprocess',

    ///currencyconversionrate
    getCurrCodeList:'currencymaster/getcurrencylist',
    getCurrencyConversionRate:'currencywalletaccount/currencyconversionrate',
    //// multi currency perform transaction 
    getMultiCurrPerTxn:'transactionControl/doTransaction',

    /////multicurrency  Statement

    getCurrenyWalletListForStatemetView:'currencywalletaccount/getCurrenyWalletListForStatemetView',

    getWalletAccountStatementsDateWise:'account-statement/getWalletAccountStatementsDateWise',
    getlastFiveWalletAccountStatements:'account-statement/getlastFiveWalletAccountStatements',

    ///transfer currency
    getTranferMultiCurrenncy:'transactionControl/w2wTransfer'
};
export default ApiPathName;