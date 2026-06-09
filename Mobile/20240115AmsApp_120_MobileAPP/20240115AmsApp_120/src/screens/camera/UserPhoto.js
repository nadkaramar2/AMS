import {
  BackHandler, StyleSheet, Text, View, Dimensions, Alert
  , SafeAreaView, Keyboard, ScrollView, ImageBackground, Image
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import BottomSheet from './BottomSheet'
import ImagePicker from 'react-native-image-crop-picker';
import { AuthenticationContoller } from '../../controllers/AuthenticationController';
import ApiMessages from '../../messages/ApiMessages';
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

var tierType = '';

const UserPhoto = (props, { navigation }) => {
  tierType = props.route.params.name;
  var pType = props.route.params.proofType;
  const [userphoto, setUserphoto] = useState(true);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    tierType === "tier3" ? setUserphoto(false) : setUserphoto(true);
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove();

  }, []);
  tierType = props.route.params.name;//for  tier from upgrade tier

  const goToLogin = () => {
    if (tierType === '') {
      //go to login screen
      props.navigation.navigate('LoginScreen');
    } else {
      goToDashboardScreen();
    }

  };
  const goTo = () => {
    if (tierType === '') {
      goToAddressScreen();
    } else if (tierType === 'tier2') {
      goToDashboardScreen();
    }
    else {
      goToUpgrade3Screen();
    }

  };
  const goToAddressScreen = () => {
    //go to Address screen
    props.navigation.navigate('AddressScreen');
  };
  const goToDashboardScreen = () => {
    //go to Address screen
    props.navigation.navigate('Root');
  };
  const goToUpgrade3Screen = () => {
    if (pType === "poi") {
      //go to for poa screen
      props.navigation.navigate('UpgradeToTierThreeScreen', { name: "poa" });

    } else {
      goToDashboardScreen();
    }

  };
  const checkTier = (uriFile) => {
    // console.log("Lalit"+uriFile);
    if (tierType === "tier2") {
      //  goToDashboardScreen();
      makePhotoUploadRequest("tier2", uriFile, "tier2");

    } else if (tierType === "tier3") {
      makePhotoUploadRequest("tier3", uriFile, pType);

    } else {
      makePhotoUploadRequest("tier1", uriFile, "tier1");
      //  goToAddressScreen();
    }
  };

  ///////////////Api////////////////////////////////////////////////
  //tier1 and 2,3
  const makePhotoUploadRequest = (tierType, file, proofType) => {
    setLoading(true);

    authenticationContoller.makePhotoIdUploadRequest(tierType, file, proofType)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.status;
        if (ApiMessages.SUCCESS_CODE === code) {

          alertDialogGoTO(decrypt.message);


        } else {

          console.log(decrypt.message);
          alert(decrypt.message)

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
  const alertDialogGoTO = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goTo() },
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
          <View style={styles.container}>
            {/* <Image 
                        source={userphto?require('AmsApp/src/assets/icons/user_photo.png'):require('AmsApp/src/assets/icons/user_proof.png')}
                        style={{marginTop:20,height:200,width:200,alignSelf:'center',justifyContent:'center'}}
                    /> */}
            <BottomSheet
              lable={userphoto ? "User Photo" : "Document Proof Photo"}
              userPhotoStatus={userphoto}
              onPress={(uri) => { checkTier(uri) }}
            />
          </View>
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>
  )
}

export default UserPhoto

const styles = StyleSheet.create({
  container: {
    flex: 1,
    justifyContent: 'center',
    paddingHorizontal: 0,
    marginEnd: 10
  },
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5


  },
  mainBodyContainer: {
    flex: 1,
    alignContent: 'center',
    justifyContent: 'center',
    padding: 20,
    marginEnd: 10
  }
})