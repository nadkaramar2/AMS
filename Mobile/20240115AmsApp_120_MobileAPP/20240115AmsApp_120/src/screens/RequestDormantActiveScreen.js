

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
import { TextInput } from 'react-native-paper';
import Otp from '../components/Otp';
import { PaymentOperationController } from '../controllers/PaymentOperationController';
import { StorageUtils } from '../utils/StorageUtils';
import ApiMessages from '../messages/ApiMessages';
import ErrorMessage from '../messages/ErrorMessage';
import userMessages from '../messages/user';
import { AesUtils } from '../utils/AesUtils';


const { width, height } = Dimensions.get('window');

var paymentOperationController = new PaymentOperationController();
var aes = new AesUtils(256, 1000);
const RequestDormantActiveScreen = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const [loading, setLoading] = useState(false);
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
       // clearPin();

       // alertDialog('Your request for Dormant has been registered.');

            makeDormantRequest();

    };
    const makeDormantRequest = () => {
        setLoading(true);

        paymentOperationController.makeDormancyRequest(pin.passCode,inputs.reason)
            .then(async (response) => {
                setLoading(false);

                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                 console.log(decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    clearPin();
                    alertDialog(decrypt.message);

                    // setIsShow(true);
                    

                } else {

                    console.log(decrypt);
                    //clearInputs();
                    clearPin();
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
                            showScreen.request && (
                                <>
                                    <View style={styles.mainBodyContainer}>
                                        <Text style={styles.labelText}>
                                            Reason For  Raising Request To Activate*
                                        </Text>
                                        <TextInput
                                            placeholder="Write here reason for raising request to activate."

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
                            showScreen.pinScreen && (
                                <>
                                    <Otp

                                        label={"Enter your PIN"}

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


        </SafeAreaView>

    )
}

export default RequestDormantActiveScreen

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
