import React, { useEffect } from 'react';
import {
  SafeAreaView,
  View,
  StyleSheet,
  Image,
  Text,
  Linking,
  TouchableOpacity,
  Pressable
} from 'react-native';

import {
  DrawerContentScrollView,
  DrawerItemList,
  DrawerItem,
} from '@react-navigation/drawer';
import COLORS from '../../constants/colors';


//icons path
import userIcon from 'AmsApp/src/assets/icons/user.png'
import ChangePassIcon from 'AmsApp/src/assets/icons/key.png'
import pinSetupIcon from 'AmsApp/src/assets/icons/pincode.png'
import changePinIcon from 'AmsApp/src/assets/icons/password.png'
import viewIcon from 'AmsApp/src/assets/icons/eye1.png'
import upgradeIcon from 'AmsApp/src/assets/icons/man-with-ascending-arrow.png'
import addAccountIcon from 'AmsApp/src/assets/icons/add-user.png'
import cardIcon from 'AmsApp/src/assets/icons/card.png'
import logoutIcon from 'AmsApp/src/assets/icons/power_off.png'
import qrIcon from 'AmsApp/src/assets/icons/qr_code.png'
import refundIcon from 'AmsApp/src/assets/icons/money-withdrawal.png'
import updateIcon from 'AmsApp/src/assets/icons/reload1.png'
import ApiMessages from '../../messages/ApiMessages';
import { StorageUtils } from '../../utils/StorageUtils';




var storageUtil = new StorageUtils();
/// Credit for C ,Agent for A, and prepaid for P,GIFT for G, merchant for M
var accCatType;//"C"; // M  --C--P/A/G
var tierStatus;
var custId;
var custName;
var multiCurrencyFlag;

const CustomeSidebarMenuPrepaid = (props, { navigation }) => {
  useEffect(() => {
    async function data() {
      accCatType = await storageUtil.getAccountCategoryType();
      tierStatus = await storageUtil.getTierStatus();
      custId = await storageUtil.getUserCustIdDetails();
      custName = await storageUtil.getUserDetail();
      multiCurrencyFlag = await storageUtil.getMultiCurrencySupportStatus();
      // console.log(accCatType);
    }
    data();

  }, []);


  let menuItems = multiCurrencyFlag===ApiMessages.IS_MULTI_CURRENCY_SUPPORT?
  [
    { id: 1, icon: userIcon, tiltle: "Account Profile" },
    { id: 2, icon: ChangePassIcon, tiltle: "Change Password" },
    { id: 3, icon: pinSetupIcon, tiltle: "PIN Setup" },
    { id: 4, icon: changePinIcon, tiltle: "Change PIN" },
    { id: 5, icon: ChangePassIcon, tiltle: "Forgot PIN" },
    { id: 6, icon: viewIcon, tiltle: "View Limit" },
    { id: 7, icon: updateIcon, tiltle: "Update View Limit" },
    { id: 8, icon: viewIcon, tiltle: "View Credit Limit" },
    { id: 9, icon: updateIcon, tiltle: "Update View Credit Limit" },
    { id: 10, icon: upgradeIcon, tiltle: tierStatus === "tier1" ? "Upgrade To Tier 2" : "Upgrade To Tier 3" },
    { id: 11, icon: addAccountIcon, tiltle: "AddAccount" },
    { id: 12, icon: refundIcon, tiltle: "Refund Transaction" },
    { id: 13, icon: qrIcon, tiltle: "Dyanamic Qr" },
    { id: 14, icon: cardIcon, tiltle: "Request Card" },
    { id: 15, icon: viewIcon, tiltle: "View Wallet Distribution" },
    { id: 16, icon: updateIcon, tiltle: "Update Wallet Distribution" },
    { id: 17, icon: addAccountIcon, tiltle: "Raise Complaint" },
    { id: 18, icon: viewIcon, tiltle: "View Complaint" },
    { id: 19, icon: userIcon, tiltle: "Raise Dormant Active" },

    { id: 20, icon: userIcon, tiltle: "Account Closure Request" },
    { id: 21, icon: updateIcon, tiltle: "Change Currency Priority" },
    { id: 22, icon: logoutIcon, tiltle: "Logout" },
    

  ]:
  [
    { id: 1, icon: userIcon, tiltle: "Account Profile" },
    { id: 2, icon: ChangePassIcon, tiltle: "Change Password" },
    { id: 3, icon: pinSetupIcon, tiltle: "PIN Setup" },
    { id: 4, icon: changePinIcon, tiltle: "Change PIN" },
    { id: 5, icon: ChangePassIcon, tiltle: "Forgot PIN" },
    { id: 6, icon: viewIcon, tiltle: "View Limit" },
    { id: 7, icon: updateIcon, tiltle: "Update View Limit" },
    { id: 8, icon: viewIcon, tiltle: "View Credit Limit" },
    { id: 9, icon: updateIcon, tiltle: "Update View Credit Limit" },
    { id: 10, icon: upgradeIcon, tiltle: tierStatus === "tier1" ? "Upgrade To Tier 2" : "Upgrade To Tier 3" },
    { id: 11, icon: addAccountIcon, tiltle: "AddAccount" },
    { id: 12, icon: refundIcon, tiltle: "Refund Transaction" },
    { id: 13, icon: qrIcon, tiltle: "Dyanamic Qr" },
    { id: 14, icon: cardIcon, tiltle: "Request Card" },
    { id: 15, icon: viewIcon, tiltle: "View Wallet Distribution" },
    { id: 16, icon: updateIcon, tiltle: "Update Wallet Distribution" },
    { id: 17, icon: addAccountIcon, tiltle: "Raise Complaint" },
    { id: 18, icon: viewIcon, tiltle: "View Complaint" },
    { id: 19, icon: userIcon, tiltle: "Raise Dormant Active" },

    { id: 20, icon: userIcon, tiltle: "Account Closure Request" },
  //  { id: 21, icon: updateIcon, tiltle: "Change Currency Priority" },
    { id: 22, icon: logoutIcon, tiltle: "Logout" },
    

  ]
  ;

  const goToScreen = (menuItemId) => {
    props.navigation.closeDrawer();// drawer closed when click
    var screenName;
    switch (menuItemId) {
      case 1:
        screenName = "AccountProfileScreen";
        break;
      case 2:
        screenName = "ChangePasswordScreen";
        break;
      case 3:
        screenName = "PinSetupScreen";
        break;
      case 4:
        screenName = "ChangePinScreen";
        break;
      case 5:
        screenName = "ForgotPinScreen";
        break;
      case 6:
        screenName = "ViewLimitScreen";
        break;
      case 7:
        screenName = "UpdateViewLimitScreen";
        break;
      case 8:
        screenName = "ViewCreditLimit";
        break;
      case 9:
        screenName = "UpdateCreditLimit";
        break;
      case 10:
        tierStatus === "tier1" ? screenName = "UpgradeTierScreen" : screenName = "UpgradeToTierThreeScreen";
        break;
      case 11:
        screenName = "AddAccountScreen";
        break;
      case 12:
        screenName = "MerchantRefundScreen";
        break;
      case 13:
        screenName = "DyanamicQrScreen";
        break;
      case 14:
        screenName = "RequestCardScreen";
        break;
      case 15:
        screenName = "ViewWalletDistributionScreen";
        break;
      case 16:
        screenName = "UpdateWalletDistributionScreen";
        break;
      case 17:
        screenName = "RaiseComplaintScreen";
        break;
      case 18:
        screenName = "ViewComplaintScreen";
        break;
      case 19:
          screenName = "RequestDormantActiveScreen";
          break;
      case 20:
        screenName = "AccountClosureScreen";
        break;
      case 21:
        screenName = "ChangingOfAccountTypeWiseCurrencyPriorityScreen";
        break;
        case 22:
        screenName = "LoginScreen";
        break;


    }
    if (screenName === "UpgradeToTierThreeScreen") {
      props.navigation.navigate('UpgradeToTierThreeScreen', { name: 'poi' });
    } else {
      props.navigation.navigate(screenName);
    }

  };

  return (
    <SafeAreaView style={{ flex: 1 }}>
      {/*Top Large Image */}


      <View style={{
        borderBottomEndRadius: 15, borderBottomStartRadius: 0,
        backgroundColor: COLORS.dark1, justifyContent: 'center',
        alignItems: 'flex-start', padding: 10
      }}
      >
        <View style={{flexDirection:'row'}}>
        <Image
          source={require('AmsApp/src/assets/images/app_logo.png')}
          style={[styles.profileIcon, { backgroundColor: COLORS.white }]}
        />
        <Image
          source={require('AmsApp/src/assets/images/app_logo.png')}
          style={[styles.sideMenuProfileIcon, { backgroundColor: COLORS.white }]}
        />
        </View>
        {/* <Image
          source={require('AmsApp/src/assets/images/app_logo.png')}
          style={[styles.sideMenuProfileIcon, { backgroundColor: COLORS.white }]}
        /> */}
        <Text style={{
          marginTop: 10, fontWeight: 700, color: COLORS.white,
          fontSize: 12
        }}
        >{"Cust Id: " + custId + " (" + tierStatus + ")"}
        </Text>
        <Text style={{
          marginStart: 0, fontWeight: 700, color: COLORS.white,
          fontSize: 14
        }}
        >{custName}</Text>

      </View>


      <DrawerContentScrollView {...props}>
        <DrawerItemList {...props} />

        {menuItems.map(num => {
          return (

            accCatType === ApiMessages.ACCOUNT_CATEGORY_TYPE_MERCHANT  ?
              num.id === 8 || num.id === 9 
             // || multiCurrencyFlag===ApiMessages.IS_MULTI_CURRENCY_SUPPORT?null:num.id===21
              ?
                <View></View>
                :
                <>

                  <Pressable
                    style={[styles.menuButton, { justifyContent: "space-between" }]}
                    onPress={() => { goToScreen(num.id) }}

                  >

                    <View style={{ flexDirection: 'row' }}>
                      <Image
                        style={styles.menuIcon}
                        source={num.icon}
                      />
                      <Text style={styles.menuTitile}>{num.tiltle}</Text>


                    </View>
                    <Image
                      style={{ width: 24, height: 24, tintColor: COLORS.darkLight }}
                      source={require('../../assets/icons/right-arrow.png')}
                    />

                  </Pressable>
                  <View style={styles.horizontalLine} />
                </>
              :
              accCatType === ApiMessages.ACCOUNT_CATEGORY_TYPE_CREDIT ?
                num.id === 12 || num.id === 13 
               // || multiCurrencyFlag===ApiMessages.IS_MULTI_CURRENCY_SUPPORT?null:num.id===21
                ?
                  <View></View>
                  :
                  <>

                    <Pressable
                      style={[styles.menuButton, { justifyContent: "space-between" }]}
                      onPress={() => { goToScreen(num.id) }}

                    >

                      <View style={{ flexDirection: 'row' }}>
                        <Image
                          style={styles.menuIcon}
                          source={num.icon}
                        />
                        <Text style={styles.menuTitile}>{num.tiltle}</Text>


                      </View>
                      <Image
                        style={{ width: 24, height: 24, tintColor: COLORS.darkLight }}
                        source={require('../../assets/icons/right-arrow.png')}
                      />

                    </Pressable>
                    <View style={styles.horizontalLine} />
                  </>

                :
                num.id === 8 || num.id === 9 || num.id === 12 || num.id === 13
                // multiCurrencyFlag===ApiMessages.IS_MULTI_CURRENCY_SUPPORT?null:num.id===21 
                ?
                  <View></View>
                  :
                  <>
                    

                    <Pressable
                      style={[styles.menuButton, { justifyContent: "space-between" }]}
                      onPress={() => { goToScreen(num.id) }}

                    >

                      <View style={{ flexDirection: 'row' }}>
                        <Image
                          style={styles.menuIcon}
                          source={num.icon}
                        />
                        <Text style={styles.menuTitile}>{num.tiltle}</Text>


                      </View>
                      <Image
                        style={{ width: 24, height: 24, tintColor: COLORS.darkLight }}
                        source={require('../../assets/icons/right-arrow.png')}
                      />

                    </Pressable>
                    <View style={styles.horizontalLine} />
                  </>
          );
        })
        }
        <DrawerItem
          label="About"
          style={{ display: 'none' }}
        />
        {/* <View style={styles.customItem}>
          <Text
           >
            Rate Us
          </Text>
          <Image
            source={{uri: BASE_PATH + 'star_filled.png'}}
            style={styles.iconStyle}
          />
        </View> */}
      </DrawerContentScrollView>
      {/* <Text
        style={{
          fontSize: 16,
          textAlign: 'center',
          color: 'grey'
        }}>
        www.aboutreact.com
      </Text> */}
    </SafeAreaView>
  )
}

export default CustomeSidebarMenuPrepaid

const styles = StyleSheet.create({
  horizontalLine: {
    borderColor: 'rgba(0,0,95,0.3)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: '100%',


  },
  sideMenuProfileIcon: {
    resizeMode: 'center',
    width: 100,
    height: 100,
    borderRadius: 100 / 2,
    alignSelf: 'center',
    marginStart:10,
  },
  profileIcon: {
    resizeMode: 'center',
    width: 50,
    height: 50,
    borderRadius: 100 / 2,
   
    alignSelf:'center',
  },
  iconStyle: {
    width: 15,
    height: 15,
    marginHorizontal: 5,
  },
  customItem: {
    padding: 16,
    flexDirection: 'row',
    alignItems: 'center'
  },
  menuButton: {
    flexDirection: 'row',
    padding: 10


  },
  menuIcon: {
    width: 20,
    height: 20,
    marginEnd: 10,
    tintColor: COLORS.dark1
  },
  menuTitile: {

    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 400
  }

})