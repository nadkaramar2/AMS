import {
  BackHandler, StyleSheet, Text, View, Dimensions,
  SafeAreaView, ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Otp from 'AmsApp/src/components/Otp'
import Topbar from 'AmsApp/src/components/Topbar';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png'
import { AuthenticationContoller } from '../../controllers/AuthenticationController';

import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import STRING from '../../constants/string';

const { width, height } = Dimensions.get('window');
var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);

const OptSignUpScreen = (props, { navigation }) => {
  var mobileNo = props.route.params.name;//from UserDetailsSignUpScreen mobile no of user

  useEffect(() => {

    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [pin, setPin] = useState({
    passCode: ['', '', '', '', '', '']
  });
  const [isShow, setIsShow] = useState(false);
  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const [loading, setLoading] = useState(false);

  const goToLogin = () => {
    //go to login screen
    props.navigation.navigate('LoginScreen');
  };
  const goToCamera = () => {

    //go to CameraScreen for tier 1
    props.navigation.navigate('CameraScreen', { name: '' });
  };

  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (pin.passCode[0].toString() && pin.passCode[1].toString() &&
      pin.passCode[2].toString() && pin.passCode[3].toString() &&
      pin.passCode[4].toString() && pin.passCode[5].toString()) {
      setIsDisbleButton(false);
    } else {
      setIsDisbleButton(true);
    }
  };

  const _onPressSave = () => {
    console.log(pin.passCode);
    // console.log(pin.passCode[0]);
    // console.log(pin.passCode[1]);
    // console.log(pin.passCode[2]);
    // console.log(pin.passCode[3]);
    // console.log(pin.passCode[4]);
    // console.log(pin.passCode[5]);
    makeVerifyOtpRequest();
    //  setIsShow(true);
    clear();

  };
  const okDialog = () => {
    setIsShow(false);
    clear();
    goToCamera();

  };
  const clear = () => {
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', '', '', ''] }));
    setIsDisbleButton(true);

  };

  ////// Api////////////////////
  const makeVerifyOtpRequest = () => {

    setLoading(true);

    authenticationContoller.makeVerifyOtpRequest(mobileNo, pin.passCode)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          setIsShow(true);

        } else {

          console.log(decrypt.message);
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

  const makeResendOtpReq = () => {

    setLoading(true);

    authenticationContoller.makeResendOtpRequest(mobileNo)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          alert(decrypt.message);
        } else {
          console.log(decrypt.message);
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
      { text: 'OK', onPress: () => goToLogin() },
    ]);

  };



  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('AmsApp/src/assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToLogin} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ paddingHorizontal: 20 }}>



            <Otp
              label={"Enter your opt"}
              hint={"1st 3 digit on mobile no and 2nd 3 digit on email "}
              PressableHint={"Resend OTP"}
              onPressHint={() => { makeResendOtpReq() }}
              NoOfPin={pin.passCode}
              onChange={pin => _onChange(pin, 'passCode')}
              onPressSave={() => _onPressSave()}
              isDisbleOnPressSave={isDisbleButton}


            />
            {isShow && (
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
                messageTitle={"OTP Verified Successfully."}
                //messageText={null}
                //  messageText={pin.passCode}
                onPress={() => okDialog()}
              />

            )}

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default OptSignUpScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})