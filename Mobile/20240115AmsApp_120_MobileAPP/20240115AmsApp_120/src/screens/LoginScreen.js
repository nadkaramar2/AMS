import {
  SafeAreaView, StyleSheet, Text, View, ImageBackground,
  KeyboardAvoidingView, ScrollView, Alert,
  BackHandler, Dimensions, Keyboard
} from 'react-native';
import React, { useState, useEffect } from 'react'
import COLORS from '../constants/colors';
import Input from '../components/Input';
import Button from '../components/Button';
import Loader from '../components/Loader';
import DeviceInfo from 'react-native-device-info';
import { AuthenticationContoller } from '../controllers/AuthenticationController';

//RELOAD screen
import { useIsFocused } from "@react-navigation/native";
//for Api using reducer
//redux
import { useDispatch, useSelector } from 'react-redux';
//Action 
import { Apiky as ApikyAction } from '../reducers'
import AsyncStorage from '@react-native-async-storage/async-storage';
import ApiPathName from '../constants/ApiPathName';
import { DownloadUtil } from '../utils/DownloadUtil';
import ApiMessages from '../messages/ApiMessages';
import { StorageUtils } from '../utils/StorageUtils';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';



const { width, height } = Dimensions.get('window');


var authenticationContoller = new AuthenticationContoller();
var downloadUtil = new DownloadUtil();
var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();

const LoginScreen = ({ navigation }) => {


  const [inputs, setInputs] = useState({
    userId: '',
    password: ''
  });
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(false);
  const [deviceId, setDeviceId] = useState();
  const goToDashboardScreen = () => {
    //go to login screen
    navigation.navigate('Root');
  };

  const handleOnchange = (text, input) => {
    if (input === 'userId') {

      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));

    } else {
      setInputs(prevState => ({ ...prevState, [input]: text }));
    }


  };

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setInputs(inputs.userId = '');
    setInputs(inputs.password = '');
  };
  const validate = async () => {
    Keyboard.dismiss();
    let isValid = true;
    if (!inputs.userId) {
      handleError('User Id is required', 'userId');
      isValid = false;
    }/* else if(inputs.userId.length<10){
      handleError('enter valid user id.', 'userId');
      isValid=false;
    } */
    if (!inputs.password) {
      handleError('Password is required', 'password');
      isValid = false;
    } else if (inputs.password.length < 8) {
      handleError('Enter valid password', 'password');
      isValid = false;
    }

    if (isValid) {
      //clearInputs();
      // getdeviceId();
      // goToDashboardScreen();
      // testEncypt(); 
      makeLoginRequest();
      clearInputs();
    }



  };
  const getdeviceId = () => {
    var uniqueId = DeviceInfo.getUniqueId()._j;
    setDeviceId(uniqueId);
    console.log(deviceId);

  };
  const getApiky = () => {
    storageUtil.ClearAll();
    authenticationContoller.getApikyRequest();

  };
  const makeLoginRequest = () => {

    setLoading(true);

    authenticationContoller.requestForLogin(inputs.userId, inputs.password)
      .then(async (response) => {
        setLoading(false);
        // console.log(response);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
         console.log(decrypt);

        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          console.log(decrypt);
          storageUtil.saveUserMobile(decrypt.userId);
          storageUtil.saveUserCustIdDetails(decrypt.cust_id);
          storageUtil.saveTierStatus(decrypt.activeTier);
          if (decrypt.isAccountLinkedWithCustId === "N") {
            navigation.navigate("AddAccountScreen");

          } else {
            if (decrypt.accountNoList.length == 1) {
              storageUtil.saveUserDetail(decrypt.accountHolderName);
              // decrypt.accountNoList;//JSON.parse(decrypt.accountNoList);
              // console.log( decrypt.accountNoList[0].accountCategoryType);
              storageUtil.saveAccountNumber(decrypt.accountNoList[0].strAccountNumber);
              storageUtil.saveAccountType(decrypt.accountNoList[0].strAccountType);
              storageUtil.saveAccountCategoryType(decrypt.accountNoList[0].accountCategoryType);
              storageUtil.saveAccountMainBalance(decrypt.accountNoList[0].availableBalance);
              storageUtil.saveAccountUserQr(decrypt.accountNoList[0].qrCodeImageUrl);
              storageUtil.saveMultiCurrencySupportStatus(decrypt.accountNoList[0].isMultiCurrencySupport);
              storageUtil.saveAccountTypeDescription(decrypt.accountNoList[0].description);
              storageUtil.saveIsOneAccount(ApiMessages.ONLY_ONE_ACCOUNT);


              goToDashboardScreen();
            } else {
              storageUtil.saveIsOneAccount(ApiMessages.MORE_THAN_ONE_ACCOUNT);
              navigation.navigate("SwitchAccountScreen");

            }
          }

        } else {
          console.log(decrypt);
          clearInputs();
          alert(decrypt.message);
          getApiky();

        }

      },
        (error) => {
          setLoading(false);
          let err = error.toString();
          console.log(err);
          // alert(error);
          if (err === ErrorMessage.ERROR_401) {

            Alert.alert(STRING.ALERT, userMessages.SESSION_EXPIRED, [

              { text: 'OK', onPress: () => { navigation.navigate("LoginScreen") } },
            ]);
          } else {
            alertDialog(err);

          }

        });

  };
  const goToLoginScreen = () => {
    navigation.navigate("LoginScreen");
  };
  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goToLoginScreen() },
    ]);

  };
  const testEncypt = () => {


    let payload = aes.encryption("{\"strMerchantCustId\":\"23000001084\",\"strMerchantAccountNo\":\"99900000000001\",\"strMerchantAccountType\":\"MER\",\"strDateOfTransaction\":\"\",\"strTransactionId\":\"230960000009\"}");
    console.log('payload: ' + payload);

  };
  const isFocused = useIsFocused();

  useEffect(() => {
    //  getdeviceId();

    // testEncypt();

    //requestApiForApiky();
    if (isFocused) {
      getApiky();
    }

  }, [isFocused]);


  //// api start

  const dispatch = useDispatch();
  const resApiky = useSelector((state) => state.apiky);
  const requestApiForApiky = async () => {
    try {
      setLoading(resApiky.isLoading);
      dispatch(ApikyAction("428bf2b8ff8bdc05", "NIGERIA"))
      // console.log(auth);// on click check is work
      //or
      /*  const resData=  await AsyncStorage.getItem('apiky');
       console.log(resData); */
    } catch (err) {
      alert(err);
      setLoading(false);
    }

    ///////

    const requestApiForLogin = async () => {


    };

  };

  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <KeyboardAvoidingView>
        <ScrollView automaticallyAdjustKeyboardInsets={true}>
          <View style={{ paddingTop: 50, paddingHorizontal: 20, backgroundColor: COLORS.light1, height: height }}>
            <ImageBackground source={require('../assets/images/app_logo.png')} style={{ width: 200, height: 100, position: 'relative', alignSelf: 'center' }} />
            <Text style={{ color: COLORS.dark1, fontSize: 40, fontWeight: '700' }}>
              Log In
            </Text>
            <Text style={{ color: COLORS.grey, fontSize: 18, marginVertical: 10 }}>
              Enter Your Details To Login
            </Text>

            <View style={{ marginVertical: 0 }}>
              <Input
                keyboardType="numeric"
                onChangeText={text => handleOnchange(text, 'userId')}
                onFocus={() => handleError(null, 'userId')}
                iconName={"account-outline"}
                label={"User Id* "}
                placeholder="Enter your user id is your mobile no."
                error={errors.userId}
                maxLength={10}
                value={inputs.userId}


              />
              <Input
                onChangeText={text => handleOnchange(text, 'password')}
                onFocus={() => handleError(null, 'password')}
                iconName={"lock-outline"}
                label={"Password*"}
                placeholder="Enter your password"
                error={errors.password}
                password={true}
                maxLength={20}
                value={inputs.password}
              />
              <Text
                onPress={() => navigation.navigate('ForgotPasswordScreen')}
                style={{ marginVertical: 0, textAlign: 'right', color: COLORS.dark1, fontWeight: '700' }}>
                Forgot Password
              </Text>

              <Button title={"Log In"} onPress={validate} />
              <View style={{ flexDirection: 'row', alignItems: 'center', justifyContent: 'center' }}>
                <Text style={{ color: COLORS.black }}>
                  Don't have account ?
                </Text>
                <Text
                  onPress={() => navigation.navigate('RegistrationScreen')}
                  // onPress={() => {navigation.navigate('CameraScreen',{name:''})}}

                  style={{ marginHorizontal: 5, color: COLORS.dark1, fontWeight: '700' }}
                >
                  Register
                </Text>

              </View>



            </View>





          </View>
        </ScrollView>
      </KeyboardAvoidingView>
    </SafeAreaView>
  )
}

export default LoginScreen

const styles = StyleSheet.create({

})