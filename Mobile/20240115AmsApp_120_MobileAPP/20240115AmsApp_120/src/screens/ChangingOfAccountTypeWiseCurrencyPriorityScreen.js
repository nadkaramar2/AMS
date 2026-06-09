
import {
    StyleSheet, Text, View, Dimensions, BackHandler,
    SafeAreaView, ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';

import COLORS from '../constants/colors';
import Button from '../components/Button';
import DropDown from '../components/DropDown';
import Loader from '../components/Loader';
import { StyleUtils } from '../utils/StyleUtils';
import STRING from '../constants/string';
import CustomAlertDialog from '../components/CustomAlertDialog';
import { DataTable, TextInput } from 'react-native-paper';
import Otp from '../components/Otp';
import DraggableFlatList from 'react-native-draggable-flatlist';
import { GestureHandlerRootView } from 'react-native-gesture-handler';
import Icon from 'react-native-vector-icons/MaterialCommunityIcons';
import { useIsFocused } from "@react-navigation/native";
import { MultiCurrencyController } from '../controllers/MultiCurrencyController';
import { StorageUtils } from '../utils/StorageUtils';
import { AesUtils } from '../utils/AesUtils';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import ApiMessages from '../messages/ApiMessages';



const { width, height } = Dimensions.get('window');

var multiCurrencyController = new MultiCurrencyController();
var storageUtil = new StorageUtils();
var aes = new AesUtils(256, 1000);

const ChangingOfAccountTypeWiseCurrencyPriorityScreen = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const [loading, setLoading] = useState(false);
    
    const [multiCurrencyWalletList, setMultiCurrencyWalletList] = useState([]);
    const [showScreen, setShowScreen] = useState({

        request: true,
        confirmDialog: false,
        pinScreen: false
    });
    const [inputs, setInputs] = useState({
        reason: ''

    });

    const [errors, setErrors] = useState({});
    const handleOnchange = (text, input) => {

        setInputs(prevState => ({ ...prevState, [input]: text }));



    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };
    const clearInputs = () => {
        setInputs(prevState => ({ ...prevState, ['reason']: '' }));
    };

    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
    };

    const validateReason = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.reason) {
            handleError('Reason for raising request to Activate is required', 'reason');
            isValid = false;
        }

        if (isValid) {

            console.log(inputs.reason);
            setShowScreen({
                request: false,
                confirmDialog: true
            });

        }

    };
    const showDialogScreen = () => {
        setShowScreen({
            request: false,
            confirmDialog: true
        });
    };



    const yesBtnDialog = () => {

        console.log("yes button");
        setShowScreen({
            request: false,
            confirmDialog: false,
            pinScreen: true
        });

    };
    const noBtnDialog = () => {
        setShowScreen({
            request: true,
            confirmDialog: false
        });
        clearInputs();

    };
    const [pin, setPin] = useState({
        passCode: ['', '', '', '']
    });
    const [isDisbleButton, setIsDisbleButton] = useState(true);
    const _onChange = (num, input) => {
        setPin(prevState => ({ ...prevState, [input]: num }));
        if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
            setIsDisbleButton(false);
        } else {
            setIsDisbleButton(true);
        }
    };
    const clearPin = () => {
        setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
    };

    const _onPressSave = () => {


        console.log(pin.passCode);
        makeRequestforMultiCurrencyWalletChangePriority();
        //clearPin();

       // alertDialog('Your request for change currency priority has been registered.');



    };

    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [

            { text: 'OK', onPress: () => goToDashboard() },
        ]);

    };

    const accNoCurrPriorityList = [
        { key: 1, accType: "PPD", accNo: "1000000541USD", currentPriority: "1" },
        { key: 2, accType: "PPD", accNo: "1000000541AUD", currentPriority: "2" },
        { key: 3, accType: "PPD", accNo: "1000000541CNY", currentPriority: "3" },
        { key: 4, accType: "PPD", accNo: "1000000541HKD", currentPriority: "4" },
        { key: 5, accType: "PPD", accNo: "1000000541JPY", currentPriority: "5" },
    ];
    const [data, setData] = useState([
        { key: "1", accType: "PPD", accNo: "1000000541USD", currentPriority: "1" },
        { key: "2", accType: "PPD", accNo: "1000000541AUD", currentPriority: "2" },
        { key: "3", accType: "PPD", accNo: "1000000541CNY", currentPriority: "3" },
        { key: "4", accType: "PPD", accNo: "1000000541HKD", currentPriority: "4" },
        { key: "5", accType: "PPD", accNo: "1000000541JPY", currentPriority: "5" },
        { key: "5", accType: "PPD", accNo: "1000000541SGD", currentPriority: "6" },
       
    ]);

    const renderItem = ({ item, drag }) => (

        <DataTable.Row onLongPress={drag}>
            <DataTable.Title style={{ flex: 1 }} numberOfLines={2}> <Icon
                name={"menu"}
                style={{ color: COLORS.dark1, fontSize: 22, marginRight: 10 }}
            /> </DataTable.Title>
            <DataTable.Cell style={{ flex: 2 }}>{item.accountType} </DataTable.Cell>
            <DataTable.Cell style={{ flex: 3 }}>{item.walletAccountNumber}</DataTable.Cell>
            <DataTable.Cell style={{ flex: 1,justifyContent:'flex-end' }} >{item.priority}</DataTable.Cell>
        </DataTable.Row>

    );

    const updateData = () => {
       // console.log(data);
       // alert("priority change successfully.");
        setShowScreen({
            request: false,
            confirmDialog: false,
            pinScreen: true
        });
    };
    ////Apiii

   
    const isFocused = useIsFocused();

    useEffect(() => {

        if (isFocused) {
            ///Api
            makeRequestforMultiCurrencyWallet();
        }

    }, [isFocused]);
    const makeRequestforMultiCurrencyWallet = () => {
        setLoading(true);
        multiCurrencyController.makeMultiCurrencyPriorityWalletRequest()
            .then(async (response) => {
                setLoading(false);


                let iv = await storageUtil.getIv();
                let pharse = await storageUtil.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {

                    ///Add Sucess
                    setMultiCurrencyWalletList(decrypt.priorityWalletResponsesList);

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
    const makeRequestforMultiCurrencyWalletChangePriority = () => {

        setLoading(true);
        let temparry=[];
        for (let i = 0; i < multiCurrencyWalletList.length; i++) {
           temparry.push(
            {accountType:multiCurrencyWalletList[i].accountType,
            walletAccountNumber:multiCurrencyWalletList[i].walletAccountNumber,
            priority:i+1}
           );
            
        }
        multiCurrencyController. makeMultiCurrencyChangePriorityWalletRequest(pin.passCode,temparry)
            .then(async (response) => {
                setLoading(false);


                let iv = await storageUtil.getIv();
                let pharse = await storageUtil.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {

                    console.log(decrypt);
                    makeRequestforMultiCurrencyWallet();
                    alertDialog(decrypt.message);
                    clearPin();

                } else {
                    console.log(decrypt);
                    alertDialog(decrypt.message);
                    clearPin();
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

    return (
        <SafeAreaView>
            <GestureHandlerRootView>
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
                        <View style={{ padding: 10, flex: 0, justifyContent: 'center' }}>
                            {
                                showScreen.request && (
                                    <>
                                        {/* <View style={styles.mainBodyContainer}>
                                        <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                                             Change Currency Priority
                                        </Text>
                                        <DataTable>
                                            <DataTable.Header>
                                                <DataTable.Title style={{ flex: 1 }} numberOfLines={2}>Account   Type  </DataTable.Title>
                                                <DataTable.Title style={{ flex: 3,justifyContent:'center'}} numberOfLines={2}>Account {"\n"} Number</DataTable.Title>
                                                <DataTable.Title style={{ flex: 1 }} numberOfLines={2}>Current Priority</DataTable.Title>
                                            </DataTable.Header>
                                        </DataTable>
                                        {accNoCurrPriorityList.map((item) => (
                                            <DataTable.Row key={item.key}>
                                                <DataTable.Cell  style={{ flex: 1,justifyContent:'flex-start' }}>{item.accType}</DataTable.Cell>
                                                <DataTable.Cell  style={{ flex: 3, justifyContent:'flex-start' }}>{item.accNo}</DataTable.Cell>
                                                <DataTable.Cell  style={{ flex: 1, justifyContent:'center'}}>{item.currentPriority}</DataTable.Cell>
            
                                            </DataTable.Row>
                                        ))}



                                    </View> */}
                                        <View style={styles.mainBodyContainer}>
                                            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                                                Change Currency Priority
                                            </Text>
                                            <DataTable>
                                                <DataTable.Header>
                                                    <DataTable.Title style={[{ flex: 1 },styles.tblHeader]} numberOfLines={2}>
                                                        <Text style={styles.tblHeader}> 
                                                            Reorder 
                                                        </Text>
                                                    </DataTable.Title>

                                                    <DataTable.Title style={{ flex: 1}} numberOfLines={2}>
                                                        <Text style={styles.tblHeader}> 
                                                          Account   Type  
                                                        </Text>
                                                    </DataTable.Title>
                                                    <DataTable.Title style={{ flex: 3, justifyContent: 'flex-start' }} numberOfLines={2}>
                                                        <Text style={styles.tblHeader}> 
                                                             {"\t\t"}  Account Number
                                                        </Text>
                                                    </DataTable.Title>
                                                    <DataTable.Title style={{ flex: 1 }} numberOfLines={2}>
                                                        <Text style={styles.tblHeader}> 
                                                               Current Priority
                                                        </Text> 
                                                    </DataTable.Title>
                                                </DataTable.Header>
                                            </DataTable>
                                            <DraggableFlatList
                                                style={{ height: height - 300 }}
                                                data={multiCurrencyWalletList}
                                                renderItem={renderItem}
                                                keyExtractor={(item) => item.priority}
                                                onDragEnd={({ data }) => {
                                                    console.log(data)
                                                   // setData(data);
                                                    setMultiCurrencyWalletList(data);
                                                }}
                                            />
                                            <Button title={"Update"} onPress={updateData} />
                                        </View>

                                    </>


                                )
                            }
                            {
                                showScreen.pinScreen && (
                                    <>
                                        <Otp

                                            label={"Enter Your PIN"}

                                            NoOfPin={pin.passCode}
                                            onChange={pin => _onChange(pin, 'passCode')}
                                            onPressSave={() => _onPressSave()}
                                            isDisbleOnPressSave={isDisbleButton}
                                        />
                                    </>
                                )
                            }


                        </View>
                        {/* {

                        Alert.alert('Alert', 'Coming Soon', [

                            { text: 'OK', onPress: () => goToDashboard() },
                        ])


                    } */}

                        {
                            showScreen.confirmDialog && (
                                <CustomAlertDialog
                                    showDialog
                                    title={"Alert"}
                                    message={"Do you confirm request for converting account from dormant to active."}
                                    showConfirmButton={true}
                                    confirmText={"Yes"}
                                    onConfirmPressed={() => { yesBtnDialog() }}
                                    showCancelButton={true}
                                    cancelText={"No"}
                                    onCancelPressed={() => { noBtnDialog() }}

                                />
                            )
                        }

                    </View>
                    <View style={[styles.h, { marginTop: 2 }]}></View>
                    <View style={styles.h}></View>

                </View>

            </GestureHandlerRootView>



        </SafeAreaView>

    )
}

export default ChangingOfAccountTypeWiseCurrencyPriorityScreen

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
    tblHeader:{
        color:COLORS.black
    }
    
})

