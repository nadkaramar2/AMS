import {
  BackHandler, StyleSheet, Text, View, Dimensions, Alert,
  SafeAreaView, ScrollView, ImageBackground
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Input from '../../components/Input';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';
import { AuthenticationContoller } from '../../controllers/AuthenticationController';
import { useIsFocused } from "@react-navigation/native";
import ApiMessages from '../../messages/ApiMessages';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import Loader from '../../components/Loader';
import STRING from '../../constants/string';


const { width, height } = Dimensions.get('window');
var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);

const AddressSignUpScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [inputs, setInputs] = useState({
    addressLine1: '',
    addressLine2: '',
    addressLine3: '',
    country: '',
    state: '',
    city: '',
    pinCode: ''
  });
  const [errors, setErrors] = useState({});
  const [SelectData, setSelectData] = useState({
    countryLable: '',
    countryValue: '',
    stateLable: '',
    stateValue: '',
    cityLable: '',
    cityValue: ''
  });

  const [arr, setArr] = useState({
    countryList: []

  });
  const [stateList, setStateList] = useState([]);
  const [cityList, setCityList] = useState([]);
  const [loading, setLoading] = useState(false);


  const goToLogin = () => {
    //go to login screen
    navigation.navigate('LoginScreen');
  };
  const goToSetPasswordScreen = () => {
    //go to Address screen
    navigation.navigate('SetPasswordScreen');
  };
  const handleOnchange = (text, input) => {
    if (input === 'pinCode') {
      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
    } else if (input === 'country') {

      setSelectData({
        countryLable: text.label,
        countryValue: text.value
      });
      setInputs(prevState => ({ ...prevState, [input]: text.label }));

      let id = text.value;
      makeStateListRequest(id);
    } else if (input === 'state') {

      setSelectData({

        stateLable: text.label,
        stateValue: text.value

      });
      setInputs(prevState => ({ ...prevState, [input]: text.label }));
      makeCityListRequest(text.value);
    } else if (input === 'city') {
      setSelectData({
        cityLable: text.label,
        cityValue: text.value

      });
      setInputs(prevState => ({ ...prevState, [input]: text.label }));
    } else {
      setInputs(prevState => ({ ...prevState, [input]: text }));
    }
  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {
    setInputs(inputs.addressLine1 = '');
    setInputs(inputs.addressLine2 = '');
    setInputs(inputs.addressLine3 = '');
    setInputs(inputs.country = '');
    setInputs(inputs.state = '');
    setInputs(inputs.city = '');
    setInputs(inputs.pinCode = '');

  };
  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!inputs.addressLine1) {
      handleError('Address line 1 is required', 'addressLine1');
      isValid = false;
    }

    if (!inputs.country) {
      handleError('Country is required', 'country');
      isValid = false;
    }

    if (!inputs.state) {
      handleError('State is required', 'state');
      isValid = false;
    }

    if (!inputs.city) {
      handleError('City is required', 'city');
      isValid = false;
    }

    if (!inputs.pinCode) {
      handleError('Pin code is required', 'pinCode');
      isValid = false;
    }

    if (isValid) {
      makeAddressInfoSaveRequest();
      clearInputs();
      // goToSetPasswordScreen();

    }

  };
  const countryData = [
    { label: 'India', value: '1' },
    { label: 'Nigeria', value: '2' }
  ];
  const stateData = [
    { label: 'Maharastra', value: '1' },
    { label: 'Karnataka', value: '2' }
  ];

  const cityData = [
    { label: 'Banglore', value: '1' },
    { label: 'Mumbai', value: '2' }
  ];

  ///////////Api////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeCountryListRequest();

    }

  }, [isFocused]);


  const makeCountryListRequest = () => {
    setLoading(true);

    authenticationContoller.makeCountryNameListRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          var arrSize = decrypt.countryList.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {

              tempArr.push(
                {
                  label: decrypt.countryList[i].countryName,
                  value: decrypt.countryList[i].countryId
                }

              );

            }
            setArr({ countryList: tempArr });
            // console.log(accTypeList.length);
          } else {
            console.log(decrypt);
            clearInputs();
            alert(decrypt.message);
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

  const makeStateListRequest = (state) => {
    setLoading(true);

    authenticationContoller.makeStateNameListRequest(state)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          var arrSize = decrypt.stateList.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {

              tempArr.push(
                {
                  label: decrypt.stateList[i].stateName,
                  value: decrypt.stateList[i].stateId
                }
              );

            }
            setStateList(tempArr);
            // setArr({stateList:tempArr});
            // console.log(accTypeList.length);    
          } else {
            console.log(decrypt);
            clearInputs();
            alert(decrypt.message);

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

  const makeCityListRequest = (city) => {
    setLoading(true);

    authenticationContoller.makeCityNameListRequest(city)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //  console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          var arrSize = decrypt.cityList.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              tempArr.push(
                { label: decrypt.cityList[i].cityName, value: decrypt.cityList[i].cityId }
              );

            }
            setCityList(tempArr);
            //setArr({cityList:tempArr,});
            // console.log(accTypeList.length);

          } else {
            console.log(decrypt);
            clearInputs();
            alert(decrypt.message);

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

  const makeAddressInfoSaveRequest = () => {
    setLoading(true);

    authenticationContoller.makeAddressInfoSaveRequest(inputs.addressLine1, inputs.addressLine2, inputs.addressLine3,
      inputs.country, inputs.state, inputs.city, inputs.pinCode)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        /// console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          //alertDialog(decrypt.message);
          goToSetPasswordScreen();
        } else {

          console.log(decrypt.message);
          alertDialog(decrypt.message);
          // clearInputs();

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

      { text: 'OK', onPress: () => goToLogin() },
    ]);

  };
  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('AmsApp/src/assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToLogin} />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ paddingTop: 10, flex: 1, flexDirection: 'column', }}>
            {/* <Text style={{flex:0,fontSize:40,color:COLORS.dark1,fontWeight:'700',alignSelf:'center',justifyContent:'center'}}>Register</Text> */}
            <ScrollView style={{ marginTop: 5, flex: 3, }} >
              <View style={styles.bodyContainer}>
                <Input
                  onChangeText={text => handleOnchange(text, 'addressLine1')}
                  onFocus={() => handleError(null, 'addressLine1')}
                  // iconName={"account-outline"}
                  label={'Address Line 1*'}
                  placeholder="Enter your address line 1"
                  error={errors.addressLine1}
                  maxLength={320}
                  value={inputs.addressLine1}
                />
                <Input
                  onChangeText={text => handleOnchange(text, 'addressLine2')}
                  onFocus={() => handleError(null, 'addressLine2')}
                  // iconName={"account-outline"}
                  label={'Address Line 2'}
                  placeholder="Enter your address line 2"
                  error={errors.addressLine2}
                  maxLength={320}
                  value={inputs.addressLine2}
                />
                <Input
                  onChangeText={text => handleOnchange(text, 'addressLine3')}
                  onFocus={() => handleError(null, 'addressLine3')}
                  // iconName={"account-outline"}
                  label={'Address Line 3'}
                  placeholder="Enter your address line 3"
                  error={errors.addressLine3}
                  maxLength={320}
                  value={inputs.addressLine3}
                />


                <DropDown
                  label={"Country*"}
                  placeholder="Select your country"
                  data={arr.countryList}
                  //  value={SelectData.countryValue}
                  labelField="label"
                  valueField="value"
                  error={errors.country}
                  onChange={(text) => { handleOnchange(text, 'country') }}
                  onFocus={() => handleError(null, 'country')}

                />



                <DropDown
                  label={"State*"}
                  placeholder="Select your state"
                  data={stateList}
                  //value={SelectData.stateValue}
                  labelField="label"
                  valueField="value"
                  error={errors.state}
                  onChange={(text) => { handleOnchange(text, 'state'); }}
                  onFocus={() => handleError(null, 'state')}

                />
                <DropDown
                  label={"City*"}
                  placeholder="Select your city"
                  data={cityList}
                  // value={SelectData.cityValue}
                  labelField="label"
                  valueField="value"
                  error={errors.city}
                  onChange={(text) => { handleOnchange(text, 'city'); }}
                  onFocus={() => handleError(null, 'city')}

                />
                <Input
                  keyboardType="numeric"
                  onChangeText={text => handleOnchange(text, 'pinCode')}
                  onFocus={() => handleError(null, 'pinCode')}
                  // iconName={"phone-outline"}
                  label={'Pin Code*'}
                  placeholder="Enter your area pin code"
                  error={errors.pinCode}
                  maxLength={10}
                  value={inputs.pinCode}
                />




              </View>

            </ScrollView>
            <View style={{ flex: 0, paddingStart: 20, paddingEnd: 25, }}>
              <Button title={'Save And Continue'} onPress={() => { validate(); }} />
            </View>

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>
  )
}

export default AddressSignUpScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  bodyContainer: {
    paddingStart: 20,
    paddingEnd: 25,
    marginBottom: 200
  }
})