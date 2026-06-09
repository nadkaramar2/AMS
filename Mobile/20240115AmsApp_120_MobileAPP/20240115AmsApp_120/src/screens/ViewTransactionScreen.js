import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, ScrollView, BackHandler,
  ImageBackground, TouchableOpacity, KeyboardAvoidingView, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import DateSelecter from '../components/DateSelecter';
import Button from '../components/Button';
import STRING from '../constants/string';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';
import Input from '../components/Input';

const { width, height } = Dimensions.get('window');

var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
var storageUtils = new StorageUtils();


const ViewTransactionScreen = ({ navigation }) => {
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
  const [searchTxnId, setSearchTxnId] = useState('');

  const [accTxnListArr, setAccTxnListArr] = useState([]);
  const [loading, setLoading] = useState(false);
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {

    setSelectStartDate(STRING.SELECT_START_DATE);
    setSelectEndDate(STRING.SELECT_END_DATE);
    setSearchTxnId('');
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
      makeTransactionRequest();
      clearInputs();
      // showTxnData();

    }

  };
  const validateSearchTxnId = async () => {
    // Keyboard.dismiss();
    let isValid = true;
   
    if (!searchTxnId) {
      handleError('Transaction id is required', 'searchTxnId');
      isValid = false;
    }
    if (isValid) {
    //  makeTransactionRequest();
      alert('Searching......');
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
  ///Api ---------------------------
  //last 5 txn
  const makeLastFiveTxnRequest = () => {
    setLoading(true);
    prePaidOperationController.makeAccountTxnLastFiveRecordRequest()
      .then(async (response) => {
        setLoading(false);

        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          setAccTxnListArr(decrypt.accountTransaction);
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


  /// txn by date search
  const makeTransactionRequest = () => {
    setLoading(true);
    prePaidOperationController.makeAccountTxnListRequest(selectStartDate, selectEndDate)
      .then(async (response) => {
        setLoading(false);
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          setAccTxnListArr(decrypt.accountTransaction);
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
              {!showTxnDetails && (
                <View>

                  <KeyboardAvoidingView>
                    <View style={{ paddingBottom: 0, marginEnd: 10 }}>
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

                          <Button title={"Submit"} onPress={validate} />
                          <Text
                            style={{
                              alignSelf: 'center', justifyContent: 'center',
                              fontSize: 18, color: COLORS.black2
                            }}
                          >------------- OR ------------
                          </Text>
                          <Button title={"Show Last Five Records"} onPress={() => makeLastFiveTxnRequest()} />
                          <Text
                            style={{
                              alignSelf: 'center', justifyContent: 'center',
                              fontSize: 18, color: COLORS.black2
                            }}
                          >------------- OR ------------
                          </Text>
                          <Input
                            label={'Search Transaction Id'}
                            onChangeText={text => setSearchTxnId(text)}
                            onFocus={() => handleError(null, 'searchTxnId')}
                            // iconName={"account-outline"}

                            placeholder="Enter search transaction id"
                            error={errors.searchTxnId}
                            maxLength={20}
                            value={searchTxnId}
                          />
                          <Button title={"Search Transaction"} onPress={() => {validateSearchTxnId()}} />


                        </View>

                      </ScrollView>


                    </View>
                  </KeyboardAvoidingView>

                </View>
              )}

              {showTxnDetails && (

                <ScrollView>
                  {
                    accTxnListArr.map((num, i) => {
                      return (

                        <View style={[styles.cardContainer, { flex: 1, marginTop: 5 }]} key={i}>
                          <View style={{}}>
                            <Text style={[styles.cardTextValue, { color: num.strTransactionMode === "CREDIT" ? '#32CD32' : COLORS.red, fontSize: 20, marginStart: 10 }]}>{num.strTransactionMode}</Text>
                          </View>
                          <View style={styles.h} />
                          <View style={{
                            backgroundColor: COLORS.light,
                            flexDirection: 'row', justifyContent: 'space-between'
                          }}
                          >
                            <View style={{ padding: 5 }}>
                              <Text style={styles.cardTextLable}>Transaction Amount</Text>
                              <Text style={[styles.cardTextValue]}>{num.strTransactionAmount}</Text>
                              <Text style={styles.cardTextLable}>Transaction Type</Text>
                              <Text style={styles.cardTextValue}>{" " + num.strTransactionType}</Text>

                            </View>
                            <View style={{ padding: 5 }}>
                              <Text style={[styles.cardTextLable, { alignSelf: "flex-end" }]}>Closing Balance</Text>
                              <Text style={[styles.cardTextValue, { alignSelf: "flex-end" }]}>{num.strClosingBalance}</Text>

                            </View>

                          </View>
                          <View style={styles.h} />
                          <View style={{ flex: 0, flexDirection: 'row', justifyContent: 'space-between' }}>
                            <View style={{ padding: 5 }}>
                              <Text style={styles.cardTextLable}>Transaction id</Text>
                              <Text style={styles.cardTextValue}>{num.strTransactionID}</Text>

                            </View>
                            <View style={{ padding: 5 }}>
                              <Text style={styles.cardTextLable}>Date & Time</Text>
                              <Text style={styles.cardTextValue}>{num.strTransactionDate}</Text>

                            </View>

                          </View>



                        </View>


                      );
                    })

                  }
                </ScrollView>




              )}



            </View>
          </View>
          <View style={[styles.h2, { marginTop: 2 }]}></View>
          <View style={styles.h2}></View>

        </View>

      </KeyboardAvoidingView>
    </SafeAreaView>
  )
}

export default ViewTransactionScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: "100%",
    marginTop: 0

  },
  h2: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },

  cardContainer: {
    backgroundColor: COLORS.white,
    borderColor: COLORS.dark1,
    borderWidth: 1.5,
    height: "10%",
    borderRadius: 15,
    padding: 0,
    marginEnd: 10


  },
  cardRow: {
    flexDirection: 'row',
    alignItems: 'center'

  },
  cardTextLable: {
    color: COLORS.black,
    fontWeight: 200

  },
  cardTextValue: {
    color: COLORS.dark1,
    fontWeight: 500,

  }
})