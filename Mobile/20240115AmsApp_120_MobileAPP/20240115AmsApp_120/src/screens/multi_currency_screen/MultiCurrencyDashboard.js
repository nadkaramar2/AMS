import {
    StyleSheet, View, SafeAreaView, BackHandler, Text,
    ImageBackground, Alert, Dimensions, TouchableOpacity
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Button from '../../components/Button';

import Loader from '../../components/Loader';
import { DataTable } from 'react-native-paper';
import { StyleUtils } from '../../utils/StyleUtils';

import STRING from '../../constants/string';
import { useIsFocused } from "@react-navigation/native";
import { MultiCurrencyController } from '../../controllers/MultiCurrencyController';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import ApiMessages from '../../messages/ApiMessages';
import { ScrollView } from 'react-native';



const { width, height } = Dimensions.get('window');

var multiCurrencyController = new MultiCurrencyController();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);
const MultiCurrencyDashboard = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [loading, setLoading] = useState(false);
    const [multiCurrencyWalletList, setMultiCurrencyWalletList] = useState([]);
    const goToDashboard = () => {
        //go to dashboard screen
        navigation.goBack();
    };
    const onPressGotoScreen = (screen) => {
        navigation.navigate(screen);
    };

    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [

            { text: 'OK', onPress: () => goToDashboard() },
        ]);

    };
    const isFocused = useIsFocused();

    useEffect(() => {

        if (isFocused) {
            ///Api
            makeRequestforMultiCurrencyWallet();
        }

    }, [isFocused]);
    const makeRequestforMultiCurrencyWallet = () => {
        setLoading(true);
        multiCurrencyController.makeMultiCurrencyWalletRequest()
            .then(async (response) => {
                setLoading(false);


                let iv = await storageUtil.getIv();
                let pharse = await storageUtil.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {

                    ///Add Sucess
                    setMultiCurrencyWalletList(decrypt.walletAccountResponses);

                } else {
                    console.log(decrypt);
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


    // const accNoCurrPriorityList = [
    //     { key: 1, strPriority: "1", accNo: "1000000541USD", strClosingBalance: "100.00", strCurrencyCode: 'USD', strCreatedDate: "2023-11-13" },
    //     { key: 2, strPriority: "2", accNo: "1000000541AUD", strClosingBalance: "2323.00", strCurrencyCode: 'AUD', strCreatedDate: "2023-11-13" },
    //     { key: 3, strPriority: "3", accNo: "1000000541CNY", strClosingBalance: "33232.00", strCurrencyCode: 'CNY', strCreatedDate: "2023-11-13" },
    //     { key: 4, strPriority: "4", accNo: "1000000541HKD", strClosingBalance: "423223.00", strCurrencyCode: 'HKD', strCreatedDate: "2023-11-13" },
    //     { key: 5, strPriority: "5", accNo: "1000000541JPY", strClosingBalance: "99999999.00", strCurrencyCode: 'JPY', strCreatedDate: "2023-11-13" },

    // ];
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
                    <Topbar onPress={goToDashboard}
                    />
                </View>
                <View style={StyleUtils.middleContainer}>
                    <Text style={{ marginTop: 20, fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                        Multi-Currency
                    </Text>

                    <View style={styles.mainBodyContainer}>

                        <ScrollView style={{ height: '80%' }}>
                            <>


                                {multiCurrencyWalletList.map((item,i) => (
                                    <View key={i} style={styles.cardContainer}>
                                        <View style={{ flexDirection: 'row', justifyContent: 'space-between' }}>
                                            <View style={{ backgroundColor: COLORS.light, width: "80%", paddingVertical: 5 }}>
                                                <Text style={{ marginStart: 20, color: COLORS.black,fontWeight:'700' }}>{item.currencyCode}</Text></View>
                                            <View style={{
                                                backgroundColor: COLORS.dark1, width: '20%',
                                                borderRadius: 20, justifyContent: 'center'

                                            }}
                                            ><Text style={{ color: COLORS.white, alignSelf: 'center', fontWeight: 'bold' }}>{item.priority}</Text></View>

                                        </View>

                                        <View style={{ padding: 10, justifyContent: 'space-between', flexDirection: 'row' }}>

                                            <Text style={{ marginStart: 10, color:COLORS.black,fontWeight:'500'}}>{item.walletAccountNumber}</Text>

                                        </View>
                                        <View style={styles.cardHLine} />
                                        <View style={{ padding: 10, justifyContent: 'space-between', flexDirection: 'row' }}>
                                            <Text style={{ marginStart: 10, color: COLORS.dark1,fontWeight:'700' }}>Balance</Text>
                                            <Text style={{ marginEnd: 10, color: COLORS.black,fontWeight:'500' }}>{item.balance+" "+item.currencyCode}</Text>
                                        </View>
                                    </View>
                                ))}
                            </>
                            <View style={{height:50}}/>
                        </ScrollView>





                        {/* <DataTable style={{ marginTop: 20 }}>
                            <DataTable.Header>
                                <DataTable.Title style={{ flex: .7, backgroundColor: COLORS.darkLight, borderWidth: 1, justifyContent: 'center' }} numberOfLines={2}><Text style={styles.titleText}>Priority</Text></DataTable.Title>
                                <DataTable.Title style={{ flex: 2, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={2}><Text style={styles.titleText}>Currency Wallet</Text></DataTable.Title>
                                <DataTable.Title style={{ flex: 1.5, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={2}><Text style={styles.titleText}>Current Balance</Text></DataTable.Title>
                                <DataTable.Title style={{ flex: 0.8, backgroundColor: COLORS.darkLight, borderTopWidth: 1, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }} numberOfLines={2}><Text style={styles.titleText}>Currency Code</Text></DataTable.Title>
                            </DataTable.Header>
                            <ScrollView style={{ height: '80%' }}>
                                <>


                                    {multiCurrencyWalletList.map((item) => (
                                        <DataTable.Row key={item.key}>
                                            <DataTable.Cell style={{ flex: .7, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}>{item.priority + '\t'}</DataTable.Cell>
                                            <DataTable.Cell style={{ flex: 2, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}>{item.walletAccountNumber + ' \t '}</DataTable.Cell>
                                            <DataTable.Cell style={{ flex: 1.5, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, justifyContent: 'flex-end' }}>{item.balance + '\t'}</DataTable.Cell>

                                            <DataTable.Cell style={{ flex: .8, borderStartWidth: 1, backgroundColor: COLORS.white, borderBottomWidth: 1, borderEndWidth: 1, justifyContent: 'center' }}>{item.currencyCode}</DataTable.Cell>

                                        </DataTable.Row>
                                    ))}
                                </>
                            </ScrollView>

                        </DataTable> */}


                    </View>
                    <View style={{backgroundColor:COLORS.light,marginEnd: 14}}>
                    <View style={{ flexDirection: 'row', marginTop: 20, marginHorizontal: 20, justifyContent: 'space-between' }}>
                        <TouchableOpacity
                            onPress={() => { onPressGotoScreen('LrsLimitScreen') }}
                            style={[styles.buttonBox, { width: '30%' }]}
                        >
                            <Text style={styles.text}>Check</Text><Text style={styles.text}>LRS Limit</Text>
                        </TouchableOpacity>
                        <TouchableOpacity
                            onPress={() => { onPressGotoScreen('CurrencyWalletStatement') }}
                            style={[styles.buttonBox, { width: '30%' }]}
                        >
                            <Text style={styles.text}>Wallet</Text><Text style={styles.text}>Statement</Text>
                        </TouchableOpacity>
                        <TouchableOpacity
                            onPress={() => { onPressGotoScreen('ConversionRateScreen') }}
                            style={[styles.buttonBox, { width: '30%' }]}
                        >
                            <Text style={styles.text}>Conversion</Text><Text style={styles.text}>Rate</Text>
                        </TouchableOpacity>


                    </View>
                    <View style={{ flexDirection: 'row', margin: 20, justifyContent: 'space-between' }}>
                        <TouchableOpacity onPress={() => { onPressGotoScreen('LoadMoneyScreen') }} style={[styles.buttonBox, { width: '30%' }]}><Text style={styles.text}>Load</Text><Text style={styles.text}>Money</Text></TouchableOpacity>
                        <TouchableOpacity onPress={() => { onPressGotoScreen('PerformTxnScreen') }} style={[styles.buttonBox, { width: '30%' }]}><Text style={styles.text}>Perform</Text><Text style={styles.text}>Transaction</Text></TouchableOpacity>
                        <TouchableOpacity
                            onPress={() => {
                                 onPressGotoScreen('TransferCurrencyScreen')
                               // alert('Coming Soon');
                            }}
                            style={[styles.buttonBox, { width: '30%' }]}><Text style={styles.text}>
                                Currency</Text><Text style={styles.text}>Transfer</Text>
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

export default MultiCurrencyDashboard

const styles = StyleSheet.create({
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
        //justifyContent: 'center',
        // padding: 20,
        marginEnd: 10,


    },
    buttonBox: {
        alignItems: 'center',
        backgroundColor: COLORS.dark1,
        padding: 5,
        borderRadius: 10

    },
    text: {
        color: COLORS.white,
        justifyContent: 'center',
        alignSelf: 'center',
        fontSize: 12
    },
    titleText: {
        color: COLORS.dark1, fontWeight: 700
    },
    cardContainer: {
        marginHorizontal: 10,

        backgroundColor: COLORS.white,
        borderRadius: 15,
        elevation: 2,
        marginTop: 10,
        padding: 2


    },
    cardHLine: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: "90%",
        marginTop: 0,
        justifyContent: 'center',
        alignSelf: 'center'

    },

})