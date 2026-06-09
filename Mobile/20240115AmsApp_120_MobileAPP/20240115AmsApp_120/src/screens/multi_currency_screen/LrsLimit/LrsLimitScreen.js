import {
  StyleSheet, View, SafeAreaView, BackHandler, Text,
  ImageBackground, Alert, Dimensions, ScrollView
} from 'react-native'
import React, { useEffect, useState } from 'react'
import COLORS from '../../../constants/colors';
import Button from '../../../components/Button';

import Loader from '../../../components/Loader';
import { StyleUtils } from '../../../utils/StyleUtils';

import STRING from '../../../constants/string';
import Topbar from '../../../components/Topbar';
import DropDown from '../../../components/DropDown';
import Input from '../../../components/Input';
import { StorageUtils } from '../../../utils/StorageUtils';
import { DataTable } from 'react-native-paper';
import { useIsFocused } from "@react-navigation/native";
import { AesUtils } from '../../../utils/AesUtils';
import { DownloadUtil } from '../../../utils/DownloadUtil';
import { MultiCurrencyController } from '../../../controllers/MultiCurrencyController';
import userMessages from '../../../messages/user';
import ErrorMessage from '../../../messages/ErrorMessage';
import ApiMessages from '../../../messages/ApiMessages';


const { width, height } = Dimensions.get('window');
var multiCurrencyController = new MultiCurrencyController();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);
const LrsLimitScreen = (props, { navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [loading, setLoading] = useState(false);
  const [lrsResData, setLrsResData] = useState({});

  const goToDashboard = () => {
    //go to dashboard screen
    // props.navigation.navigate('LoadMoneySuccessful');
    props.navigation.navigate('Root');
  };
  const onPressOk = () => {

    props.navigation.navigate('MultiCurrencyDashboard');
  };

  const onPressLoadMoney = () => {

    props.navigation.navigate('LoadMoneyScreen');
  };



  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goToDashboard() },
    ]);

  };
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
        ///Api
        makeRequestforLrsLimit();
    }

  }, [isFocused]);
  const makeRequestforLrsLimit = () => {
    setLoading(true);
    multiCurrencyController.makeMultiCurrencyLrsLimtRequest()
        .then(async (response) => {
            setLoading(false);


            let iv = await storageUtil.getIv();
            let pharse = await storageUtil.getPharse();
            const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
            console.log(decrypt);
            let code = decrypt.code;
            if (ApiMessages.SUCCESS_CODE === code) {

                ///Add Sucess
                setLrsResData(decrypt.lrsView);
                                console.log(decrypt.lrsView.channelLrsDetails);


            } else {
                console.log(decrypt);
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
  const lrsData = {
    "finicilaYear": "23-24",
    "currentDate": "2023-09-02",
    "isChannel": true,
    "listofObject": "isChannel" ? [
      {
        "channelName": "UPI",
        "lrsAssignedLimit": "3000",
        "lrsLimitConsumed": "200",
        "tcsApplied": "0",
        "totalAmountLoaded": "200"
      },
      {
        "channelName": "NB",
        "lrsAssignedLimit": "3000",
        "lrsLimitConsumed": "200",
        "tcsApplied": "0",
        "totalAmountLoaded": "200"
      }
    ] : null,


    "lrsAssignedLimit": "3000",
    "lrsLimitConsumed": "200",
    "tcsApplied": "0",
    "totalAmountLoaded": "200"

  };

  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('../../../assets/images/brv.png')}
        style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar
            visible={false}
            onPress={goToDashboard}
          />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 0, marginEnd: 10, flex: 1 }}>
            <Text style={{ marginTop: 20, fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>LRS Limit</Text>
            <View style={styles.mainBodyContainer}>
              <ScrollView>
                <>
                  <View style={styles.box}>
                    <View style={styles.labelBox}><Text style={styles.text}>Financial Year</Text></View>
                    <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.financialYear}</Text></View>

                  </View>
                  <View style={styles.box}>
                    <View style={styles.labelBox}><Text style={styles.text}>Current Date</Text></View>
                    <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.currentDate}</Text></View>

                  </View>
                  {
                    ///  lrsData  isChannel  is true then show data  multiple Lrs assign limit otherwise single Lrs assign limit 
                    lrsResData.channelConfigured ?


                      <>


                        <DataTable style={{ marginTop: 20 }}>
                          <DataTable.Header>
                            <DataTable.Title style={{ flex: .7, backgroundColor: COLORS.darkLight, borderWidth: 1, justifyContent: 'center' }} numberOfLines={4}><Text style={styles.text}>Channel Type</Text></DataTable.Title>
                            <DataTable.Title style={{ flex: 1, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>LRS Assigned Limit</Text></DataTable.Title>

                            <DataTable.Title style={{ flex: 1, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>LRS Limit Consumed</Text></DataTable.Title>
                            <DataTable.Title style={{ flex: 1, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>TCS Applied Till Date</Text></DataTable.Title>
                            <DataTable.Title style={{ flex: 1, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={5}><Text style={styles.text}>Total Amount Loaded Till Date</Text></DataTable.Title>
                          </DataTable.Header>
                          <ScrollView>
                            <>
                              {
                               lrsResData.channelLrsDetails.map((data,index) => {
                                  return (
                                    <>
                                      <DataTable.Row key={index}>
                                        <DataTable.Cell style={{flex:.7, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-start' }}><Text style={[styles.textTableHeader]}>{'\t'}{data.channel}</Text></DataTable.Cell>
                                        <DataTable.Cell style={{ borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }} ><Text style={styles.textTableHeader}>{data.lrsLimit+' '}</Text></DataTable.Cell>
                                        <DataTable.Cell style={{ borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }} ><Text style={styles.textTableHeader}>{data.lrsConsumed+' '}</Text></DataTable.Cell>

                                        <DataTable.Cell style={{ borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}><Text style={styles.textTableHeader}>{data.tcsApplied+' '}</Text></DataTable.Cell>
                                        <DataTable.Cell style={{ 
                                          borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, borderEndWidth: 1, 
                                          justifyContent: 'flex-end'
                                           }}><Text style={styles.textTableHeader}>{data.totalLoaded+' '}</Text></DataTable.Cell>
                                      </DataTable.Row>


                                    </>
                                  )
                                })
                              }
                            </>
                          </ScrollView>


                        </DataTable>
                      </>
                      :
                      <>
                        {/****single Lrs assign limit */}
                        <View style={styles.box}>
                          <View style={styles.labelBox}><Text style={styles.text}>LRS Assigned Limit</Text></View>
                          <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.lrsAssigendLimit}</Text></View>
                        </View>
                        <View style={styles.box}>
                          <View style={styles.labelBox}><Text style={styles.text}>LRS Limit </Text><Text style={styles.text}>Consumed</Text></View>
                          <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.lrsLimitConsumed}</Text></View>

                        </View>
                        <View style={styles.box}>
                          <View style={styles.labelBox}><Text style={styles.text}>TCS Applied Till</Text><Text style={styles.text}> Date</Text></View>
                          <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.tcsApplied}</Text></View>

                        </View>

                        <View style={styles.box}>
                          <View style={styles.labelBox}><Text style={styles.text}>Total Amount</Text><Text style={styles.text}>Loaded Till Date</Text></View>
                          <View style={styles.valueBox}><Text style={styles.text}>{lrsResData.totalAmountLoaded}</Text></View>

                        </View>
                      </>

                  }




                </>

              </ScrollView>




            </View>
            <View style={{
              flexDirection: 'row',
              justifyContent: 'space-between',
              marginHorizontal: 20
            }}
            >
              <View style={{ width: '40%' }}>
                <Button title={"Load Money"} onPress={() => { onPressLoadMoney() }} />
              </View>
              <View style={{ width: '40%' }}>
                <Button title={"Ok"} onPress={() => { onPressOk() }} />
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

export default LrsLimitScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    flex: 1,
    marginTop: 10,
    //  marginHorizontal: 10

  },
  box: {
    marginTop: 10, flexDirection: 'row', justifyContent: 'space-between', marginHorizontal: 15
  },
  labelBox: {
    borderColor: COLORS.dark1, borderWidth: 1, borderRadius: 10, backgroundColor: COLORS.darkLight, padding: 10, width: '50%', alignItems: 'center'
  },
  valueBox: {
    borderColor: COLORS.dark1, borderWidth: 1, borderRadius: 10, backgroundColor: COLORS.white, padding: 10, width: '40%', alignItems: 'flex-end'
  },
  text: {
    color: COLORS.dark1,
    fontWeight: '600'
  },
  textTableHeader: {
    color: COLORS.black,
    fontWeight: '500',


  }
})