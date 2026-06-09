

import {
  StyleSheet, Text, View, Dimensions, BackHandler,
  SafeAreaView, ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';

import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';

import { TextInput } from 'react-native-paper';
import { PrePaidOperationController } from '../../controllers/PrePaidOperationController';
import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import STRING from '../../constants/string';


const { width, height } = Dimensions.get('window');

var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);


const RaiseComplaintScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [inputs, setInputs] = useState({
    complaintTypeName: '',
    complaintDeatils: '',
  });
  const [errors, setErrors] = useState({});

  const [accNameLable, setAccNameLable] = useState('');
  const [accNameValue, setAccNameValue] = useState('');
  const [accTypeList, setAccTypeList] = useState([]);
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  const handleOnchange = (text, input) => {
    if (input === 'complaintTypeName') {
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
    setInputs({
      complaintDeatils: '',
      complaintTypeName: ''
    });


    setAccNameLable('');
    setAccNameValue('');

  };
  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!inputs.complaintTypeName) {
      handleError('Complaint type is required', 'complaintTypeName');
      isValid = false;
    }
    if (!inputs.complaintDeatils) {
      handleError('Complaint description is required', 'complaintDeatils');
      isValid = false;
    }
    if (isValid) {
      makeComplaintRaiseRequest();
      clearInputs();


    }

  };

  const complaintTypeData = [
    { label: 's/w', value: '1' },
    { label: 'h/w', value: '2' },
    { label: 'other', value: '3' },

  ];
  ///////////////////////////////////Api////////////////////////////////////////
  useEffect(() => {
    makeComplaintTypesRequest();

  }, []);
  const makeComplaintTypesRequest = () => {
    setLoading(true);

    prePaidOperationController.makeComplaintTypeRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log("decrypt:" + decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          console.log(decrypt.complaintTypes.length);
          var arrSize = decrypt.complaintTypes.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                { label: decrypt.complaintTypes[i] }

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
  const makeComplaintRaiseRequest = () => {
    setLoading(true);

    prePaidOperationController.makeComplaintRaiseRequest(inputs.complaintTypeName, inputs.complaintDeatils)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log("decrypt:" + decrypt);
        alertDialog(decrypt.message);


      },
        (error) => {
          setLoading(false);

          console.log(error);
          // alertDialog(error);
          Alert.alert(STRING.ALERT, userMessages.SESSION_EXPIRED, [

            { text: 'OK', onPress: () => navigation.navigate("LoginScreen") },
          ]);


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
          <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>
            <Text style={{
              fontSize: 22, alignSelf: 'center', justifyContent: 'center',
              color: COLORS.dark1, fontWeight: 700
            }}
            >Raise Complaint
            </Text>
            <View style={styles.mainBodyContainer}>
              <DropDown
                label={"Complaint Type*"}
                placeholder="Select type of complaint"
                data={accTypeList}
                value={accNameValue}
                labelField="label"
                valueField="value"
                error={errors.complaintTypeName}
                onChange={text => handleOnchange(text, 'complaintTypeName')}
                onFocus={() => handleError(null, 'complaintTypeName')}

              />

              <View>
                <Text style={{ color: COLORS.dark1 }}>Complaint Description*</Text>
                <TextInput
                  placeholder="Write here complaint description"

                  mode='outlined'
                  multiline={true}
                  numberOfLines={10}
                  style={{ height: 250 }}
                  onChange={text => handleOnchange(text, 'complaintDeatils')}
                  onFocus={() => handleError(null, 'complaintDeatils')}
                  value={inputs.complaintDeatils}
                />


                <Text style={{ color: COLORS.red, marginTop: 5, fontSize: 12 }}
                >{errors.complaintDeatils}
                </Text>


              </View>



              <Button title={"Submit"} onPress={validate} />




            </View>

          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default RaiseComplaintScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    marginEnd: 10
  }
})
