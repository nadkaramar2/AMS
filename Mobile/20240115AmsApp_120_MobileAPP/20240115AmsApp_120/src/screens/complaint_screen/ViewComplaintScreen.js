
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler, Alert,
  ScrollView, ImageBackground
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';
import { useIsFocused } from '@react-navigation/native';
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

const ViewComplaintScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const [complaintId, setComplaintId] = useState('');
  const [errors, setErrors] = useState({});
  const [accNameLable, setAccNameLable] = useState('');
  const [accNameValue, setAccNameValue] = useState('');
  const [accTypeList, setAccTypeList] = useState([]);
  const goToDashboard = () => {
    //go to dashboard screen
    navigation.goBack();
  };
  const handleOnchange = (text, input) => {
    setAccNameLable(text.label);
    setAccNameValue(text.value);
    setComplaintId(text.label);
  };
  const handleError = (error, input) => {
    setErrors(prevState => ({ ...prevState, [input]: error }));
  };

  const clearInputs = () => {
    setComplaintId('');
    setAccNameLable('');
    setAccNameValue('');

  };
  const [loading, setLoading] = useState(false);

  const validate = async () => {
    // Keyboard.dismiss();
    let isValid = true;

    if (!complaintId) {
      handleError('Complaint Id is required', 'complaintId');
      isValid = false;
    }
    if (isValid) {
      makeComplaintStatus();
      clearInputs();


    }

  };

  const complaintIdData = [
    { label: 'comp00001', value: '1' },
    { label: 'comp00002', value: '2' },
    { label: 'comp00003', value: '3' },

  ];


  /////////////////////////Api////////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeComplaintIdList();
    }

  }, [isFocused]);
  const makeComplaintIdList = () => {
    setLoading(true);

    prePaidOperationController.makeComplaintViewIDRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          //   console.log(decrypt.complaitIdList.length);
          var arrSize = decrypt.complaitIdList.length;
          if (arrSize !== 0) {
            let tempArr = [];

            for (var i = 0; i < arrSize; i++) {
              // console.log(decrypt.accountType[i]);

              tempArr.push(
                { label: decrypt.complaitIdList[i] }

              );

            }
            setAccTypeList(tempArr);
            // console.log(accTypeList.length);



          } else {
            console.log(decrypt);
            clearInputs();
            alertDialog(decrypt.message);
          }

        } else {
          console.log(decrypt);
          clearInputs();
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
  const makeComplaintStatus = () => {
    setLoading(true);

    prePaidOperationController.makeComplaintViewRequest(complaintId)
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log("decrypt:" + decrypt);
        alert(
          "Complaint Type: " + decrypt.pendingComplaintResponse[0].strComplaintType + "\n" +
          "Complaint Status: " + decrypt.pendingComplaintResponse[0].strComplaintStatus);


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
      /* {
        text: 'Cancel',
        onPress: () => console.log('Cancel Pressed'),
        style: 'cancel',
      }, */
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
          <View style={{ padding: 20, marginEnd: 10 }}>
            <Text style={{
              fontSize: 22, alignSelf: 'center', justifyContent: 'center',
              color: COLORS.dark1, fontWeight: 700
            }}
            >View Complaint
            </Text>
            <View style={styles.mainBodyContainer}>
              <DropDown
                label={"Complaint Id*"}
                placeholder="Select complaint id"
                data={accTypeList}
                value={accNameValue}
                labelField="label"
                valueField="value"
                error={errors.complaintId}
                onChange={text => handleOnchange(text, 'complaintId')}
                onFocus={() => handleError(null, 'complaintId')}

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

export default ViewComplaintScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {

  }
})



