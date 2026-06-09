import {
    StyleSheet, Text, View, Dimensions, SafeAreaView, Image, BackHandler,
    ScrollView, Pressable, ImageBackground, Alert
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import { DataTable } from 'react-native-paper';
import CardAccountDetails from '../../components/cards/CardAccountDetails'
import COLORS from '../../constants/colors';
import { PrePaidOperationController } from '../../controllers/PrePaidOperationController';

import ApiMessages from '../../messages/ApiMessages';
import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import STRING from '../../constants/string';

const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);

const WalletBalanceScreen = ({ navigation }) => {

    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
    };

    const [showTable, setShowTable] = useState(false);
    const [accWalletListArr, setAccWalletListArr] = useState([]);
    const [totalWalletBalance, setTotalWalletBalance] = useState('');
    const [loading, setLoading] = useState(false);
    var walletList = [

        {
            accNo: '123456789123456789',
            amount: '2200'

        },
        {
            accNo: '6694093044',
            amount: '2267'

        },
        {
            accNo: '6694093045',
            amount: '5689'

        }

    ];

    const showWallet = () => {
        //setShowTable(true);
        makeWalletBalanceList();

    };

    /////////////////APi////////////////

    /// wallet bal list Api
    const makeWalletBalanceList = () => {
        setLoading(true);
        prePaidOperationController.makeWalletBalanceListRequest()
            .then(async (response) => {

                setLoading(false);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                // console.log("decrypt:"+decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    console.log(decrypt.totalWalletBalance);

                    var arrSize = decrypt.walletBalance.length;
                    console.log(arrSize);
                    let total = 0;
                    if (arrSize !== 0) {

                        for (var i = 0; i < arrSize; i++) {

                            total += parseFloat(decrypt.walletBalance[i].strAvailableBalance);

                        }

                        setTotalWalletBalance(total);
                        setAccWalletListArr(decrypt.walletBalance);
                        setShowTable(true);

                    } else {
                        console.log(decrypt);
                        alertDialog(decrypt.message);

                    }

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

    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [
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
                    <View style={{ padding: 20 }}>

                        <CardAccountDetails />
                        <Pressable
                            style={{
                                paddingVertical: 20, marginEnd: 10, marginTop: 10, borderRadius: 10,
                                backgroundColor: COLORS.light, flexDirection: 'row', alignItems: 'center',
                                justifyContent: 'space-between'
                            }}
                            onPress={showWallet}
                        >
                            <Text
                                style={{ fontSize: 16, marginStart: 20, fontWeight: 400, color: COLORS.dark1 }}
                            >List Of Wallet Table
                            </Text>

                            <Image
                                style={showTable ? styles.rotateIconStyle : styles.normalIconStyle}
                                source={require('../../assets/icons/right-arrow.png')}
                            />
                        </Pressable>


                        {
                            showTable && (
                                <>
                                    <View style={{ flexDirection: 'row', marginTop: 10 }}>
                                        <Text
                                            style={{ fontSize: 16, marginStart: 20, fontWeight: 500, color: COLORS.dark1 }}
                                        >Total Wallet Balance:
                                        </Text>
                                        <Image
                                            style={{
                                                width: 24, height: 24, tintColor: COLORS.dark1,
                                                alignSelf: 'center', justifyContent: 'center'
                                            }}
                                            source={require('../../assets/icons/currency-rupee.png')}
                                        />
                                        <Text
                                            style={{ fontSize: 16, marginStart: 5, fontWeight: 700, color: COLORS.dark1 }}
                                        >{totalWalletBalance}
                                        </Text>
                                    </View>

                                    <DataTable style={styles.container} >
                                        <DataTable.Row style={styles.tableHeader}>
                                            <DataTable.Cell style={[{ flex: 3, }]}>
                                                <Text style={styles.titleText}>Wallet Account Number</Text>
                                            </DataTable.Cell>
                                            <DataTable.Cell style={[{ flex: 1, justifyContent: 'center' }]}>
                                                <Text style={styles.titleText}>Amount</Text>
                                            </DataTable.Cell>

                                        </DataTable.Row>
                                        <ScrollView>
                                            {
                                                accWalletListArr.map((wallet, i) => {

                                                    return (
                                                        <>
                                                            <DataTable.Row
                                                                key={i} // you need a unique key per item
                                                            /*  onPress={() => {
                                                                // added to illustrate how you can make the row take the onPress event and do something
                                                                console.log(`selected account ${wallet.accNo}`)
                                                                }} */
                                                            >
                                                                <DataTable.Cell style={{ flex: 4 }}>
                                                                    {wallet.strWalletAccountNumber}
                                                                </DataTable.Cell>
                                                                <DataTable.Cell style={{ justifyContent: 'flex-end' }}>
                                                                    {wallet.strAvailableBalance}
                                                                </DataTable.Cell>

                                                            </DataTable.Row>

                                                        </>

                                                    )
                                                })
                                            }
                                        </ScrollView>
                                    </DataTable>
                                </>


                            )

                        }
                    </View>

                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>

        </SafeAreaView>
    )
}

export default WalletBalanceScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    },
    container: {
        flex: 0,
        marginTop: 20
    },
    tableHeader: {
        backgroundColor: COLORS.darkLight,
        marginEnd: 10

    },
    titleText: {
        fontSize: 14,
        color: COLORS.dark1,
        fontWeight: 700

    },
    normalIconStyle: {
        width: 24,
        height: 18,
        tintColor: COLORS.darkLight,
        marginEnd: 10
    },
    rotateIconStyle: {
        width: 24,
        height: 18,
        tintColor: COLORS.darkLight,
        marginEnd: 10,
        transform: [{ rotate: '90deg' }]
    }
})