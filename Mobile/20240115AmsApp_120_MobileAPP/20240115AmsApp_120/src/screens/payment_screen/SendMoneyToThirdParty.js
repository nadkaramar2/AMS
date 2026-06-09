

import {
    StyleSheet, Text, View, Dimensions, BackHandler, KeyboardAvoidingView, Alert,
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
import Loader from '../../components/Loader';
import { StyleUtils } from '../../utils/StyleUtils';
import { PaymentOperationController } from '../../controllers/PaymentOperationController';
import { AesUtils } from '../../utils/AesUtils';
import { StorageUtils } from '../../utils/StorageUtils';
import ApiMessages from '../../messages/ApiMessages';
import ErrorMessage from '../../messages/ErrorMessage';
import userMessages from '../../messages/user';
import STRING from '../../constants/string';
import { AppUtil } from '../../utils/AppUtil';

const { width, height } = Dimensions.get('window');
var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
var  appUtil = new AppUtil();
const SendMoneyToThirdParty = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [isShow, setIsShow] = useState({
        isShowBankTypeScreen: true,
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
    });
    const [pin, setPin] = useState({
        passCode: ['', '', '', '']
    });

    const [isDisbleButton, setIsDisbleButton] = useState(true);
    const [errors, setErrors] = useState({});
    const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
    const [bankNameList, setBankNameList] = useState([]);
    const [selectedBankData, setSelectedBankData] = useState({
        bankName: '',
        bankCode: '',

    });
    const [dialogMsg, setDialogMsg] = useState('');

    const [loading, setLoading] = useState(false);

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


            setSelectedBankData({
                bankName: text.label,
                bankCode: text.value,

            });
            setInputs(prevState => ({ ...prevState, [input]: text.label }));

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
            //    setInputs({
            //         beneficiaryName:"Lalit T"
            //    });
            //    //setInputs(inputs.beneficiaryName==="Lalit T");
            //     setIsShow({
            //         isShowBankTypeScreen:false,
            //         isShowAccountNoScreen:false,
            //         isShowAmountScreen:true,
            //     }); 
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
            //  clearInputs();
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
        console.log(pin.passCode[0]);
        console.log(pin.passCode[1]);
        console.log(pin.passCode[2]);
        console.log(pin.passCode[3]);
        console.log(pin.passCode[4]);
        console.log(pin.passCode[5]);

        // setIsShow({
        //     isShowBankTypeScreen:false,
        //     isShowAccountNoScreen:false,
        //     isShowAmountScreen:false,
        //     isShowPinScreen:true,
        //     isShowDialogScreen:true
        // }); 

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
    /////Api//////////////////
    useEffect(() => {
        makeBankListRequest();

    }, []);
    const makeBankListRequest = () => {
        setLoading(true);

        paymentOperationController.makeRequestForBankNameList()
            .then(async (response) => {
                setLoading(false);

                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                // console.log("decrypt:"+decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    var arrSize = decrypt.banksList.length;
                    if (arrSize !== 0) {
                        let tempArr = [];

                        for (var i = 0; i < arrSize; i++) {
                            // console.log(decrypt.banksList[i].bankName);

                            tempArr.push(
                                { label: decrypt.banksList[i].bankName, value: decrypt.banksList[i].bankCode }

                            );

                        }
                        setBankNameList(tempArr);




                    } else {
                        console.log(decrypt.message);
                        //  clearInputs();
                        alert(decrypt.message);
                    }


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
    const makeFetchBeneficiaryNameRequest = () => {
        setLoading(true);

        paymentOperationController.makeRequestForFetchBeneficiaryName(inputs.accountNo, selectedBankData.bankCode)
            .then(async (response) => {
                setLoading(false);
                console.log(response);
                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    console.log(decrypt.accountHolderName);
                    // console.log(decrypt.accountNumber);
                    //    setInputs({
                    //      beneficiaryName:decrypt.accountHolderName
                    //     });
                    setInputs(prevState => ({ ...prevState, ['beneficiaryName']: decrypt.accountHolderName }));
                    //setInputs(inputs.beneficiaryName==="Lalit T");
                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: true,
                    });



                } else {

                    console.log(decrypt.message);
                    clearInputs();
                    alertDialog(decrypt.message);



                }



            },
                (error) => {
                    setLoading(false);
                    console.log(error);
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

        paymentOperationController.makeRequestForThirdPartyTxn(pin.passCode, inputs.amount, selectedBankData.bankCode, selectedBankData.bankName, inputs.accountNo, inputs.beneficiaryName)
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
                  //  appUtil.textToSpleech(decrypt.message);
                    setIsShow({
                        isShowBankTypeScreen: false,
                        isShowAccountNoScreen: false,
                        isShowAmountScreen: false,
                        isShowPinScreen: true,
                        isShowDialogScreen: true
                    });



                } else {

                    console.log(decrypt.message);
                    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', ''] }));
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
                                    <Text>Bank code:</Text>
                                    <Text>{selectedBankData.bankCode}</Text>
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
                                //messageText={pin.passCode}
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

export default SendMoneyToThirdParty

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
    }
})

