import { StyleSheet, Text, View, Pressable, Image, Alert } from 'react-native'
import React, { useState, useEffect } from 'react'
import COLORS from '../../constants/colors'

//show hide eye img
import showBalanceIcon from 'AmsApp/src/assets/icons/currency-rupee.png'
import hideBalanceIcon from 'AmsApp/src/assets/icons/eye-hide.png'
import { StorageUtils } from '../../utils/StorageUtils'
import { AuthenticationContoller } from '../../controllers/AuthenticationController'
import { PrePaidOperationController } from '../../controllers/PrePaidOperationController'

import ApiMessages from '../../messages/ApiMessages'
import Loader from '../Loader'
import userMessages from '../../messages/user'
import ErrorMessage from '../../messages/ErrorMessage'
import { AesUtils } from '../../utils/AesUtils'
import STRING from '../../constants/string'


var storageUtils = new StorageUtils();
var prePaidOperationController = new PrePaidOperationController();
var authenticationContoller = new AuthenticationContoller();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);
var accNo;
const CardAccountDetails = () => {

  const [loading, setLoading] = useState(false);
  const [accNum, setAccNum] = useState();
  useEffect(() => {
    async function getIntialData() {
      getData();
    }
    getIntialData();
  }, []);

  const getData = async () => {

    accNo = await storageUtils.getAccountNumber();

    setAccNum(accNo);

  };
  const goToLoginScreen = () => {
    //go to login screen
    navigation.navigate("LoginScreen");
  };
  const [textTitle, setTextTitle] = useState('View Balance');
  const checkBalance = () => {
    makeViewMainBalance();
    // setTextTitle("2000");
    // setTimeout(() => {
    //   setTextTitle("View Balance");
    // }, 5000);


  };

  // make request Api for balance
  const makeViewMainBalance = () => {
    setLoading(true);
    prePaidOperationController.makeAccountBalanceViewRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          var accBal = decrypt.accountBalanceView[0].strClosingBalance;
          storageUtils.saveAccountMainBalance(accBal);
          setTextTitle(accBal);
          setTimeout(() => {
            setTextTitle("View Balance");
          }, 5000);

        } else {
          console.log(decrypt);
          //clearInputs();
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
  const makeLogoutRequest = () => {
    setLoading(true);
    authenticationContoller.requestForLogout()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log("decrypt:" + decrypt);
        storageUtil.ClearAll()
        goToLoginScreen();

      },
        (error) => {
          setLoading(false);
          console.log(error);
          // alert(error);
          alertDialogErrorHandle(error);

        });

  };
  const alertDialog = (message) => {
    Alert.alert('Alert', message, [

      { text: 'OK', onPress: () => goToLoginScreen() },
    ]);

  };
  const alertDialogErrorHandle = (message) => {
    Alert.alert('Alert', message.toString(), [

      { text: 'OK', onPress: () => navigation.navigate("LoginScreen") },
    ]);

  };

  return (
    <View style={styles.cardContainer}>
      <Loader visible={loading} />

      <View style={{ flexDirection: 'row', margin: 0 }}>
        <Pressable style={{ flexDirection: 'row' }} onPress={checkBalance}>
          <Image source={textTitle === "View Balance" ? hideBalanceIcon : showBalanceIcon} style={{ tintColor: COLORS.white, marginEnd: 10, width: 30, height: 30, position: 'relative', alignSelf: 'flex-end', }} />
          <Text style={{ color: COLORS.white, fontSize: 20 }}>{textTitle}</Text>
          {/* <Image source={require('../../assets/icons/reload.png')} style={{tintColor:COLORS.white,marginStart:10,width:24,height:24,position:'relative',alignSelf:'flex-end',}}/> */}

        </Pressable>
      </View>
      <View style={{ flexDirection: 'row', alignItems: 'center' }}>
        <Text style={{ color: COLORS.white }}>Account No. : </Text>
        <Text style={{ fontSize: 16, fontWeight: 400, color: COLORS.white }}>{accNum}</Text>

      </View>

    </View>
  )
}

export default CardAccountDetails

const styles = StyleSheet.create({
  cardContainer: {
    marginEnd: 10,

    backgroundColor: COLORS.dark1,
    borderRadius: 15,
    padding: 20
  }
})