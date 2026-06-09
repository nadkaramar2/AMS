import {
  BackHandler, StyleSheet, Text, View, Dimensions, Alert,
  SafeAreaView, ScrollView, KeyboardAvoidingView,
  ImageBackground, Image, Pressable
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Input from '../../components/Input';
import Button from '../../components/Button';

import DropDown from '../../components/DropDown';
import DateSelecter from '../../components/DateSelecter';
import STRING from '../../constants/string';
//icon
import maleIcon from '../../assets/icons/male.png';
import femaleIcon from '../../assets/icons/female.png';
import transgenderIcon from '../../assets/icons/transgender.png';
import { AuthenticationContoller } from '../../controllers/AuthenticationController';
import { useIsFocused } from "@react-navigation/native";
import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import MaskInput from '../../components/MaskInput';
import InputMask from '../../components/MaskInput';
import DatePicker from '../../components/DatePicker';

const { width, height } = Dimensions.get('window');
var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);


const UserDetailsSignUpScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [inputs, setInputs] = useState({
    fName: '',
    mName: '',
    lName: '',
    // dob:'',
    gender: '',
    email: '',
    countryCode: '',
    mobileNo: ''
  });
  const [errors, setErrors] = useState({});
  const [selectDate, setSelectDate] = useState(STRING.SELECT_YOUR_DOB);
  const [accNameLable, setAccNameLable] = useState('');
  const [accNameValue, setAccNameValue] = useState('');
  const [accTypeList, setAccTypeList] = useState([]);
  const [loading, setLoading] = useState(false);


  const goToLogin = () => {
    //go to login screen
    navigation.navigate('LoginScreen');
  };
  const goToOtpScreen = () => {
    //go to login screen
    navigation.navigate('OtpScreen', { name: inputs.mobileNo });
  };
  const handleOnchange = (text, input) => {
    if (input === 'fName' || input === 'mName' || input === 'lName') {
      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^a-z]/gi, '') }));

    } else if (input === 'mobileNo') {
      setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));

    } else if (input === 'countryCode') {
      setAccNameLable(text.label);
      setAccNameValue(text.value);
      setInputs(prevState => ({ ...prevState, [input]: text.label }));

    } else {
      setInputs(prevState => ({ ...prevState, [input]: text }));

    }

  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };
  const clearInputs = () => {
    setInputs(inputs.fName = '');
    setInputs(inputs.mName = '');
    setInputs(inputs.lName = '');
    // setInputs(inputs.dob='');
    setInputs(inputs.gender = '');
    setInputs(inputs.email = '');
    setInputs(inputs.countryCode = '');
    setInputs(inputs.mobileNo = '');
    setSelectDate('');
    setAccNameLable('');
    setAccNameValue('');

  };
  const validate = async () => {
    // Keyboard.dismiss();
    

    let isValid = true;

    if (!inputs.fName) {
      handleError('First name is required', 'fName');
      isValid = false;
    }

    if (!inputs.lName) {
      handleError('Last name is required', 'lName');
      isValid = false;
    }

    if (selectDate === STRING.SELECT_YOUR_DOB) {
      handleError('DOB is required', 'selectDate');
      isValid = false;
    }

    if (!inputs.gender) {
      handleError('Gender is required', 'gender');
      isValid = false;
    }

    if (!inputs.email) {
      handleError('Email is required', 'email');
      isValid = false;
    } else if (!inputs.email.match(/\S+@\S+\.\S+/)) {
      handleError('Enter valid email', 'email');
      isValid = false;
    }

    if (!inputs.countryCode) {
      handleError('Country code is required', 'countryCode');
      isValid = false;
    }

    if (!inputs.mobileNo) {
      handleError('Mobile no. is required', 'mobileNo');
      isValid = false;
    }
    if (isValid) {
      userDetailsRequest();
      // clearInputs();
      // goToOtpScreen();

    }

  };
  const genderData = [
    { image: maleIcon, label: 'Male', value: '1' },
    { image: femaleIcon, label: 'Female', value: '2' },
    { image: transgenderIcon, label: 'Transgender', value: '3' }

  ];
  const countryCodeData = [
    { label: '+91', value: '1' },
    { label: '+69', value: '2' },
    { label: '+66', value: '3' }

  ];
  const cancelDatePicker = () => {
    setSelectDate(STRING.SELECT_YOUR_DOB);
  };

  ///////////////Api//////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      getCountryCodeRequest();
    }

  }, [isFocused]);


  const getCountryCodeRequest = () => {
    setLoading(true);

    authenticationContoller.makeCountryCodeListRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
       // console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          var arrSize = decrypt.countryCodeMaster.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                {
                   label: decrypt.countryCodeMaster[i].country_code,
                   value:decrypt.countryCodeMaster[i].country_code
                }

              );

            }
            setAccTypeList(tempArr);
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
  const userDetailsRequest = () => {
    setLoading(true);

   
    authenticationContoller.makeUserDetailRequest(inputs.fName, inputs.mName, inputs.lName, inputs.gender,
      selectDate, inputs.mobileNo, inputs.countryCode, inputs.email)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          alert(decrypt.message)
          goToOtpScreen();
          clearInputs();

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
    Alert.alert(STRING.ALERT, message.toString(), [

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
            <Text style={{ flex: 0, fontSize: 40, color: COLORS.dark1, fontWeight: '700', alignSelf: 'center', justifyContent: 'center' }}>Register</Text>
            <ScrollView style={{ marginTop: 5, flex: 3, }} >
              <View style={styles.bodyContainer}>
                <Input
                  onChangeText={text => handleOnchange(text, 'fName')}
                  onFocus={() => handleError(null, 'fName')}
                  iconName={"account-outline"}
                  label={'First name*'}
                  placeholder="Enter your first name"
                  error={errors.fName}
                  maxLength={20}
                  value={inputs.fName}
                />
                <Input
                  onChangeText={text => handleOnchange(text, 'mName')}
                  onFocus={() => handleError(null, 'mName')}
                  iconName={"account-outline"}
                  label={'Middle name'}
                  placeholder="Enter your middle name"
                  error={errors.mName}
                  maxLength={20}
                  value={inputs.mName}
                />
                <Input
                  onChangeText={text => handleOnchange(text, 'lName')}
                  onFocus={() => handleError(null, 'lName')}
                  iconName={"account-outline"}
                  label={'Last name*'}
                  placeholder="Enter your last name"
                  error={errors.lName}
                  maxLength={20}
                  value={inputs.lName}
                />
                {/* <Input 
                                onChangeText={text => handleOnchange(text, 'dob')}
                                onFocus={() => handleError(null, 'dob')}
                              
                                label={'DOB*'}
                                placeholder="Select your DOB"
                                error={errors.dob}
                                value = {inputs.dob}
                              /> */}
                {/* <DateSelecter

                  onSelectedChange={date => setSelectDate(date)}
                  onFocus={() => handleError(null, 'selectDate')}
                  onPressCancel={() => {
                    cancelDatePicker();
                  }}
                  label={'DOB*'}
                  date={selectDate}
                  error={errors.selectDate}
                 




                /> */}

                <DateSelecter
                  label={'DOB*'}
                  error={errors.selectDate}
                  onFocus={() => handleError(null, 'selectDate')}
                 
                  date={selectDate}
                  onSelectedChange={date => {
                    setSelectDate(date)
                  }}
                />
                
                {/* <DatePicker/>
                <InputMask
                  lable={'DOB* YYYY/MM/DD'}
                  value={selectDate}
                  onChangeText={ setSelectDate}
                  onFocus={() => handleError(null, 'selectDate')}
                  error={errors.selectDate}
                  placeholder="Enter DOB as YYYY/MM/DD"
                 keyboardType='numeric'
                /> */}


                {/* Gender start */}
                <View >
                  <Text style={{ color: COLORS.dark1 }}>Gender *</Text>
                  <View style={{ flexDirection: 'row' }}>


                    <Pressable
                      style={{
                        flexDirection: 'row', margin: 5,
                        alignItems: 'center', justifyContent: 'space-between'
                      }}
                      onPress={() => {
                        handleOnchange('Male', 'gender');
                        handleError(null, 'gender');
                      }
                      }

                    >
                      <View style={{
                        width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                        justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                      }}>
                        <View style={inputs.gender === 'Male' ? styles.code2 : styles.code1} />
                      </View>

                      <Image
                        source={maleIcon}
                        style={{ tintColor: COLORS.dark1, height: 45, width: 45, marginLeft: 10 }}
                      />

                    </Pressable>
                    <Pressable
                      style={{
                        flexDirection: 'row', margin: 5,
                        alignItems: 'center', justifyContent: 'space-between'
                      }}
                      onPress={() => {
                        handleOnchange('Female', 'gender');
                        handleError(null, 'gender');

                      }
                      }
                    >
                      <View style={{
                        width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                        justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                      }}>
                        <View style={inputs.gender === 'Female' ? styles.code2 : styles.code1} />
                      </View>

                      <Image
                        source={femaleIcon}
                        style={{ tintColor: COLORS.dark1, height: 45, width: 45, marginLeft: 10 }}
                      />

                    </Pressable>
                    <Pressable
                      style={{
                        flexDirection: 'row', margin: 5,
                        alignItems: 'center', justifyContent: 'space-between'
                      }}
                      onPress={() => {
                        handleOnchange('Transgender', 'gender');
                        handleError(null, 'gender');
                      }}
                    >
                      <View style={{
                        width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                        justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                      }}>
                        <View style={inputs.gender === 'Transgender' ? styles.code2 : styles.code1} />
                      </View>

                      <Image
                        source={transgenderIcon}
                        style={{ tintColor: COLORS.dark1, height: 45, width: 45, marginLeft: 10 }}
                      />

                    </Pressable>


                  </View>
                  {
                    errors.gender && (
                      <Text style={{ color: COLORS.red, fontSize: 12 }}>Gender is required</Text>
                    )
                  }



                </View>
                {/* Gender end */}
                <Input
                  keyboardType="email-address"
                  onChangeText={text => handleOnchange(text, 'email')}
                  onFocus={() => handleError(null, 'email')}
                  iconName={"email-outline"}
                  label={'Email*'}
                  placeholder="Enter your email"
                  error={errors.email}
                  maxLength={320}
                  value={inputs.email}
                />

                <DropDown
                  label={"Country Code*"}
                  placeholder="Select country code"
                  data={accTypeList}
                  //value={accNameValue}
                  labelField="label"
                  valueField="value"
                  error={errors.countryCode}
                  onChange={text => handleOnchange(text, 'countryCode')}
                  onFocus={() => handleError(null, 'countryCode')}

                />

                <Input
                  keyboardType="numeric"
                  onChangeText={text => handleOnchange(text, 'mobileNo')}
                  onFocus={() => handleError(null, 'mobileNo')}
                  iconName={"phone-outline"}
                  label={'Mobile No.*'}
                  placeholder="Enter your mobile no."
                  error={errors.mobileNo}
                  maxLength={10}
                  value={inputs.mobileNo}
                />


              </View>

            </ScrollView>
            <View style={{ flex: 0, paddingStart: 20, paddingEnd: 25, }}>
              <Button title={'Save And Continue'} onPress={validate} />
            </View>

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>
  )
}

export default UserDetailsSignUpScreen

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
  },
  code1: {
    width: 15,
    height: 15,
    borderRadius: 25,
    //  borderWidth:1,
    backgroundColor: COLORS.white
  },
  code2: {
    width: 15,
    height: 15,
    borderRadius: 25,
    borderWidth: 1,
    backgroundColor: COLORS.dark1
  }
})