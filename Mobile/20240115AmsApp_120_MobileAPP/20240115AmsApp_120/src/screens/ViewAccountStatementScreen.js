
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, TouchableOpacity, KeyboardAvoidingView, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import DateSelecter from '../components/DateSelecter';
import Button from '../components/Button';
import STRING from '../constants/string';
import { DataTable } from 'react-native-paper';
import CardAccountDetails from '../components/cards/CardAccountDetails';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';

const { width, height } = Dimensions.get('window');
const optionsPerPage = [2, 3, 4];

var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);


const ViewAccountStatementScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToDashboard = () => {
    navigation.goBack();
    /* if(showTxnData){
      //go to  screen
    
      navigation.goBack();
      setShowTxnDetails(false);
      
    }else{
      setShowTxnDetails(true);
    } */

  };
  const [showTxnDetails, setShowTxnDetails] = useState(false);
  const [errors, setErrors] = useState({});
  const [selectStartDate, setSelectStartDate] = useState(STRING.SELECT_START_DATE);
  const [selectEndDate, setSelectEndDate] = useState(STRING.SELECT_END_DATE);
  const [accTxnListArr, setAccTxnListArr] = useState([]);
  const [loading, setLoading] = useState(false);

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setSelectStartDate(STRING.SELECT_START_DATE);
    setSelectEndDate(STRING.SELECT_END_DATE);
  };

  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;
    if (selectStartDate === STRING.SELECT_START_DATE) {
      handleError('Start date is required', 'selectStartDate');
      isValid = false;
    }
    if (selectEndDate === STRING.SELECT_END_DATE) {
      handleError('End date is required', 'selectEndDate');
      isValid = false;
    }
    if (isValid) {
      makeAccountStatementRequest();
      clearInputs();
      // showTxnData();

    }

  };
  const cancelDatePicker = () => {
    setSelectStartDate(STRING.SELECT_START_DATE);
    setSelectEndDate(STRING.SELECT_END_DATE);
  };
  const showTxnData = () => {

    setShowTxnDetails(true);

  };
  const [page, setPage] = React.useState(0);
  const [itemsPerPage, setItemsPerPage] = React.useState(optionsPerPage[0]);

  React.useEffect(() => {
    setPage(0);
  }, [itemsPerPage]);
  var transactions = [

    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },

    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    },
    {
      txnDate: '2023/06/12',
      txnId: '23161000000019',
      txnMode: 'CREDIT',
      availBalance: '987436.46',
    }

  ];
  ////////////////////Api/////////////////////////
  ///Api ---------------------------
  //last 5 txn
  const makeLastFiveRecordRequest = () => {
    setLoading(true);

    prePaidOperationController.makeAccountStatementLastFiveRecordRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          setAccTxnListArr(decrypt.accountstatementSortlist);
          setShowTxnDetails(true);

        } else {

          console.log(decrypt);
          clearInputs();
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


  /// txn statement by date search
  const makeAccountStatementRequest = () => {
    setLoading(true);

    prePaidOperationController.makeAccountStatementRequest(selectStartDate, selectEndDate)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          setAccTxnListArr(decrypt.accountstatementlist);
          setShowTxnDetails(true);

        } else {

          console.log(decrypt);
          clearInputs();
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
      <KeyboardAvoidingView>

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
              <CardAccountDetails />
              {!showTxnDetails && (
                <View>

                  <KeyboardAvoidingView>
                    <View style={{ paddingBottom: 20, marginEnd: 10 }}>
                      <ScrollView style={{ paddingBottom: 0 }}>
                        <View style={{ paddingBottom: 500 }}>
                          <DateSelecter

                            onSelectedChange={date => setSelectStartDate(date)}
                            onFocus={() => handleError(null, 'selectStartDate')}
                            onPressCancel={() => {
                              cancelDatePicker();
                            }}
                            label={'Start Date*'}
                            date={selectStartDate}
                            error={errors.selectStartDate}




                          />
                          <DateSelecter

                            onSelectedChange={date => setSelectEndDate(date)}
                            onFocus={() => handleError(null, 'selectEndDate')}
                            onPressCancel={() => {
                              cancelDatePicker();
                            }}
                            label={'End Date*'}
                            minimumDate={selectStartDate}
                            date={selectEndDate}
                            error={errors.selectEndDate}





                          />
                          <Button title={"Search Transaction"} onPress={validate} />
                          <Text
                            style={{ alignSelf: 'center', justifyContent: 'center', fontSize: 18, color: COLORS.black2 }}
                          > ------------- OR ------------
                          </Text>
                          <Button title={"Show Last Five Records"} onPress={() => makeLastFiveRecordRequest()} />

                        </View>

                      </ScrollView>


                    </View>
                  </KeyboardAvoidingView>

                </View>
              )}

              {showTxnDetails && (
                <View
                  style={{ flex: 0, marginTop: 20, paddingBottom: 10 }}
                >
                  <Text style={{ fontSize: 22, marginBottom: 10 }}>Transaction Details:</Text>
                  <ScrollView horizontal >


                    <DataTable style={styles.container} >
                      <DataTable.Header style={[styles.tableHeader]}>
                        <DataTable.Title textStyle={[styles.titleText]}>Date Time{"\t\t\t\t\t\t"}</DataTable.Title>
                        <DataTable.Title textStyle={[styles.titleText]}>{"\t\t\t\t\t\t\t\t"}Transaction Id{"\t\t\t\t\t\t\t\t"}</DataTable.Title>
                        <DataTable.Title textStyle={[styles.titleText]}>{"\t\t"}Mode{"\t\t\t\t\t\t"}</DataTable.Title>
                        <DataTable.Title textStyle={[styles.titleText]}>{"\t\t"}Amount</DataTable.Title>

                      </DataTable.Header>
                      <ScrollView>
                        {
                          accTxnListArr.map((transaction, i) => {
                            return (
                              <>
                                <DataTable.Row
                                  key={i} // you need a unique key per item
                                  onPress={() => {
                                    // added to illustrate how you can make the row take the onPress event and do something
                                    console.log(`selected account ${transaction.strTransactionID}`)
                                  }}
                                >
                                  <DataTable.Cell  style={{flex:0,width:'25%'}}>
                                    {transaction.strTransactionDate + '\t'}
                                  </DataTable.Cell>
                                  <DataTable.Cell style={{ flex:0,width:'35%',justifyContent: 'flex-end' }}>
                                  <Text style={{ alignSelf: 'flex-end' }}> {transaction.strTransactionID.trim()}</Text>

                                   
                                  </DataTable.Cell>
                                  <DataTable.Cell  style={{flex:0,width:'10%',justifyContent:'flex-start',marginStart:20 }}>
                                    <Text style={{ alignSelf: 'flex-start',marginStart:20 }}> {transaction.strTransactionMode.trim().toUpperCase()}</Text>
                                   
                                  </DataTable.Cell>
                                  <DataTable.Cell style={{flex:0,width:'30%', justifyContent: 'flex-end',paddingEnd:20 }}>
                                  <Text style={{ alignSelf: 'flex-end' }}>{transaction.strTransactionAmount.trim()}</Text>
                                   
                                  
                                  </DataTable.Cell>
                                </DataTable.Row>

                              </>

                            )
                          })
                        }



                      </ScrollView>
                      {/* <DataTable.Pagination
                                              page={page}
                                              numberOfPages={3}
                                              onPageChange={(page) => setPage(page)}
                                              label="1-2 of 6"
                                              optionsPerPage={optionsPerPage}
                                              itemsPerPage={itemsPerPage}
                                              setItemsPerPage={setItemsPerPage}
                                              showFastPagination
                                              optionsLabel={'Rows per page'}
                                          /> */}
                    </DataTable>
                  </ScrollView>







                </View>
              )}



            </View>
          </View>
          <View style={[styles.h, { marginTop: 2 }]}></View>
          <View style={styles.h}></View>

        </View>

      </KeyboardAvoidingView>
    </SafeAreaView>
  )
}

export default ViewAccountStatementScreen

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
    fontSize: 20,
    color: COLORS.dark1,
    width: '100%'

  }
})
