import {
    StyleSheet, View, SafeAreaView, BackHandler,Text,
    ImageBackground, Alert, Dimensions,TouchableOpacity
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
import Otp from '../../../components/Otp';
import { MultiCurrencyController } from '../../../controllers/MultiCurrencyController';
import { AesUtils } from '../../../utils/AesUtils';
import userMessages from '../../../messages/user';
import ErrorMessage from '../../../messages/ErrorMessage';
import { useIsFocused } from "@react-navigation/native";
import ApiMessages from '../../../messages/ApiMessages';
const { width, height } = Dimensions.get('window');
var multiCurrencyController = new MultiCurrencyController();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);

const TransferCurrencyScreen = (props,{navigation}) => {
  

    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
      }, []);
      const [showScreen,setShowScreen] = useState({
        transferCurrencyScreen:true,
        pinScreen:false
      });
  
  
      const [pin, setPin] = useState({
        passCode: ['', '', '', '']
    });
    const [isDisbleButton, setIsDisbleButton] = useState(true);
  

      const [accNameLable, setAccNameLable] = useState('');
      const [accNameValue, setAccNameValue] = useState('');
      const [errors, setErrors] = useState({});
      const [inputs, setInputs] = useState({
       
        amount: '',
        fromAcc:'',
        toAcc:'',
      });
      const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
      const [multiCurrencyCodeList, setMultiCurrencyCodeList] = useState([]);
    const [loading, setLoading] = useState(false);
    const goToDashboard = () => {
        //go to dashboard screen
        props. navigation.goBack();
    };

    const handleOnchange = (text, input) => {
        if ( input === 'amount') {
          let newValue = text.replace(/[^0-9.]/g, '').replace(/(\..*?)\..*/g, '$1');
          newValue =
              newValue.indexOf('.') !== -1
                  ? newValue.slice(0, newValue.indexOf('.') + 3)
                  : newValue;

          if (newValue.indexOf('.') !== -1) {
              var len = newValue.length + 1;
              setMaxAmtLenVal(len);
          } else {
              setMaxAmtLenVal(7);
          }
          setInputs(prevState => ({ ...prevState, [input]: newValue }));
          } else{
        //setAccNameLable(text.label);
        //setAccNameValue(text.value);
        setInputs(prevState => ({ ...prevState, [input]: text.label }));
       }  
    
      };
      const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
      };
    
      const clearInputs = () => {
      //  setAccNameLable('');
       // setAccNameValue('');
       setInputs('');
    
      };
      const validate = async () => {
        // Keyboard.dismiss();
        let isValid = true;
        if (!inputs.fromAcc) {
          handleError('from account is required', 'fromAcc');
          isValid = false;
        }
        if (!inputs.toAcc) {
          handleError('To account is required', 'toAcc');
          isValid = false;
        }
        if(inputs.fromAcc===inputs.toAcc){
          handleError('from and to account are same', 'toAcc');
          isValid = false;
        }
        if (!inputs.amount) {
            handleError('Amount is required', 'amount');
            isValid = false;
      
        }
      
        //   if (inputs.amount % 10 !== 0) {
      
        //     handleError('Amount is required multiple of 10', 'amount');
        //     isValid = false;
      
        //   }
      
    
        // if (!accNameLable) {
        //   handleError('Account type is required', 'accNameLable');
        //   isValid = false;
        // }
       
        if (isValid) {
          //console.log("l:  " + accNameLable);
          //console.log("v:  " + accNameValue);
          console.log("fromAcc:  " + inputs.fromAcc);
          console.log("toAcc:  " + inputs.toAcc);
          console.log("amt:  " + inputs.amount);

    
         
        //  clearInputs();
          gotoConfirm();
        }
    
      };
      const onPressCancel=()=>{
        props.navigation.navigate('MultiCurrencyDashboard');

      };
      const gotoConfirm=()=>{

        setShowScreen({
          transferCurrencyScreen:false,
          pinScreen:true
         });
      };
      const onPressChangeAmt=()=>{
       // clearInputs();
       setInputs(prevState => ({ ...prevState, ['amount']: ''}));
      };
    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [

            { text: 'OK', onPress: () => goToDashboard() },
        ]);

    };
    const accTypeList = [
        { label: '1000000541USD' ,value:'1000000541USD'},
        { label: '1000000541AUD', value:'1000000541AUD'},
        { label: '1000000541CNY', value:'1000000541CNY'}
    
    ];
    const clearPin = () => {
  
      setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
  
  
  };
  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
        setIsDisbleButton(false);
    } else {
        setIsDisbleButton(true);
    }
  };
  
  
  const _onPressSave = () => {
    console.log(pin.passCode);
    makeRequestforTransferCurrency();
  //  gotoSuccessScreen();
  //  clearPin();
  //  clearInputs();
  
  };
  const gotoSuccessScreen=()=>{
    setShowScreen({
      transferCurrencyScreen:true,
      pinScreen:false
    });
    props.navigation.navigate('TransferCurrSuccessScreen',{transferCurrSuccess:{fromAcc:inputs.fromAcc,toAcc:inputs.toAcc,amt:inputs.amount}});

      
  };
  ///APII
  const isFocused = useIsFocused();

  useEffect(() => {
   
    if (isFocused) {
        ///Api
       makeRequestforMultiCurrencyWalletAccountTypeList();
    }

  }, [isFocused]);
  const makeRequestforMultiCurrencyWalletAccountTypeList=()=>{
    setLoading(true);
    multiCurrencyController.makeLoadMoneyCurrencyListRequest()
  .then(async (response) => {
    setLoading(false);

   
    let iv = await storageUtil.getIv();
    let pharse = await storageUtil.getPharse();
    const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
    console.log(decrypt);
    let code = decrypt.code;
    if (ApiMessages.SUCCESS_CODE === code) {
        ///Add Sucess

        var arrSize = decrypt.currencyCode.length;
        if (arrSize !== 0) {
          let tempArr = [];

          for (var i = 0; i < arrSize; i++) {
            // console.log(decrypt.accountType[i]);

            tempArr.push(
              { 
                label: decrypt.currencyCode[i] ,
                value:decrypt.currencyCode[i]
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

  const makeRequestforTransferCurrency=()=>{
    setLoading(true);
    multiCurrencyController.makeTransferCurrencyRequest(inputs.fromAcc,inputs.toAcc,inputs.amount,pin.passCode)
  .then(async (response) => {
    setLoading(false);

   
    let iv = await storageUtil.getIv();
    let pharse = await storageUtil.getPharse();
    const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
    console.log(decrypt);
    let code = decrypt.code;
    if (ApiMessages.SUCCESS_CODE === code) {
        ///Add Sucess

        gotoSuccessScreen();
        clearPin();
       
       
     
        
    } else {
           
 
      clearInputs();
      clearPin();

      console.log(decrypt);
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
            visible={true}
            onPress={goToDashboard}
          />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ paddingHorizontal: 20, marginEnd: 10, flex: 1 }}>
            {
              showScreen.transferCurrencyScreen && (
                <>
                     <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Transfer Currency</Text>
                  <View style={styles.mainBodyContainer}>
                  <DropDown
                      label={"From Account*"}
                      placeholder="Select Currency Account"
                      data={multiCurrencyCodeList}
                    value={inputs.fromAcc}
                      labelField="label"
                      valueField="value"
                      error={errors.fromAcc}
                      onChange={text => handleOnchange(text, 'fromAcc')}
                      onFocus={() => handleError(null, 'fromAcc')}

                    />
                    <DropDown
                      label={"To Account*"}
                      placeholder="Select Currency Account"
                      data={multiCurrencyCodeList}
                    value={inputs.toAcc}
                      labelField="label"
                      valueField="value"
                      error={errors.toAcc}
                      onChange={text => handleOnchange(text, 'toAcc')}
                      onFocus={() => handleError(null, 'toAcc')}

                    />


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
                    
                    




                  </View>
                  <View style={{
                  flexDirection:'row',
                  justifyContent:'space-between'
                  }}
                  >
                      <View style={{width:'30%'}}>
                          <Button title={"Cancel"}  onPress={()=>onPressCancel()}/>
                      </View>
                      <View style={{width:'30%'}}>
                          <Button title={"Confirm"} onPress={validate} />
                      </View>
                      <View style={{width:'30%'}}>
                          <Button title={"Change Amount"} onPress={()=>{onPressChangeAmt()}} />
                      </View>
                  


                  </View>
                </>
              )
            }
            {
            showScreen.pinScreen &&(
              <View style={{ flex: 0 }}>
              <Otp
                label={"Enter your PIN"}
              //  PressableHint={STRING.CURENCCY_SYMBOL + inputs.amount}
                NoOfPin={pin.passCode}
                onChange={pin => _onChange(pin, 'passCode')}
                onPressSave={() => _onPressSave()}
                isDisbleOnPressSave={isDisbleButton}
              />


            </View>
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

export default TransferCurrencyScreen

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
        marginTop:50
      }
})