import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, Keyboard, Alert,
  ScrollView, ImageBackground, KeyboardAvoidingView,
  Image, BackHandler
} from 'react-native'
import React, { Component, useState, useEffect } from 'react'
import Topbar from '../components/Topbar';
import Input from '../components/Input';
import Button from '../components/Button';
import COLORS from '../constants/colors';
import ImageAlertDialog from '../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/message.png'
import { AuthenticationContoller } from '../controllers/AuthenticationController';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');

var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);

const ForgotPasswordScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [inputs, setInputs] = useState({
    email: ''
  });
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(false);
  const [isShow, setIsShow] = useState(false);

  const goToLogin = () => {
    //go to login screen
    navigation.navigate('LoginScreen');
  };

  const handleOnchange = (text, input) => {
    setInputs(prevState => ({ ...prevState, [input]: text }));
  };

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {

    setInputs(inputs.email = '');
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
      clearInputs();
      // setIsShow(true);

    }

  };
  const okDialog = () => {
    setIsShow(false);
    clearInputs();
    goToLogin();

  };
  ///////Api///////////////////////

  const makeForgotRequest = () => {
    setLoading(true);
    authenticationContoller.makeForgotPasswordRequest(inputs.email)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          alertDialog(decrypt.message);

        } else {
          console.log(decrypt.message);
          alertDialog(decrypt.message);
          // clearInputs();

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
        source={require('../assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToLogin} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>

            <Image
              source={require('../assets/icons/email1.png')}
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
              messageTitle={"Send Mail Successfully."}
              messageText={null}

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

export default ForgotPasswordScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})