import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, ScrollView, Pressable, BackHandler, Alert,
  ImageBackground, TouchableOpacity, Image
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
//show hide eye img
import showIcon from 'AmsApp/src/assets/icons/eye1.png'
import hideIcon from 'AmsApp/src/assets/icons/eye-hide.png'
import Otp from '../components/Otp';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';

import { StorageUtils } from '../utils/StorageUtils';
import { useIsFocused } from "@react-navigation/native";
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();

var cardNo = "";
const ViewLinkedCardsScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [isShowScreen, setIsShowScreen] = useState({
    viewCards: true,
    pin: false
  });
  const [linkedCardList, setLinkedCardList] = useState([]);
  const [clearCard, setClearCard] = useState(false);
  // const [cardNO,setCardNO]=useState(cardNo);
  const [cardNO, setCardNO] = useState('');
  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const [pin, setPin] = useState({
    passCode: ['', '', '', '']

  });

  const [cardTokenNo, setCardTokenNo] = useState('');
  const [loading, setLoading] = useState(false);
  const goToDashboard = () => {
    //go to screen
    navigation.goBack();
  };


  const checkClearCard = (cardTokenNo) => {
    //.log(cardTokenNo);
    setCardTokenNo(cardTokenNo);

    setIsShowScreen({
      pin: true
    });

  };
  const showClearCard = (clearCardNo) => {
    setIsShowScreen({
      pin: false,
      viewCards: true
    });
    setCardNO(clearCardNo);
    setClearCard(true);
    setTimeout(() => {
      setCardNO(cardNo);
      setClearCard(false);
      clearInputs();
    }, 5000);

  };
  const cardList = [
    { id: 1 },
    { id: 2 },
    { id: 3 },
    { id: 4 },
    { id: 5 },

  ];
  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (input === "passCode") {
      if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
        setIsDisbleButton(false);
      } else {
        setIsDisbleButton(true);
      }
    }

  };
  const _onPressSave = () => {
    console.log(pin.passCode);
    // console.log(pin.passCode[0]);
    // console.log(pin.passCode[1]);
    // console.log(pin.passCode[2]);
    // console.log(pin.passCode[3]);
    // clearInputs();
    // showClearCard();
    makeClearCardRequest();
  };

  const clearInputs = () => {
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    setIsDisbleButton(true);
    // setCardNO('');
    setCardTokenNo('');

  };


  //////////////////Api//////////////////////////
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      makeAccountLinkedCardRequest();
    }

  }, [isFocused]);
  const makeAccountLinkedCardRequest = () => {
    setLoading(true);

    prePaidOperationController.makeAccountLinkedCardRequest()
      .then(async (response) => {
        setLoading(false);

        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          setLinkedCardList(decrypt.cardlinkagelist);

        } else {

          console.log(decrypt);
          clearInputs();
          alertDialog(decrypt.message);

        }

      },
        (error) => {
          setLoading(false);
          clearInputs();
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
  const makeClearCardRequest = () => {
    setLoading(true);

    prePaidOperationController.makeAccountLinkedClearCardRequest(cardTokenNo, pin.passCode)
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        // console.log("decrypt:"+decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          //alert(decrypt.strClearCardNo); 
          console.log(decrypt.strClearCardNo);
          showClearCard(decrypt.strClearCardNo);

        } else {
          console.log(decrypt);
          setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
          alert(decrypt.message);

        }

      },
        (error) => {
          setLoading(false);
          clearInputs();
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
        source={require('../assets/images/brv.png')}
        style={StyleUtils.brvImg}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar onPress={goToDashboard} />
        </View>
        <View style={StyleUtils.middleContainer}>

          {
            isShowScreen.viewCards && (
              <View style={{ padding: 20 }}>
                <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                  Linked Cards
                </Text>

                <View style={{ flex: 0, marginTop: 20, marginBottom: 50, paddingBottom: 20 }} >
                  <ScrollView>
                    {
                      linkedCardList.map((num, i) => {

                        return (

                          <View style={{ flexDirection: 'row' }} key={i}>
                            <View style={[styles.cardContainer, { width: '90%' }]}>
                              <Text style={[styles.cardTextValue, { alignSelf: 'flex-end', marginEnd: 10 }]}>{num.strNetworkType}</Text>
                              <ImageBackground source={require('../assets/images/chip.png')} style={{ marginTop: 20, width: 45, height: 45, position: 'relative', alignSelf: 'flex-start', }} />
                              <View style={{}}>
                                <View>
                                  <Pressable style={{ flexDirection: 'row' }} onPress={() => { checkClearCard(num.strTokenCard) }}>
                                    <Image source={clearCard ? showIcon : hideIcon} style={{ tintColor: COLORS.dark1, marginEnd: 10, width: 20, height: 15, position: 'relative', alignSelf: 'flex-start', }} />
                                    <Text style={styles.cardTextValue} >
                                      {
                                        cardTokenNo === "" ?
                                          num.strCardNumber
                                          :
                                          cardTokenNo === num.strTokenCard
                                            ?
                                            //cardNO
                                            cardNO === "" ? num.strCardNumber : cardNO
                                            :
                                            num.strCardNumber
                                      }
                                    </Text>

                                  </Pressable>
                                </View>


                                <Text style={{ fontSize: 10, color: COLORS.black2 }}>VALID THRU </Text>
                                <Text style={styles.cardTextValue}>{num.strCardExpDate}</Text>
                                <Text style={styles.cardTextValue}>{num.strCardHolderName}</Text>

                              </View>


                            </View>
                            <View>
                              <TouchableOpacity style={{ margin: 5 }} onPress={() => alertDialog('Coming Soon')}>
                                <Image
                                  source={require('../assets/icons/block.png')} style={{ tintColor: 'green', marginTop: 0, width: 25, height: 25, position: 'relative', alignSelf: 'flex-start', }} />
                              </TouchableOpacity>

                            </View>

                          </View>





                        )
                      })
                    }
                  </ScrollView>



                </View>




              </View>

            )
          }
          {
            isShowScreen.pin && (
              <Otp
                label={"Enter your PIN"}

                NoOfPin={pin.passCode}
                onChange={pin => _onChange(pin, 'passCode')}
                onPressSave={() => _onPressSave()}
                isDisbleOnPressSave={isDisbleButton}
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

export default ViewLinkedCardsScreen

const styles = StyleSheet.create({

  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  cardContainer: {
    backgroundColor: COLORS.white,
    borderColor: COLORS.dark1,
    borderWidth: 1.5,
    flex: 1,
    borderRadius: 15,
    padding: 10,
    marginTop: 10

  },
  cardRow: {
    flexDirection: 'row',
    alignItems: 'center'

  },
  cardTextLable: {
    color: COLORS.black,
    fontWeight: 400

  },
  cardTextValue: {
    color: COLORS.dark1,
    fontWeight: 500,
    fontSize: 12
  },

})