import {
  StyleSheet, View, SafeAreaView, BackHandler,Text,
  ImageBackground, Alert, Dimensions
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
import ErrorMessage from '../../../messages/ErrorMessage';
import userMessages from '../../../messages/user';
import ApiMessages from '../../../messages/ApiMessages';
import { AesUtils } from '../../../utils/AesUtils';
import { MultiCurrencyController } from '../../../controllers/MultiCurrencyController';

const { width, height } = Dimensions.get('window');
var multiCurrencyController = new MultiCurrencyController();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);

const LoadMoneyConfirmation = (props,{navigation}) => {
  useEffect(() => {
      const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
      return () => backHandler.remove()
  }, []);

    const [showScreen,setShowScreen] = useState({
      conformation:true,
      pinScreen:false
    });


    const [pin, setPin] = useState({
      passCode: ['', '', '', '']
  });
  const [isDisbleButton, setIsDisbleButton] = useState(true);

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
 makeRequestforLoadMoneytxnDetails();
// gotoSuccessScreen();
 //clearPin();


};
  const [loading, setLoading] = useState(false);
  const goToDashboard= () => {
    //go to dashboard screen
   // props.navigation.navigate('LoadMoneySuccessful');
   props.navigation.navigate('Root');
  };
  const onPressCancel= () => {
    
      props.navigation.navigate('MultiCurrencyDashboard');
  };
  const onPressConfirm= () => {
   setShowScreen({
    conformation:false,
    pinScreen:true
   });
  //  props.navigation.navigate('LoadMoneySuccessful',{successData:{reqAmt:'2000.00',convAmt:'2500.00',transfertoCurr:'JPY',feeAmt:'23.00',gstAmount:'122.22',tcsAmt:'0',amtLoaded:'2500'}});
  };
  const onPressChangeAmt= () => {
   
    props.navigation.navigate('LoadMoneyScreen');
  };
  const gotoSuccessScreen=(successLoadMoneyTxnResData)=>{
    setShowScreen({
     conformation:true,
      pinScreen:false
    });
    props.navigation.navigate('LoadMoneySuccessful',{successLoadMoneyTxnResData});

  };


  const data=props.route.params.confirmResData;
  console.log(data);
  const alertDialog = (message) => {
      Alert.alert(STRING.ALERT, message, [

          { text: 'OK', onPress: () => goToDashboard() },
      ]);

  };
  const makeRequestforLoadMoneytxnDetails=()=>{
    setLoading(true);
    multiCurrencyController.makeLoadMoneyTransactionRequest(data.transferToCurrency,data.loadAmount,pin.passCode)
  .then(async (response) => {
    setLoading(false);

   
    let iv = await storageUtil.getIv();
    let pharse = await storageUtil.getPharse();
    const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
    console.log(decrypt);
    let code = decrypt.code;
    if (ApiMessages.SUCCESS_CODE === code) {
        ///Add Sucess

        gotoSuccessScreen(decrypt.loadMoneyTransactionResponse);
        clearPin();
       
       
     
        
    } else {
           
 
     // clearInputs();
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
          visible={false}
          onPress={goToDashboard}
        />
      </View>
      <View style={StyleUtils.middleContainer}>
        <View style={{ paddingHorizontal: 20, marginEnd: 10, flex: 1 }}>
             {
              showScreen.conformation && (<>
             
             <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Load Money Confirmation</Text>
         
        
          <View style={styles.mainBodyContainer}>
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>To Load Amount in Currency</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.loadAmount}</Text></View>

            </View>
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>Total INR Required</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.totalInrRequired}</Text></View>

            </View>
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>Transfer to Currency</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.transferToCurrency}</Text></View>

            </View>
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>Fee Amount</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.feeAmount}</Text></View>

            </View>
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>GST Amount</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.gstAmount}</Text></View>

            </View>
          
            <View style={styles.box}>
              <View style={styles.labelBox}><Text style={styles.text}>TCS Applicable On Amount</Text></View>
              <View style={styles.valueBox}><Text  style={styles.text}>{data.tcsAmount}</Text></View>

            </View>
            
          




          </View>
          <View style={{
           flexDirection:'row',
           justifyContent:'space-between'
          }}
          >
              <View style={{width:'30%'}}>
                  <Button title={"Cancel"} onPress={()=>{onPressCancel()}} />
              </View>
              <View style={{width:'30%'}}>
                  <Button title={"Confirm"}  onPress={()=>{onPressConfirm()}}/>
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
             //   PressableHint={STRING.CURENCCY_SYMBOL + inputs.amount}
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

export default LoadMoneyConfirmation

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
  marginTop:10,
  marginHorizontal:20
 
},
box:{
  marginTop:10,flexDirection:'row',justifyContent:'space-between'
},
labelBox:{
  borderColor:COLORS.dark1,borderWidth:1,borderRadius:10,backgroundColor:COLORS.darkLight,padding:10,width:'50%',alignItems:'center'
},
valueBox:{
  borderColor:COLORS.dark1,borderWidth:1,borderRadius:10,backgroundColor:COLORS.white,padding:10,width:'40%',alignItems:'flex-end'
},
text:{
  color:COLORS.dark1,
  fontWeight:'600'
}
})