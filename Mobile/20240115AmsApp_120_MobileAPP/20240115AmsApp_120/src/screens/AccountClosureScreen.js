import {
    StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
    Alert, ScrollView, ImageBackground, TouchableOpacity, Image, Keyboard
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import Button from '../components/Button';
import DropDown from '../components/DropDown';
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import { StorageUtils } from '../utils/StorageUtils';
import ApiMessages from '../messages/ApiMessages';
import userMessages from '../messages/user';
import { AuthenticationContoller } from '../controllers/AuthenticationController';
import CustomAlertDialog from '../components/CustomAlertDialog';
import Loader from '../components/Loader';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { TextInput } from 'react-native-paper';
import Input from '../components/Input';
import Otp from '../components/Otp';
import STRING from '../constants/string';
import { useIsFocused } from '@react-navigation/native';




const { width, height } = Dimensions.get('window');

var prePaidOperationController = new PrePaidOperationController();
var authenticationContoller = new AuthenticationContoller();

var aes = new AesUtils(256, 1000);
var storageUtil = new StorageUtils();

const AccountClosureScreen = ({ navigation }) => {

    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const [showScreen, setShowScreen] = useState({
        commingSoon:true,
        accountDetails: false,
        reasonForClosure: false,
        optionToTransferBalance: false,
        transferBalanceToAnotherAccWithSameCustId: false,
        transferBalanceToAnotherAccWithDiffrentCustId: false,
        transferBalanceToOtherBank: false,
        confirmationScreen: false,
        pinScreen: false

    });


    const [data, setData] = useState({
        custID: '',
        accNo: '',
        accType: '',
        tierStatus: '',
        accHolderName: '',
        accBalance: '',
        isOneAccount: ''

    });
    const [inputs, setInputs] = useState({
        reason: '',
        transferBalanceType: '',
        accountType: '',
        accountNo: ''

    });
    const [errors, setErrors] = useState({});

    const [loading, setLoading] = useState(false);
    const [accTypeList, setAccTypeList] = useState([]);


    const handleOnchange = (text, input) => {
        if (input === 'accountNo') {
            setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
        } else {
            setInputs(prevState => ({ ...prevState, [input]: text }));
        }


    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };



    const goToDashboard = () => {
        //go to dashboard screen
        navigation.goBack();
    };
    const goToLoginScreen = () => {
        //go to login screen
        navigation.navigate("LoginScreen");
    };

    const closeAccount = () => {
        setShowScreen(prevState => ({ ...prevState, ['accountDetails']: false }));
        setShowScreen(prevState => ({ ...prevState, ['reasonForClosure']: true }));
    };
    const validateReason = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.reason) {
            handleError('Reason for close account is required', 'reason');
            isValid = false;
        }

        if (isValid) {

            console.log(inputs.reason);
            setShowScreen(prevState => ({ ...prevState, ['reasonForClosure']: false }))
            setShowScreen(prevState => ({ ...prevState, ['optionToTransferBalance']: true }))

        }

    };
    const validateTransferBalanceType = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.transferBalanceType) {
            handleError('Transfer balance type is required', 'transferBalanceType');
            isValid = false;
        }

        if (isValid) {

            console.log(inputs.transferBalanceType.label);
            setShowScreen(prevState => ({ ...prevState, ['optionToTransferBalance']: false }))
            if (inputs.transferBalanceType.label === 'Internal Link Account') {
                setShowScreen(prevState => ({ ...prevState, ['transferBalanceToAnotherAccWithSameCustId']: true }))
            } else if (inputs.transferBalanceType.label === 'Internal Account') {
                makeListAccountRequest();
                setShowScreen(prevState => ({ ...prevState, ['transferBalanceToAnotherAccWithDiffrentCustId']: true }))

            } else {
                ///put here banklist request method
                setShowScreen(prevState => ({ ...prevState, ['transferBalanceToAnotherAccWithDiffrentCustId']: true }))

            }


        }

    };

    const validateInternalLinkedAccount = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.accountType) {
            handleError('Account type is required', 'accountType');
            isValid = false;
        }

        if (isValid) {


            console.log(inputs.accountType.label);

            setShowScreen(prevState => ({ ...prevState, ['transferBalanceToAnotherAccWithSameCustId']: false }));
            setShowScreen(prevState => ({ ...prevState, ['pinScreen']: true }));

        }

    };
    const validateAccount = async () => {
        Keyboard.dismiss();
        let isValid = true;

        if (!inputs.accountType) {
            handleError(inputs.transferBalanceType.label === 'Internal Account' ? 'Account type is required' : 'Bank name is required', 'accountType');
            isValid = false;
        }
        if (!inputs.accountNo) {
            handleError('Account number is required', 'accountNo');
            isValid = false;
        }

        if (isValid) {

            console.log(inputs.transferBalanceType.label);
            console.log(inputs.accountType.label);
            console.log(inputs.accountNo);

            setShowScreen(prevState => ({ ...prevState, ['transferBalanceToAnotherAccWithDiffrentCustId']: false }));
            setShowScreen(prevState => ({ ...prevState, ['confirmationScreen']: true }));

        }

    };

    const submitCloseAccountDetails = async () => {

        setShowScreen(prevState => ({ ...prevState, ['confirmationScreen']: false }));
        setShowScreen(prevState => ({ ...prevState, ['pinScreen']: true }));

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
        console.log(inputs.transferBalanceType.label);
        console.log(inputs.accountType.label);
        console.log(inputs.accountNo);

        console.log(pin.passCode);
        clearPin();

        alertDialog('Your request for Account Closure has been registered.');



    };

    const transferBalanceList = data.isOneAccount === ApiMessages.ONLY_ONE_ACCOUNT ?
        [


            { label: 'Internal Account', value: '1' },
            { label: 'External Account', value: '2' },

        ]
        :
        [

            { label: 'Internal Link Account', value: '1' },
            { label: 'Internal Account', value: '2' },
            { label: 'External Account', value: '3' },
        ]
        ;

    const bankList = [
        { label: 'sbi', value: '1' },
        { label: 'axis', value: '2' },
        { label: 'hfdc', value: '3' },

    ];


    //////Api////////////
    const isFocused = useIsFocused();


    useEffect(() => {

        if (isFocused) {

            makeViewMainBalance();
        }

    }, [isFocused]);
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
                    var accBal = decrypt.accountBalanceView[0].strClosingBalance;
                    storageUtils.saveAccountMainBalance(accBal);

                    setData({
                        custID: await storageUtil.getUserCustIdDetails(),
                        accNo: await storageUtil.getAccountNumber(),
                        accType: await storageUtil.getAccountType(),
                        tierStatus: await storageUtil.getTierStatus(),
                        accHolderName: await storageUtil.getUserDetail(),
                        accBalance: accBal,
                        isOneAccount: await storageUtil.getIsOneAccount()

                    });



                } else {
                    console.log(decrypt);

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

                    var arrSize = decrypt.accountNoList.length;
                    if (arrSize !== 0) {
                        let tempArr = [];

                        for (var i = 0; i < arrSize; i++) {
                            console.log(decrypt.accountNoList[i].strAccountType);
                            console.log(data.accType);
                            if (inputs.transferBalanceType === 'Internal Link Account' && data.accType !== decrypt.accountNoList[i].strAccountType) {
                                tempArr.push(
                                    { label: decrypt.accountNoList[i].strAccountType }

                                );
                            } else {
                                tempArr.push(
                                    { label: decrypt.accountNoList[i].strAccountType }

                                );
                            }

                        }
                        setAccTypeList(tempArr);
                        // console.log(accTypeList.length);



                    } else {
                        console.log(decrypt);
                        alert(decrypt.message);
                    }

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
                style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
            />
            <View style={StyleUtils.box}>
                <View style={StyleUtils.topContainer}
                >
                    <Topbar

                        onPress={goToDashboard}
                    />
                </View>
                <View style={StyleUtils.middleContainer}>
               
                    <View style={{ padding: 20, marginEnd: 10, flex: 1 }}>
                    
                        {showScreen.commingSoon&&(
                            Alert.alert('Alert', 'Coming Soon', [

                                { text: 'OK', onPress: () => goToDashboard() },
                            ])
                         )
                        }
                        {
                            showScreen.accountDetails && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Account Details</Text>

                                        <ScrollView>
                                            <View style={styles.boxUserDeatils}>


                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Cust Id:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.custID}
                                                        </Text>
                                                    </View>



                                                </View>
                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Account Holder Name:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.accHolderName}
                                                        </Text>
                                                    </View>



                                                </View>
                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Current Tier:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.tierStatus}
                                                        </Text>
                                                    </View>



                                                </View>
                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Account Type:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.accType}
                                                        </Text>
                                                    </View>



                                                </View>
                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Account Number:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.accNo}
                                                        </Text>
                                                    </View>



                                                </View>
                                                <View style={styles.box}>

                                                    <Text style={styles.labelText}>
                                                        Account Balance:
                                                    </Text>
                                                    <View style={styles.valueBox}>
                                                        <Text style={styles.valueText}>
                                                            {data.accBalance}
                                                        </Text>
                                                    </View>



                                                </View>




                                            </View>

                                        </ScrollView>

                                    </View>

                                    <Button title={"Request For Close Account "} onPress={() => closeAccount()} />

                                </>

                            )
                        }
                        {
                            showScreen.reasonForClosure && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <Text style={styles.labelText}>
                                            Reason For Close Account*
                                        </Text>
                                        <TextInput
                                            placeholder="Write here reason for close account"

                                            mode='outlined'
                                            multiline={true}
                                            numberOfLines={10}
                                            style={{ height: 250 }}
                                            onChangeText={text => handleOnchange(text, 'reason')}
                                            onFocus={() => handleError(null, 'reason')}
                                            value={inputs.reason}
                                        />


                                        <Text style={{ color: COLORS.red, marginTop: 5, fontSize: 12 }}
                                        >{errors.reason}
                                        </Text>


                                    </View>
                                    <View style={{ width: "50%", justifyContent: 'center', alignSelf: 'center' }}>
                                        <Button title={"Next"} onPress={() => { validateReason() }} />
                                    </View>



                                </>
                            )
                        }
                        {
                            showScreen.optionToTransferBalance && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <DropDown
                                            label={"Transfer Balance Type*"}
                                            placeholder="Select transfer balance type"
                                            data={transferBalanceList}
                                            value={inputs.transferBalanceType}
                                            labelField="label"
                                            valueField="value"
                                            error={errors.transferBalanceType}
                                            onChange={text => handleOnchange(text, 'transferBalanceType')}
                                            onFocus={() => handleError(null, 'transferBalanceType')}

                                        />

                                    </View>
                                    <View style={{ width: "50%", justifyContent: 'center', alignSelf: 'center' }}>
                                        <Button title={"Next"} onPress={() => { validateTransferBalanceType() }} />
                                    </View>
                                </>
                            )

                        }
                        {
                            showScreen.transferBalanceToAnotherAccWithSameCustId && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>

                                                Transfer Balance Type
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {inputs.transferBalanceType.label}
                                                </Text>
                                            </View>



                                        </View>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>
                                                Transfer Balance:
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {data.accBalance}
                                                </Text>
                                            </View>



                                        </View>
                                        <DropDown
                                            label={"Account Type*"}
                                            placeholder="Select account type"
                                            data={accTypeList}
                                            value={inputs.accountType}
                                            labelField="label"
                                            valueField="value"
                                            error={errors.accountType}
                                            onChange={text => handleOnchange(text, 'accountType')}
                                            onFocus={() => handleError(null, 'accountType')}

                                        />



                                    </View>
                                    <View style={{ width: "50%", justifyContent: 'center', alignSelf: 'center' }}>
                                        <Button title={"Next"} onPress={() => { validateInternalLinkedAccount() }} />
                                    </View>



                                </>
                            )

                        }
                        {
                            showScreen.transferBalanceToAnotherAccWithDiffrentCustId && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>

                                                Transfer Balance Type
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {inputs.transferBalanceType.label}
                                                </Text>
                                            </View>



                                        </View>
                                        <DropDown
                                            label={inputs.transferBalanceType.label === 'Internal Account' ? "Account type*" : "Bank name*"}
                                            placeholder={inputs.transferBalanceType.label === 'Internal Account' ? "Select account type" : "Select bank name"}
                                            data={inputs.transferBalanceType.label === 'Internal Account' ? accTypeList : bankList}
                                            value={inputs.accountType}
                                            labelField="label"
                                            valueField="value"
                                            error={errors.accountType}
                                            onChange={text => handleOnchange(text, 'accountType')}
                                            onFocus={() => handleError(null, 'accountType')}

                                        />
                                        <Input

                                            iconName={"bank-outline"}
                                            keyboardType="numeric"
                                            onChangeText={text => handleOnchange(text, 'accountNo')}
                                            onFocus={() => handleError(null, 'accountNo')}

                                            label={"Account Number*"}
                                            placeholder="Enter account number"

                                            error={errors.accountNo}
                                            maxLength={20}
                                            value={inputs.accountNo}



                                        />


                                    </View>
                                    <View style={{ width: "50%", justifyContent: 'center', alignSelf: 'center' }}>
                                        <Button title={"Next"} onPress={() => { validateAccount() }} />
                                    </View>
                                </>
                            )

                        }

                        {
                            showScreen.confirmationScreen && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>

                                                Transfer Balance Type
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {inputs.transferBalanceType.label}
                                                </Text>
                                            </View>



                                        </View>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>

                                                {inputs.transferBalanceType.label === 'Internal Account' ? "Transfer Account Type" : "Transfer Bank Name"}
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {inputs.accountType.label}
                                                </Text>
                                            </View>



                                        </View>

                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>

                                                Transfer Account Number
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {inputs.accountNo}
                                                </Text>
                                            </View>



                                        </View>

                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>
                                                Transfer Holder Name:
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    Tipu shultan
                                                </Text>
                                            </View>



                                        </View>
                                        <View style={styles.box}>

                                            <Text style={styles.labelText}>
                                                Transfer Balance:
                                            </Text>
                                            <View style={styles.valueBox}>
                                                <Text style={styles.valueText}>
                                                    {data.accBalance}
                                                </Text>
                                            </View>



                                        </View>


                                    </View>
                                    {/* <View style={{width:"50%",justifyContent:'center',alignSelf:'center'}}>
                                    <Button title={"Submit"}  />
                                </View> */}
                                    <Button title={"Submit"} onPress={() => { submitCloseAccountDetails() }} />
                                </>
                            )

                        }
                        {
                            showScreen.pinScreen && (
                                <>
                                    <Otp

                                        label={"Enter your PIN"}
                                        PressableHint={STRING.CURENCCY_SYMBOL + data.accBalance}
                                        //  onPressHint={()=>{}}
                                        NoOfPin={pin.passCode}
                                        onChange={pin => _onChange(pin, 'passCode')}
                                        onPressSave={() => _onPressSave()}
                                        isDisbleOnPressSave={isDisbleButton}
                                    />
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

export default AccountClosureScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    },
    mainBodyContainer: {
        flex: 1
    },
    boxUserDeatils: {
        marginTop: 20,
        marginBottom: 20
    },
    user: {
        flexDirection: 'row'
    },

    box: {
        width: '100%',
        marginTop: 10
    },
    labelText: {
        color: COLORS.dark1,
        fontWeight: 500,
        fontSize: 12,
    },
    valueBox: {
        marginTop: 5,
        backgroundColor: COLORS.white,
        borderRadius: 15,
        padding: 15
    },
    valueText: {
        color: COLORS.dark1,
        fontWeight: 500
    }
})
