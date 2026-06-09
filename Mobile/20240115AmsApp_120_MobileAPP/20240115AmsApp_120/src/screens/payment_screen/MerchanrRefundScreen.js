import {
  StyleSheet, Text, View, Dimensions, Alert,
  SafeAreaView, Keyboard, BackHandler, KeyboardAvoidingView,
  ScrollView, ImageBackground
} from 'react-native'
import React, { Component, useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Input from '../../components/Input';
import Button from '../../components/Button';
import DateSelecter from '../../components/DateSelecter';
import STRING from '../../constants/string';
import CustomAlertDialog from '../../components/CustomAlertDialog';
import Otp from '../../components/Otp';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';

import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import { AppUtil } from '../../utils/AppUtil';

const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
var  appUtil = new AppUtil();
var reAmt, custAcctype, custAccNo, resMsg;

const MerchanrRefundScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const [isShowScreen, setIsShowScreen] = useState({
    txnSearch: true,
    txnDetails: false,
    performReverseTxnDialog: false,
    pin: false,
    dialog: false
  });
  const [inputs, setInputs] = useState({
    txnId: ''
  });

  const [pin, setPin] = useState({
    passCode: ['', '', '', '']

  });
  const [errors, setErrors] = useState({});
  const [isDisbleButton, setIsDisbleButton] = useState(true);

  const [selectDate, setSelectDate] = useState(STRING.SELECT_TXN_ID);
  const [refundResponse, setRefundResponse] = useState({});
  const [loading, setLoading] = useState(false);

  const handleOnchange = (text, input) => {
    if (inputs === 'txnId') {
      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
    } else {
      setInputs(prevState => ({ ...prevState, [input]: text }));
    }

  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {
    setInputs(inputs == '');
    setSelectDate(STRING.SELECT_TXN_ID);
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    setIsDisbleButton(true);
  };
  const validate = async () => {
    Keyboard.dismiss();
    let isValid = true;

    if (selectDate === STRING.SELECT_TXN_ID) {
      handleError('transaction date is required', 'selectDate');
      isValid = false;
    }

    if (!inputs.txnId) {
      handleError('Transaction Id is required', 'txnId');
      isValid = false;
    }
    if (isValid) {
      makeRefundTransactionRequest();
      // clearInputs();
      // setIsShowScreen({
      //   txnDetails:true
      // });

    }

  };
  const cancelDatePicker = () => {

    setSelectDate(STRING.SELECT_TXN_ID);
  };
  const refund = () => {
    setIsShowScreen({
      performReverseTxnDialog: true
    });
  };
  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));


    if (input === "passCode") {
      if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
        setIsDisbleButton(false);
      } else {
        setIsDisbleButton(true);
      }
    }

  };

  const _onPressSave = () => {
    console.log(pin.passCode);
    console.log(pin.passCode[0]);
    console.log(pin.passCode[1]);
    console.log(pin.passCode[2]);
    console.log(pin.passCode[3]);
    makePerformRefundTransactionRequest();
    // setIsShowScreen({
    //   dialog:true
    // });


  };

  const onConfirm = () => {
    setIsShowScreen({
      pin: true,
    });

  };
  const onCancel = () => {

    goToDashboard();
  };
  const okDialog = () => {
    setIsShowScreen({
      dialog: false
    });
    clearInputs();
    goToDashboard();

  };

  const goToDashboard = () => {
    //go to  screen
    navigation.goBack();
  };

  /////////////////////////////Api//////////////
  const makeRefundTransactionRequest = () => {
    setLoading(true);

    paymentOperationController.makeRequestForMerchantRefundTxnDetails(selectDate, inputs.txnId)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          reAmt = decrypt.refundResponse.strTxnAmount;
          custAcctype = decrypt.refundResponse.strFromAccountType;
          custAccNo = decrypt.refundResponse.strFromAccountNumber;
          setRefundResponse(decrypt.refundResponse);
          setIsShowScreen({
            txnDetails: true
          });


        } else {

          console.log(decrypt);
          alertDialog(decrypt.message);
          clearInputs();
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
  const makePerformRefundTransactionRequest = () => {
    setLoading(true);

    paymentOperationController.makeRequestForMerchantRefundPerformReverseTxn(pin.passCode, reAmt, custAcctype, custAccNo, inputs.txnId)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alertDialog(decrypt.message);
          // appUtil.textToSpleech(decrypt.message);

          resMsg = decrypt.message;
          setIsShowScreen({
            dialog: true
          });

        } else {

        //  console.log(decrypt);
          setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
        //  alert(decrypt.message);
          if(decrypt.message===userMessages.PIN_NOT_SET){
            setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
            Alert.alert(STRING.ALERT, userMessages.PIN_NOT_SET, [
              { text: 'OK', onPress: () => { navigation.replace("PinSetupScreen") } },
            ]);
          }else{
            alertDialog(decrypt.message);
          }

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
          <View style={{ padding: 20, marginEnd: 10 }}>
            {
              isShowScreen.txnSearch && (
                <>
                  <Text style={{
                    fontSize: 22, alignSelf: 'center',
                    justifyContent: 'center', color: COLORS.dark1,
                    fontWeight: 700
                  }}
                  > Refund Transaction
                  </Text>
                  <ScrollView>
                    <DateSelecter

                      onSelectedChange={date => setSelectDate(date)}
                      onFocus={() => handleError(null, 'selectDate')}
                      onPressCancel={() => {
                        cancelDatePicker();
                      }}
                      label={'Select Date*'}
                      date={selectDate}
                      error={errors.selectDate}




                    />


                    <Input
                      keyboardType="numeric"
                      onChangeText={text => handleOnchange(text, 'txnId')}
                      onFocus={() => handleError(null, 'txnId')}
                      //iconName={"phone-outline"}
                      label={'Transaction Id *'}
                      placeholder="Enter your transaction id"
                      error={errors.txnId}
                      maxLength={20}
                      value={inputs.txnId}
                    />



                    <Button title={"Submit"} onPress={validate} />

                  </ScrollView>
                </>

              )
            }
            {
              isShowScreen.txnDetails && (
                <ScrollView>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>Date of transaction</Text>
                      <Text style={styles.titleText}>Time of transaction</Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.valueText}>{refundResponse.strDateOfTransaction}</Text>
                      <Text style={styles.valueText}>{refundResponse.strTimeOfTransaction}</Text>
                    </View>


                  </View>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>Transaction Type</Text>
                      <Text style={{ color: COLORS.white }}></Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.valueText}>{refundResponse.strTransactionType}</Text>
                      <Text style={styles.valueText}></Text>
                    </View>


                  </View>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>From Account Type</Text>
                      <Text style={styles.titleText}>To Account Type</Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.valueText}>{refundResponse.strFromAccountType}</Text>
                      <Text style={styles.valueText}>{refundResponse.strToAccountType}</Text>
                    </View>


                  </View>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>From Account Number</Text>
                      <Text style={styles.titleText}>To Account Number</Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={[styles.valueText, { fontSize: 12 }]}>{refundResponse.strFromAccountNumber}</Text>
                      <Text style={[styles.valueText, { fontSize: 12 }]}>{refundResponse.strToAccountNumber}</Text>
                    </View>


                  </View>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>From Account Name</Text>
                      <Text style={styles.titleText}>To Account Name</Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={[styles.valueText, { fontSize: 12 }]}>{refundResponse.strFromAccountName}</Text>
                      <Text style={[styles.valueText, { fontSize: 12 }]}>{refundResponse.strToAccountName}</Text>
                    </View>


                  </View>
                  <View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.dark1, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.titleText}>Amount</Text>
                      <Text style={styles.titleText}>Narration</Text>
                    </View>
                    <View style={{
                      height: 40, backgroundColor: COLORS.grey, paddingHorizontal: 10,
                      flexDirection: 'row', alignItems: 'center', justifyContent: 'space-between'
                    }}>
                      <Text style={styles.valueText}>{refundResponse.strTxnAmount}</Text>
                      <Text style={styles.valueText}>{refundResponse.strNarration}</Text>
                    </View>


                  </View>
                  <View style={{ flexDirection: 'row', justifyContent: 'space-between' }}>
                    <View style={{ width: '40%' }}><Button title={'Cancel'} onPress={() => { onCancel() }} /></View>
                    <View style={{ width: '40%' }}><Button title={'Refund'} onPress={() => { refund() }} /></View>

                  </View>
                </ScrollView>


              )
            }
            {
              isShowScreen.performReverseTxnDialog && (
                <CustomAlertDialog
                  showDialog={isShowScreen.performReverseTxnDialog}
                  iconName={"alert-outline"}
                  title={"Alert"}
                  message={"Do you want to perform reverse transaction"}
                  showConfirmButton={true}
                  confirmText={"Yes"}
                  showCancelButton={true}
                  cancelText={"No"}
                  onConfirmPressed={() => { onConfirm() }}
                  onCancelPressed={() => { onCancel() }}
                />
              )
            }
            {
              isShowScreen.pin && (
                <Otp
                  label={"Enter your PIN"}


                  NoOfPin={pin.passCode}
                  onChange={pin => _onChange(pin, 'passCode')}
                  onPressSave={() => _onPressSave()}
                  isDisbleOnPressSave={isDisbleButton}
                />
              )
            }
            {isShowScreen.dialog && (

              <ImageAlertDialog
                imageName={imageName}
                imageHeight={150}
                imageWidth={150}
                messageTitle={resMsg}
                //messageText={null}
                // messageText={pin.passCode}
                onPress={() => okDialog()}
              />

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

export default MerchanrRefundScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  titleText: {
    fontSize: 12,
    color: COLORS.white,
  },
  valueText: {
    color: COLORS.dark1,
    fontWeight: 700
  }
})