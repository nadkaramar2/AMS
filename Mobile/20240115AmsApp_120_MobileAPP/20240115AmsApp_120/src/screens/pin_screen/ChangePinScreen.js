import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler, Alert,
  ScrollView, ImageBackground
} from 'react-native'
import React, { Component, useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import Otp from '../../components/Otp';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png'
import imageNameError from 'AmsApp/src/assets/icons/cross.png'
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
let newPin = '', confirmNewPin = '', oldPin = '';
var title = "Enter Old PIN";
var dialogTitle;
const ChangePinScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [pin, setPin] = useState({
    passCode: ['', '', '', '']
  });
  const [isShow, setIsShow] = useState(false);
  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const [dialogImg, setDialogImg] = useState();
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to  screen
    navigation.goBack();
  };


  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (pin.passCode[0].toString() && pin.passCode[1].toString()
      && pin.passCode[2].toString() && pin.passCode[3].toString()) {
      setIsDisbleButton(false);
    } else {
      setIsDisbleButton(true);
    }

  };

  const _onPressSave = () => {
    /* console.log(pin.passCode);
    console.log(pin.passCode[0]);
    console.log(pin.passCode[1]);
    console.log(pin.passCode[2]);
    console.log(pin.passCode[3]); */
    if (oldPin === '') {
      oldPin = pin.passCode;
      clear();
      title = "Enter New PIN";
    } else {
      if (newPin === '') {
        newPin = pin.passCode;
        clear();
        title = "Confirm New PIN";
      } else {
        confirmNewPin = pin.passCode;
        console.log(newPin);
        console.log(confirmNewPin);
        if (JSON.stringify(newPin) == JSON.stringify(confirmNewPin)) {
          //dialogTitle="Pin Verified"
          //  setIsShow(true);
          makeChangedPinRequest();
        } else {
          clear();
          title = "Enter New PIN";
          setIsShow(true);
          dialogTitle = "New & Confirm Pin Not Match"
          setDialogImg(imageNameError);

        }

      }

    }

  };

  const okDialog = () => {
    setIsShow(false);
    clear();
    title = "Enter Old PIN";
    newPin = '';
    confirmNewPin = '';
    oldPin = '';
    dialogTitle = '';
    setDialogImg();
    goToDashboard();

  };
  const clear = () => {
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    setIsDisbleButton(true);
  };

  //////////////////////Api///////////////////////
  const makeChangedPinRequest = () => {
    setLoading(true);

    paymentOperationController.makeChangePINRequest(oldPin, newPin, confirmNewPin)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          //alert(decrypt.message);
          // setIsShow(true);
          dialogTitle = decrypt.message;
          setDialogImg(imageName);
          setIsShow(true);

        } else {
          console.log(decrypt);
          dialogTitle = decrypt.message;
          setDialogImg(imageNameError);
          setIsShow(true);
          //alert(decrypt.message);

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
          <View style={{ padding: 0 }}>

            <Otp
              label={title}

              NoOfPin={pin.passCode}
              onChange={pin => _onChange(pin, 'passCode')}
              onPressSave={() => _onPressSave()}
              isDisbleOnPressSave={isDisbleButton}


            />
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
              imageName={dialogImg}
              imageHeight={150}
              imageWidth={150}
              messageTitle={dialogTitle}
              //messageText={null}
              // messageText={pin.passCode}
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

export default ChangePinScreen


const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})
