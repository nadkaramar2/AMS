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


var appUtil = new AppUtil();
const isConnected = appUtil.isNetworkAvailable();

var storageUtils = new StorageUtils();
var aesUtil = new AesUtils(256, 1000);
var downloadUtil = new DownloadUtil();
export class CreditOperationController {
  ///// outstanding balance
  async makeOutStandingBalanceRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();
    var accNumber = await storageUtils.getAccountNumber();


    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getOutStandingBalance, payload, salt);


  }
  async makeOutStandingBalanceBreakupRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();
    var accNumber = await storageUtils.getAccountNumber();


    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getOutStandingBalanceBreakup, payload, salt);


  }
  //////interest to be paid

  async makeOutStandingInterestRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();
    var accNumber = await storageUtils.getAccountNumber();


    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getOutStandingInterest, payload, salt);


  }
  async makeOutStandingInterestBreakupRequest() {
    let salt = aesUtil.getSalt();
    let iv = await storageUtils.getIv();
    let pharse = await storageUtils.getPharse();
    var accType = await storageUtils.getAccountType();
    var accNumber = await storageUtils.getAccountNumber();


    let plainText = "{\"strAccountNumber\":\"" + accNumber + "\",\"strAccountType\":\"" + accType + "\"}";

    let payload = aesUtil.encryption(salt, iv, pharse, plainText);
    return downloadUtil.requestForPostMethod(ApiPathName.getOutStandingInterestBreakup, payload, salt);


  }
}