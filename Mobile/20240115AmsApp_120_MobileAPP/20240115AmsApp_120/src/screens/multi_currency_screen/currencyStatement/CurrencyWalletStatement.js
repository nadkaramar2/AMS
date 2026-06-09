
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, TouchableOpacity, KeyboardAvoidingView, Alert, Image
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../../components/Topbar';
import COLORS from '../../../constants/colors';
import DateSelecter from '../../../components/DateSelecter';
import Button from '../../../components/Button';
import STRING from '../../../constants/string';
import { DataTable } from 'react-native-paper';
import CardAccountDetails from '../../../components/cards/CardAccountDetails';
import { PrePaidOperationController } from '../../../controllers/PrePaidOperationController';
import ApiMessages from '../../../messages/ApiMessages';
import Loader from '../../../components/Loader';
import userMessages from '../../../messages/user';
import ErrorMessage from '../../../messages/ErrorMessage';
import { StyleUtils } from '../../../utils/StyleUtils';
import { AesUtils } from '../../../utils/AesUtils';
import { StorageUtils } from '../../../utils/StorageUtils';
import DropDown from '../../../components/DropDown';
import { MultiCurrencyController } from '../../../controllers/MultiCurrencyController';
import { useIsFocused } from "@react-navigation/native";
//import CreditIcon from '../../../assets/icons/credit_amt.png';
import CreditIcon from '../../../assets/icons/up-right.png';

import DebitIcon from '../../../assets/icons/debit_amt.png';

const { width, height } = Dimensions.get('window');
const optionsPerPage = [2, 3, 4];

var multiCurrencyController = new MultiCurrencyController();
var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();

const CurrencyWalletStatement = ({ navigation }) => {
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
  const [accNameLable, setAccNameLable] = useState('');
  const [accNameValue, setAccNameValue] = useState('');
  const [multiCurrencyCodeList, setMultiCurrencyCodeList] = useState([]);
  const [txnIdList, setTxnIdList] = useState([]);

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setSelectStartDate(STRING.SELECT_START_DATE);
    setSelectEndDate(STRING.SELECT_END_DATE);
    // setAccNameLable('');
    //  setAccNameValue('');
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
    if (!accNameLable) {
      handleError('Currency account is required', 'accNameLable');
      isValid = false;
    }
    if (isValid) {
      makeAccountStatementRequest();
      clearInputs();
      // showTxnData();

    }

  };
  const validateLastfiveTxn = async () => {
    let isValid = true;

    if (!accNameLable) {
      handleError('Currency account is required', 'accNameLable');
      isValid = false;
    }
    if (isValid) {
      makeLastFiveRecordRequest();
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

  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      ///Api
      makeRequestforMultiCurrencyWalletAccountTypeList();
    }

  }, [isFocused]);
  const makeRequestforMultiCurrencyWalletAccountTypeList = () => {
    setLoading(true);
    multiCurrencyController.makeCurrenyWalletListForStatemetRequest()
      .then(async (response) => {
        setLoading(false);


        let iv = await storageUtil.getIv();
        let pharse = await storageUtil.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          ///Add Sucess

          var arrSize = decrypt.multiCurrencyWalletAccountMastersList.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                {
                  label: decrypt.multiCurrencyWalletAccountMastersList[i].walletAccountNumber,
                  value: decrypt.multiCurrencyWalletAccountMastersList[i].walletAccountType
                }

              );

            }
            setMultiCurrencyCodeList(tempArr);
          }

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
  //last 5 txn
  const makeLastFiveRecordRequest = () => {
    setLoading(true);

    multiCurrencyController.makeCurrenyWalletlastFiveWalletAccountStatementsRequest(accNameLable, accNameValue)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          var arrSize = decrypt.accountStatementResponses.length;
          if (arrSize !== 0) {
            let prevTransactionID = null;
            const transactionChecks = decrypt.accountStatementResponses.map((item, index) => {
              const currentTransactionID = item.strTransactionID;
              const isSameAsPrev = currentTransactionID === prevTransactionID;
              prevTransactionID = currentTransactionID;
              return isSameAsPrev;
            });
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                {
                  "transactionChecks": transactionChecks[i],
                  "currencyCode": decrypt.accountStatementResponses[i].currencyCode,
                  "strAccountNumber": decrypt.accountStatementResponses[i].strAccountNumber,
                  "strAccountType": decrypt.accountStatementResponses[i].strAccountType,
                  "strClosingBalance": decrypt.accountStatementResponses[i].strClosingBalance,
                  "strTransactionAmount": decrypt.accountStatementResponses[i].strTransactionAmount,
                  "strTransactionDate": decrypt.accountStatementResponses[i].strTransactionDate,
                  "strTransactionID": decrypt.accountStatementResponses[i].strTransactionID,
                  "strTransactionMode": decrypt.accountStatementResponses[i].strTransactionMode,
                  "strTransactionType": decrypt.accountStatementResponses[i].strTransactionType


                }

              );

            }

           
            setTxnIdList(tempArr);
            setAccTxnListArr(decrypt.accountStatementResponses);
            setShowTxnDetails(true);
          }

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



    multiCurrencyController.makeCurrenyWalletmakeAccountStatementDateWiseRequest(accNameLable, accNameValue, selectStartDate, selectEndDate)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          var arrSize = decrypt.accountStatementResponses.length;
          if (arrSize !== 0) {
            let prevTransactionID = null;
            const transactionChecks = decrypt.accountStatementResponses.map((item, index) => {
              const currentTransactionID = item.strTransactionID;
              const isSameAsPrev = currentTransactionID === prevTransactionID;
              prevTransactionID = currentTransactionID;
              return isSameAsPrev;
            });
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              

              tempArr.push(
                {
                  "transactionChecks": transactionChecks[i],
                  "currencyCode": decrypt.accountStatementResponses[i].currencyCode,
                  "strAccountNumber": decrypt.accountStatementResponses[i].strAccountNumber,
                  "strAccountType": decrypt.accountStatementResponses[i].strAccountType,
                  "strClosingBalance": decrypt.accountStatementResponses[i].strClosingBalance,
                  "strTransactionAmount": decrypt.accountStatementResponses[i].strTransactionAmount,
                  "strTransactionDate": decrypt.accountStatementResponses[i].strTransactionDate,
                  "strTransactionID": decrypt.accountStatementResponses[i].strTransactionID,
                  "strTransactionMode": decrypt.accountStatementResponses[i].strTransactionMode,
                  "strTransactionType": decrypt.accountStatementResponses[i].strTransactionType


                }

              );

            }

           
            setTxnIdList(tempArr);
          setAccTxnListArr(decrypt.accountStatementResponses);
          setShowTxnDetails(true);
          
          }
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
  const accTypeList = [
    { label: '1000000541USD', value: 'SMC001_USD' },
    { label: '1000000541AUD', value: 'SMC001_AUD' },
    { label: '1000000541CNY', value: 'SMC001_CNY' }

  ];
  //'''''''''''''''''''''''''''''''''''''''''''''''''''''''''//
  const accountStatementResponses = [
    {
      "currencyCode": null, "strAccountNumber": "0100000138AUD", "strAccountType": "SMC001_AUD",
      "strClosingBalance": "930.00", "strTransactionAmount": "70.0",
      "strTransactionDate": "2024-01-02 12:36:26", "strTransactionID": "24002255859981472308",
      "strTransactionMode": "Debit", "strTransactionType": null
    },
    {
      "currencyCode": null, "strAccountNumber": "0100000138AUD", "strAccountType": "SMC001_AUD",
      "strClosingBalance": "930.00", "strTransactionAmount": "0.0",
      "strTransactionDate": "2024-01-02 12:36:26", "strTransactionID": "24002255859981472308",
      "strTransactionMode": "Debit", "strTransactionType": null
    },
    {
      "currencyCode": null, "strAccountNumber": "0100000138AUD", "strAccountType": "SMC001_AUD",
      "strClosingBalance": "930.00", "strTransactionAmount": "0.0", "strTransactionDate": "2024-01-02 12:36:26",
      "strTransactionID": "24002255859981472308", "strTransactionMode": "Debit", "strTransactionType": null
    },
    {
      "currencyCode": null, "strAccountNumber": "0100000138AUD", "strAccountType": "SMC001_AUD",
      "strClosingBalance": "1000.00", "strTransactionAmount": "1000.00", "strTransactionDate": "2024-01-02 12:35:54",
      "strTransactionID": "24002255538077694615", "strTransactionMode": "CREDIT", "strTransactionType": "DPT"
    }];
  // Using Set and map to an array
  //const uniqueTransactionIDs = [...new Set(accountStatementResponses.map(item => item.strTransactionID))];

  // Using filter method
  // const uniqueTransactionIDs = accountStatementResponses.filter((item, index, self) =>
  //   index === self.findIndex((t) => t.strTransactionID === item.strTransactionID)
  // ).map(item => item.strTransactionID);


  //    const groupedTransactions = accountStatementResponses.reduce((acc, curr) => {
  //   const index = acc.findIndex((group) => group[0].strTransactionID === curr.strTransactionID);
  //   if (index === -1) {
  //     acc.push([curr]);
  //   } else {
  //     acc[index].push(curr);
  //   }
  //   return acc;
  // }, []);
  // //console.log(groupedTransactions);
  // groupedTransactions.map((i,index)=>{
  //     console.log(i[1-index]);
  // });


  //'''''''''''''''''''''''''''''''''''''''''''''''''''''''''//


  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <KeyboardAvoidingView>

        <ImageBackground
          source={require('../../../assets/images/brv.png')}
          style={StyleUtils.brvImg}
        />
        <View style={StyleUtils.box}>
          <View style={StyleUtils.topContainer}
          >
            <Topbar onPress={goToDashboard} />
          </View>
          <View style={StyleUtils.middleContainer}>
            <View style={{ padding: 20 }}>
              {/*currency account wallet table  */}
              <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Currency Wallet Statement</Text>
              {!showTxnDetails && (
                <View>

                  <KeyboardAvoidingView>
                    <View style={{ paddingBottom: 20, marginEnd: 10 }}>
                      <ScrollView style={{ paddingBottom: 0 }}>
                        <View style={{ paddingBottom: 500, marginTop: 20 }}>
                          <DropDown
                            label={"Currency Account*"}
                            placeholder="Select Currency Account"
                            data={multiCurrencyCodeList}
                            // value={accNameLable}
                            labelField="label"
                            valueField="value"
                            error={errors.accNameLable}
                            onChange={text => {

                              setAccNameLable(text.label);
                              setAccNameValue(text.value);
                            }}
                            onFocus={() => handleError(null, 'accNameLable')}

                          />
                          <Button title={"Show Last Five Records"} onPress={() => validateLastfiveTxn()} />

                          <Text
                            style={{ alignSelf: 'center', justifyContent: 'center', fontSize: 18, color: COLORS.dark1 }}
                          > ------------- OR --------------
                          </Text>

                          <View style={{}}>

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


                          </View>

                        </View>

                      </ScrollView>


                    </View>
                  </KeyboardAvoidingView>

                </View>
              )}

              {showTxnDetails && (

                // <View
                //   style={{ flex: 0, marginTop: 20, paddingBottom: 10 }}
                // >
                //   <Text style={{ fontSize: 22, marginBottom: 10 }}>Transaction Details:</Text>
                //   <ScrollView horizontal >


                //     <DataTable style={styles.container} >
                //       <DataTable.Header style={[styles.tableHeader]}>
                //         <DataTable.Title textStyle={[styles.titleText]}>Date{"\t\t\t\t\t\t\t\t\t\t"}</DataTable.Title>
                //         <DataTable.Title textStyle={[styles.titleText]}>{"\t\t\t\t\t\t\t\t"}Transaction Id{"\t\t\t\t\t\t\t\t"}</DataTable.Title>
                //         <DataTable.Title textStyle={[styles.titleText]}>{"\t\t"}Mode{"\t\t\t\t\t\t"}</DataTable.Title>
                //         <DataTable.Title textStyle={[styles.titleText]}>{"\t\t"}Amount</DataTable.Title>

                //       </DataTable.Header>
                //       <ScrollView>
                //         <>
                //           {
                //             accTxnListArr.map((transaction, i) => {
                //               return (
                //                 <>
                //                   <DataTable.Row
                //                     key={i} // you need a unique key per item
                //                     onPress={() => {
                //                       // added to illustrate how you can make the row take the onPress event and do something
                //                       console.log(`selected account ${transaction.strTransactionID}`)
                //                     }}
                //                   >
                //                     <DataTable.Cell style={{}}>
                //                      <Text style={styles.rowText}> {transaction.strTransactionDate }</Text>
                //                     </DataTable.Cell >
                //                     <DataTable.Cell style={{}}>
                //                     <Text style={styles.rowText}> {transaction.strTransactionID}</Text>
                //                     </DataTable.Cell >
                //                     <DataTable.Cell style={{ }}>
                //                     <Text style={styles.rowText}> {transaction.strTransactionMode}</Text>
                //                     </DataTable.Cell>
                //                     <DataTable.Cell style={{justifyContent: 'flex-end' }}>
                //                     <Text style={styles.rowText}> {transaction.strTransactionAmount}</Text>
                //                     </DataTable.Cell>
                //                   </DataTable.Row>

                //                 </>

                //               )
                //             })
                //           }


                //         </>
                //       </ScrollView>

                //     </DataTable>
                //   </ScrollView>







                // </View>
                <ScrollView>

                  {
                    txnIdList.map((transaction, i) => {
                      let c = 0
                      return (
                        transaction.transactionChecks
                          ?
                          <>
                            <View key={i} style={[styles.cardContainer, { marginTop: 0 }]}>


                              <View style={{ padding: 0, justifyContent: 'flex-start', flexDirection: 'row' }}>
                                <View style={{ width: '20%', justifyContent: 'center' }}>
                                  <Image source={transaction.strTransactionMode.toUpperCase() === "DEBIT" ? CreditIcon : CreditIcon} style={{ tintColor: transaction.strTransactionMode.toUpperCase() === "DEBIT" ? COLORS.red : '#008000', width: 48, height: 48, position: 'relative', alignSelf: 'center', transform: transaction.strTransactionMode.toUpperCase() === "DEBIT" ? [{ rotate: '0deg' }] : [{ rotate: '180deg' }] }} />
                                </View>
                                <View style={{ width: '80%', marginEnd: 20 }}>

                                  <View style={{ flexDirection: 'row', marginEnd: 10 }}>
                                    <View style={{ width: '35%' }}><Text style={styles.cardText}>AMOUNT</Text></View>
                                    <View style={{ width: '65%' }}>
                                      <Text style={[styles.cardText, { alignSelf: 'flex-end' }]}>{transaction.strTransactionAmount.trim() + ' ' + transaction.currencyCode}</Text></View>
                                  </View>
                                  <View style={{ flexDirection: 'row', marginEnd: 10 }}>
                                    <View style={{ width: '80%' }}><Text style={styles.cardText}>{transaction.strTransactionDate}</Text></View>
                                    <View style={{ width: '20%' }}><Text style={[styles.cardText, { alignSelf: 'flex-end' }]}>{transaction.strTransactionMode.trim().toUpperCase()}</Text></View>
                                  </View>
                                  <Text style={[styles.cardText, { marginEnd: 10 }]}>{transaction.strTransactionID}</Text>

                                </View>
                              </View>

                            </View>

                          </>

                          :
                          <>

                            <View key={i} style={[styles.cardContainer, { marginTop: 20 }]}>


                              <View style={{ padding: 0, justifyContent: 'flex-start', flexDirection: 'row' }}>
                                <View style={{ width: '20%', justifyContent: 'center' }}>
                                  <Image source={transaction.strTransactionMode.toUpperCase() === "DEBIT" ? CreditIcon : CreditIcon} style={{ tintColor: transaction.strTransactionMode.toUpperCase() === "DEBIT" ? COLORS.red : '#008000', width: 48, height: 48, position: 'relative', alignSelf: 'center', transform: transaction.strTransactionMode.toUpperCase() === "DEBIT" ? [{ rotate: '0deg' }] : [{ rotate: '180deg' }] }} />
                                </View>
                                <View style={{ width: '80%', marginEnd: 20 }}>

                                  <View style={{ flexDirection: 'row', marginEnd: 10 }}>
                                    <View style={{ width: '35%' }}><Text style={styles.cardText}>AMOUNT</Text></View>
                                    <View style={{ width: '65%' }}>
                                      <Text style={[styles.cardText, { alignSelf: 'flex-end' }]}>{transaction.strTransactionAmount.trim() + ' ' + transaction.currencyCode}</Text></View>
                                  </View>
                                  <View style={{ flexDirection: 'row', marginEnd: 10 }}>
                                    <View style={{ width: '80%' }}><Text style={styles.cardText}>{transaction.strTransactionDate}</Text></View>
                                    <View style={{ width: '20%' }}><Text style={[styles.cardText, { alignSelf: 'flex-end' }]}>{transaction.strTransactionMode.trim().toUpperCase()}</Text></View>
                                  </View>
                                  <Text style={[styles.cardText, { marginEnd: 10 }]}>{transaction.strTransactionID}</Text>

                                </View>
                              </View>

                            </View>

                          </>
                      )
                    })}
                  <View style={{ height: 50 }} />
                </ScrollView>)
              }





            </View>
          </View>
          <View style={[styles.h, { marginTop: 2 }]}></View>
          <View style={styles.h}></View>

        </View>

      </KeyboardAvoidingView>
    </SafeAreaView>
  )
}

export default CurrencyWalletStatement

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
    fontSize: 18,
    color: COLORS.dark1,
    width: '100%'

  },
  rowText: {
    color: COLORS.black,
    //fontWeight:'700'
  },
  cardContainer: {
    marginHorizontal: 10,

    backgroundColor: COLORS.white,
    borderRadius: 15,
    elevation: 2,
    marginTop: 10,
    padding: 2


  },
  cardHLine: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: "90%",
    marginTop: 0,
    justifyContent: 'center',
    alignSelf: 'center'

  },
  cardText: {
    color: COLORS.black,
    fontWeight: '400',
    fontSize: 10,
  }


})
