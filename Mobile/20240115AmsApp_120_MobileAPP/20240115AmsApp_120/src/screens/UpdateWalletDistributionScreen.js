
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, Image, BackHandler,
  ScrollView, ImageBackground, TouchableOpacity, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import { DataTable, TextInput } from 'react-native-paper';
import COLORS from '../constants/colors';
import { Input } from 'native-base';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import { useIsFocused } from '@react-navigation/native';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);

var walletAccNo, walletPercent;
const UpdateWalletDistributionScreen = ({ navigation }) => {

  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToDashboard = () => {
    //go to screen
    navigation.goBack();
  };
  const [updatePercent, setUpdatePercent] = useState();
  const [showEditDialog, setShowEditDialog] = useState(false);
  const [accWalletListArr, setAccWalletListArr] = useState([]);
  const [loading, setLoading] = useState(false);

  const handleOnchange = (text) => {
    let p = text.replace(/[^0-9.]/g, '');
    p <= 100 ? setUpdatePercent(p) : null;

  };
  var walletList = [

    {
      accNo: '1234567891234567',
      percentage: '26'

    },
    {
      accNo: '1230000000000007',
      percentage: '18'

    },
    {
      accNo: '1230000000000005',
      percentage: '56'

    }
  ];
  const editDialog = (accNo, percentage) => {
    walletAccNo = accNo;
    walletPercent = percentage;
    setShowEditDialog(true);

  };
  const saveEditDialog = () => {
    //console.log("accNO"+walletAccNo);
    // console.log("updatePer"+updatePercent);
    setShowEditDialog(false);
    setUpdatePercent();
    makeUpdateWalletPercentage();

  };
  const cancelEditDialog = () => {
    console.log("accNO" + walletAccNo);
    console.log("updatePer" + updatePercent);
    setShowEditDialog(false);
    setUpdatePercent();

  };
  //////////////////////Api/////////////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeWalletBalanceList();
    }

  }, [isFocused]);

  /// wallet  list Api
  const makeWalletBalanceList = () => {
    setLoading(true);
    prePaidOperationController.makeWalletBalanceListRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          console.log(decrypt.totalWalletBalance);
          setAccWalletListArr(decrypt.walletBalance);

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
  // update wallet
  const makeUpdateWalletPercentage = () => {
    setLoading(true);
    prePaidOperationController.makeUpdateWalletPercentageRequest(walletAccNo, updatePercent)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          makeWalletBalanceList();
          alert(decrypt.message);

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
          <View style={{ padding: 20, marginEnd: 10 }}>
            <View
              style={{
                paddingVertical: 20, marginEnd: 10, marginVertical: 10, borderRadius: 10,
                backgroundColor: COLORS.light, flexDirection: 'row', alignItems: 'center',
                justifyContent: 'space-between'
              }}
            >
              <Text
                style={{ fontSize: 18, marginStart: 20, fontWeight: 700, color: COLORS.dark1 }}
              >List Of Wallet Table:
              </Text>

            </View>

            <DataTable style={{ flex: 0, }} >

              <DataTable.Row style={styles.tableHeader}>
                <DataTable.Cell style={[{ flex: 4, }]}>
                  <Text style={styles.titleText}>Wallet Account Number</Text>
                </DataTable.Cell>
                <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}>
                  <Text style={styles.titleText}>(%)</Text>
                </DataTable.Cell>
                <DataTable.Cell>{"\t"}</DataTable.Cell>
              </DataTable.Row>

              {
                accWalletListArr.map((wallet, i) => {
                  return (
                    <>
                      <DataTable.Row
                        style={{ paddingVertical: 0 }}
                        key={i} // you need a unique key per item

                        onPress={() => {
                          // added to illustrate how you can make the row take the onPress event and do something
                          //  console.log(`selected account ${wallet.accNo}`)
                          editDialog(wallet.strWalletAccountNumber, wallet.strPercentage);
                        }}
                      >
                        <DataTable.Cell style={{ flex: 4 }} >
                          <Text>
                            {wallet.strWalletAccountNumber}
                          </Text>

                        </DataTable.Cell>
                        <DataTable.Cell style={{ justifyContent: 'center' }}>
                          <Text>
                            {wallet.strPercentage}
                          </Text>

                        </DataTable.Cell>
                        <DataTable.Cell style={{ justifyContent: 'flex-end' }}>
                          <Text style={styles.titleText}>Edit</Text>
                          {/*  <Image source={require('../assets/icons/edit.png')}
                                                          style={{width:40,height:40,position:'relative'
                                                            ,tintColor:COLORS.dark1}}
                                                      /> */}



                        </DataTable.Cell>

                      </DataTable.Row>

                    </>

                  )
                })
              }

            </DataTable>





          </View>
          {
            showEditDialog && (
              <View style={styles.dialogContainer}>
                <View style={{ backgroundColor: COLORS.dark1, paddingVertical: 10 }}>
                  <Text style={{ color: COLORS.white, fontSize: 18, marginStart: 5 }}> Edit Wallet</Text>
                </View>
                <View style={{ flexDirection: 'row', flex: 2 }}>
                  <View style={{ marginStart: 5 }}>
                    <Text style={{ color: COLORS.dark1 }}>Account Number:</Text>
                    <Text style={{ color: COLORS.dark1 }}>{walletAccNo}</Text>
                  </View>
                  <View style={{ marginHorizontal: 5, flex: 1, paddingBottom: 5 }}>
                    <TextInput

                      keyboardType="numeric"
                      mode='outlined'
                      maxLength={3}
                      placeholder={walletPercent}
                      onChangeText={text => handleOnchange(text)}
                      value={updatePercent}
                      right={<TextInput.Affix text="%" />}


                    />
                  </View>


                </View>
                <View style={styles.buttonContainer}>
                  <TouchableOpacity onPress={() => cancelEditDialog()}

                  >
                    <Text style={{ color: COLORS.dark1, fontSize: 24 }}>Cancel</Text>

                  </TouchableOpacity>
                  <TouchableOpacity onPress={() => saveEditDialog()}

                  >
                    <Text style={{ color: COLORS.dark1, fontSize: 24 }}>Save</Text>

                  </TouchableOpacity>
                </View>
              </View>
            )
          }

        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>
  )
}

export default UpdateWalletDistributionScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },

  tableHeader: {
    backgroundColor: COLORS.darkLight

  },
  titleText: {
    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 700

  },
  cell: {
    textOverflow: 'clip',
    whiteSpace: 'normal'
  },
  container: {
    position: 'absolute',
    zIndex: 10,
    backgroundColor: COLORS.black2,
    justifyContent: 'center'
  },

  dialogContainer: {
    height: "25%",
    backgroundColor: COLORS.white,
    marginHorizontal: 40,
    borderRadius: 5,
    // flexDirection:'row',
    // alignItems:'center',
    padding: 0
  },
  buttonContainer: {
    borderTopColor: COLORS.dark1,
    borderTopWidth: 0.5,
    borderStyle: 'solid',
    flex: 1.5,
    flexDirection: 'row',

    width: '100%',
    alignItems: 'center',
    justifyContent: 'space-around'
  },
})