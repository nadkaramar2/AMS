

import {
  StyleSheet, Text, View, Image, BackHandler,
  TouchableOpacity, Dimensions
} from 'react-native'
import React from 'react'
import COLORS from '../../constants/colors'



const { width, height } = Dimensions.get('window');
var card = 100;


const HomecreditScreen = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToSwitchScreen = () => {
    navigation.navigate('SwitchAccountScreen');
  };



  return (
    <View style={{ margin: 0, flex: 1, backgroundColor: COLORS.light1 }}>
      <View style={{ margin: 20, backgroundColor: COLORS.dark1, height: height / 5, borderRadius: 25 }}>
        <View style={{ flexDirection: 'row', margin: 10 }}>
          <TouchableOpacity style={{ flexDirection: 'row' }}>
            <Image source={require('../../assets/icons/eye1.png')} style={{ tintColor: COLORS.white, marginEnd: 10, width: 30, height: 30, position: 'relative', alignSelf: 'flex-end', }} />
            <Text style={{ color: COLORS.white, fontSize: 22 }}>View Balance</Text>
            <Image source={require('../../assets/icons/reload.png')} style={{ tintColor: COLORS.white, marginStart: 10, width: 24, height: 24, position: 'relative', alignSelf: 'flex-end', }} />

          </TouchableOpacity>
        </View>
        <View style={{ flex: 1, flexDirection: 'row' }}>
          <View style={{ flex: 1, margin: 10 }}>
            <Text style={{ color: COLORS.white }}>Account Type</Text>
            <Text style={{ color: COLORS.white }}>PPD</Text>
            <Text style={{ color: COLORS.white }}>Account NO</Text>
            <Text style={{ color: COLORS.white }}>12345678901234567890</Text>

          </View>
          <View style={{ justifyContent: 'center' }} >
            <TouchableOpacity onPress={() => navigation.navigate('ViewQrScreen')}>
              <Image source={require('../../assets/icons/qr_code2.png')} style={{ width: 75, height: 75, position: 'relative', alignSelf: 'flex-end', }} />

            </TouchableOpacity>

          </View>

        </View>
      </View>
      <View style={{ flex: 1, backgroundColor: '#F12D', height: height, borderTopRightRadius: 20, borderTopLeftRadius: 20 }}>
        <View style={{ flex: 1, margin: 15 }}>
          <View style={{ flex: 1, flexDirection: 'row', justifyContent: 'space-between' }}>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('WalletBalanceScreen')}>
                <Image source={require('../../assets/icons/wallet.png')} style={{ width: 50, height: 50, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>Wallet</Text>
                <Text style={{ marginTop: 0 }}>Balance</Text>
              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }}
                onPress={() => navigation.navigate('ViewBalanceScreen')}>
                <Image source={require('../../assets/icons/banknotes.png')} style={{ width: 50, height: 50, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>View</Text>
                <Text style={{ marginTop: 0 }}>Balance</Text>
              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('LinkedCardsScreen')} >
                <Image source={require('../../assets/icons/card.png')} style={{ width: 50, height: 50, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>View</Text>
                <Text style={{ marginTop: 0 }}>Linked Cards</Text>
              </TouchableOpacity>
            </View>



          </View>
          <View style={{ flex: 1, flexDirection: 'row', justifyContent: 'space-between' }}>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('ViewAccountStatementScreen')} >
                <Image source={require('../../assets/icons/balance-sheet.png')} style={{ width: 40, height: 45, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0, justifyContent: 'center', alignSelf: 'center' }}>Account</Text>
                <Text style={{ marginTop: 0, justifyContent: 'center', alignSelf: 'center' }}>Statement</Text>

              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('ViewTransactionScreen')} >
                <Image source={require('../../assets/icons/transaction.png')} style={{ width: 40, height: 45, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0, }}>View</Text>
                <Text style={{ marginTop: 0, }}>Transaction</Text>


              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('SendMoneyToThirdParty')}>

                <Image source={require('../../assets/icons/ThirdPartyTxn.png')} style={{ width: 35, height: 45, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>Send </Text>
                <Text style={{ marginTop: 0 }}> To 3rd party</Text>
              </TouchableOpacity>
            </View>



          </View>
          <View style={{ flex: 1, flexDirection: 'row', justifyContent: 'space-between' }}>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('SendMoneyAndPayToMerchant', { name: 'P2M' })}>

                <Image source={require('../../assets/icons/send-money.png')} style={{ width: 40, height: 50, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>Pay</Text>
                <Text style={{ marginTop: 0 }}>To Merchant</Text>

              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, backgroundColor: COLORS.white, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              <TouchableOpacity style={{ alignItems: 'center', justifyContent: 'center' }} onPress={() => navigation.navigate('SendMoneyAndPayToMerchant', { name: 'P2P' })}>

                <Image source={require('../../assets/icons/send-money.png')} style={{ width: 50, height: 50, position: 'relative', alignSelf: 'center', tintColor: COLORS.dark1 }} />
                <Text style={{ marginTop: 0 }}>Send</Text>
                <Text style={{ marginTop: 0 }}>Money</Text>
              </TouchableOpacity>
            </View>
            <View style={{ margin: 0, width: card, height: card, borderRadius: 10, justifyContent: 'center' }}>
              {/* <TouchableOpacity style={{alignItems:'center',justifyContent:'center'}} >
                <Image source={require('../../assets/icons/qr_code2.png')} style={{width:50,height:50,position:'relative',alignSelf:'center',}}/>
                <Text style={{marginTop:10}}>View </Text>
              </TouchableOpacity> */}
            </View>



          </View>





        </View>

        <View style={{
          flex: 0, height: '10%', flexDirection: 'row',
          marginHorizontal: 20, marginBottom: 5,
          justifyContent: 'space-between'
        }}>
          <TouchableOpacity>
            <Image source={require('../../assets/icons/power_off.png')} style={{ tintColor: COLORS.white, width: 45, height: 45, position: 'relative', alignSelf: 'flex-end', }} />

          </TouchableOpacity>
          <TouchableOpacity onPress={goToSwitchScreen}>
            <Image source={require('../../assets/icons/account_switch.png')} style={{ tintColor: COLORS.white, width: 45, height: 45, position: 'relative', alignSelf: 'flex-end', }} />

          </TouchableOpacity>

        </View>
      </View>
    </View>
  )
}

export default HomecreditScreen

const styles = StyleSheet.create({})
