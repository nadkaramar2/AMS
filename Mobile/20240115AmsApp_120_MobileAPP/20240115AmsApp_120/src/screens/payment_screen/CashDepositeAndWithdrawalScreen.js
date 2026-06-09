
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView,
  ScrollView, Keyboard, BackHandler, KeyboardAvoidingView,
  Image, ImageBackground, TouchableOpacity, Alert
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';
import Input from '../../components/Input';
import Otp from '../../components/Otp';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png';
import { TextInput } from 'react-native-paper';
import QrScreen from '../../components/qr/QrScreen';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';
import ApiMessages from '../../messages/ApiMessages';
import { StorageUtils } from '../../utils/StorageUtils';
import Loader from '../../components/Loader';
import STRING from '../../constants/string';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { AppUtil } from '../../utils/AppUtil';

const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
var storageUtils = new StorageUtils();
var  appUtil = new AppUtil();

let v2000 = 0, v1000 = 0, v500 = 0, v200 = 0, v100 = 0, v50 = 0, v20 = 0, v10 = 0, totals = 0;

const CashDepositeAndWithdrawalScreen = (props, { navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const [title, setTitle] = useState({
    selectModeTitle: '',
    scanTitle: '',
    enterTitle: '',
    enterPinTitle: ''

  });

  var txnType = props.route.params.name; //for find DPT or WDL
  useEffect(() => {
    if (txnType === ApiMessages.TXN_TYPE_D_P_T) {
      setTitle({
        selectModeTitle: 'Select Mode Of Deposit',
        scanTitle: 'Scan & Deposit',
        enterTitle: 'Account Number For Deposit',
        enterPinTitle: 'Agent to enter the pin'
      });

    } else {
      setTitle({
        selectModeTitle: 'Select Mode Of Withdrawal',
        scanTitle: 'Scan & Withdrawal',
        enterTitle: 'Account Number For Withdrawal',
        enterPinTitle: 'Please request customer to enter the pin'
      });

    }

  }, []);

  const [isShow, setIsShow] = useState({
    isShowSelectEnterOrByQrScanScreen: true,
    isShowQrScreen: false,
    isShowAccountNoScreen: false,
    isShowAmountScreen: false,
    isShowAmountDenoteScreen: false,
    isShowPinScreen: false,
    isShowOtpScreen: false,
    isShowDialogScreen: false
  });
  const [inputs, setInputs] = useState({
    userCustID: '',
    userAccType: '',
    bankTypeName: '',
    accountNo: '',
    beneficiaryName: '',
    amount: '',
    d2000: '',
    d1000: '',
    d500: '',
    d200: '',
    d100: '',
    d50: '',
    d20: '',
    d10: '',
    nd2000: '',
    nd1000: '',
    nd500: '',
    nd200: '',
    nd100: '',
    nd50: '',
    nd20: '',
    nd10: '',
    totalAmount: ''
  });
  const [pin, setPin] = useState({
    passCode: ['', '', '', ''],
    otpCode: ['', '', '', '', '', '']
  });

  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const [errors, setErrors] = useState({});
  const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
  const [custAccDetails, setCustAccDetails] = useState({});
  const [dialogMsg, setDialogMsg] = useState('');
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to  screen
    props.navigation.goBack();
  };
  const handleOnchange = (text, input) => {
    if (input === 'accountNo' || input === 'amount') {
      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
    } else {
      setInputs(prevState => ({ ...prevState, [input]: text }));

    }

  };
  const handleOnchangeDenote = (text, input) => {
    let val = text.replace(/[^0-9]/g, '');

    if (input === 1) {
      v2000 = val * 2000;
      setInputs(prevState => ({ ...prevState, ['d2000']: v2000 }));
      setInputs(prevState => ({ ...prevState, ['nd2000']: val }));

    } else if (input === 2) {
      v1000 = val * 1000;
      setInputs(prevState => ({ ...prevState, ['d1000']: v1000 }));
      setInputs(prevState => ({ ...prevState, ['nd1000']: val }));

    } else if (input === 3) {
      v500 = val * 500;
      setInputs(prevState => ({ ...prevState, ['d500']: v500 }));
      setInputs(prevState => ({ ...prevState, ['nd500']: val }));

    } else if (input === 4) {
      v200 = val * 200;
      setInputs(prevState => ({ ...prevState, ['d200']: v200 }));
      setInputs(prevState => ({ ...prevState, ['nd200']: val }));

    } else if (input === 5) {
      v100 = val * 100;
      setInputs(prevState => ({ ...prevState, ['d100']: v100 }));
      setInputs(prevState => ({ ...prevState, ['nd100']: val }));

    } else if (input === 6) {
      v50 = val * 50;
      setInputs(prevState => ({ ...prevState, ['d50']: v50 }));
      setInputs(prevState => ({ ...prevState, ['nd50']: val }));

    } else if (input === 7) {
      v20 = val * 20;
      setInputs(prevState => ({ ...prevState, ['d20']: v20 }));
      setInputs(prevState => ({ ...prevState, ['nd20']: val }));

    } else if (input === 8) {
      v10 = val * 10;
      setInputs(prevState => ({ ...prevState, ['d10']: v10 }));
      setInputs(prevState => ({ ...prevState, ['nd10']: val }));

    }

    totals = v2000 + v1000 + v500 + v200 + v100 + v50 + v20 + v10;

    setInputs(prevState => ({ ...prevState, ['totalAmount']: totals }));


  };

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };


  const clearInputs = () => {
    setInputs(inputs === '');
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    setIsDisbleButton(true);

  };

  const clearPin = () => {
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));

  };

  const validateAccountNo = async () => {
    // Keyboard.dismiss();
    let isValid = true;
    let custAcc = await storageUtils.getAccountNumber();
    if (!inputs.accountNo) {
      handleError('Beneficiary account number is required', 'accountNo');
      isValid = false;

    }

    if (inputs.accountNo === custAcc) {
      handleError('Same Account Transfer Not Allowed', 'accountNo');
      isValid = false;

    }

    if (isValid) {
      makeCheckCustomerAccountNumberRequest();
      // clearInputs();
      // setInputs({
      //       beneficiaryName:"Lalit T",
      //       accountNo:inputs.accountNo

      // });

      // //setInputs(inputs.beneficiaryName==="Lalit T");
      //   setIsShow({
      //       isShowBankTypeScreen:false,
      //       isShowAccountNoScreen:false,
      //       isShowAmountScreen:true,
      //   }); 
    }

  };

  const validateAmount = async () => {
    Keyboard.dismiss();
    let isValid = true;

    if (!inputs.amount) {
      handleError('Amount is required', 'amount');
      isValid = false;

    }

    if (inputs.amount % 10 !== 0) {

      handleError('Amount is required multiple of 10', 'amount');
      isValid = false;

    }

    if (isValid) {
      makeCheckAgentAccountBalanceRequest();
      // //clearInputs();
      // setIsShow({
      //       isShowBankTypeScreen:false,
      //       isShowAccountNoScreen:false,
      //       isShowAmountScreen:false,
      //       isShowAmountDenoteScreen:true,
      //       isShowPinScreen:false,
      // }); 
      setInputs({
        userCustID: inputs.userCustID,
        accountNo: inputs.accountNo,
        amount: inputs.amount
      });

    }

  };

  const clearDenote = () => {
    setInputs({
      d2000: '',
      d1000: '',
      d500: '',
      d200: '',
      d100: '',
      d50: '',
      d20: '',
      d10: '',
      nd2000: '',
      nd1000: '',
      nd500: '',
      nd200: '',
      nd100: '',
      nd50: '',
      nd20: '',
      nd10: '',
      totalAmount: ''
    });

  };

  const submitDenote = () => {
    console.log(inputs.amount);
    console.log(inputs.totalAmount);

    let amt = inputs.amount, totalAmt = inputs.totalAmount;


    if (amt == totalAmt) {

      setIsShow({
        isShowPinScreen: true
      });

    } else {
      alert("Enter Amount is not tally with the denomination amount");

    }

  };

  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (input === "otpCode") {
      if (pin.otpCode[0].toString() && pin.otpCode[1].toString() && pin.otpCode[2].toString() && pin.otpCode[3].toString()
        && pin.otpCode[4].toString() && pin.otpCode[5].toString()) {

        setIsDisbleButton(false);

      } else {

        setIsDisbleButton(true);

      }
    }

    if (input === "passCode") {
      if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {

        setIsDisbleButton(false);

      } else {

        setIsDisbleButton(true);

      }
    }

  };

  const _onPressSave = () => {
    // console.log(pin.passCode);
    // console.log(pin.passCode[0]);
    // console.log(pin.passCode[1]);
    // console.log(pin.passCode[2]);
    // console.log(pin.passCode[3]);
    // console.log(pin.passCode[4]);
    // console.log(pin.passCode[5]);
    makeVerifyAgentRequest();

    // setIsShow({
    //     isShowBankTypeScreen:false,
    //     isShowAccountNoScreen:false,
    //     isShowAmountScreen:false,
    //     isShowPinScreen:false,
    //     isShowOtpScreen:true,
    //     isShowDialogScreen:false
    // }); 



  };

  const _onPressOtpSave = () => {
    // console.log(pin.otpCode);
    // console.log(pin.otpCode[0]);
    // console.log(pin.otpCode[1]);
    // console.log(pin.otpCode[2]);
    // console.log(pin.otpCode[3]);
    // console.log(pin.otpCode[4]);
    // console.log(pin.otpCode[5]);
    makeVerifyOtpCashWDLDTPRequest();

    // setIsShow(
    //   {

    //     isShowBankTypeScreen:false,
    //     isShowAccountNoScreen:false,
    //     isShowAmountScreen:false,
    //     isShowPinScreen:false,
    //     isShowOtpScreen:true,
    //     isShowDialogScreen:true

    //   }
    // );
  };

  const okDialog = () => {
    setIsShow({
      isShowDialogScreen: false
    });
    clearInputs();
    goToDashboard();

  };

  denoteList = [
    { id: 1, title: 2000, value: inputs.d2000 },
    { id: 2, title: 1000, value: inputs.d1000 },
    { id: 3, title: 500, value: inputs.d500 },
    { id: 4, title: 200, value: inputs.d200 },
    { id: 5, title: 100, value: inputs.d100 },
    { id: 6, title: 50, value: inputs.d50 },
    { id: 7, title: 20, value: inputs.d20 },
    { id: 8, title: 10, value: inputs.d10 }

  ];

  const fetchQrDetails = async (data) => {
    data = data.split('-');
    if (data.length !== 0) {
      //console.log(data);
      try {
        console.log(data);
        console.log(data.length);


        let accNo = data[0].trim();
        let mobileNo = data[1].trim();
        let accHolderName = data[2].trim();

        makeIsValidAccountNumberScanPayRequest(accNo, mobileNo, accHolderName);

      } catch (exception) {
        console.log("Exception: " + exception);
        alert("QR Not Allowed");

      }


    } else {

      alert("QR Not Allowed");
    }
  };


  ////----- Api ---- /////

  const makeCheckCustomerAccountNumberRequest = () => {
    setLoading(true);

    paymentOperationController.makeIsValidCustomerAccountNumber(inputs.accountNo)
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
          // 
          //  alert(decrypt.message);

          // clearInputs();
          setCustAccDetails(decrypt);
          setInputs({
            beneficiaryName: decrypt.accountHolderName,
            accountNo: decrypt.accountNumber,
            userCustID: decrypt.cust_id,
            userAccType: decrypt.account_Type

          });

          //setInputs(inputs.beneficiaryName==="Lalit T");
          setIsShow({
            isShowBankTypeScreen: false,
            isShowAccountNoScreen: false,
            isShowAmountScreen: true,
          });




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

              { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
            ]);
          } else {
            alertDialog(err);
          }

        });


  };
  const makeCheckAgentAccountBalanceRequest = () => {
    setLoading(true);

    paymentOperationController.makeRequestForCheckAgentAccountBalance(inputs.accountNo, inputs.amount)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alertDialog(decrypt.message);
          // 
          // alert(decrypt.message);

          // clearInputs();


          // //clearInputs();
          setIsShow({
            isShowBankTypeScreen: false,
            isShowAccountNoScreen: false,
            isShowAmountScreen: false,
            isShowAmountDenoteScreen: true,
            isShowPinScreen: false,
          });
          // setInputs({
          //   amount:inputs.amount
          // });



        } else {

          console.log(decrypt);
          // clearPin();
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

              { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
            ]);
          } else {
            alertDialog(err);
          }


        });


  };
  const makeVerifyAgentRequest = () => {
    setLoading(true);

    paymentOperationController.makeRequestForVerifyAgentPIN(inputs.userCustID, inputs.accountNo, inputs.amount, pin.passCode)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          // alertDialog(decrypt.message);
          // 
          alert(decrypt.message);


          setIsShow({
            isShowBankTypeScreen: false,
            isShowAccountNoScreen: false,
            isShowAmountScreen: false,
            isShowPinScreen: false,
            isShowOtpScreen: true,
            isShowDialogScreen: false
          });




        } else {

          console.log(decrypt);
          clearPin();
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

              { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
            ]);
          } else {
            alertDialog(err);
          }

        });


  };
  const makeAgentResendOtp = () => {
    setLoading(true);

    paymentOperationController.makeRequestForAgentResendOTPToCustomer(inputs.userCustID)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          alert(decrypt.message);
        } else {
          console.log(decrypt);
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

              { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
            ]);
          } else {
            alertDialog(err);
          }

        });


  };

  /// scan pay
  const makeIsValidAccountNumberScanPayRequest = async (accNo, mobileNo, accHolderName) => {
    let custAcc = await storageUtils.getAccountNumber();
    console.log(custAcc);
    if (accNo == custAcc) {


      Alert.alert(STRING.ALERT, 'Same Account Transfer Not Allowed', [

        {
          text: 'OK', onPress: () => {
            setIsShow({
              isShowSelectEnterOrByQrScanScreen: true

            });
          }
        },
      ]);

    } else {
      setLoading(true);

      paymentOperationController.makeIsValidCustomerAccountNumber(accNo)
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
            // 
            //  alert(decrypt.message);

            // clearInputs();
            setCustAccDetails(decrypt);
            setInputs({
              beneficiaryName: decrypt.accountHolderName,
              accountNo: decrypt.accountNumber,
              userCustID: decrypt.cust_id,
              userAccType: decrypt.account_Type,

            });

            //setInputs(inputs.beneficiaryName==="Lalit T");
            setIsShow({
              isShowBankTypeScreen: false,
              isShowAccountNoScreen: false,
              isShowAmountScreen: true,
            });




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

                { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
              ]);
            } else {
              alertDialog(err);
            }

          });
    }


  };

  ////
  const makeVerifyOtpCashWDLDTPRequest = () => {
    setLoading(true);

    paymentOperationController.makeRequestForVerifyOtpCashWdlDtp(inputs.amount, inputs.accountNo, inputs.nd2000, inputs.nd1000, inputs.nd500, inputs.nd200, inputs.nd100, inputs.nd50, inputs.nd20, inputs.nd10, pin.otpCode)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setDialogMsg(decrypt.message);
         // appUtil.textToSpleech(decrypt.message);
          

          setIsShow(
            {

              isShowBankTypeScreen: false,
              isShowAccountNoScreen: false,
              isShowAmountScreen: false,
              isShowPinScreen: false,
              isShowOtpScreen: true,
              isShowDialogScreen: true

            }
          );
          // alert(decrypt.message); 
        } else {
          if(decrypt.message===userMessages.PIN_NOT_SET){
            clearPin();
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

              { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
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
        {
          isShow.isShowQrScreen && (
            <View style={{ height: height, width: width, backgroundColor: COLORS.red, padding: 0 }}>
              <QrScreen
                scandata={data => fetchQrDetails(data)}

              />
            </View>
          )
        }
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20, marginEnd: 3, flex: 0, justifyContent: 'center' }}>


            {
              isShow.isShowSelectEnterOrByQrScanScreen && (
                <View style={styles.mainBodyContainer}>
                  <Text style={[styles.titleText,]}>{title.selectModeTitle}</Text>
                  <TouchableOpacity
                    style={[styles.buttonBox, { backgroundColor: 'rgba(147,238,130,0.5)' }]}
                    onPress={() => {
                      setIsShow({
                        isShowSelectEnterOrByQrScanScreen: false,
                        isShowAccountNoScreen: true,
                      });
                    }}
                  >
                    <Image
                      source={require('../../assets/icons/pay.png')}
                      style={{ width: 75, height: 75 }}
                    />
                    <Text style={styles.buttonText}>Click Here To Enter Recipient</Text>
                    <Text style={styles.buttonText}>{title.enterTitle}</Text>
                  </TouchableOpacity>
                  <Text style={styles.titleText}>------- OR -------</Text>
                  <TouchableOpacity
                    style={[styles.buttonBox, { backgroundColor: 'rgba(201,238,130,0.5)' }]}
                    onPress={() => {
                      setIsShow({
                        isShowQrScreen: true
                      })
                    }}
                  >
                    <Image
                      source={require('../../assets/icons/qr-code-scan.png')}
                      style={{ width: 75, height: 75 }}
                    />
                    <Text style={styles.buttonText}>Click Here To</Text>
                    <Text style={styles.buttonText}>{title.scanTitle}</Text>

                  </TouchableOpacity>


                </View>

              )
            }




            {
              isShow.isShowAccountNoScreen && (
                <View >

                  <Input
                    iconName={"bank-outline"}
                    keyboardType="numeric"
                    onChangeText={text => handleOnchange(text, 'accountNo')}
                    onFocus={() => handleError(null, 'accountNo')}

                    label={"Account Number*"}
                    placeholder="Enter Account Number"

                    error={errors.accountNo}
                    maxLength={20}
                    value={inputs.accountNo}
                  />
                  <Button title={"Submit"} onPress={validateAccountNo} />

                </View>

              )
            }

            {
              isShow.isShowAmountScreen && (
                <View  >

                  {/*  <Input 
                                    label={"Account Number"}
                                    iconName={"bank-outline"}
                                    value = {inputs.accountNo}
                                    //for  edit input disbled
                                    editable={false}
                                    selectTextOnFocus={false}
                                />
                                <Input 
                                    label={"Account Name"}
                                    iconName={"account-outline"}
                                    value = {inputs.beneficiaryName}
                                    //for  edit input disbled
                                    editable={false}
                                    selectTextOnFocus={false}
                                /> */}
                  <View style={styles.dataBox}>
                    <Text style={styles.dataText}>Account Type: </Text>
                    <Text style={styles.dataText}>{custAccDetails.account_Type} </Text>
                  </View>
                  <View style={styles.dataBox}>
                    <Text style={styles.dataText}>Account Number: </Text>
                    <Text style={styles.dataText}>{custAccDetails.accountNumber} </Text>
                  </View>
                  <View style={styles.dataBox}>
                    <Text style={styles.dataText}>Account Holder Name: </Text>
                    <Text style={styles.dataText}>{custAccDetails.accountHolderName} </Text>
                  </View>
                  <View style={styles.dataBox}>
                    <Text style={styles.dataText}>Transaction Type: </Text>
                    <Text style={styles.dataText}>{txnType} </Text>
                  </View>
                  <Input
                    keyboardType="numeric"
                    onChangeText={text => handleOnchange(text, 'amount')}
                    onFocus={() => handleError(null, 'amount')}

                    label={"Amount*"}
                    placeholder="Enter the amount"
                    error={errors.amount}
                    maxLength={maxAmtLenVal}
                    value={inputs.amount}

                  />
                  <Button title={"Submit"} onPress={validateAmount} />

                </View>

              )
            }
            {
              isShow.isShowAmountDenoteScreen && (
                <View style={{ flex: 0 }}>
                  <View style={{ flexDirection: 'row', height: "5%" }}>
                    <View style={{ flex: 1 }}
                    >
                      <Text style={{ fontSize: 14, color: COLORS.dark1, fontWeight: 700 }}>Denomination</Text>
                    </View>
                    <View style={{ flex: 1 }}
                    >
                      <Text style={{ fontSize: 14, color: COLORS.dark1, fontWeight: 700 }}>{"\t"}No. Of Notes</Text>
                    </View>
                    <View style={{ flex: 1 }}
                    >
                      <Text style={{ fontSize: 14, color: COLORS.dark1, fontWeight: 700 }}>{"\t\t"}Amount</Text>
                    </View>


                  </View>
                  <View style={{ height: "75%" }}>
                    <ScrollView >
                      {denoteList.map((num, i) => {
                        return (

                          <View style={{ marginTop: 10, flexDirection: 'row', justifyContent: 'space-between' }} key={i}>
                            <View style={{ width: '30%', backgroundColor: COLORS.darkLight, borderRadius: 10, justifyContent: 'center', alignItems: 'center' }}
                            >
                              <Text style={{ fontSize: 18, color: COLORS.dark1, fontWeight: 700 }}>{num.title}</Text>
                            </View>
                            <View style={{ width: '35%', flexDirection: 'row', backgroundColor: COLORS.white, justifyContent: 'flex-start', alignItems: 'flex-start' }}
                            >
                              <Image
                                source={require('../../assets/icons/x.png')}
                                style={{ width: 18, height: 18, alignSelf: 'center' }}
                              />
                              <View style={{ width: '80%' }}>
                                <TextInput
                                  keyboardType="numeric"
                                  mode='outlined'
                                  maxLength={5}
                                  onChangeText={text => handleOnchangeDenote(text, num.id)}
                                  value={num.value}


                                />
                              </View>

                            </View>
                            <View style={{ width: '30%', backgroundColor: COLORS.darkLight, borderRadius: 10, justifyContent: 'center', alignItems: 'center' }}
                            >
                              <Text style={{ fontSize: 12, color: COLORS.dark1, fontWeight: 700 }}>{num.value}</Text>
                            </View>
                          </View>




                        );
                      })
                      }
                      <View style={{ height: 100 }} />

                    </ScrollView>
                  </View>
                  <View style={{ height: "20%", marginTop: 10 }}>
                    <View style={{ height: "40%", flexDirection: 'row', justifyContent: 'space-between' }}>
                      <Text style={{
                        width: '40%', fontSize: 18, color: COLORS.dark1, fontWeight: 700,
                        justifyContent: 'center', alignSelf: 'center'
                      }}
                      >Total Amount </Text>
                      <View style={{
                        width: '40%', backgroundColor: COLORS.darkLight,
                        borderRadius: 10, justifyContent: 'center', alignItems: 'center'
                      }}
                      >
                        <Text style={{ fontSize: 12, color: COLORS.dark1, fontWeight: 700 }}
                        >{inputs.totalAmount}</Text>
                      </View>
                    </View>
                    <View style={{ height: "10%", flexDirection: 'row', justifyContent: 'space-between' }}>
                      <View style={{ width: '40%' }}><Button title={'Reset'} onPress={clearDenote} /></View>
                      <View style={{ width: '40%' }}><Button title={'Submit'} onPress={submitDenote} /></View>

                    </View>
                  </View>


                </View>

              )
            }
            {
              isShow.isShowPinScreen && (
                <View style={styles.mainBodyContainer}>
                  {/*  <View>
                                <View style={[styles.dataBox,{}]}>
                                    <Text style={styles.dataText}>Account Type: </Text>
                                    <Text style={styles.dataText}>PPD </Text>
                                </View>
                                <View style={styles.dataBox}>
                                    <Text style={styles.dataText}>Account Number: </Text>
                                    <Text style={styles.dataText}>{inputs.accountNo} </Text>
                                </View>
                                <View style={styles.dataBox}>
                                    <Text style={styles.dataText}>Account Holder Name: </Text>
                                    <Text style={styles.dataText}>Raj Thakur </Text>
                                </View>
                                <View style={styles.dataBox}>
                                    <Text style={styles.dataText}>Transaction Type: </Text>
                                    <Text style={styles.dataText}>DPT </Text>
                                </View>


                              </View> */}
                  <View style={{ flex: 0 }}>
                    <Otp
                      label={title.enterPinTitle}
                      PressableHint={STRING.CURENCCY_SYMBOL + inputs.amount}
                      NoOfPin={pin.passCode}
                      onChange={pin => _onChange(pin, 'passCode')}
                      onPressSave={() => _onPressSave()}
                      isDisbleOnPressSave={isDisbleButton}
                    />


                  </View>


                </View>

              )
            }
            {
              isShow.isShowOtpScreen && (
                <View  >

                  <Otp
                    label={"Enter OTP"}
                    hint={"Otp is send to customer mobile number"}
                    PressableHint={"Resend OTP"}
                    onPressHint={() => { makeAgentResendOtp() }}
                    NoOfPin={pin.otpCode}
                    onChange={pin => _onChange(pin, 'otpCode')}
                    onPressSave={() => _onPressOtpSave()}
                    isDisbleOnPressSave={isDisbleButton}
                  />





                </View>

              )
            }








          </View>
          {isShow.isShowDialogScreen && (
            /*  <CustomAlertDialog
              showDialog={isShow}
              title={"Alert"}
              message={pin.passCode} 
              showConfirmButton={true}
              confirmText={"Ok"}
              onConfirmPressed={()=>okDialog()}
              /> */
            <ImageAlertDialog
              imageName={imageName}
              imageHeight={150}
              imageWidth={150}
              messageTitle={dialogMsg}
              //messageText={null}
              messageText={pin.passCode}
              onPress={() => okDialog()}
            />

          )}


        </View>

        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>

  )
}

export default CashDepositeAndWithdrawalScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    alignItems: 'center',
    justifyContent: 'center'

  },
  titleText: {
    fontSize: 20,
    color: COLORS.dark1,
    fontWeight: 700,
    marginVertical: 10

  },
  buttonBox: {

    width: width - 50,
    height: 150,
    borderRadius: 10,
    alignItems: 'center',
    justifyContent: 'center',
    borderColor: COLORS.dark1,
    borderWidth: 2



  },
  buttonText: {
    fontSize: 16,
    color: COLORS.dark1,
    fontWeight: 500


  },
  dataBox: {
    flexDirection: 'row',
    paddingVertical: 5
  },
  dataText: {

    color: COLORS.dark1
  }

})


