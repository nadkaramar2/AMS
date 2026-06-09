import {
  StyleSheet, Text, View, Image, Pressable, BackHandler,
  TouchableOpacity, Dimensions, Alert
} from 'react-native'
import React, { useState, useEffect } from 'react'
import COLORS from '../../constants/colors'
//icon image
import walletBalanceIcon from 'AmsApp/src/assets/icons/wallet.png'
import viewBalanceIcon from 'AmsApp/src/assets/icons/banknotes.png'
import viewTransactionIcon from 'AmsApp/src/assets/icons/transaction.png'
import acccountStatementIcon from 'AmsApp/src/assets/icons/balance-sheet.png'
import linkedCardsIcon from 'AmsApp/src/assets/icons/card.png'
import sendMoneyIcon from 'AmsApp/src/assets/icons/send-money.png'
import ThirdPartyTxnIcon from 'AmsApp/src/assets/icons/bank-transfer1.png'
import cashDepositIcon from 'AmsApp/src/assets/icons/money-deposit.png'
import cashWithdrawalIcon from 'AmsApp/src/assets/icons/money-withdrawal.png'
import InterestIcon from 'AmsApp/src/assets/icons/percentage.png'
import MultiCurrencyIcon from 'AmsApp/src/assets/icons/multi_currency.png'
//show hide eye img
import showBalanceIcon from 'AmsApp/src/assets/icons/currency-rupee.png'
import hideBalanceIcon from 'AmsApp/src/assets/icons/eye-hide.png'
import { StorageUtils } from '../../utils/StorageUtils'
import ApiMessages from '../../messages/ApiMessages'
import { AuthenticationContoller } from '../../controllers/AuthenticationController'
import { PrePaidOperationController } from '../../controllers/PrePaidOperationController'
import Loader from '../../components/Loader'
import userMessages from '../../messages/user'
import ErrorMessage from '../../messages/ErrorMessage'
import { StyleUtils } from '../../utils/StyleUtils';
import { useIsFocused } from '@react-navigation/native';
import { AesUtils } from '../../utils/AesUtils'
import STRING from '../../constants/string'


var storageUtils = new StorageUtils();
var authenticationContoller = new AuthenticationContoller();
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
var accCatType; // "C";/// Credit for C ,Agent for A, and All for P,G,M
var accNo;
var accTypeName;
var accTypeDescription;
var accBal;
var accMultiCurrencySupport;
const { width, height } = Dimensions.get('window');
var card = "28%";
var isAccount;

const HomePrepaidScreen = ({ navigation }) => {
  const [loading, setLoading] = useState(false);
  const [accNum, setAccNum] = useState();
  const [accType, setAcctype] = useState();
  const [accMulCurrSupport, setAccMulCurrSupport] = useState();
  const [accDescription, setAccDescription] = useState();
  const isFocused = useIsFocused();
  useEffect(() => {
    if (isFocused) {
      async function data() {
        getData();
      }
      data();
    }

  }, []);

  const getData = async () => {
    accCatType = await storageUtils.getAccountCategoryType();
    accNo = await storageUtils.getAccountNumber();
    accTypeName = await storageUtils.getAccountType();
    isAccount = await storageUtils.getIsOneAccount();
    accTypeDescription = await storageUtils.getAccountTypeDescription();
    accMultiCurrencySupport = await storageUtils.getMultiCurrencySupportStatus();


    setAccNum(accNo);
    setAcctype(accTypeName);
    setAccDescription(accTypeDescription);
    setAccMulCurrSupport(accMultiCurrencySupport);
    // accBal= await storageUtils.getAccountMainBalance();
  };


  useEffect(() => {

    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToSwitchScreen = () => {
    navigation.navigate('SwitchAccountScreen');

  };
  const goToLoginScreen = () => {

    navigation.navigate('LoginScreen')
  };
  let numbers = [
    { id: 1, icon: walletBalanceIcon, tiltle: "Wallet\nBalance" },
    { id: 2, icon: viewBalanceIcon, tiltle: "View \nBalance" },
    { id: 3, icon: viewTransactionIcon, tiltle: "View \nTransaction" },
    { id: 4, icon: acccountStatementIcon, tiltle: "Account\nStatement" },
    { id: 5, icon: linkedCardsIcon, tiltle: "Linked\nCards" },
    { id: 6, icon: sendMoneyIcon, tiltle: "Pay To\nMerchant" },
    { id: 7, icon: sendMoneyIcon, tiltle: "Send\nMoney" },
    { id: 8, icon: ThirdPartyTxnIcon, tiltle: "Send Money\nTo 3rd Party" },
    { id: 9, icon: cashDepositIcon, tiltle: "Cash\nDeposit" },
    { id: 10, icon: cashWithdrawalIcon, tiltle: "Cash\nWithdrawal" },
    { id: 11, icon: viewBalanceIcon, tiltle: "Outstanding\nBalance" },
    { id: 12, icon: InterestIcon, tiltle: "Interest\nTo Be Paid" },
   // { id: 13, icon: MultiCurrencyIcon, tiltle: "Multi\nCurrency" }

  ];
  const onPressNumber = num => {

    console.log(num);
    switch (num) {
      case 1:

        navigation.navigate('WalletBalanceScreen');
        break;
      case 2:

        navigation.navigate('ViewBalanceScreen');
        break;
      case 3:

        navigation.navigate('ViewTransactionScreen');
        break;
      case 4:

        navigation.navigate('ViewAccountStatementScreen');
        break;
      case 5:

        navigation.navigate('LinkedCardsScreen');
        break;
      case 6:
        storageUtils.saveSendPayTxnType(ApiMessages.TXN_TYPE_P_T_M);
        navigation.navigate('SendMoneyAndPayToMerchant', { name: 'P2M' });
        break;
      case 7:
        storageUtils.saveSendPayTxnType(ApiMessages.TXN_TYPE_P_T_P);
        navigation.navigate('SendMoneyAndPayToMerchant', { name: 'P2P' });
        break;
      case 8:

        navigation.navigate('SendMoneyToThirdParty');
        break;
      case 9:
        storageUtils.saveSendPayTxnType(ApiMessages.TXN_TYPE_D_P_T);
        navigation.navigate('CashDepositeAndWithdrawalScreen', { name: 'DPT' });
        break;
      case 10:
        storageUtils.saveSendPayTxnType(ApiMessages.TXN_TYPE_W_D_L);
        navigation.navigate('CashDepositeAndWithdrawalScreen', { name: 'WDL' });
        break;
      case 11:

        navigation.navigate('OutStandingBalanceScreen');
        break;
      case 12:

        navigation.navigate('InterestToBePaidScreen');
        break;
        case 13:

        navigation.navigate('MultiCurrencyDashboard');
        break;
    }



  };
  const [textTitle, setTextTitle] = useState('View Balance');
  const checkBalance = () => {
    makeViewMainBalance();
    // setTextTitle(accBal);
    // setTimeout(() => {
    //   setTextTitle("View Balance");
    // }, 5000);

  };

  //////////Api/////////////////////////
  // make request Api for balance
  const makeViewMainBalance = () => {
    setLoading(true);
    prePaidOperationController.makeAccountBalanceViewRequest()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        console.log(decrypt);
        let code = decrypt.code;
        if (ApiMessages.SUCCESS_CODE === code) {
          accBal = decrypt.accountBalanceView[0].strClosingBalance;
          storageUtils.saveAccountMainBalance(accBal);
          setTextTitle(accBal);
          setTimeout(() => {
            setTextTitle("View Balance");
          }, 5000);

        } else {
          console.log(decrypt);
          //clearInputs();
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

  ///Logout
  const makeLogoutRequest = () => {
    setLoading(true);
    authenticationContoller.requestForLogout()
      .then(async (response) => {
        setLoading(false);
        var storageUtils = new StorageUtils();
        let iv = await storageUtils.getIv();
        let pharse = await storageUtils.getPharse();
        const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
        //console.log("decrypt:"+decrypt);;
        storageUtils.ClearAll()
        goToLoginScreen();

      },
        (error) => {
          setLoading(false);
          console.log(error);
          // alert(error);
          //alertDialog(error);

          Alert.alert(STRING.ALERT, userMessages.SESSION_EXPIRED, [

            { text: 'OK', onPress: () => navigation.navigate("LoginScreen") },
          ]);

        });

  };

  const alertDialog = (message) => {
    Alert.alert(STRING.ALERT, message, [

      { text: 'OK', onPress: () => goToLoginScreen() },
    ]);

  };


  return (

    <View style={{ margin: 0, flex: 1, backgroundColor: COLORS.light1 }}>
      <Loader visible={loading} />
      <View style={{ margin: 20, backgroundColor: COLORS.dark1, height: height / 5, borderRadius: 25 }}>
        <View style={{ flexDirection: 'row', margin: 10 }}>
          <Pressable style={{ flexDirection: 'row' }} onPress={checkBalance}>
            <Image source={textTitle === "View Balance" ? hideBalanceIcon : showBalanceIcon} style={{ tintColor: COLORS.white, marginEnd: 10, width: 24, height: 24, position: 'relative', alignSelf: 'flex-end', justifyContent: 'center' }} />
            <Text style={{ color: COLORS.white, fontSize: 16}}>{textTitle}</Text>
            {/* <Image source={require('../../assets/icons/reload.png')} style={{tintColor:COLORS.white,marginStart:10,width:24,height:24,position:'relative',alignSelf:'flex-end',}}/> */}

          </Pressable>
        </View>
        <View style={{ flex: 1, flexDirection: 'row' }}>
          <View style={{ flex: 1, marginStart: 10 }}>
            <Text style={{ color: COLORS.white, fontSize: 12, }}>Account Type</Text>
            <Text style={{ color: COLORS.white, fontSize: 12, }}>{accType}</Text>
            <Text style={{ color: COLORS.white, fontSize: 12, }}>Account Type Description</Text>
            <Text style={{ color: COLORS.white , fontSize: 12,}}>{accDescription}</Text>
            <Text style={{ color: COLORS.white, fontSize: 12 }}>Account Number</Text>
            <Text style={{ color: COLORS.white, fontSize: 12,}}>{accNum}</Text>

          </View>
          <View style={{ alignSelf: 'center', justifyContent: 'center' }} >
            <Pressable onPress={() => navigation.navigate('ViewQrScreen')}>
              <Image
                source={require('../../assets/icons/qr_code2.png')} style={{ width: 52, height: 52, position: 'relative', alignSelf: 'flex-end', justifyContent: 'center' }} />

            </Pressable>

          </View>

        </View>
      </View>
      <View style={{ flex: 1, backgroundColor: '#F12D', height: height, borderTopRightRadius: 20, borderTopLeftRadius: 20 }}>
        <View style={{ alignItems: 'center', justifyContent: 'center' }}>
          <View style={styles.numbersContainer}>
            {numbers.map(num => {
              return (
                accCatType === ApiMessages.ACCOUNT_CATEGORY_TYPE_AGENT  ?
                  num.id === 6 || num.id === 7 || num.id === 11 || num.id === 12  ?
                    <View></View>
                    :
                    <Pressable
                      style={styles.number}

                      onPress={() => onPressNumber(num.id)}
                    >
                      <Image source={num.icon} style={{ tintColor: COLORS.dark1, width: 36, height: 38, position: 'relative', }} />

                      <Text style={styles.numberText}>{num.tiltle}</Text>
                    </Pressable>
                  :
                  accCatType === ApiMessages.ACCOUNT_CATEGORY_TYPE_CREDIT ?
                    num.id === 1 || num.id === 2 || num.id === 7 || num.id === 8 || num.id === 9 || num.id === 10 ?
                      <View></View>
                      :
                      <Pressable style={styles.number}
                        onPress={() => onPressNumber(num.id)}
                      >
                        <Image source={num.icon} style={{ tintColor: COLORS.dark1, width: 40, height: 40, position: 'relative', }} />

                        <Text style={styles.numberText}>{num.tiltle}</Text>
                      </Pressable>

                    :
                    num.id === 9 || num.id === 10 || num.id === 11 || num.id === 12 ?
                      <View></View>
                      :
                      <Pressable style={styles.number}
                        onPress={() => onPressNumber(num.id)}
                      >
                        <Image source={num.icon} style={{ tintColor: COLORS.dark1, width: 40, height: 40, position: 'relative', }} />

                        <Text style={styles.numberText}>{num.tiltle}</Text>
                      </Pressable>


              );
            })}
            {/* <View style={[styles.cardDummy]}></View> */}
            {
              accMulCurrSupport===ApiMessages.IS_MULTI_CURRENCY_SUPPORT?
              <Pressable style={styles.number}
              onPress={() => onPressNumber(13)}
            >
              <Image source={MultiCurrencyIcon} style={{ tintColor: COLORS.dark1, width: 40, height: 40, position: 'relative', }} />

              <Text style={styles.numberText}>{"Multi\nCurrency"}</Text>
            </Pressable>
              :
              <View style={[styles.cardDummy]}></View>
            }

          </View>

        </View>


        <View style={{
          flex: 0, height: '10%', flexDirection: 'row',
          marginHorizontal: 20, marginBottom: 5,
          justifyContent: 'space-between'
        }}>
          <TouchableOpacity onPress={() => makeLogoutRequest()}>
            <Image source={require('../../assets/icons/power_off.png')} style={{ tintColor: COLORS.white, width: 36, height: 36, position: 'relative', alignSelf: 'flex-end', }} />

          </TouchableOpacity>
          {
            isAccount === ApiMessages.MORE_THAN_ONE_ACCOUNT && (
              <TouchableOpacity onPress={goToSwitchScreen}>
                <Image source={require('../../assets/icons/account_switch.png')} style={{ tintColor: COLORS.white, width: 36, height: 36, position: 'relative', alignSelf: 'flex-end', }} />

              </TouchableOpacity>

            )
          }



        </View>
      </View>
    </View>
  )
}

export default HomePrepaidScreen

const styles = StyleSheet.create({
  number: {
    width: card,
    height: card,
    borderRadius: 10,
    margin: 8,
    backgroundColor: COLORS.white,
    justifyContent: 'center',
    alignItems: 'center'
  },
  cardDummy: {

    width: card,
    height: card,
    borderRadius: 10,
    margin: 8,

    justifyContent: 'center',
    alignItems: 'center'

  },
  numbersContainer: {
    flexDirection: 'row',
    flexWrap: 'wrap',
    marginTop: 10,
    width: width,
    height: "85%",
    alignItems: 'center',
    justifyContent: 'center'
  },
  numberText: {
    fontSize: 14,
    letterSpacing: 0,
    textAlign: 'center',
    color: COLORS.dark1

  }
})