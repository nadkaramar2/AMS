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

export class PrePaidOperationController {
  async makeAccountTypeListRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    // console.log('payload: '+payload); 

    return downloadUtil.requestForPostMethod(ApiPathName.getAccountType, payload, salt);

  }
  async makeLinkAccountWithCustId(accountType) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    console.log(custId);

    console.log(accountType);

    let plainText = "{\"strAccountType\":\"" + accountType + "\",\"strCustId\":\"" + custId + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    // console.log('payload: '+payload); 

    return downloadUtil.requestForPostMethod(ApiPathName.getAccountTypeLinkWithCustId, payload, salt);

  }

  ///////// main balance
  async makeAccountBalanceViewRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    console.log(accNumber);
    console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountBalanceView, payload, salt);

  }
  ////link cards
  async makeAccountLinkedCardRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountLinkCardList, payload, salt);

  }
  ////link cards show clear card
  async makeAccountLinkedClearCardRequest(tokenCard, pin) {

    pin = Number(pin.join(''));
    pin=String(pin).padStart(STRING.PIN_PAD, '0');
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var custId = await storageUtils.getUserCustIdDetails();
    let plainText = "{\"strTokenCard\":\"" + tokenCard + "\",\"strCustId\":\"" + custId + "\",\"strPIN\":\"" + pin + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountLinkClearCard, payload, salt);

  }

  ///last five txn
  async makeAccountTxnLastFiveRecordRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountTxnLastFiveRecord, payload, salt);

  }
  //txn by date 
  async makeAccountTxnListRequest(startDate, endDate) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\"," +
      "\"strAccountType\":\"" + accType + "\"," +
      "\"fromDate\":\"" + startDate + "\"," +
      "\"toDate\":\"" + endDate + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountTxnList, payload, salt);

  }
  ///txn account statement last five
  async makeAccountStatementLastFiveRecordRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountStatementLastFiveRecord, payload, salt);


  }
  // acc statemant by date 
  async makeAccountStatementRequest(startDate, endDate) {
    console.log(startDate);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountType\":\"" + accType + "\"," +
      "\"strAccountNumber\":\"" + accNumber + "\"," +
      "\"fromDate\":\"" + startDate + "\"," +
      "\"toDate\":\"" + endDate + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountStatement, payload, salt);

  }

  //walllet data Api
  async makeWalletBalanceListRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getWalletBalanceList, payload, salt);
  }
  ///update wallet Distribution percentage
  async makeUpdateWalletPercentageRequest(accWalletNO, updatePer) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    console.log(accWalletNO);
    console.log(updatePer);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\",\"strWalletAccountNumber\":\"" + accWalletNO + "\",\"strPercentage\":\"" + updatePer + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getUpdateWalletPercentage, payload, salt);
  }
  /////////Account Info

  async makeAccountInfoRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    //console.log(accNumber);
    // console.log(accType);
    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getAccountInfo, payload, salt);

  }
  ////view Limit Nigeria 
  async makeViewLimitNigeriaRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();
    var accType = await storageUtils.getAccountType();
    var custId = await storageUtils.getUserCustIdDetails();
    var tierStatus = await storageUtils.getTierStatus();

    let plainText = "{\"strAccountType\":\"" + accType + "\"," +
      "\"strAccountNo\":\"" + accNumber + "\"," +
      "\"strCustId\":\"" + custId + "\"," +
      "\"strTierType\":\"" + tierStatus + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getViewLimitNigeria, payload, salt);
  }
  ////change Password
  async makeChangePasswordRequest(oldPassword, newPassword) {
    console.log(oldPassword);
    console.log(newPassword);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var mobile = await storageUtils.getUserMobile();

    let plainText = "{\"strMobileNo\":\"" + mobile + "\",\"strOldPassword\":\"" + oldPassword + "\",\"strNewPassword\":\"" + newPassword + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getChangePassword, payload, salt);

  }

  ////compalint type List
  async makeComplaintTypeRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();


    let plainText = "{\"strAccountType\":\"" + accType + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getComplaintType, payload, salt);

  }

  /// raise complaint 
  async makeComplaintRaiseRequest(complaintType, cmpDescription) {
    console.log(complaintType + "\n" + cmpDescription);
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();
    var accNumber = await storageUtils.getAccountNumber();

    let plainText = "{\"strAccountType\":\"" + accType + "\",\"strAccountNo\":\"" + accNumber + "\",\"strComplaintType\":\"" + complaintType + "\",\"strComplaintDescription\":\"" + cmpDescription + "\"}";


    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getRaiseComplaint, payload, salt);

  }

  ///complaint Id List
  async makeComplaintViewIDRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accNumber = await storageUtils.getAccountNumber();


    let plainText = "{\"strAccountNo\":\"" + accNumber + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getViewComplaintIdList, payload, salt);


  }
  //view complaint 
  async makeComplaintViewRequest(cmpID) {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    let plainText = "{\"strComplaintId\":\"" + cmpID + "\"}";
    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getViewComplaint, payload, salt);

  }
  


}