
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';

import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';
import { AuthenticationContoller } from '../../controllers/AuthenticationController';
//RELOAD screen
import { useIsFocused } from "@react-navigation/native";
import ApiMessages from '../../messages/ApiMessages';
import Input from '../../components/Input';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import STRING from '../../constants/string';

const { width, height } = Dimensions.get('window');
var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);
var proofTypeTitle = 'POI';
var pType = "";

const UpgradeToTierThreeScreen = (props, { navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  pType = props.route.params.name;
  const [prrofTypeName, setProofTypeName] = useState('');
  const [prrofTypeIdNo, setProofTypeIdNo] = useState('');
  const [errors, setErrors] = useState({});
  const [proofTypeDataList, setProofTypeDataList] = useState([]);
  const [loading, setLoading] = useState(false);

  const goToDashboard = () => {
    //go to login screen
    props.navigation.goBack();
  };
  const goToUpgradeScreen = () => {
    //go to go To Upgrade Tier Screen screen
    props.navigation.navigate('CameraScreen', { name: 'tier3', proofType: pType === "poi" ? "poi" : "poa" });
  };
  const handleOnchange = (text, input) => {
    if (input === 'prrofTypeName') {
      setProofTypeName(text.label);
    } else {
      setProofTypeIdNo(text);
    }

  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setProofTypeName('');
    setProofTypeIdNo('');

  };
  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!prrofTypeName) {
      handleError('Proof type is required', 'prrofTypeName');
      isValid = false;
    }
    if (!prrofTypeIdNo) {
      handleError('Proof type id number  is required', 'prrofTypeIdNo');
      isValid = false;
    }
    if (isValid) {
      //clearInputs();
      // goToUpgradeScreen();
      makeSubmitIdProofInfoRequest();
    }

  };

  const proofTypeData = [
    { label: 'Adhaar', value: '1' },
    { label: 'PAN', value: '2' },
    { label: 'Electric Bill', value: '3' },

  ];
  //////////////////////Api////////////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      setProofTypeDataList([]);
      makeIDProofTypeRequest();
    }

  }, [isFocused]);
  const makeIDProofTypeRequest = () => {
    setLoading(true);

    authenticationContoller.makeIDProofTypesRequest(pType)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //   console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          if (pType === "poi") {
            var arrSize = decrypt.identityType.length;
            if (arrSize !== 0) {
              let tempArr = [];
              tempArr.push(
                { label: "" }

              );
              for (var i = 0; i < arrSize; i++) {
                // console.log(decrypt.accountType[i]);

                tempArr.push(
                  { label: decrypt.identityType[i] }

                );

              }
              setProofTypeDataList(tempArr);
              // console.log(accTypeList.length);



            }
          } else {
            var arrSize = decrypt.addressType.length;
            if (arrSize !== 0) {
              let tempArr = [];
              tempArr.push(
                { label: "" }

              );
              for (var i = 0; i < arrSize; i++) {
                // console.log(decrypt.addressType[i]);

                tempArr.push(
                  { label: decrypt.addressType[i] }

                );

              }
              setProofTypeDataList(tempArr);
              // console.log(accTypeList.length);



            }

          }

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
  const makeSubmitIdProofInfoRequest = () => {
    setLoading(true);

    authenticationContoller.makeSubmitIDProofInfoRequest(pType, prrofTypeName, prrofTypeIdNo)
      .then((response) => {
        setLoading(false);

        // console.log(response.payload);
        const decrypt = aes.decryption(response.payload);
        console.log(decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {
          clearInputs();
          goToUpgradeScreen();

        } else {

          console.log(decrypt.message);
          alert(decrypt.message);
          clearInputs();

        }

      },
        (error) => {
          setLoading(false);

          console.log(error);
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
          <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}> </Text>
            <View style={styles.mainBodyContainer}>
              <DropDown
                label={pType === "poa" ? "POA" : proofTypeTitle}
                placeholder="Select Proof Type"
                data={proofTypeDataList}
                // value={prrofTypeName}
                labelField="label"
                valueField="value"
                error={errors.prrofTypeName}
                onChange={text => handleOnchange(text, 'prrofTypeName')}
                onFocus={() => handleError(null, 'prrofTypeName')}

              />
              <Input
                onChangeText={text => handleOnchange(text, 'prrofTypeIdNo')}
                onFocus={() => handleError(null, 'prrofTypeIdNo')}
                // iconName={"account-outline"}
                label={'Proof ID Number*'}
                placeholder="Enter your proof id number"
                error={errors.prrofTypeIdNo}
                maxLength={20}
                value={prrofTypeIdNo}
              />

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

export default UpgradeToTierThreeScreen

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