

import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert, TouchableOpacity
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import SeekBar from '../components/SeekBar';
import Button from '../components/Button';
import Loader from '../components/Loader';
import { StyleUtils } from '../utils/StyleUtils';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import { AesUtils } from '../utils/AesUtils';
import { useIsFocused } from '@react-navigation/native';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StorageUtils } from '../utils/StorageUtils';
import ApiMessages from '../messages/ApiMessages';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();

var aes = new AesUtils(256, 1000);

const UpdateViewLimitScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  const [resData, setResData] = useState({
    cumulativeBalanceLimit: '',
    availableDailyCumulativeLimit: '',
    dailyCumulativeTxnLimit: '',
    maxAssignDailyCumulativeLimit: ''

  });
  const [values, setValues] = useState({
    dcTxnLimit: '',
    dcAvaLimit: '',
    cBalLimit: ''

  });
  const handleOnchange = (text, input) => {
    setValues(prevState => ({ ...prevState, [input]: text }));
  };
  const resetLimit = () => {
    makeViewLimitRequestNigeria();
  };
  const submitLimit = () => {
    console.log(values.dcTxnLimit);
  };



  /////////////////////////Api/////////////////////////////////

  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      Alert.alert(STRING.ALERT, 'Coming Soon', [

        { text: 'OK', onPress: () => goToDashboard() },
      ])

      // makeViewLimitRequestNigeria();
    }

  }, [isFocused]);

  const makeViewLimitRequestNigeria = () => {
    setLoading(true);
    prePaidOperationController.makeViewLimitNigeriaRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setResData({
            cumulativeBalanceLimit: decrypt.cumulativeLimitlist[0].strCumulativeBalanceLimit,
            availableDailyCumulativeLimit: decrypt.cumulativeLimitlist[0].strAvailableDailyCumulativeLimit,
            dailyCumulativeTxnLimit: decrypt.cumulativeLimitlist[0].strDailyCumulativeTxnLimit,
            maxAssignDailyCumulativeLimit: decrypt.cumulativeLimitlist[0].strMaxAssignDailyCumulativeLimit
          });
          setValues(prevState => ({ ...prevState, ['dcTxnLimit']: decrypt.cumulativeLimitlist[0].strAvailableDailyCumulativeLimit }));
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
          {/* <View style={{padding:20}}>
                <Text style={{fontSize:22,alignSelf:'center',justifyContent:'center',
                  color:COLORS.dark1,fontWeight:700}}
                > Update View Limit
                </Text>
                <View style={styles.mainBodyContainer}>
                  
                  
                  <View style={styles.boxContainer} >
                    <View >
                      <Text style={styles.text}> {'Daily Cumulative \n Transaction Limit'} </Text>
                    </View>
                    <View style={styles.box}>
                      <Text style={styles.text}>{values.dcTxnLimit} </Text>
                    </View>

                  </View>
                  <View style={{width:"100%"}}>
                      <SeekBar
                        minSeekValue={values.dcTxnLimit}
                        maxSeekValue={resData.maxAssignDailyCumulativeLimit}
                        onSeekChange={seekValue=>handleOnchange(seekValue, 'dcTxnLimit')}
                      
                      />
                  </View>
                  
                 
                   
                 
                  
                  

                </View>
                
                
            </View> 
             <View style={{height:"10%",flexDirection:'row',justifyContent:'space-between',padding:20}}>
                <View style={{width:'40%'}}><Button title={'Reset'} onPress={()=>resetLimit()}/></View>
                <View style={{width:'40%'}}><Button title={'Submit'} onPress={()=>submitLimit()} /></View>
                            
            </View> */}




        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default UpdateViewLimitScreen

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
  },
  buttonContainer: {

    flex: 1,
    flexDirection: 'row',

    width: '100%',
    alignItems: 'center',
    justifyContent: 'space-around'
  }
})