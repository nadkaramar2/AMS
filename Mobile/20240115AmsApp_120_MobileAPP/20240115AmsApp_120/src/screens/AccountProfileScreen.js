import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert, Image, Pressable
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';

import COLORS from '../constants/colors';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';

import ApiMessages from '../messages/ApiMessages';
import { useIsFocused } from '@react-navigation/native';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';
import ErrorMessage from '../messages/ErrorMessage';
import STRING from '../constants/string';


const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
const AccountProfileScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const goToDashboard = () => {
    //go to  screen
    navigation.goBack();
  };
  const [loading, setLoading] = useState(false);
  const [showScreen,setShowScreen]=useState({
    accountProfile:true,
    profile:false
  });

  const [accProfile, setAccprofile] = useState({
    name: '',
    address: '',
    accCreateDate: '',
    lastLoginDate: ''
  });

  ///////////////////////Api///////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeAccountInfoRequest();
    }

  }, [isFocused]);


  const makeAccountInfoRequest = () => {
    setLoading(true);
    prePaidOperationController.makeAccountInfoRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {

          setAccprofile({
            name: decrypt.accountProfile[0].strFirstName + " " + decrypt.accountProfile[0].strMiddleName + " " + decrypt.accountProfile[0].strLastName,
            address: decrypt.accountProfile[0].strAddress1 + " " + decrypt.accountProfile[0].strAddress2 + " " +
              decrypt.accountProfile[0].strAddress3 + "  " + decrypt.accountProfile[0].strCity + " "
              + decrypt.accountProfile[0].strState + "  " + decrypt.accountProfile[0].strPinCode,
            accCreateDate: decrypt.accountProfile[0].strAccountIssueDate,
            lastLoginDate: decrypt.accountProfile[0].strLastloginDate,

          });

        } else {

          console.log(decrypt);

          alertDialog(decrypt.message);

        }



      },
        (error) => {
          setLoading(false);
          console.log(error);
          // alert(error);
          // alertDialog(error);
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
      {
        showScreen.accountProfile&&(
          <>
      <ImageBackground
        source={require('../assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
    
          <View style={StyleUtils.box}>
          <View style={StyleUtils.topContainer}
          >
            <Topbar onPress={goToDashboard} />
          </View>
  
  
          <View style={StyleUtils.middleContainer}>
            <View style={{ padding: 20 }}>
              <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Account Profile</Text>
              <View style={styles.mainBodyContainer}>
                <Pressable onPress={()=>{
                  setShowScreen({
                  accountProfile:false,
                  profile:true,
                })}}>
                <Image
                  source={require('AmsApp/src/assets/images/app_logo.png')}
                  style={[styles.sideMenuProfileIcon, { backgroundColor: COLORS.white, marginTop: 20 }]}
                />

                </Pressable>
                
                
                <View style={styles.box}>
  
  
                  <Text style={styles.labelText}>
                    {/* First | Middle | Last Name: */}
                    Name:
                  </Text>
                  <View style={styles.valueBox}>
                    <Text style={styles.valueText}>
                      {accProfile.name}
                    </Text>
                  </View>
  
  
  
                </View>
                <View style={styles.box}>
  
                  <Text style={styles.labelText}>
                    Address:
                  </Text>
                  <View style={[styles.valueBox, { minHeight: 100 }]}>
                    <Text style={styles.valueText}>
                      {accProfile.address}
                    </Text>
                  </View>
  
  
  
                </View>
                <View style={styles.box}>
  
                  <Text style={styles.labelText}>
                    Account Creation date:
                  </Text>
                  <View style={styles.valueBox}>
                    <Text style={styles.valueText}>
                      {accProfile.accCreateDate}
                    </Text>
                  </View>
  
  
  
                </View>
                <View style={styles.box}>
  
                  <Text style={styles.labelText}>
                    Last Login:
                  </Text>
                  <View style={styles.valueBox}>
                    <Text style={styles.valueText}>
                      {accProfile.lastLoginDate}
                    </Text>
                  </View>
  
  
  
                </View>
  
  
  
  
              </View>
  
            </View>
          </View>
          <View style={[styles.h, { marginTop: 2 }]}></View>
          <View style={styles.h}></View>
  
        </View>
        </>
        )
      }
      {
        showScreen.profile&&(
         
            <Pressable onPress={()=>{
              setShowScreen({
                accountProfile:true,
                profile:false
              });
            }}>
              <View>
                  <View style={[styles.container, { height, width }]}>
                  <Image
                  source={require('AmsApp/src/assets/images/app_logo.png')}
                  style={[styles.profileIcon, { backgroundColor: COLORS.white }]}
                />
                  </View>
              </View>
               


            </Pressable>
       
        )
      }
     

    </SafeAreaView>

  )
}

export default AccountProfileScreen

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
  },
  box: {
    width: '100%',
    marginTop: 10
  },
  labelText: {
    color: COLORS.dark1,
    fontWeight: 500,
    fontSize: 12
  },
  valueBox: {
    marginTop: 5,
    backgroundColor: COLORS.white,
    borderRadius: 15,
    padding: 15
  },
  valueText: {
    color: COLORS.dark1,
    fontWeight: 500
  },
  sideMenuProfileIcon: {
    resizeMode: 'center',
    width: 100,
    height: 100,
    borderRadius: 100 / 2,
    alignSelf: 'center',
   
  },
  container: {
    position: 'absolute',
    zIndex: 10,
    backgroundColor: COLORS.black2,
    justifyContent: 'center'
  },
  profileIcon: {
    resizeMode: 'center',
    width: 300,
    height: 300,
    borderRadius: 150,
    alignSelf: 'center',
    
  },
})