import DeviceInfo from 'react-native-device-info';
import ApiConstants from '../constants/ApiConstants';
import { StorageUtils } from '../utils/StorageUtils';
import { s } from 'react-native-wind';
import AsyncStorage from '@react-native-async-storage/async-storage';
import ApiMessages from '../messages/ApiMessages';
import { AppUtil } from "../utils/AppUtil"
import CustomAlertDialog from "../components/CustomAlertDialog";
import { timeoutPromise } from '../utils/Tools';
import { Alert, View } from 'react-native';
import ApiPathName from '../constants/ApiPathName';
import { DownloadUtil } from '../utils/DownloadUtil';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';


var appUtil = new AppUtil();
const isConnected = appUtil.isNetworkAvailable();

var storageUtils = new StorageUtils();
var aesUtil = new AesUtils(256, 1000);
var downloadUtil = new DownloadUtil();
export class MultiCurrencyController {
    
     /// Multi currency  Priority List Of Wallet
     async makeMultiCurrencyPriorityWalletRequest() {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"baseCurrencyAccountType\":\""+accType+"\",\"strAccountNumber\":\""+accNo+"\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getWalletPriorityList, payload, salt);

    }
    async makeMultiCurrencyChangePriorityWalletRequest(pin,accNoCurrPriorityList) {
        console.log(accNoCurrPriorityList);
        pin = Number(pin.join(''));
        pin=String(pin).padStart(STRING.PIN_PAD, '0');
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        console.log(accNoCurrPriorityList);
        console.log(pin);
        console.log(custId);
        let plainText ='';
    // let plainText = "{\"pin\":\""+pin+"\",\"custId\":\""+custId+"\",\"priorityWalletList\":"+accNoCurrPriorityList+"}";
      var jsondata= {};
      jsondata.pin=pin;
      jsondata.custId=custId;
      jsondata.priorityWalletList=accNoCurrPriorityList;
    console.log("jsondata:  ",jsondata);
    plainText=JSON.stringify(jsondata);
    console.log("plainText:  ",plainText);

       // let plainText = "{\"priorityWalletList\":"+accNoCurrPriorityList+"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getWalletChangePriorityList, payload, salt);

    }



    /// Multi currency wallet list
    async makeMultiCurrencyWalletRequest() {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"strAccountNumber\":\""+accNo+"\",\"strAccountType\":\""+accType+"\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getMultiCurrencyViewWalletList, payload, salt);

    }


    ///*********************Load money*********************////////////
            // currency Account type list

    async makeMultiCurrencyAccountTypeListRequest() {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"strAccountNumber\":\""+accNo+"\",\"strAccountType\":\""+accType+"\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getCurrencyTypeList, payload, salt);

    }
    ///LRS limit
    async makeMultiCurrencyLrsLimtRequest() {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"strAccountNumber\":\""+accNo+"\",\"strAccountType\":\""+accType+"\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getLrsLimit, payload, salt);

    }


    ////Load money Confim details
    async makeLoadMoneyCurrencyListRequest() {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"strAccountNumber\":\""+accNo+"\",\"strAccountType\":\""+accType+"\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getCurrencyTypeList, payload, salt);

    }
     //// Load money  
     async makeLoadMoneyConformationDetailsRequest(currencyCode,amount) {
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();

        let plainText = "{\"baseWallet\":\""+accNo+"\",\"currencyCode\":\""+currencyCode+"\",\"loadAmount\":\""+amount+"\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getLoadMoneyConfirmation, payload, salt);

    }
    async makeLoadMoneyTransactionRequest(currencyCode,amount,pin) {
        pin = Number(pin.join(''));
        pin=String(pin).padStart(STRING.PIN_PAD, '0');
        console.log(currencyCode);
        console.log(amount);

        console.log(pin);
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();
        let plainText =  "{\"baseWallet\":\""+accNo+"\",\"currencyCode\":\""+currencyCode+"\",\"loadAmount\":\""+amount+"\",\"pin\":\""+pin+"\",\"custId\":\""+custId+"\",\"txnType\":\"DPT\"}";
       // let plainText = "{\"baseWallet\":\""+accNo+"\",\"currencyCode\":\""+currencyCode+"\",\"pin\":\""+pin+"\",\"loadAmount\":\""+amount+"\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getLoadMoneyPerformTxn, payload, salt);

    }

    /////////////////currency conversion rate

    async makeCurrencyCodeListRequest() {
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();



        let plainText = "";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getCurrCodeList, payload, salt);

        
    
       // return downloadUtil.requestForGetMethod(ApiPathName.getCurrCodeList);

    }
    async makeCurrencyConversionRateRequest(fromCurrency,toCurrency,amount) {
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        console.log(fromCurrency);
        console.log(toCurrency);
        console.log(amount);



       let plainText ="{\"fromCurrency\":\""+fromCurrency+"\",\"toCurrency\":\""+toCurrency+"\",\"loadedAmt\":\""+amount+"\"}";
        
       let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getCurrencyConversionRate, payload, salt);

    }



    ///multicurrency transaction perform

       
    async makeMultiCurrPerfomTransactionRequest(currencyCode,amount,pin) {
        pin = Number(pin.join(''));
        pin=String(pin).padStart(STRING.PIN_PAD, '0');
        console.log(currencyCode);
        console.log(amount);

        console.log(pin);
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();
       // let plainText="{\"strAccountNumber\":\"0100000073\",\"strCurrency\":\"BYN\",\"strTxnAmount\":\"2\",\"pin\":\"1234\",\"custId\":\"23000001352\",\"strTxnType\":\"PUR\"}";
       let plainText = "{\"strAccountNumber\":\""+accNo+"\",\"strCurrency\":\""+currencyCode+"\",\"strTxnAmount\":\""+amount+"\",\"pin\":\""+pin+"\",\"custId\":\""+custId+"\",\"strTxnType\":\"PUR\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getMultiCurrPerTxn, payload, salt);

    }

    /////multicurrency  Statement

    async makeCurrenyWalletListForStatemetRequest() {
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();



       let plainText ="{\"strAccountNumber\":\""+accNo+"\",\"strAccountType\":\""+accType+"\"}";
        
       let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getCurrenyWalletListForStatemetView, payload, salt);

    }
    
    async makeCurrenyWalletmakeAccountStatementDateWiseRequest(currAccNo, currAccType, startDate, endDate) {
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();



       let plainText ="{\"strAccountNumber\":\""+currAccNo+"\",\"strAccountType\":\""+currAccType+"\",\"fromDate\":\""+startDate+"\",\"toDate\":\""+endDate+"\"}";
        
       let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getWalletAccountStatementsDateWise, payload, salt);

    }
    ///last 5 txn curr

    async makeCurrenyWalletlastFiveWalletAccountStatementsRequest(currAccNo, currAccType) {
        console.log(currAccNo+"currAccType: "+currAccType);
       
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();



       let plainText ="{\"strAccountNumber\":\""+currAccNo+"\",\"strAccountType\":\""+currAccType+"\"}";
        
       let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getlastFiveWalletAccountStatements, payload, salt);

    }


    ////////////transfer Currency
    async makeTransferCurrencyRequest(fromcurrencyCode,tocurrencyCode,amount,pin) {
        pin = Number(pin.join(''));
        pin=String(pin).padStart(STRING.PIN_PAD, '0');
        console.log(fromcurrencyCode);
        console.log(tocurrencyCode);
        console.log(amount);

        console.log(pin);
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        var custId = await storageUtils.getUserCustIdDetails();
        var accNo = await storageUtils.getAccountNumber();
        var accType = await storageUtils.getAccountType();
        let plainText =  "{\"strAccountNumber\":\""+accNo+"\",\"fromCurrency\":\""+fromcurrencyCode+"\",\"toCurrency\":\""+tocurrencyCode+"\",\"strTxnAmount\":\""+amount+"\",\"pin\":\""+pin+"\",\"custId\":\""+custId+"\"}";
       // let plainText = "{\"baseWallet\":\""+accNo+"\",\"currencyCode\":\""+currencyCode+"\",\"pin\":\""+pin+"\",\"loadAmount\":\""+amount+"\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getTranferMultiCurrenncy, payload, salt);

    }

}