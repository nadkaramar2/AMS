import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, Image, BackHandler,
  Alert, ScrollView, ImageBackground
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import Input from '../../components/Input';
import Button from '../../components/Button';
import COLORS from '../../constants/colors';
import ApiMessages from '../../messages/ApiMessages';
import { PrePaidOperationController } from '../../controllers/PrePaidOperationController';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import STRING from '../../constants/string';


const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);


const DyanamicQrScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [isShow, setIsShow] = useState({
    isShowAmountScreen: true,
    isShowDynamicQrScreen: false
  });
  const [inputs, setInputs] = useState({
    amount: ''
  });
  const [errors, setErrors] = useState({});
  const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
  const [qr, setQr] = useState(null);
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  const handleOnchange = (text, input) => {

    let newValue = text.replace(/[^0-9.]/g, '').replace(/(\..*?)\..*/g, '$1');
    newValue =
      newValue.indexOf('.') !== -1
        ?
        newValue.slice(0, newValue.indexOf('.') + 3)
        :
        newValue
      ;

    if (newValue.indexOf('.') !== -1) {
      var len = newValue.length + 1;
      setMaxAmtLenVal(len);
    } else {
      setMaxAmtLenVal(7);

    }
    setInputs(prevState => ({ ...prevState, [input]: newValue }));

  };

  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));

  };

  const clearInputs = () => {
    setInputs(inputs === '');

  };

  const validateAmount = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!inputs.amount) {
      handleError('Amount is required', 'amount');
      isValid = false;

    }

    if (isValid) {
      makeDynamicQrRequest();
      //clearInputs();
      /*  setIsShow({
           
            isShowAmountScreen:false,
            isShowDynamicQrScreen:true,
      }); */

    }

  };

  ////Api //////////////////////////
  const makeDynamicQrRequest = () => {
    setLoading(true);

    paymentOperationController.makeDynamicQr(inputs.amount)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setQr(decrypt.dynamicQrCodeImgUrl);
          setIsShow({
            isShowAmountScreen: false,
            isShowDynamicQrScreen: true
          });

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
        source={require('../../assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToDashboard} />
        </View>
        <View style={StyleUtils.middleContainer}>

          {
            isShow.isShowAmountScreen && (
              <View style={{ margin: 20 }}>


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
            isShow.isShowDynamicQrScreen && (

              <View style={styles.mainBodyContainer}>


                <Text style={{ fontSize: 26, color: COLORS.dark1, fontWeight: 500 }}>Amount</Text>
                <View style={{ flexDirection: 'row', marginVertical: 10, justifyContent: 'center', alignItems: 'center' }}>
                  <Image
                    source={require('../../assets/icons/currency-rupee.png')}
                    style={{ width: 25, height: 35, tintColor: COLORS.dark1 }}
                  />
                  <Text
                    style={{
                      marginStart: 5, fontSize: 28,
                      fontWeight: 800, color: COLORS.dark1
                    }}
                  >{inputs.amount}</Text>

                </View>
                <Image
                  source={{ uri: qr }}
                  style={{ width: 300, height: 300 }}
                />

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

export default DyanamicQrScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    margin: 20,
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center'
  }

})