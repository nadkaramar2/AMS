import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import { DataTable } from 'react-native-paper';
import COLORS from '../constants/colors';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import { useIsFocused } from '@react-navigation/native';
import ApiMessages from '../messages/ApiMessages';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import Loader from '../components/Loader';
import { StyleUtils } from '../utils/StyleUtils';
import { StorageUtils } from '../utils/StorageUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
var storageUtils = new StorageUtils();
const ViewWalletDistributionScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [accWalletListArr, setAccWalletListArr] = useState([]);
  const [loading, setLoading] = useState(false);
  const goToDashboard = () => {
    //go to screen
    navigation.goBack();
  };
  const walletList = [

    {
      accNo: '123456789123456789',
      percentage: '22',

    },
    {
      accNo: '6694093044',
      percentage: '22',

    },
    {
      accNo: '6694093045',
      percentage: '56',

    }
  ];

  //////////////////////Api/////////////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeWalletBalanceList();
    }

  }, [isFocused]);

  /// wallet bal list Api
  const makeWalletBalanceList = () => {
    prePaidOperationController.makeWalletBalanceListRequest()
      .then(async (response) => {
        setLoading(false);

        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //   console.log("decrypt:"+decrypt);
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

            <DataTable style={styles.container} >
              <DataTable.Row style={styles.tableHeader}>
                <DataTable.Cell style={[{ flex: 4, }]}>
                  <Text style={styles.titleText}>Wallet Account Number</Text>
                </DataTable.Cell>
                <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}>
                  <Text style={styles.titleText}>(%)</Text>
                </DataTable.Cell>

              </DataTable.Row>
              <ScrollView>
                {
                  accWalletListArr.map((wallet, i) => {
                    return (
                      <>
                        <DataTable.Row
                          key={i} // you need a unique key per item
                        /*  onPress={() => {
                           // added to illustrate how you can make the row take the onPress event and do something
                           console.log(`selected account ${wallet.accNo}`)
                         }} */
                        >
                          <DataTable.Cell style={{ flex: 4 }}>
                            {wallet.strWalletAccountNumber}
                          </DataTable.Cell>
                          <DataTable.Cell style={{ justifyContent: 'center' }}>
                            {wallet.strPercentage}
                          </DataTable.Cell>

                        </DataTable.Row>

                      </>

                    )
                  })
                }
              </ScrollView>
            </DataTable>


          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>
  )
}

export default ViewWalletDistributionScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  container: {
    flex: 0
  },
  tableHeader: {
    backgroundColor: COLORS.darkLight

  },
  titleText: {
    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 700

  }
})