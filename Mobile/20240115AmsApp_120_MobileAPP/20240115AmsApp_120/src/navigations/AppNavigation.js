import 'react-native-gesture-handler';

import { StyleSheet, Text, View, Image } from 'react-native'
import React, { useEffect, useState } from 'react'
import { NavigationContainer } from '@react-navigation/native'
import { createNativeStackNavigator } from '@react-navigation/native-stack'
import { DrawerContentScrollView, DrawerItem, DrawerItemList, createDrawerNavigator } from '@react-navigation/drawer'
import HomePrepaidScreen from '../screens/DashboardScreen/HomePrepaidScreen'
import AccountProfileScreen from '../screens/AccountProfileScreen'
import SplashScreen from '../screens/SplashScreen'
import LoginScreen from '../screens/LoginScreen'
import UserDetailsSignUpScreen from '../screens/signup_screens/UserDetailsSignUpScreen';
import OptSignUpScreen from '../screens/signup_screens/OptSignUpScreen';
import SetPasswordSignUpScreen from '../screens/signup_screens/SetPasswordSignUpScreen';
import AddressSignUpScreen from '../screens/signup_screens/AddressSignUpScreen';
import UserPhoto from '../screens/camera/UserPhoto';
import CustomeSidebarMenuPrepaid from '../screens/DashboardScreen/CustomeSidebarMenuPrepaid';
import AddAccountScreen from '../screens/AddAccountScreen';
import ViewLimitScreen from '../screens/ViewLimitScreen';
import UpgradeTierScreen from '../screens/upgrade_tier_screen/UpgradeTierScreen';
import RequestCardScreen from '../screens/RequestCardScreen';
import ChangePasswordScreen from '../screens/ChangePasswordScreen';
import PinSetupScreen from '../screens/pin_screen/PinSetupScreen';
import ChangePinScreen from '../screens/pin_screen/ChangePinScreen';
import ForgotPinScreen from '../screens/pin_screen/ForgotPinScreen';
import SwitchAccountScreen from '../screens/SwitchAccountScreen';
import ViewLinkedCardsScreen from '../screens/ViewLinkedCardsScreen';
import WalletBalanceScreen from '../screens/prepaid_screens/WalletBalanceScreen';
import ForgotPasswordScreen from '../screens/ForgotPasswordScreen';
import ViewBalanceScreen from '../screens/prepaid_screens/ViewBalanceScreen';
import ViewTransactionScreen from '../screens/ViewTransactionScreen';
import ViewAccountStatementScreen from '../screens/ViewAccountStatementScreen';
import ViewQrScreen from '../screens/QrScreen/ViewQrScreen';
import SendMoneyToThirdParty from '../screens/payment_screen/SendMoneyToThirdParty';
import SendMoneyAndPayToMerchantScreen from '../screens/payment_screen/SendMoneyAndPayToMerchantScreen';
import CashDepositeAndWithdrawalScreen from '../screens/payment_screen/CashDepositeAndWithdrawalScreen';
import OutStandingBalanceScreen from '../screens/credit_screens/OutStandingBalanceScreen';
import InterestToBePaidScreen from '../screens/credit_screens/InterestToBePaidScreen';
import MerchanrRefundScreen from '../screens/payment_screen/MerchanrRefundScreen';
import DyanamicQrScreen from '../screens/QrScreen/DyanamicQrScreen';
import UpgradeToTierThreeScreen from '../screens/upgrade_tier_screen/UpgradeToTierThreeScreen';
import ViewWalletDistributionScreen from '../screens/ViewWalletDistributionScreen';
import UpdateWalletDistributionScreen from '../screens/UpdateWalletDistributionScreen';
import RaiseComplaintScreen from '../screens/complaint_screen/RaiseComplaintScreen';
import ViewComplaintScreen from '../screens/complaint_screen/ViewComplaintScreen';
import UpdateViewLimitScreen from '../screens/UpdateViewLimitScreen';
import ViewCreditLimit from '../screens/credit_screens/ViewCreditLimit';
import UpdateCreditLimit from '../screens/credit_screens/UpdateCreditLimit';
import SendMoneyToThirdPartyAccessBank from '../screens/payment_screen/SendMoneyToThirdPartyAccessBank';
import AccountClosureScreen from '../screens/AccountClosureScreen';
import RequestDormantActiveScreen from '../screens/RequestDormantActiveScreen';
import ChangingOfAccountTypeWiseCurrencyPriorityScreen from '../screens/ChangingOfAccountTypeWiseCurrencyPriorityScreen';
import MultiCurrencyDashboard from '../screens/multi_currency_screen/MultiCurrencyDashboard';
import LoadMoneyScreen from '../screens/multi_currency_screen/LoadMoney/LoadMoneyScreen';
import PerformTxnScreen from '../screens/multi_currency_screen/PerformTxn/PerformTxnScreen';
import TransferCurrencyScreen from '../screens/multi_currency_screen/CurrencyTransfer/TransferCurrencyScreen';
import LoadMoneyConfirmation from '../screens/multi_currency_screen/LoadMoney/LoadMoneyConfirmation';
import LoadMoneySuccessful from '../screens/multi_currency_screen/LoadMoney/LoadMoneySuccessful';
import TransferCurrSuccessScreen from '../screens/multi_currency_screen/CurrencyTransfer/TransferCurrSuccessScreen';
import PerformTranSuccess from '../screens/multi_currency_screen/PerformTxn/PerformTranSuccess';
import LrsLimitScreen from '../screens/multi_currency_screen/LrsLimit/LrsLimitScreen';
import ConversionRateScreen from '../screens/multi_currency_screen/ConversionRate/ConversionRateScreen';
import CurrencyWalletStatement from '../screens/multi_currency_screen/currencyStatement/CurrencyWalletStatement';



const Stack = createNativeStackNavigator();
const Drawer = createDrawerNavigator();


function Root() {
  return (
    <Drawer.Navigator
      drawerContent={props => <CustomeSidebarMenuPrepaid {...props} />}
      screenOptions={({ navigation }) => ({
        headerRight: props =>
          <Image
            source={require('AmsApp/src/assets/images/app_logo.png')}
            style={{ tintColor: '#000', height: 40, width: 80 }}
          />,
      })}
    >

      <Drawer.Screen
        name="Home"
        component={HomePrepaidScreen}
        options={{
          headerTitle: "Dashboard", title: "Dashboard",
          drawerItemStyle: { display: 'none' }//for hide
        }}
      />

    </Drawer.Navigator>
  );

}



const AppNavigation = () => {
  const [initialRouteName, setInitialRouteName] = useState('');
  useEffect(() => {

    setTimeout(() => {
      authUser();
    }, 2000);
  }, []);

  const authUser = async () => {
    // const isConnected = await AppUtil.isNetworkAvailable();
    //console.log(isConnected);

    setInitialRouteName('LoginScreen');
    //setInitialRouteName('Root');



  };









  return (
    <NavigationContainer>
      {!initialRouteName ? (
        <SplashScreen />
      ) : (
        <>
          <Stack.Navigator
            initialRouteName={initialRouteName}
            screenOptions={{ headerShown: false }}
          >
            <Stack.Screen name='LoginScreen' component={LoginScreen} />
            <Stack.Screen name='ForgotPasswordScreen' component={ForgotPasswordScreen} />
            <Stack.Screen name='Root' component={Root} />
            {/* Registration Process start */}
            <Stack.Screen name='RegistrationScreen' component={UserDetailsSignUpScreen} />
            <Stack.Screen name='OtpScreen' component={OptSignUpScreen} />
            <Stack.Screen name='CameraScreen' component={UserPhoto} />
            <Stack.Screen name='AddressScreen' component={AddressSignUpScreen} />
            <Stack.Screen name='SetPasswordScreen' component={SetPasswordSignUpScreen} />

            {/* Registration Process end */}

            {/* Pre-piad ,gift,merchant ,Agent Screen start */}
            <Stack.Screen name='SwitchAccountScreen' component={SwitchAccountScreen} />
            <Stack.Screen name='LinkedCardsScreen' component={ViewLinkedCardsScreen} />
            <Stack.Screen name='ViewBalanceScreen' component={ViewBalanceScreen} />
            <Stack.Screen name='WalletBalanceScreen' component={WalletBalanceScreen} />
            <Stack.Screen name='ViewTransactionScreen' component={ViewTransactionScreen} />
            <Stack.Screen name='ViewAccountStatementScreen' component={ViewAccountStatementScreen} />
            <Stack.Screen name='ViewQrScreen' component={ViewQrScreen} />
            <Stack.Screen name='DyanamicQrScreen' component={DyanamicQrScreen} />
            {/* Credit Screen start */}
            <Stack.Screen name='OutStandingBalanceScreen' component={OutStandingBalanceScreen} />
            <Stack.Screen name='InterestToBePaidScreen' component={InterestToBePaidScreen} />

            {/* Payment  Process Screen */}
            <Stack.Screen name='SendMoneyToThirdParty' component={SendMoneyToThirdParty} />
            <Stack.Screen name='SendMoneyAndPayToMerchant' component={SendMoneyAndPayToMerchantScreen} />
            <Stack.Screen name='CashDepositeAndWithdrawalScreen' component={CashDepositeAndWithdrawalScreen} />
            <Stack.Screen name='MerchantRefundScreen' component={MerchanrRefundScreen} />

            {/* Menu  Screen */}
            <Stack.Screen name='AccountProfileScreen' component={AccountProfileScreen} />
            <Stack.Screen name='ChangePasswordScreen' component={ChangePasswordScreen} />
            <Stack.Screen name='PinSetupScreen' component={PinSetupScreen} />
            <Stack.Screen name='ChangePinScreen' component={ChangePinScreen} />
            <Stack.Screen name='ForgotPinScreen' component={ForgotPinScreen} />
            <Stack.Screen name='ViewLimitScreen' component={ViewLimitScreen} />
            <Stack.Screen name='UpdateViewLimitScreen' component={UpdateViewLimitScreen} />
            <Stack.Screen name='UpgradeTierScreen' component={UpgradeTierScreen} />
            <Stack.Screen name='UpgradeToTierThreeScreen' component={UpgradeToTierThreeScreen} />
            <Stack.Screen name='AddAccountScreen' component={AddAccountScreen} />
            <Stack.Screen name='RequestCardScreen' component={RequestCardScreen} />
            <Stack.Screen name='ViewWalletDistributionScreen' component={ViewWalletDistributionScreen} />
            <Stack.Screen name='UpdateWalletDistributionScreen' component={UpdateWalletDistributionScreen} />
            <Stack.Screen name='RaiseComplaintScreen' component={RaiseComplaintScreen} />
            <Stack.Screen name='ViewComplaintScreen' component={ViewComplaintScreen} />
            <Stack.Screen name='ViewCreditLimit' component={ViewCreditLimit} />
            <Stack.Screen name='UpdateCreditLimit' component={UpdateCreditLimit} />
            <Stack.Screen name='AccountClosureScreen' component={AccountClosureScreen} />
            <Stack.Screen name='RequestDormantActiveScreen' component={RequestDormantActiveScreen} />
            <Stack.Screen name='ChangingOfAccountTypeWiseCurrencyPriorityScreen' component={ChangingOfAccountTypeWiseCurrencyPriorityScreen} />

            {/*******
             * Multi - Currency
             * start
             */}
                <Stack.Screen name='MultiCurrencyDashboard' component={MultiCurrencyDashboard} />
                    {/***
                     * check LRS Limit
                     */}
                      <Stack.Screen name='LrsLimitScreen' component={LrsLimitScreen} />
                       {/***
                     * Conversion Rate Screen
                     */}
                      <Stack.Screen name='ConversionRateScreen' component={ConversionRateScreen} />
                      {/* wallet Statement Screen
                     */}
                      <Stack.Screen name='CurrencyWalletStatement' component={CurrencyWalletStatement} />

                    {/*****LoadMoney */}
                <Stack.Screen name='LoadMoneyScreen' component={LoadMoneyScreen} />
                <Stack.Screen name='LoadMoneyConfirmation' component={LoadMoneyConfirmation} />
                <Stack.Screen name='LoadMoneySuccessful' component={LoadMoneySuccessful} />


                    {/*****Perform Transaction */}
                <Stack.Screen name='PerformTxnScreen' component={PerformTxnScreen} />
                <Stack.Screen name='PerformTranSuccess' component={PerformTranSuccess} />


                    {/*****Transfer Currency */}
                <Stack.Screen name='TransferCurrencyScreen' component={TransferCurrencyScreen} />
                <Stack.Screen name='TransferCurrSuccessScreen' component={TransferCurrSuccessScreen} />

                
              
              {/*******
             * Multi - Currency
             * End
             */}


          </Stack.Navigator>
        </>
      )}

    </NavigationContainer>







  )
}



export default AppNavigation

const styles = StyleSheet.create({})