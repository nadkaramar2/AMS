
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  Pressable, ScrollView, ImageBackground, Image, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import CardAccountDetails from '../../components/cards/CardAccountDetails';
import { DataTable } from 'react-native-paper';
import COLORS from '../../constants/colors';
import { CreditOperationController } from '../../controllers/CreditOperationController';
import ApiMessages from '../../messages/ApiMessages';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import Loader from '../../components/Loader';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import STRING from '../../constants/string';


const { width, height } = Dimensions.get('window');
var creditOperationController = new CreditOperationController();
var aes = new AesUtils(256, 1000);

const InterestToBePaidScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  const [showTable, setShowTable] = useState(false);
  const [breakUpBalList, setBreakUpBalList] = useState([]);
  const [titleTextTable, setTitleTextTable] = useState('View Interest To Be Paid Table');
  const [titleTextOutBal, setTitleTextOutBal] = useState('');
  const [loading, setLoading] = useState(false);


  var walletList = [

    {
      accNo: '123456789123456789',
      amount: '2200',

    },
    {
      accNo: '6694093044',
      amount: '2267',

    },
    {
      accNo: '6694093045',
      amount: '5689',

    }
  ];
  const showWallet = () => {

    makeOutSandingInterest();
  };


  /////////////////////////////Api//////////////////////////////////////////////
  const makeOutSandingInterest = () => {
    setLoading(true);

    creditOperationController.makeOutStandingInterestRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setTitleTextOutBal(decrypt.carditInterestlist[0].strTotalOutstandingInterest);
          makeOutSandingInterestBreakup();

        } else {
          console.log(decrypt);
          //  clearInputs();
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
  const makeOutSandingInterestBreakup = () => {
    setLoading(true);

    creditOperationController.makeOutStandingInterestBreakupRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log( decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setBreakUpBalList(decrypt.carditcardInterestlist);
          setTitleTextTable('Interest To Be Paid Table');
          setShowTable(true)



        } else {
          console.log(decrypt);
          //  clearInputs();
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
          <View style={{ padding: 20 }}>

            <CardAccountDetails />

            <Pressable
              style={{
                paddingVertical: 20, marginEnd: 10, marginTop: 10, borderRadius: 10,
                backgroundColor: COLORS.light, flexDirection: 'row', alignItems: 'center',
                justifyContent: 'space-between'
              }}
              onPress={showWallet}
            >
              <Text
                style={{ fontSize: 16, marginStart: 20, fontWeight: 400, color: COLORS.dark1 }}
              >{titleTextTable}
              </Text>

              <Image
                style={showTable ? styles.rotateIconStyle : styles.normalIconStyle}
                source={require('../../assets/icons/right-arrow.png')}
              />
            </Pressable>
            {
              showTable && (
                <>
                  <View style={{ flexDirection: 'row', marginTop: 10 }}>
                    <Text
                      style={{ fontSize: 16, marginStart: 20, fontWeight: 500, color: COLORS.dark1 }}
                    >Outstanding Interest Amount:
                    </Text>
                    <Image
                      style={{
                        width: 24, height: 24, tintColor: COLORS.dark1,
                        alignSelf: 'center', justifyContent: 'center'
                      }}
                      source={require('../../assets/icons/currency-rupee.png')}
                    />
                    <Text
                      style={{ fontSize: 16, marginStart: 5, fontWeight: 700, color: COLORS.dark1 }}
                    >{titleTextOutBal}
                    </Text>
                  </View>

                  <ScrollView horizontal>
                    <DataTable style={styles.container} >
                      <DataTable.Row style={styles.tableHeader}>
                        <DataTable.Cell style={[{ flex: 3, }]} >
                          <Text style={styles.titleText}>Interest Calculate Date </Text>
                        </DataTable.Cell>
                        <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}>
                          <Text style={styles.titleText}>        Mcc       </Text>
                        </DataTable.Cell>
                        <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}  >
                          <Text style={styles.titleText} >      Calculat Interest     </Text>
                        </DataTable.Cell>
                        <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}>
                          <Text style={styles.titleText}>        Amount</Text>
                        </DataTable.Cell>

                      </DataTable.Row>
                      <ScrollView>
                        {
                          breakUpBalList.map((wallet, i) => {
                            return (
                              <>
                                <DataTable.Row
                                  key={i} // you need a unique key per item
                                /*  onPress={() => {
                                    // added to illustrate how you can make the row take the onPress event and do something
                                    console.log(`selected account ${wallet.accNo}`)
                                    }} */
                                >
                                  <DataTable.Cell style={{ flex: 0.5 }}>

                                    {wallet.strInterestCalculateDate}
                                  </DataTable.Cell>
                                  <DataTable.Cell style={{ flex: 1, justifyContent: 'flex-end' }}>

                                    {wallet.strMcc}
                                  </DataTable.Cell>
                                  <DataTable.Cell style={{ flex: 1, justifyContent: 'flex-start' }}>

                                    {wallet.strCalculatInterest}
                                  </DataTable.Cell>

                                  <DataTable.Cell style={{ flex: 1, justifyContent: 'flex-end' }}>

                                    {wallet.strTransactionAmount}
                                  </DataTable.Cell>

                                </DataTable.Row>

                              </>

                            )
                          })
                        }
                      </ScrollView>
                    </DataTable>

                  </ScrollView>

                </>
              )

            }

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>
  )
}

export default InterestToBePaidScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  container: {
    flex: 0,
    marginTop: 20
  },
  tableHeader: {
    backgroundColor: COLORS.darkLight,
    marginEnd: 10

  },
  titleText: {
    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 700

  },
  normalIconStyle: {
    width: 24,
    height: 18,
    tintColor: COLORS.darkLight,
    marginEnd: 10
  },
  rotateIconStyle: {
    width: 24,
    height: 18,
    tintColor: COLORS.darkLight,
    marginEnd: 10,
    transform: [{ rotate: '90deg' }]
  }
}) 