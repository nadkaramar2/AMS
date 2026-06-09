import {
  StyleSheet, Text, View, Dimensions, Keyboard, BackHandler,
  SafeAreaView, ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import Input from '../../components/Input';
import Button from '../../components/Button';
import { AuthenticationContoller } from '../../controllers/AuthenticationController';
import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import STRING from '../../constants/string';

const { width, height } = Dimensions.get('window');
var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);
const UpgradeTier = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const [inputs, setInputs] = useState({
    ssnNo: ''

  });
  const [errors, setErrors] = useState({});
  const [loading, setLoading] = useState(false);

  const goToDashboardScreen = () => {
    //go to login screen
    navigation.goBack();
  };
  const goToUpgradeScreen = () => {
    //go to go To Upgrade Tier Screen screen
    navigation.navigate('CameraScreen', { name: 'tier2' });
  };
  const handleOnchange = (text, input) => {

    setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {
    setInputs(inputs.ssnNo = '');
  };
  const validate = async () => {
    Keyboard.dismiss();
    let isValid = true;
    if (!inputs.ssnNo) {
      handleError('SSN number is required', 'ssnNo');
      isValid = false;
    }
    if (isValid) {

      makeSaveBvnNo();
      //clearInputs();
      //goToUpgradeScreen();
    }
  };
  ///////Api////////////////////////////////////////////////////////////
  const makeSaveBvnNo = () => {
    setLoading(true);
    authenticationContoller.makeSubmitBNVNoRequest(inputs.ssnNo)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          //console.log(decrypt.message);
          goToUpgradeScreen();
        } else {

          console.log(decrypt.message);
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
  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goToDashboardScreen() },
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
          <Topbar onPress={goToDashboardScreen} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20, marginEnd: 10 }}>

            <Input

              keyboardType="numeric"
              onChangeText={text => handleOnchange(text, 'ssnNo')}
              onFocus={() => handleError(null, 'ssnNo')}
              // iconName={"account-outline"}
              label={"SSN No. *"}
              placeholder="Enter your SSN number"
              error={errors.ssnNo}
              maxLength={10}
              value={inputs.ssnNo}

            />
            <Button title={"Submit"} onPress={() => { validate() }} />
          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>
  )
}

export default UpgradeTier

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }

})