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
const createTwoButtonAlert = () => {
    Alert.alert('Alert Title', 'My Alert Msg', [
        {
            text: 'Cancel',
            onPress: () => console.log('Cancel Pressed'),
            style: 'cancel',
        },
        { text: 'OK', onPress: () => console.log('OK Pressed') },
    ]);

};
export class AuthenticationContoller {
    async getApikyRequest() {
        //console.log(isConnected);
        if (isConnected._j === true) {
            var deviceId = await DeviceInfo.getUniqueId();
            //console.log(deviceId);
            var countryName = "NIGERIA";
            ApiConstants.post('apiky', {
                device_Id: deviceId,
                // device_Id:'428bf2b8ff8bdc05',
                countryName: countryName
             }, 
             {
                headers: {

                'apikey': STRING.API_KEY
              }
            }
            ).then((res) => {
                // console.log(res.data);
                //console.log(res.data.iv);     
                //    console.log(res.data.pharse);
                console.log(res.data.token);
                // console.log(res.data.response.code);
                let code = res.data.response.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    storageUtils.saveIv(res.data.iv);
                    storageUtils.savePharse(res.data.pharse);
                    storageUtils.saveToken(res.data.token);


                } else {
                    console.log(code);
                    alert(code);
                }

            }).catch((err) => {
                console.log(err);
                alert(err);
            });

        } else {
            alert("Check Your Internet Connection");


        }
    }
    //// login
    async requestForLogin(userId, password) {


        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        let plainText = "{\"userId\":\"" + userId + "\",\"password\":\"" + password + "\"}";


        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 


        return downloadUtil.requestForPostMethod(ApiPathName.getLogin, payload, salt);
    };

    //forgot password
    async makeForgotPasswordRequest(emailId) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        let plainText = "{\"strEmailID\":\"" + emailId + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getForgotPassword, payload, salt);
    };

    ///Switch Account
    async makeAccountList() {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        var custId = await storageUtils.getUserCustIdDetails();

        // console.log(custId);
        let plainText = "{\"cust_id\":\"" + custId + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        return downloadUtil.requestForPostMethod(ApiPathName.getAccountList, payload, salt);
    };

    //


    //logout
    async requestForLogout() {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        var userId = await storageUtils.getUserMobile();
        console.log(userId);
        let plainText = "{\"strMobileNo\":\"" + userId + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getLogout, payload, salt);
    };

    //New user Registration///////////////////////////////////////////////////////////////

    // get list Country code
    async makeCountryCodeListRequest() {

        return downloadUtil.requestForGetMethod(ApiPathName.getCountryCode);

    }

    ////A------- user details
    async makeUserDetailRequest(fn, mn, ln, gender, dob, mobile, countryCode, email) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        console.log(fn);
        console.log(mn);
        console.log(ln);
        console.log(dob);
        console.log(gender);
        console.log(mobile);
        console.log(countryCode);
        console.log(email);
        storageUtils.saveUserMobile(mobile);
        const [year, month, day] = dob.split('/');
        let cDob = `${year}-${month}-${day}`;
        console.log(cDob);
        let plainText = "{\"strFirstName\":\"" + fn + "\"," +
            "\"strMiddleName\":\"" + mn + "\"," +
            "\"strLastName\":\"" + ln + "\"," +
            "\"strGender\":\"" + gender + "\"," +
            "\"strDOB\":\"" + cDob + "\"," +
            "\"strMobileNo\":\"" + mobile + "\"," +
            "\"strCountryCode\":\"" + countryCode + "\"," +
            "\"strEmailID\":\"" + email + "\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        //console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getVerifyMobileNumber, payload, salt);
    }

    ///B- ------ Otp
    async makeVerifyOtpRequest(mobile, otp) {

        otp = Number(otp.join(''));
        otp=String(otp).padStart(STRING.OTP_PAD, '0');
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        let plainText = "{\"strMobileNo\":\"" + mobile + "\"," +
            "\"strOtp\":\"" + otp + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getVerifyOtp, payload, salt);

    }
    ///B-2----resend otp
    async makeResendOtpRequest(mobile) {

        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        let plainText = "{\"strMobileNo\":\"" + mobile + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getReSendOtp, payload, salt);

    }


    //C ===--Address 
    //A---Country list
    async makeCountryNameListRequest() {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        let plainText = "{}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getCountryNameList, payload, salt);

    }
    //B ---state list
    async makeStateNameListRequest(countryId) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        console.log(countryId);
        let plainText = "{\"strCountryID\":\"" + countryId + "\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getStateNameList, payload, salt);

    }

    //c---city list
    async makeCityNameListRequest(stateId) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();

        let plainText = "{\"strStateID\":\"" + stateId + "\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getCityNameList, payload, salt);

    }

    ////D---save Address details
    async makeAddressInfoSaveRequest(addLine1, addLine2, addLine3, country, state, city, postalCode) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        var mobileNo = await storageUtils.getUserMobile();
        console.log(mobileNo);
        console.log(addLine1);

        console.log(addLine2);
        console.log(addLine3);
        console.log(country);
        console.log(state);
        console.log(city);
        console.log(postalCode);


        let plainText = "{\"strMobileNo\":\"" + mobileNo + "\"," +
            "\"address\":\"" + addLine1 + "\"," +
            "\"address2\":\"" + addLine2 + "\"," +
            "\"address3\":\"" + addLine3 + "\"," +
            "\"state\":\"" + state + "\"," +
            "\"title\":\"\"," +
            "\"pincode\":\"" + postalCode + "\"," +
            "\"city\":\"" + city + "\"," +
            "\"country\":\"" + country + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getAddressInfoSaveList, payload, salt);

    }

    ///E----tier 1 upload photo/// or tier 2
    async makePhotoIdUploadRequest(tierStatus, file, proofType) {

        console.log(proofType);
        var mobileNo = await storageUtils.getUserMobile();
        console.log(mobileNo);
        // console.log(tierStatus);
        console.log(file);
        let fileName = JSON.parse(file);

        //    console.log("uri:  "+fileName.uri);
        //    console.log("name"+fileName.name);
        //    console.log("type"+fileName.type);

        const formData = new FormData();
        formData.append('image', {
            uri: fileName.uri,
            name: fileName.name,
            type: fileName.type,

        });
        formData.append('mobileNo', mobileNo);
        let path;
        if (tierStatus === "tier1") {
            path = ApiPathName.getPhotoIdUpload;
        } else if (tierStatus === "tier2") {
            path = ApiPathName.getPhotoIdUploadTier2;
        } else {
            if (proofType === "poi") {
                path = ApiPathName.getIDProofUpload;
            } else {
                path = ApiPathName.getAddressProofUpload;
            }
        }



        //  let path  = tierStatus==="tier1"?ApiPathName.getPhotoIdUpload:ApiPathName.getPhotoIdUploadTier2;
        return downloadUtil.requestForPostMethodUpload(path, formData);
    }
    //G---set password

    async makeSetPasswordRequest(password) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        var mobileNO = await storageUtils.getUserMobile();
        console.log(mobileNO);

        let plainText = "{\"strMobileNo\":\"" + mobileNO + "\"," +
            "\"strPassword\":\"" + password + "\"}";

        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getSetPassword, payload, salt);

    }

    /////////////////////////////////////////////////////////////////////////////////////////////////
    // save Bvn no/ snn no

    async makeSubmitBNVNoRequest(bvnNo) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        var custId = await storageUtils.getUserCustIdDetails();


        let plainText = "{\"strCustId\":\"" + custId + "\",\"strBvnNo\":\"" + bvnNo + "\"}";
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); 

        return downloadUtil.requestForPostMethod(ApiPathName.getUpgradeTier2SetBvn, payload, salt);
    }
    ///////tier 3  proof types List

    async makeIDProofTypesRequest(proofType) {
        console.log(proofType);
        let path = proofType === "poi" ? ApiPathName.getIDProofTypes : ApiPathName.getAddressProofTypes;

        return downloadUtil.requestForGetMethod(path);
    }
    async makeSubmitIDProofInfoRequest(pType, proofType, docValue) {
        let salt = aesUtil.getSalt();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        console.log(proofType + "proofType");
        console.log(docValue + "docValue");
        var mobileNO = await storageUtils.getUserMobile();
        console.log(mobileNO);

        let plainText;
        if (pType === 'poi') {
            plainText = "{\"strMobileNo\":\"" + mobileNO + "\"," +
                "\"strIdentityProofDocumentType\":\"" + proofType + "\"," +
                "\"strIdentityProofDocumentValue\":\"" + docValue + "\"}";

        } else {

            plainText = "{\"strMobileNo\":\"" + mobileNO + "\"," +
                "\"strAddressProofDocumentType\":\"" + proofType + "\"," +
                "\"strAddressDocumentValue\":\"" + docValue + "\"}";
        }
        let payload = aesUtil.encryption(salt, iv, pharse, plainText);
        // console.log('payload: '+payload); '
        let path = pType === "poi" ? ApiPathName.getSubmitIDProofInfo : ApiPathName.getSubmitAddressProofInfo;
        return downloadUtil.requestForPostMethod(path, payload, salt);
    }










}