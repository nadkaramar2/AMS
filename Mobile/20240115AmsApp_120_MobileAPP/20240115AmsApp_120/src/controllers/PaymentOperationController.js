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
export class PaymentOperationController {

  ///set new pIN
  async makeSetNewPINRequest(newPin, conNewPin) {
    newPin = Number(newPin.join(''));
    newPin=String(newPin).padStart(STRING.PIN_PAD, '0');
    conNewPin = Number(conNewPin.join(''));
    conNewPin=String(conNewPin).padStart(STRING.PIN_PAD, '0');
    console.log(newPin);
    console.log(conNewPin);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    var custId = await storageUtils.getUserCustIdDetails();
    let plainText = "{\"strCustId\":\"" + custId + "\"," +
      "\"strNewPin\":\"" + newPin + "\"," +
      "\"strConfirmNewPin\":\"" + conNewPin + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getNewPin, payload, salt);

  }
  // change set PIN
  async makeChangePINRequest(currentPin, newPin, conNewPin) {
    currentPin = Number(currentPin.join(''));
    currentPin=String(currentPin).padStart(STRING.PIN_PAD, '0');
    newPin = Number(newPin.join(''));
    newPin=String(newPin).padStart(STRING.PIN_PAD, '0');
    conNewPin = Number(conNewPin.join(''));
    conNewPin=String(conNewPin).padStart(STRING.PIN_PAD, '0');
    console.log(currentPin);
    console.log(newPin);
    console.log(conNewPin);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    var custId = await storageUtils.getUserCustIdDetails();
    let plainText = "{\"strCustId\":\"" + custId + "\"," +
      "\"strCurrentPin\":\"" + currentPin + "\"," +
      "\"strNewPin\":\"" + newPin + "\"," +
      "\"strConfirmNewPin\":\"" + conNewPin + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getChangePin, payload, salt);

  }
  // forgot PIN
  //A
  async makeForgotPINRequest(email) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    plainText = "{\"strCustId\":\"" + custId + "\"," +
      "\"strEmailID\":\"" + email + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getForgotPin, payload, salt);

  }
  // forgot PIN
  ///B Verify OPT
  async makeForgotPINOtpVerifyRequest(email, otp) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    otp = Number(otp.join(''));
    otp=String(otp).padStart(STRING.OTP_PAD, '0');
    console.log(email);
    console.log(otp);
    let plainText = "{\"strCustId\":\"" + custId + "\"," +
      "\"strEmailID\":\"" + email + "\"," +
      "\"strPinOTP\":\"" + otp + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getForgotPinOTPVerify, payload, salt);

  }

  // forgot PIN
  ///c Set New PIn
  async makeForgotNewPINRequest(newPin, conNewPin) {
    newPin = Number(newPin.join(''));
    newPin=String(newPin).padStart(STRING.PIN_PAD, '0');
    conNewPin = Number(conNewPin.join(''));
    conNewPin=String(conNewPin).padStart(STRING.PIN_PAD, '0');
    console.log(newPin);
    console.log(conNewPin);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    var custId = await storageUtils.getUserCustIdDetails();
    let plainText = "{\"strCustId\":\"" + custId + "\"," +
      "\"strNewPin\":\"" + newPin + "\"," +
      "\"strConfirmNewPin\":\"" + conNewPin + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getForgotNewPin, payload, salt);


  }








  /////////////////////////////////Merchant //////////////////////////////////////////////
  //dyanamic qr
  async makeDynamicQr(amount) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    var accNo = await storageUtils.getAccountNumber();


    let plainText = "{\"strCustId\":\"" + custId + "\",\"strAccountNumber\":\"" + accNo + "\",\"strTxnAmount\":\"" + amount + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getDynamicQr, payload, salt);


  }

  // merchant Refund 
  //A  - transaction deatails

  async makeRequestForMerchantRefundTxnDetails(txnDate, txnId) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    var accNo = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();

    console.log(txnDate);
    console.log(txnId);
    console.log(custId);
    console.log(accNo);
    console.log(accType);

    let plainText = "{\"strMerchantCustId\":\"" + custId + "\"," +
      "\"strMerchantAccountNo\":\"" + accNo + "\"," +
      "\"strMerchantAccountType\":\"" + accType + "\"," +
      "\"strDateOfTransaction\":\"" + txnDate + "\"," +
      "\"strTransactionId\":\"" + txnId + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getMerchantRefundTxnDetails, payload, salt);


  }

  // B ---  perform merchant refund transaction 
  async makeRequestForMerchantRefundPerformReverseTxn(pin, amt, custAccType, custAccNo, txnId) {
    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');

    console.log(pin);
    console.log(amt);
    console.log(custAccType);
    console.log(custAccNo);
    console.log(txnId);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    var merchantCustId = await storageUtils.getUserCustIdDetails();
    var merchantAccNo = await storageUtils.getAccountNumber();
    var merchantAccType = await storageUtils.getAccountType();
    plainText = "{\"strTransactionType\":\"REV\"," +
      "\"strMerchantCustId\":\"" + merchantCustId + "\"," +
      "\"strMerchantAccountType\":\"" + merchantAccType + "\"," +
      "\"strMerchantAccountNumber\":\"" + merchantAccNo + "\"," +
      "\"strMerchantPin\":\"" + pin + "\"," +
      "\"strTransactionAmount\":\"" + amt + "\"," +
      "\"strCustAccountType\":\"" + custAccType + "\"," +
      "\"strCustAccountNumber\":\"" + custAccNo + "\"," +
      "\"strOriginalTransactionId\":\"" + txnId + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getMerchantRefundReverseTxn, payload, salt);


  }

  //////send money p2p or p2m
  //A-- check acc no
  async makeIsValidAccountNumberRequest(accNO) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var txnType = await storageUtils.getSendPayTxnType();
    let plainText = "{\"receipentAccountNo\":\"" + accNO + "\",\"strTran_type\":\"" + txnType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getIsValidAccountNumber, payload, salt);
  }
  //b-- check acc balance
  async makeCheckSenderAccountBalance(amount) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNo = await storageUtils.getAccountNumber();
    let plainText = "{\"senderAccountNo\":\"" + accNo + "\",\"strTransaction_amount\":\"" + amount + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getIsCheckAccountBalance, payload, salt);
  }

  //C-- perform transaction
  async makePerformTransaction(toAccNo, amount, pin, dynamicQrRefNo) {
    dynamicQrRefNo = dynamicQrRefNo === undefined ? "" : dynamicQrRefNo;


    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    var txnType = await storageUtils.getSendPayTxnType();
    var fromAccNo = await storageUtils.getAccountNumber();

    let plainText = "{\"senderAccountNo\":\"" + fromAccNo + "\"," +
      "\"receipentAccountNo\":\"" + toAccNo + "\"," +
      "\"strCustId\":\"" + custId + "\"," +
      "\"strTransaction_amount\":\"" + amount + "\"," +
      "\"strTran_type\":\"" + txnType + "\"," +
      "\"strPIN\":\"" + pin + "\"," +
      "\"dynamicQrRefNo\":\"" + dynamicQrRefNo + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getMakeTransaction, payload, salt);
  }
  ///Agent Cash deposit/withdwal 
  //A - check cust Acc No
  async makeIsValidCustomerAccountNumber(accNO) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var txnType = await storageUtils.getSendPayTxnType();
    let plainText = "{\"userAccountNumber\":\"" + accNO + "\",\"tranType\":\"" + txnType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getIsValidCustomerAccountNumber, payload, salt);

  }
  //b-- check  acc balance
  async makeRequestForCheckAgentAccountBalance(accNO, amt) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var agentAccountNo = await storageUtils.getAccountNumber();
    var txnType = await storageUtils.getSendPayTxnType();
    let plainText;


    if (txnType === ApiMessages.TXN_TYPE_D_P_T) {
      plainText = "{\"userAccountNumber\":\"" + agentAccountNo + "\",\"userTxnAmount\":\"" + amt + "\",\"tranType\":\"" + txnType + "\"}";
    } else {
      plainText = "{\"userAccountNumber\":\"" + accNO + "\",\"userTxnAmount\":\"" + amt + "\",\"tranType\":\"" + txnType + "\"}";
    }
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);

    return downloadUtil.requestForPostMethod(ApiPathName.getIsValidCustomerAccountNumber, payload, salt);
  }
  //c--verify pin
  async makeRequestForVerifyAgentPIN(userCustID, accNO, amt, pin) {

    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var agentCustId = await storageUtils.getUserCustIdDetails();
    var agentAccountNo = await storageUtils.getAccountNumber();
    var txnType = await storageUtils.getSendPayTxnType();
    let plainText;
    console.log(userCustID);
    console.log(accNO);
    console.log(amt);
    console.log(pin);

    if (txnType === ApiMessages.TXN_TYPE_D_P_T) {
      plainText = "{\"userCustId\":\"" + agentCustId + "\",\"userAccountNumber\":\"" + accNO + "\",\"tranType\":\"" + txnType + "\",\"reqPIN\":\"" + pin + "\",\"userTxnAmount\":\"" + amt + "\"}";
    } else {
      plainText = "{\"userCustId\":\"" + userCustID + "\",\"userAccountNumber\":\"" + accNO + "\",\"tranType\":\"" + txnType + "\",\"reqPIN\":\"" + pin + "\",\"userTxnAmount\":\"" + amt + "\"}";
    }
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);

    return downloadUtil.requestForPostMethod(ApiPathName.getVerifyAgentPIN, payload, salt);
  }
  ///D --- resend otp
  async makeRequestForAgentResendOTPToCustomer(userCustID) {
    console.log(userCustID);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var agentCustId = await storageUtils.getUserCustIdDetails();
    var txnType = await storageUtils.getSendPayTxnType();
    let plainText;
    if (txnType === ApiMessages.TXN_TYPE_D_P_T) {
      plainText = "{\"userCustId\":\"" + agentCustId + "\"}";
    } else {
      plainText = "{\"userCustId\":\"" + userCustID + "\"}";
    }
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAgentResendOtp, payload, salt);

  }
  ///D --- Verify opt / perfom agent transaction 
  async makeRequestForVerifyOtpCashWdlDtp(amt, toAccNO, d2000, d1000, d500, d200, d100, d50, d20, d10, otp) {

    otp = Number(otp.join(''));
    otp=String(otp).padStart(STRING.OTP_PAD, '0');
    d2000 = d2000 === undefined ? "" : d2000;
    d1000 = d1000 === undefined ? "" : d1000;
    d2000 = d2000 === undefined ? "" : d500;
    d2000 = d2000 === undefined ? "" : d100;
    d2000 = d2000 === undefined ? "" : d50;
    d2000 = d2000 === undefined ? "" : d20;
    d2000 = d2000 === undefined ? "" : d10;



    console.log(amt);
    console.log(toAccNO);
    console.log(d2000);
    console.log(d1000);
    console.log(d500);
    console.log(d200);
    console.log(d100);
    console.log(d50);
    console.log(d20);
    console.log(d10);
    console.log(d10);
    console.log(otp);

    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    var agentCustId = await storageUtils.getUserCustIdDetails();
    var fromAccNo = await storageUtils.getAccountNumber();
    var txnType = await storageUtils.getSendPayTxnType();

    let plainText;
    if (txnType === ApiMessages.TXN_TYPE_D_P_T) {
      plainText = "{\"fromAccountNo\":\"" + fromAccNo + "\"," +
        "\"tranType\":\"" + txnType + "\"," +
        "\"reqOTP\":\"" + otp + "\"," +
        "\"userTxnAmount\":\"" + amt + "\"," +
        "\"toAccountNumber\":\"" + toAccNO + "\"," +
        "\"denominationData\":{" +
        "\"d10\":\"" + d10 + "\"," +
        "\"d20\":\"" + d20 + "\"," +
        "\"d50\":\"" + d50 + "\"," +
        "\"d100\":\"" + d100 + "\"," +
        "\"d200\":\"" + d200 + "\"," +
        "\"d500\":\"" + d500 + "\"," +
        "\"d1000\":\"" + d1000 + "\"," +
        "\"d2000\":\"" + d2000 + "\"}}";
    } else {
      plainText = "{\"fromAccountNo\":\"" + toAccNO + "\"," +
        "\"tranType\":\"" + txnType + "\"," +
        "\"reqOTP\":\"" + otp + "\"," +
        "\"userTxnAmount\":\"" + amt + "\"," +
        "\"toAccountNumber\":\"" + fromAccNo + "\"," +
        "\"denominationData\":{" +
        "\"d10\":\"" + d10 + "\"," +
        "\"d20\":\"" + d20 + "\"," +
        "\"d50\":\"" + d50 + "\"," +
        "\"d100\":\"" + d100 + "\"," +
        "\"d200\":\"" + d200 + "\"," +
        "\"d500\":\"" + d500 + "\"," +
        "\"d1000\":\"" + d1000 + "\"," +
        "\"d2000\":\"" + d2000 + "\"}}";

    }
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getCashDplWdlPinOTPVerify, payload, salt);

  }
  /// 3rd party
  async makeRequestForBankNameList() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "{}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getBankNameList, payload, salt);
  }
  async makeRequestForFetchBeneficiaryName(accNo, bCode) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "{\"accountNumber\":\"" + accNo + "\"," +
      "\"destinationInstitutionCode\":\"" + bCode + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getBeneficiaryName, payload, salt);
  }
  async makeRequestForFetchBeneficiaryName(accNo, bCode) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "{\"accountNumber\":\"" + accNo + "\"," +
      "\"destinationInstitutionCode\":\"" + bCode + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getBeneficiaryName, payload, salt);
  }
  async makeRequestForThirdPartyTxn(pin, amt, bIfsc, bBankName, bAccNo, bName) {
    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    console.log('pin:' + pin);
    console.log('amt:' + amt);
    console.log('bIfsc:' + bIfsc);
    console.log('bBankName:' + bBankName);
    console.log('bAccNo:' + bAccNo);
    console.log('bName:' + bName);

    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let custId = await storageUtils.getUserCustIdDetails();
    let accNo = await storageUtils.getAccountNumber();
    let accType = await storageUtils.getAccountType();
    let plainText = "{\"custId\":\"" + custId + "\"," +
      "\"custAccountType\":\"" + accType + "\"," +
      "\"custAccountNo\":\"" + accNo + "\"," +
      "\"custPIN\":\"" + pin + "\"," +
      "\"txnType\":\"TPT\"," +
      "\"txnAmount\":\"" + amt + "\"," +
      "\"beneficiaryBankIFSC\":\"" + bIfsc + "\"," +
      "\"beneficiaryBankName\":\"" + bBankName + "\"," +
      "\"beneficiaryBankAccountNo\":\"" + bAccNo + "\"," +
      "\"beneficiaryName\":\"" + bName + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getThirdPartyTxn, payload, salt);
  }
  /////middleware
  async makebankNameListMiddleWare() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "{}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getBankNameListMiddleware, payload, salt);
  }


  async makeRequestForFetchBeneficiaryNameMiddleWare(bAccNo, txnType, bBankCode, bInstCode) {
    console.log(bAccNo);
    console.log(txnType);
    console.log(bBankCode);
    console.log(bInstCode);

    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNo = await storageUtils.getAccountNumber();

    let plainText;
    if (txnType === ApiMessages.TXN_TYPE_T_P_A) {
      plainText = "{\"beneficiaryAccountNumber\":\"" + bAccNo + "\",\"txnType\":\"TPA\"}";
    } else {
      plainText = "{\"senderAccountNumber\":\"" + accNo + "\"," +
        "\"beneficiaryAccountNumber\":\"" + bAccNo + "\"," +
        "\"beneficiaryBankCode\":\"" + bBankCode + "\"," +
        "\"beneficiaryInstitutionCode\":\"" + bInstCode + "\"," +
        "\"txnType\":\"TPO\"}";
    }

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getBeneficiaryNameMiddleware, payload, salt);

  }
  async makeRequestForThirdPartyTxnMiddleWare(pin, amt, txnType, bAccNo, bName, bBankCode, bInstitutionCode) {


    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let custId = await storageUtils.getUserCustIdDetails();
    let accNo = await storageUtils.getAccountNumber();
    let accType = await storageUtils.getAccountType();

    // console.log(pin);
    // console.log(amt);
    // console.log(txnType);console.log(bAccNo);console.log(bName);console.log(bBankCode);console.log(bInstitutionCode);
    // console.log(custId);console.log(accNo);console.log(accType);
    let plainText;
    if (txnType === ApiMessages.TXN_TYPE_T_P_A) {
      plainText = "{\"custId\":\"" + custId + "\"," +
        "\"custAccountType\":\"" + accType + "\"," +
        "\"custAccountNo\":\"" + accNo + "\"," +
        "\"txnType\":\"" + txnType + "\"," +
        "\"txnAmount\":\"" + amt + "\"," +
        "\"beneficiaryAccountNo\":\"" + bAccNo + "\"," +
        "\"beneficiaryName\":\"" + bName + "\"," +
        "\"custPIN\":\"" + pin + "\"}";

    } else {
      plainText = "{\"custId\":\"" + custId + "\"," +
        "\"custAccountType\":\"" + accType + "\"," +
        "\"custAccountNo\":\"" + accNo + "\"," +
        "\"txnType\":\"" + txnType + "\"," +
        "\"txnAmount\":\"" + amt + "\"," +
        "\"beneficiaryBankCode\":\"" + bBankCode + "\"," +
        "\"beneficiaryAccountNo\":\"" + bAccNo + "\"," +
        "\"beneficiaryName\":\"" + bName + "\"," +
        "\"beneficiaryCurrencyCode\":\"NGN\"," +
        "\"beneficiaryInstitutionCode\":\"" + bInstitutionCode + "\"," +
        "\"custPIN\":\"" + pin + "\"}";
    }


    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getThirdPartyTxnMiddleware, payload, salt);

  }

  ///Request Dormancy
  async makeDormancyRequest(pin, reason) {
   
    pin = Number(pin.join(''));

    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    var accNo = await storageUtils.getAccountNumber();
    let custId = await storageUtils.getUserCustIdDetails();
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();

    console.log(reason);
    console.log(pin);
    console.log(accNo);
    console.log(custId);

    let plainText = "{\"strCustId\":\"" + custId + "\",\"strCustPin\":\"" + pin + "\",\"reason\":\"" + reason + "\",\"strAccountNumber\":\"" + accNo + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getReqDormancy, payload, salt);

  }

}