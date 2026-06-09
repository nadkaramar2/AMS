

import {
    StyleSheet, Text, View, Dimensions, SafeAreaView, Alert,
    ScrollView, BackHandler, KeyboardAvoidingView,
    Image, ImageBackground, TouchableOpacity
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Topbar from '../../components/Topbar';
import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import DropDown from '../../components/DropDown';
import Input from '../../components/Input';
import Otp from '../../components/Otp';
import ImageAlertDialog from '../../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png';
import QrScreen from '../../components/qr/QrScreen';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';

import ApiMessages from '../../messages/ApiMessages';
import { StorageUtils } from '../../utils/StorageUtils';
import Loader from '../../components/Loader';
import STRING from '../../constants/string';
import userMessages from '../../messages/user';
import ErrorMessage from '../../messages/ErrorMessage';
import { StyleUtils } from '../../utils/StyleUtils';
import { AesUtils } from '../../utils/AesUtils';
import { AppUtil } from '../../utils/AppUtil';

const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
var storageUtils = new StorageUtils();
var  appUtil = new AppUtil();
var flagDynamicQr = false;

const SendMoneyAndPayToMerchantScreen = (props, { navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    var txnType = props.route.params.name;//for find p2p or p2m 
    const [isShow, setIsShow] = useState({
        isShowSelectEnterOrByQrScanScreen: true,
        isShowQrScreen: false,
        isShowAccountNoScreen: false,
        isShowAmountScreen: false,
        isShowPinScreen: false,
        isShowDialogScreen: false,
    });
    const [inputs, setInputs] = useState({
        bankTypeName: '',
        accountNo: '',
        beneficiaryName: '',
        amount: '',
        referenceNo: "",
    });
    const [pin, setPin] = useState({
        passCode: ['', '', '', '']
    });
    const [isAmtEditable, setIsAmtEditable] = useState(true);

    const [isDisbleButton, setIsDisbleButton] = useState(true);
    const [errors, setErrors] = useState({});
    const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
    const [dialogTitleMsg, setDialogTitleMsg] = useState('');
    const [dialogMsg, setDialogMsg] = useState('');

    const [loading, setLoading] = useState(false);

    const goToDashboard = () => {
        //go to  screen
        props.navigation.goBack();
    };
    const handleOnchange = (text, input) => {
        if (input === 'accountNo') {
            setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
        } else if (input === 'amount') {

            let newValue = text.replace(/[^0-9.]/g, '').replace(/(\..*?)\..*/g, '$1');
            newValue =
                newValue.indexOf('.') !== -1
                    ? newValue.slice(0, newValue.indexOf('.') + 3)
                    : newValue;

            if (newValue.indexOf('.') !== -1) {
                var len = newValue.length + 1;
                setMaxAmtLenVal(len);
            } else {
                setMaxAmtLenVal(7);
            }
            setInputs(prevState => ({ ...prevState, [input]: newValue }));

        } else {
            setInputs(prevState => ({ ...prevState, [input]: text }));
        }
    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };

    const clearInputs = () => {
        setInputs(inputs === '');
        setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
        setIsDisbleButton(true);
        setIsAmtEditable(true);


    };
    const clearPin = () => {

        setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));


    };

    const validateAccountNo = async () => {
        // Keyboard.dismiss();
        let isValid = true;
        let custAcc = await storageUtils.getAccountNumber();
        if (!inputs.accountNo) {
            handleError('Beneficiary account is required', 'accountNo');
            isValid = false;
        }
        if (inputs.accountNo === custAcc) {
            handleError('Same Account Transfer Not Allowed', 'accountNo');
            isValid = false;
        }
        if (isValid) {
            makeIsValidAccountNumberRequest();
            //  clearInputs();
            //    setInputs({
            //         beneficiaryName:"Lalit T",
            //         accountNo:inputs.accountNo

            //    });

            //    //setInputs(inputs.beneficiaryName==="Lalit T");
            //     setIsShow({
            //         isShowBankTypeScreen:false,
            //         isShowAccountNoScreen:false,
            //         isShowAmountScreen:true,
            //     }); 
        }
    };
    const validateAmount = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.amount) {
            handleError('Amount is required', 'amount');
            isValid = false;
        }
        if (isValid) {
            makeCheckAccountBalanceRequest();
            // clearInputs();
            //    setIsShow({
            //         isShowBankTypeScreen:false,
            //         isShowAccountNoScreen:false,
            //         isShowAmountScreen:false,
            //         isShowPinScreen:true,
            //   }); 

        }
    };
    const _onChange = (num, input) => {
        setPin(prevState => ({ ...prevState, [input]: num }));
        if (pin.passCode[0].toString() && pin.passCode[1].toString() && pin.passCode[2].toString() && pin.passCode[3].toString()) {
            setIsDisbleButton(false);
        } else {
            setIsDisbleButton(true);
        }
    };


    const _onPressSave = () => {
        console.log(pin.passCode);
        // console.log(pin.passCode[0]);
        // console.log(pin.passCode[1]);
        // console.log(pin.passCode[2]);
        // console.log(pin.passCode[3]);
        // console.log(pin.passCode[4]);
        // console.log(pin.passCode[5]);
        makeTransactionRequest();
        // clearPin();

        // setIsShow({
        //     isShowBankTypeScreen:false,
        //     isShowAccountNoScreen:false,
        //     isShowAmountScreen:false,
        //     isShowPinScreen:true,
        //     isShowDialogScreen:true
        // }); 



    };
    const okDialog = () => {
        setIsShow({
            isShowDialogScreen: false
        });
        clearInputs();
        goToDashboard();

    };


    const bankTypeData = [
        { label: 'NIBSS', value: '1' },
        { label: 'SBO', value: '2' },
        { label: 'KOTA', value: '3' },

    ];

    const fetchQrDetails = async (data) => {
        data = data.split('-');

        if (data.length !== 0) {
            try {
                console.log(data);
                console.log(data.length);
                let refNo; let amt;
                if (data.length === 5) {
                    flagDynamicQr = true;
                    refNo = data[3].trim();
                    amt = data[4].trim();
                }
                let accNo = data[0].trim();
                let mobileNo = data[1].trim();
                let accHolderName = data[2].trim();

                makeIsValidAccountNumberScanPayRequest(accNo, mobileNo, accHolderName, amt, refNo);




            } catch (exception) {
                console.log("Exception: " + exception);
                alert("QR Not Allowed");

            }

        } else {
            alert("Something Wrong");
        }
    };
    /////////////////////Api////////////////////////////////////////////////////////
    const makeIsValidAccountNumberRequest = () => {
        setLoading(true);
        paymentOperationController.makeIsValidAccountNumberRequest(inputs.accountNo)
            .then(async (response) => {
                setLoading(false);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                // console.log("decrypt:"+decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    // alertDialog(decrypt.message);

                    // alert(decrypt.message);
                    setInputs({
                        beneficiaryName: decrypt.accountHolderName,
                        accountNo: decrypt.accountNumber,

                    });

                    //setInputs(inputs.beneficiaryName==="Lalit T");
                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: true,
                    });



                } else {

                    console.log(decrypt);
                    clearInputs();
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

                            { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
                        ]);
                    } else {
                        alertDialog(err);
                    }
                });


    };
    const makeCheckAccountBalanceRequest = () => {
        setLoading(true);
        paymentOperationController.makeCheckSenderAccountBalance(inputs.amount)
            .then(async (response) => {
                setLoading(false);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log("decrypt:" + decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    // alertDialog(decrypt.message);

                    //alert(decrypt.message);
                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: false,
                        isShowPinScreen: true,
                    });



                } else {

                    console.log(decrypt);
                    clearInputs();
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

                            { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
                        ]);
                    } else {
                        alertDialog(err);
                    }

                });


    };

    //// using Scan pay
    const makeIsValidAccountNumberScanPayRequest = async (accNo, mobileNo, accHolderName, amt, refNo) => {
        let custAcc = await storageUtils.getAccountNumber();
        console.log(custAcc);
        if (accNo == custAcc) {


            Alert.alert(STRING.ALERT, 'Same Account Transfer Not Allowed', [

                {
                    text: 'OK', onPress: () => {
                        setIsShow({
                            isShowSelectEnterOrByQrScanScreen: true
                        });
                    }
                },
            ]);

        } else {
            setLoading(true);
            paymentOperationController.makeIsValidAccountNumberRequest(accNo)
                .then(async (response) => {
                    setLoading(false);
                    var storageUtils = new StorageUtils();
                    let iv = await storageUtils.getIv();
                    let pharse = await storageUtils.getPharse();
                    const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                    // console.log("decrypt:"+decrypt);
                    let code = decrypt.code;
                    if (ApiMessages.SUCCESS_CODE === code) {
                        // alertDialog(decrypt.message);

                        // alert(decrypt.message);
                        console.log(txnType);
                        if (flagDynamicQr === true) {
                            setIsAmtEditable(false);
                            setInputs({
                                beneficiaryName: decrypt.accountHolderName,
                                accountNo: accNo,
                                amount: amt,
                                referenceNo: refNo,

                            });
                        } else {
                            setInputs({
                                beneficiaryName: decrypt.accountHolderName,

                                accountNo: accNo,
                                // amount:amt

                            });

                        }

                        setIsShow(
                            {

                                isShowQrScreen: false,
                                isShowAmountScreen: true,


                            });




                    } else {

                        console.log(decrypt);
                        clearInputs();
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

                                { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
                            ]);
                        } else {
                            alertDialog(err);
                        }


                    });

        }



    };
    const makeTransactionRequest = () => {
        setLoading(true);
        paymentOperationController.makePerformTransaction(inputs.accountNo, inputs.amount, pin.passCode, inputs.referenceNo)
            .then(async (response) => {
                setLoading(false);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    // alertDialog(decrypt.message);

                    //alert(decrypt.message);
                   
                    setDialogTitleMsg(decrypt.message);
                   // appUtil.textToSpleech(decrypt.message);
                    setDialogMsg(
                        "Transaction Date: " + decrypt.transactionDate + '\n'
                        + "Transaction Id: " + decrypt.transactionId + '\n'
                        + "From Account: " + decrypt.fromAccountNo + '\n'
                        + "To Account: " + decrypt.toAccountNo + '\n'
                        + "Current Available Balance: " + decrypt.currentAvailableBalance + '\n\n\n'
                    );
                        

                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: false,
                        isShowPinScreen: true,
                        isShowDialogScreen: true
                    });





                } else {

                    console.log(decrypt);
                    clearPin();
                   // alert(decrypt.message);

                    if(decrypt.message===userMessages.PIN_NOT_SET){
                        clearPin();
                        Alert.alert(STRING.ALERT, userMessages.PIN_NOT_SET, [
                          { text: 'OK', onPress: () => { navigation.replace("PinSetupScreen") } },
                        ]);
                      }else{
                        alertDialog(decrypt.message);
                      }

                }



            },
                (error) => {
                    setLoading(false);
                    let err = error.toString();
                    console.log(err);
                    // alert(error);
                    if (err === ErrorMessage.ERROR_401) {

                        Alert.alert(STRING.ALERT, userMessages.SESSION_EXPIRED, [

                            { text: 'OK', onPress: () => { props.navigation.navigate("LoginScreen") } },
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
                {
                    isShow.isShowQrScreen && (
                        <View style={{ height: height, width: width, backgroundColor: COLORS.red, padding: 0 }}>
                            <QrScreen
                                scandata={data => fetchQrDetails(data)}

                            />
                        </View>
                    )
                }
                <View style={StyleUtils.middleContainer}>
                    <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>
                        {
                            isShow.isShowSelectEnterOrByQrScanScreen && (
                                <View style={styles.mainBodyContainer}>
                                    <Text style={[styles.titleText,]}>Select Mode Of Payment</Text>
                                    <TouchableOpacity
                                        style={[styles.buttonBox, { backgroundColor: 'rgba(147,238,130,0.5)' }]}
                                        onPress={() => {
                                            setIsShow({
                                                isShowSelectEnterOrByQrScanScreen: false,
                                                isShowAccountNoScreen: true,
                                            });
                                        }}
                                    >
                                        <Image
                                            source={require('../../assets/icons/pay.png')}
                                            style={{ width: 75, height: 75 }}
                                        />
                                        <Text style={styles.buttonText}>Click Here To Enter</Text>
                                        <Text style={styles.buttonText}>Recipient Account Number To Pay</Text>
                                    </TouchableOpacity>
                                    <Text style={styles.titleText}>------- OR -------</Text>
                                    <TouchableOpacity
                                        style={[styles.buttonBox, { backgroundColor: 'rgba(201,238,130,0.5)' }]}
                                        onPress={() => {
                                            setIsShow({
                                                isShowSelectEnterOrByQrScanScreen: false,
                                                isShowQrScreen: true,
                                            });
                                        }}
                                    >
                                        <Image
                                            source={require('../../assets/icons/qr-code-scan.png')}
                                            style={{ width: 75, height: 75 }}
                                        />
                                        <Text style={styles.buttonText}>Click Here</Text>
                                        <Text style={styles.buttonText}>To Scan And Pay</Text>

                                    </TouchableOpacity>


                                </View>

                            )
                        }


                        {
                            isShow.isShowAccountNoScreen && (
                                <View >

                                    <Input
                                        iconName={"bank-outline"}
                                        keyboardType="numeric"
                                        onChangeText={text => handleOnchange(text, 'accountNo')}
                                        onFocus={() => handleError(null, 'accountNo')}

                                        label={"Account Number*"}
                                        placeholder="Enter Account Number"

                                        error={errors.accountNo}
                                        maxLength={20}
                                        value={inputs.accountNo}
                                    />
                                    <Button title={"Submit"} onPress={validateAccountNo} />

                                </View>

                            )
                        }

                        {
                            isShow.isShowAmountScreen && (
                                <View  >

                                    <Input
                                        label={"Account Number"}
                                        iconName={"bank-outline"}
                                        value={inputs.accountNo}
                                        //for  edit input disbled
                                        editable={false}
                                        selectTextOnFocus={false}
                                    />
                                    <Input
                                        label={"Account Name"}
                                        iconName={"account-outline"}
                                        value={inputs.beneficiaryName}
                                        //for  edit input disbled
                                        editable={false}
                                        selectTextOnFocus={false}
                                    />
                                    <Input
                                        keyboardType="numeric"
                                        onChangeText={text => handleOnchange(text, 'amount')}
                                        onFocus={() => handleError(null, 'amount')}

                                        label={"Amount*"}
                                        placeholder="Enter the amount"
                                        error={errors.amount}
                                        maxLength={maxAmtLenVal}
                                        value={inputs.amount}
                                        //for  edit input disbled
                                        editable={isAmtEditable}

                                    />
                                    <Button title={"Submit"} onPress={validateAmount} />

                                </View>

                            )
                        }
                        {
                            isShow.isShowPinScreen && (
                                <View style={styles.mainBodyContainer}>
                                    <Otp

                                        label={"Enter your PIN"}
                                        PressableHint={STRING.CURENCCY_SYMBOL + inputs.amount}
                                        //  onPressHint={()=>{}}
                                        NoOfPin={pin.passCode}
                                        onChange={pin => _onChange(pin, 'passCode')}
                                        onPressSave={() => _onPressSave()}
                                        isDisbleOnPressSave={isDisbleButton}
                                    />

                                </View>

                            )
                        }


                        {isShow.isShowDialogScreen && (
                            /*  <CustomAlertDialog
                            showDialog={isShow}
                            title={"Alert"}
                            message={pin.passCode} 
                            showConfirmButton={true}
                            confirmText={"Ok"}
                            onConfirmPressed={()=>okDialog()}
                            /> */
                            <ImageAlertDialog
                                imageName={imageName}
                                imageHeight={120}
                                imageWidth={120}
                                messageTitle={dialogTitleMsg}
                                //messageText={null}
                                messageText={dialogMsg}
                                onPress={() => okDialog()}
                            />

                        )}



                    </View>
                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>


        </SafeAreaView>

    )
}

export default SendMoneyAndPayToMerchantScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    },
    mainBodyContainer: {
        alignItems: 'center',
        justifyContent: 'center'

    },
    titleText: {
        fontSize: 20,
        color: COLORS.dark1,
        fontWeight: 700,
        marginVertical: 10

    },
    buttonBox: {

        width: width - 50,
        height: 150,
        borderRadius: 10,
        alignItems: 'center',
        justifyContent: 'center',
        borderColor: COLORS.dark1,
        borderWidth: 2

    },
    buttonText: {
        fontSize: 16,
        color: COLORS.dark1,
        fontWeight: 500
        
    },

})

