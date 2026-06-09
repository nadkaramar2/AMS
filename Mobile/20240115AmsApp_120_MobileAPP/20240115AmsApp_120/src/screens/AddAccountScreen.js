import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler, Alert,
  ScrollView, ImageBackground, TouchableOpacity, Image
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import Button from '../components/Button';
import DropDown from '../components/DropDown';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import { StorageUtils } from '../utils/StorageUtils';
import ApiMessages from '../messages/ApiMessages';
import userMessages from '../messages/user';
import { AuthenticationContoller } from '../controllers/AuthenticationController';
import CustomAlertDialog from '../components/CustomAlertDialog';
import Loader from '../components/Loader';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';


const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var authenticationContoller = new AuthenticationContoller();

var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();


const AddAccountScreen = ({ navigation }) => {
  const [accCatType, setAccCatType] = useState(null);
  useEffect(() => {
    async function getInitialData() {
      setAccCatType(
        await storageUtil.getAccountCategoryType()
      );
      console.log(accCatType);

    }
    getInitialData();

  }, []);

  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [accNameLable, setAccNameLable] = useState('');
  const [accNameValue, setAccNameValue] = useState('');
  const [errors, setErrors] = useState({});
  const [accTypeList, setAccTypeList] = useState([]);
  const [dialog, setDialog] = useState({
    visible: false,
    message: ''

  });
  const [loading, setLoading] = useState(false);
 
  const goToDashboard = () => {
    //go to dashboard screen
    navigation.goBack();
  };
  const goToLoginScreen = () => {
    //go to login screen
    navigation.navigate("LoginScreen");

  };
  const handleOnchange = (text, input) => {
    setAccNameLable(text.label);
    setAccNameValue(text.value);

  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setAccNameLable('');
    setAccNameValue('');

  };
  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!accNameLable) {
      handleError('Account type is required', 'accNameLable');
      isValid = false;
    }
    if (isValid) {
      console.log("l:  " + accNameLable);
      console.log("v:  " + accNameValue);

      makeAccountTypeStoreRequest();
      //clearInputs();

    }

  };
  ////api
  useEffect(() => {
    makeAccountTypeRequest();

  }, []);
  const makeAccountTypeRequest = () => {
    setLoading(true);
    prePaidOperationController.makeAccountTypeListRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          // console.log(decrypt.accountType.length);
          var arrSize = decrypt.accountType.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                { 
                  label: decrypt.accountType[i] ,
                  value:decrypt.accountType[i]
                }

              );

            }
            setAccTypeList(tempArr);
            // console.log(accTypeList.length);



          } else {
            console.log(decrypt);
            clearInputs();
           // alert(userMessages.SYSTEM_MAINTENANCE);
           Alert.alert(STRING.ALERT, userMessages.SYSTEM_MAINTENANCE, [
            { text: 'OK', onPress: () => { navigation.navigate("LoginScreen") } },
          ]);
          }

        } else {
          //console.log(decrypt);
          clearInputs();
         // alert(userMessages.SYSTEM_MAINTENANCE);
         Alert.alert(STRING.ALERT, userMessages.SYSTEM_MAINTENANCE, [
          { text: 'OK', onPress: () => { navigation.navigate("LoginScreen") } },
        ]);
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
  const makeAccountTypeStoreRequest = () => {
    setLoading(true);
    prePaidOperationController.makeLinkAccountWithCustId(accNameLable)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
         console.log(decrypt);
       // alert(decrypt.message);

        Alert.alert(STRING.ALERT, decrypt.message, [

          { text: 'OK', onPress: () => { accCatType === null ? makeLogoutRequest() : goToDashboard() } },
        ]);
        /* setDialog({
        visible:true,
        message:decrypt.message,
        }); */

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

  const makeLogoutRequest = () => {
    setLoading(true);
    authenticationContoller.requestForLogout()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        storageUtil.ClearAll()
        goToLoginScreen();

      },
        (error) => {
          setLoading(false);
          console.log(error);
          // alert(error);
          alertDialog(error);

        });

  };

  const AccountTypeData = [
    { label: 'PPD' },
    { label: 'AGT' },
    { label: 'GIFT' }

  ];
  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goToLoginScreen() },
    ]);

  };

  const okDialog = () => {

    setDialog({
      visible: false
    });
    goToLoginScreen();

  };

  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('../assets/images/brv.png')}
        style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar
            visible={accCatType === null ? false : true}
            onPress={goToDashboard}
          />
        </View>
        
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20, marginEnd: 10, flex: 1 }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Add Account</Text>
            <View style={styles.mainBodyContainer}>
              <DropDown
                label={"Account Type*"}
                placeholder="Select Account Type"
                data={accTypeList}
               // value={accNameValue}
                labelField="label"
                valueField="value"
                error={errors.accNameLable}
                onChange={text => handleOnchange(text, 'accNameLable')}
                onFocus={() => handleError(null, 'accNameLable')}

              />

              <Button title={"Submit"} onPress={validate} />




            </View>
            <View style={{
              flex: 0, flexDirection: 'row',
              marginHorizontal: 20, marginBottom: 0,
              justifyContent: 'flex-end'
            }}
            >
              <TouchableOpacity onPress={makeLogoutRequest}>
                <Image source={require('../assets/icons/power_off.png')}
                  style={{
                    tintColor: COLORS.dark1, width: 36, height: 36, position: 'relative',
                    alignSelf: 'flex-end',
                  }}
                />

              </TouchableOpacity>


            </View>

          </View>
          {
            dialog.visible && (
              <CustomAlertDialog
                showDialog={dialog.visible}
                title={"Alert"}
                message={dialog.message}
                showConfirmButton={true}
                confirmText={"Ok"}
                onConfirmPressed={() => okDialog()}

              />
            )
          }
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>

  )
}

export default AddAccountScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    flex: 1
  }
})
