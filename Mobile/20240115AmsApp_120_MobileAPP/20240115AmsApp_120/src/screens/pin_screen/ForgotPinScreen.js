import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, Alert,
  ScrollView, Keyboard, BackHandler, Image, ImageBackground
} from 'react-native'
import React, { Component, useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import Otp from '../../components/Otp';
import ForgotPasswordScreen from '../ForgotPasswordScreen'
import OptSignUpScreen from '../signup_screens/OptSignUpScreen';
import PinSetupScreen from './PinSetupScreen';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png'
import Input from '../../components/Input';
import Button from '../../components/Button';
import COLORS from '../../constants/colors';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';
import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import STRING from '../../constants/string';

const { width, height } = Dimensions.get('window');

var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);

let newPin = '', confirmNewPin = '';
var title = "Enter New PIN";
var dialogTitle;
const ForgotPinScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const [isShow, setIsShow] = useState({
    isShowEnterEmailScreen: true,
    isShowOtpScreen: false,
    isShowPinSetupScreen: false,
    isShowDialog: false
  });
  const [pin, setPin] = useState({
    passCode: ['', '', '', ''],
    otpCode: ['', '', '', '', '', '']
  });

  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const [inputs, setInputs] = useState({
    email: ''
  });
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to  screen
    navigation.goBack();
  };



  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (input === "otpCode") {

      if (pin.otpCode[0].toString() && pin.otpCode[1].toString() && pin.otpCode[2].toString() && pin.otpCode[3].toString() &&
        pin.otpCode[4].toString() && pin.otpCode[5].toString()) {
        setIsDisbleButton(false);
      } else {
        setIsDisbleButton(true);

      }

    }

    if (input === "passCode") {
      if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
        setIsDisbleButton(false);
      } else {
        setIsDisbleButton(true);

      }

    }

  };

  const handleOnchange = (text, input) => {

    setInputs(prevState => ({ ...prevState, [input]: text }));
  };

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const validate = async () => {
    Keyboard.dismiss();
    let isValid = true;

    if (!inputs.email) {
      handleError('Email is required', 'email');
      isValid = false;
    } else if (!inputs.email.match(/\S+@\S+\.\S+/)) {
      handleError('Enter valid email', 'email');
      isValid = false;
    }

    if (isValid) {
      makeForgotRequest();
      // clear();
      /* dialogTitle="OTP send to email"
      setIsShow(
        {
          
          isShowDialog:true,
          isShowOtpScreen:true,
          
          
        }
      ); */

    }

  };

  const _onPressOtpSave = () => {
    makeVerifyOtpRequest();
    /*  console.log(pin.otpCode);
    console.log(pin.otpCode[0]);
    console.log(pin.otpCode[1]);
    console.log(pin.otpCode[2]);
    console.log(pin.otpCode[3]);
    console.log(pin.otpCode[4]);
    console.log(pin.otpCode[5]);
    dialogTitle="OTP Verified"
    setIsShow(
      {
        
        isShowDialog:true,
        isShowPinSetupScreen:false,
      }
    ); */
  };


  const _onPressSave = () => {
    /* console.log(pin.passCode);
    console.log(pin.passCode[0]);
    console.log(pin.passCode[1]);
    console.log(pin.passCode[2]);
    console.log(pin.passCode[3]); */
    if (newPin === '') {
      newPin = pin.passCode;
      clear();
      title = "Confirm New PIN";
    } else {
      confirmNewPin = pin.passCode;
      console.log(newPin);
      console.log(confirmNewPin);
      if (JSON.stringify(newPin) == JSON.stringify(confirmNewPin)) {
        makeNewPinRequest();
        /* dialogTitle="Pin Verified"
        setIsShow(
          {
            isShowPinSetupScreen:true,
            isShowDialog:true
          }
        ); */
      } else {

        clear();
        title = "EnterNew PIN";
        setIsShow(
          {
            isShowPinSetupScreen: true,
            isShowDialog: true
          }
        );
        dialogTitle = "Pin Not Match"

      }

    }

  };

  const okDialog = () => {
    //  console.log(isShow.isShowPinSetupScreen);

    if (isShow.isShowPinSetupScreen) {
      goToDashboard();

    }

    if (isShow.isShowOtpScreen) {
      setIsShow(
        {
          isShowDialog: false,
          isShowOtpScreen: true
        }
      );
    } else {
      setIsShow(
        {

          isShowDialog: false,
          isShowPinSetupScreen: true
        }
      );
    }

    clear();
    title = "Enter New PIN";
    newPin = '';
    confirmNewPin = '';
    dialogTitle = '';

  };

  const clear = () => {
    setPin(prevState => ({ ...prevState, ['otpCode']: ['', '', '', '', '', ''] }));
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    setIsDisbleButton(true);
    setInputs(inputs.email = '');
  };

  //////Api/////////////
  const makeForgotRequest = () => {
    setLoading(true);
    paymentOperationController.makeForgotPINRequest(inputs.email)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alert(decrypt.message);
          dialogTitle = "OTP send to email"
          setIsShow(
            {
              isShowDialog: true,
              isShowOtpScreen: true
            }
          );

        } else {
          clear();
          alert(decrypt.message);

        }

      },
        (error) => {
          setLoading(false);
          clear();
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

  const makeVerifyOtpRequest = () => {
    setLoading(true);
    paymentOperationController.makeForgotPINOtpVerifyRequest(inputs.email, pin.otpCode)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alert(decrypt.message);
          dialogTitle = "OTP Verified"
          setIsShow(
            {

              isShowDialog: true,
              isShowPinSetupScreen: false,
            }
          );
        } else {
          alert(decrypt.message);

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
  const makeNewPinRequest = () => {
    setLoading(true);

    paymentOperationController.makeForgotNewPINRequest(newPin, confirmNewPin)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alert(decrypt.message);
          dialogTitle = decrypt.message;
          setIsShow(
            {
              isShowPinSetupScreen: true,
              isShowDialog: true
            }
          );

        } else {
          alertDialog(decrypt.message);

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

  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [
      { text: 'OK', onPress: () => goToDashboard() },
    ]);

  };

  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('../../assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToDashboard} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ paddingHorizontal: 20 }}>
            {
              isShow.isShowEnterEmailScreen && (
                <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>

                  <Image
                    source={require('../../assets/icons/email1.png')}
                    style={{ position: 'relative', height: '30%', width: '30%', alignSelf: 'center', tintColor: COLORS.dark1 }}
                  />
                  <Input
                    keyboardType="email-address"
                    onChangeText={text => handleOnchange(text, 'email')}
                    onFocus={() => handleError(null, 'email')}
                    iconName={"email-outline"}
                    label={'Email*'}
                    placeholder="Enter your register email"
                    error={errors.email}
                    maxLength={320}
                    value={inputs.email}
                  />

                  <Button title={"Submit"} onPress={validate} />
                </View>
              )
            }
            {
              isShow.isShowOtpScreen && (
                <Otp
                  label={"Enter the OTP"}
                  hint={"OTP Sent on your mentioned Email Id"}
                  NoOfPin={pin.otpCode}
                  onChange={pin => _onChange(pin, 'otpCode')}
                  onPressSave={() => _onPressOtpSave()}
                  isDisbleOnPressSave={isDisbleButton}


                />
              )
            }
            {
              isShow.isShowPinSetupScreen && (
                <Otp
                  label={title}

                  NoOfPin={pin.passCode}
                  onChange={pin => _onChange(pin, 'passCode')}
                  onPressSave={() => _onPressSave()}
                  isDisbleOnPressSave={isDisbleButton}


                />
              )
            }


          </View>
          {isShow.isShowDialog && (
            /*  <CustomAlertDialog
              showDialog={isShow}
              title={"Alert"}
              message={pin.passCode} 
              showConfirmButton={true}
              confirmText={"Ok"}
              onConfirmPressed={()=>okDialog()}
              /> */
            <ImageAlertDialog
              imageName={imageName}
              imageHeight={150}
              imageWidth={150}
              messageTitle={dialogTitle}
              //messageText={null}
              //messageText={pin.passCode}
              onPress={() => okDialog()}
            />

          )}
        </View>

        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default ForgotPinScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})