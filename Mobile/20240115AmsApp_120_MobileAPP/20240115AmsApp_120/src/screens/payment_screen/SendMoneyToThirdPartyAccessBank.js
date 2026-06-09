

import {
    StyleSheet, Text, View, Dimensions, BackHandler, KeyboardAvoidingView, TouchableOpacity, Image, Alert,
    SafeAreaView, ScrollView, ImageBackground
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
import ApiMessages from '../../messages/ApiMessages';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';

import Loader from '../../components/Loader';
import userMessages from '../../messages/user';
import { StyleUtils } from '../../utils/StyleUtils';
import ErrorMessage from '../../messages/ErrorMessage';
import { StorageUtils } from '../../utils/StorageUtils';
import { AesUtils } from '../../utils/AesUtils';
import STRING from '../../constants/string';
import { AppUtil } from '../../utils/AppUtil';

const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
var  appUtil = new AppUtil();
const SendMoneyToThirdPartyAccessBank = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [isShow, setIsShow] = useState({
        isShowSelectBankTScreen: true,
        isShowBankTypeScreen: false,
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
        bankCode: '',
        bankInstitutionCode: '',
    });
    const [pin, setPin] = useState({
        passCode: ['', '', '', '']
    });

    const [isDisbleButton, setIsDisbleButton] = useState(true);
    const [errors, setErrors] = useState({});
    const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
    const [txnType, setTxnType] = useState();
    const [isBankCodeVisible, setIsBankCodeVisible] = useState(false);
    const [bankNameList, setBankNameList] = useState([]);
    const [loading, setLoading] = useState(false);
    const [dialogMsg, setDialogMsg] = useState('');


    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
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

        } else if (input === 'bankTypeName') {
            console.log(text);
            setInputs(prevState => ({ ...prevState, ['bankTypeName']: text.name }));
            setInputs(prevState => ({ ...prevState, ['bankCode']: text.value }));
            setInputs(prevState => ({ ...prevState, ['bankInstitutionCode']: text.instiCode }));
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

    };

    const showDataSelectedBank = (bankType) => {

        setTxnType(bankType);
        if (bankType === ApiMessages.TXN_TYPE_T_P_A) {

            setIsShow({
                isShowAccountNoScreen: true,
            });

        } else {
            makeBankListRequest();
            // setIsShow({
            //     isShowBankTypeScreen:true,

            // });
            // setIsBankCodeVisible(true);
        }

    };
    const validateBankType = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.bankTypeName) {
            handleError('Bank type is required', 'bankTypeName');
            isValid = false;
        }
        if (isValid) {
            // clearInputs();


            setIsShow({
                isShowBankTypeScreen: false,
                isShowAccountNoScreen: true,
                isShowAmountScreen: false,
            });


        }

    };
    const validateAccountNo = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.accountNo) {
            handleError('Beneficiary account is required', 'accountNo');
            isValid = false;
        }
        if (isValid) {
            // clearInputs();
            makeFetchBeneficiaryNameRequest();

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
            // clearInputs();
            setIsShow({
                isShowBankTypeScreen: false,
                isShowAccountNoScreen: false,
                isShowAmountScreen: false,
                isShowPinScreen: true,
            });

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


        makeThirdPartyRequest();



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
    ////////////////////////////Api///////////////////////////////////////////////
    const makeBankListRequest = () => {
        setLoading(true);

        paymentOperationController.makebankNameListMiddleWare()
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



                    var arrSize = decrypt.data.length;
                    if (arrSize !== 0) {
                        let tempArr = [];

                        for (var i = 0; i < arrSize; i++) {
                            // console.log(decrypt.banksList[i].bankName);

                            tempArr.push(
                                { label: decrypt.data[i].bankCode + ' - ' + decrypt.data[i].name, value: decrypt.data[i].bankCode, instiCode: decrypt.data[i].code, name: decrypt.data[i].name }

                            );

                        }
                        setBankNameList(tempArr);
                        setIsShow({
                            isShowBankTypeScreen: true,

                        });
                        setIsBankCodeVisible(true);



                    } else {
                        console.log(decrypt.message);
                        //  clearInputs();
                        alert(decrypt.message);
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
    const makeFetchBeneficiaryNameRequest = () => {
        setLoading(true);

        paymentOperationController.makeRequestForFetchBeneficiaryNameMiddleWare(inputs.accountNo, txnType, inputs.bankCode, inputs.bankInstitutionCode)
            .then(async (response) => {
                setLoading(false);

                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {

                    setInputs(prevState => ({ ...prevState, ['beneficiaryName']: decrypt.accountName }));


                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: true,
                    });



                } else {

                    console.log(decrypt.message);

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
    const makeThirdPartyRequest = () => {
        setLoading(true);

        paymentOperationController.makeRequestForThirdPartyTxnMiddleWare(pin.passCode, inputs.amount, txnType, inputs.accountNo, inputs.beneficiaryName, inputs.bankCode, inputs.bankInstitutionCode)
            .then(async (response) => {
                setLoading(false);

                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    setDialogMsg(decrypt.message);
                    // appUtil.textToSpleech(decrypt.message);
                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: false,
                        isShowPinScreen: true,
                        isShowDialogScreen: true
                    });


                } else {

                    console.log(decrypt.message);
                    clearInputs();
                   // alert(decrypt.message);
                   if(decrypt.message===userMessages.PIN_NOT_SET){
                    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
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
                    <View style={{ padding: 20, flex: 0, justifyContent: 'center' }}>
                        {
                            isShow.isShowSelectBankTScreen && (
                                <View style={styles.mainBodyContainerSelect}>
                                    <Text style={[styles.titleText,]}>Select Bank</Text>
                                    <TouchableOpacity
                                        style={[styles.buttonBox, { backgroundColor: 'rgba(147,238,130,0.5)' }]}
                                        onPress={() => {
                                            showDataSelectedBank(ApiMessages.TXN_TYPE_T_P_A);
                                        }}
                                    >
                                        <Image
                                            source={require('../../assets/images/access_logo.png')}
                                            style={{ width: "80%", height: 75 }}
                                        />
                                        <Text style={styles.buttonText}>Click Here To</Text>
                                        <Text style={styles.buttonText}>Access Bank</Text>
                                    </TouchableOpacity>
                                    <Text style={styles.titleText}>------- OR -------</Text>
                                    <TouchableOpacity
                                        style={[styles.buttonBox, { backgroundColor: 'rgba(201,238,130,0.5)' }]}
                                        onPress={() => {
                                            showDataSelectedBank(ApiMessages.TXN_TYPE_T_P_O);
                                        }}
                                    >
                                        <Image
                                            source={require('../../assets/images/other_bank.png')}
                                            style={{ width: "20%", height: 75 }}
                                        />
                                        <Text style={styles.buttonText}>Click Here To</Text>
                                        <Text style={styles.buttonText}>Other Bank</Text>

                                    </TouchableOpacity>


                                </View>

                            )
                        }






                        {
                            isShow.isShowBankTypeScreen && (
                                <View style={styles.mainBodyContainer}>
                                    <DropDown
                                        label={"Bank Type*"}
                                        placeholder="Select Bank Type"
                                        data={bankNameList}
                                        //  value={inputs.bankTypeName}
                                        labelField="label"
                                        valueField="value"
                                        error={errors.bankTypeName}
                                        onChange={text => handleOnchange(text, 'bankTypeName')}
                                        onFocus={() => handleError(null, 'bankTypeName')}

                                    />

                                    <Button title={"Submit"} onPress={validateBankType} />




                                </View>

                            )
                        }


                        {
                            isShow.isShowAccountNoScreen && (
                                <View style={styles.mainBodyContainer}>
                                    {
                                        isBankCodeVisible && (
                                            <>
                                                <Text>Bank code:</Text>
                                                <Text>{inputs.bankCode}</Text>
                                            </>

                                        )
                                    }


                                    <Input

                                        keyboardType="numeric"
                                        onChangeText={text => handleOnchange(text, 'accountNo')}
                                        onFocus={() => handleError(null, 'accountNo')}

                                        label={"Beneficiary Account Number*"}
                                        placeholder="Enter Beneficiary Account Number"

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
                                <View style={styles.mainBodyContainer}>

                                    <Input
                                        label={"Beneficiary Name"}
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
                                imageHeight={150}
                                imageWidth={150}
                                messageTitle={dialogMsg}
                                //messageText={null}
                                // messageText={pin.passCode}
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

export default SendMoneyToThirdPartyAccessBank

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
    mainBodyContainerSelect: {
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
    dataBox: {
        flexDirection: 'row',
        paddingVertical: 5
    },
    dataText: {

        color: COLORS.dark1
    }
})

