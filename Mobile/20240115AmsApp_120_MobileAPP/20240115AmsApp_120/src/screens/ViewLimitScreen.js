import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import { useIsFocused } from '@react-navigation/native';

import COLORS from '../constants/colors';
import { StorageUtils } from '../utils/StorageUtils';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';


const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();
const ViewLimitScreen = ({ navigation }) => {

  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [data, setData] = useState({
    custID: '',
    accNo: '',
    accType: '',
    tierStatus: ''

  });
  const [resData, setResData] = useState({
    cumulativeBalanceLimit: '',
    availableDailyCumulativeLimit: '',
    dailyCumulativeTxnLimit: ''
  });
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    async function getInitalData() {
      setData({
        custID: await storageUtil.getUserCustIdDetails(),
        accNo: await storageUtil.getAccountNumber(),
        accType: await storageUtil.getAccountType(),
        tierStatus: await storageUtil.getTierStatus()
      });

    }
    getInitalData();

  }, []);
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeViewLimitRequestNigeria();
    }

  }, [isFocused]);

  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };

  ////////////////Api /////////////////////////////
  const makeViewLimitRequestNigeria = () => {
    setLoading(true);
    prePaidOperationController.makeViewLimitNigeriaRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setResData({
            cumulativeBalanceLimit: decrypt.cumulativeLimitlist[0].strCumulativeBalanceLimit,
            availableDailyCumulativeLimit: decrypt.cumulativeLimitlist[0].strAvailableDailyCumulativeLimit,
            dailyCumulativeTxnLimit: decrypt.cumulativeLimitlist[0].strDailyCumulativeTxnLimit
          });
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
      { text: 'OK', onPress: () => goToDashboard() },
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
          <Topbar onPress={goToDashboard} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20 }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>View Limit</Text>
            <View style={styles.mainBodyContainer}>
              <View style={styles.boxUserDeatils}>
                <View style={styles.user}>
                  <Text style={styles.userText}> Cust ID:</Text>
                  <Text style={styles.userText}> {data.custID}</Text>
                </View>
                <View style={styles.user}>
                  <Text style={styles.userText}> Account No.: </Text>
                  <Text style={styles.userText}>{data.accNo}</Text>
                </View>
                <View style={styles.user}>
                  <Text style={styles.userText}> Account Type: </Text>
                  <Text style={styles.userText}> {data.accType}</Text>
                </View>
                <View style={styles.user}>
                  <Text style={styles.userText}> Current Tier: </Text>
                  <Text style={styles.userText}>{data.tierStatus}</Text>
                </View>

              </View>

              <View style={styles.boxContainer} >
                <View >
                  <Text style={styles.text}> {'Daily Cumulative \n Transaction Limit'} </Text>
                </View>
                <View style={styles.box}>
                  <Text style={styles.text}>{resData.dailyCumulativeTxnLimit} </Text>
                </View>

              </View>
              <View style={styles.boxContainer} >
                <View >
                  <Text style={styles.text}> {'Daily Cumulative \n Available Limit'} </Text>
                </View>
                <View style={styles.box}>
                  <Text style={styles.text}>{resData.availableDailyCumulativeLimit} </Text>
                </View>

              </View>
              <View style={styles.boxContainer} >
                <View >
                  <Text style={styles.text}> {'Cumulative \n Balance Limit'} </Text>
                </View>
                <View style={styles.box}>
                  <Text style={styles.text}>{resData.cumulativeBalanceLimit} </Text>
                </View>

              </View>







            </View>

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default ViewLimitScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {

  },
  boxUserDeatils: {
    marginTop: 20,
    marginBottom: 20
  },
  user: {
    flexDirection: 'row'
  },
  userText: {
    color: COLORS.dark1,
    fontWeight: 400,
    fontSize: 14
  },
  boxContainer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    marginTop: 10,
    marginEnd: 10
  },
  box: {
    backgroundColor: COLORS.white,
    borderRadius: 15,
    padding: 10,
    alignItems: 'center',
    justifyContent: 'center',
    width: '50%'

  },

  text: {
    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 500
  }
})