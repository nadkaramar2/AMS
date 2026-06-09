import {
    StyleSheet, Text, View, Dimensions, SafeAreaView,
    ScrollView, BackHandler, Pressable, ImageBackground,
    TouchableOpacity, Image, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import { StorageUtils } from '../utils/StorageUtils';
import { AuthenticationContoller } from '../controllers/AuthenticationController';
import { useIsFocused } from '@react-navigation/native';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import STRING from '../constants/string';
import addAccountIcon from 'AmsApp/src/assets/icons/add-user.png'

var authenticationContoller = new AuthenticationContoller();
var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();
const { width, height } = Dimensions.get('window');

const SwitchAccountScreen = ({ navigation }) => {
    const [accCatType, setAccCatType] = useState(null);
    const [accListArr, setAccListArr] = useState([]);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const goToDashboard = () => {
        //go to  screen
        // navigation.goBack();
        navigation.navigate("Root");
    };
    const goToLoginScreen = () => {
        //go to login screen
        navigation.navigate("LoginScreen");
    };
    const goToAddAccountScreen = () => {
        //go to login screen
        navigation.navigate("AddAccountScreen");
    };
    const accList = [
        { id: 1 },
        // {id:2},
        // {id:3},
        // {id:4},
        // {id:5}

    ];

    const getSelectedAccDetails = (num) => {
        console.log(num.accountCategoryType);
        storageUtil.saveAccountNumber(num.strAccountNumber);
        storageUtil.saveAccountType(num.strAccountType);
        storageUtil.saveAccountCategoryType(num.accountCategoryType);
        storageUtil.saveAccountMainBalance(num.availableBalance);
        storageUtil.saveAccountUserQr(num.qrCodeImageUrl);
        storageUtil.saveIsOneAccount(ApiMessages.MORE_THAN_ONE_ACCOUNT);
        storageUtil.saveMultiCurrencySupportStatus(num.isMultiCurrencySupport);
        storageUtil.saveAccountTypeDescription(num.description);

        goToDashboard();

    };


    ///api 
    ///fetch accounts Data  Details
    const isFocused = useIsFocused();

    useEffect(() => {

        if (isFocused) {
            getInitialData();
            makeListAccountRequest();
        }

    }, [isFocused]);
    const getInitialData = async () => {
        let cat = await storageUtil.getAccountCategoryType();
        //  console.log("mylogcat: "+cat);
        setAccCatType(cat);
    };

    const makeListAccountRequest = () => {
        setLoading(true);
        authenticationContoller.makeAccountList()
            .then(async (response) => {
                setLoading(false);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
               console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    storageUtil.saveUserDetail(decrypt.accountHolderName);
                    setAccListArr(decrypt.accountNoList);

                } else {

                    console.log(decrypt);
                   // clearInputs();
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
                // console.log("decrypt:"+decrypt);
                storageUtil.ClearAll()
                goToLoginScreen();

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

            { text: 'OK', onPress: () => goToLoginScreen() },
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
                    <Topbar
                        visible={accCatType === null ? false : true}
                        onPress={goToDashboard}
                    />
                </View>
                <View style={StyleUtils.middleContainer}>
                    <View style={{ padding: 20, flex: 1 }}>
                        <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                            Select Account To Proceed
                        </Text>

                        <View style={{ flex: 10, marginBottom: 0, marginTop: 20, paddingBottom: 10 }} >
                            <ScrollView>
                                {
                                    accListArr.map((num, i) => {
                                        return (

                                            <Pressable
                                                key={i}
                                                style={styles.cardContainer}
                                                onPress={() => { getSelectedAccDetails(num) }}
                                            >

                                                <View style={styles.cardRow}>
                                                    <Text style={styles.cardTextLable}>Account Type: </Text>
                                                    <Text style={styles.cardTextValue}>{num.strAccountType}</Text>
                                                </View>
                                                <View style={styles.cardRow}>
                                                    <Text style={styles.cardTextLable}>Account Category Type: </Text>
                                                    <Text style={styles.cardTextValue}>{num.accountCategoryType}</Text>
                                                </View>
                                                <View style={styles.cardRow}>
                                                    <Text style={styles.cardTextLable}>Account No.: </Text>
                                                    <Text style={styles.cardTextValue}>{num.strAccountNumber}</Text>
                                                </View>
                                                <View style={styles.cardRow}>
                                                    <Text style={styles.cardTextLable}>Account Balance: </Text>
                                                    <Text style={styles.cardTextValue}>{num.availableBalance}</Text>
                                                </View>
                                            </Pressable>
                                        );
                                    })

                                }











                            </ScrollView>



                        </View>
                        <View style={{
                            flex: 0.5, flexDirection: 'row',
                            marginHorizontal: 20, marginBottom: 10,
                            justifyContent: 'space-between'
                        }}
                        >
                             <TouchableOpacity onPress={goToAddAccountScreen}>
                                <Image source={addAccountIcon} style={{ tintColor: COLORS.dark1, width: 36, height: 36, position: 'relative', alignSelf: 'flex-start', }} />

                            </TouchableOpacity>
                            <TouchableOpacity onPress={makeLogoutRequest}>
                                <Image source={require('../assets/icons/power_off.png')} style={{ tintColor: COLORS.dark1, width: 36, height: 36, position: 'relative', alignSelf: 'flex-end', }} />

                            </TouchableOpacity>


                        </View>


                    </View>
                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>

        </SafeAreaView>

    )
}

export default SwitchAccountScreen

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
        //  height:'20%',
        borderRadius: 15,
        padding: 10,
        marginBottom: 10,
        marginEnd: 10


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
        fontSize: 16
    },


})