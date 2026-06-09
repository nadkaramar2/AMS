
import {
    StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
    KeyboardAvoidingView, ScrollView, Keyboard, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';
import COLORS from '../constants/colors';
import Button from '../components/Button';
import Input from '../components/Input';
import ImageAlertDialog from '../components/ImageAlertDialog';
import imageName from 'AmsApp/src/assets/icons/check.png'
import { PrePaidOperationController } from '../controllers/PrePaidOperationController';
import ApiMessages from '../messages/ApiMessages';
import Loader from '../components/Loader';
import userMessages from '../messages/user';
import ErrorMessage from '../messages/ErrorMessage';
import { StyleUtils } from '../utils/StyleUtils';
import { AesUtils } from '../utils/AesUtils';
import { StorageUtils } from '../utils/StorageUtils';
import STRING from '../constants/string';



const { width, height } = Dimensions.get('window');
var prePaidOperationController = new PrePaidOperationController();
var aes = new AesUtils(256, 1000);
const ChangePasswordScreen = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [inputs, setInputs] = useState({
        currentPassword: '',
        newPassword: '',
        confirmNewpassword: ''
    });
    const [errors, setErrors] = useState({});
    const [loading, setLoading] = useState(false);
    const [isShow, setIsShow] = useState(false);
    const goToDashboard = () => {
        //go to dashboard screen
        navigation.goBack();
    };
    const handleOnchange = (text, input) => {
        setInputs(prevState => ({ ...prevState, [input]: text }));
    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };
    const clearInputs = () => {
        setInputs(inputs.currentPassword = '');
        setInputs(inputs.newPassword = '');
        setInputs(inputs.confirmNewpassword = '');
    };
    const validate = async () => {
        Keyboard.dismiss();
        let isValid = true;

        const uppercaseRegExp = /(?=.*?[A-Z])/;
        const lowercaseRegExp = /(?=.*?[a-z])/;
        const digitsRegExp = /(?=.*?[0-9])/;
        const specialCharRegExp = /(?=.*?[#?!@$%^&*-])/;
        const minLengthRegExp = /.{8,}/;
        const passwordLength = inputs.newPassword.length;
        const uppercasePassword = uppercaseRegExp.test(inputs.newPassword);
        const lowercasePassword = lowercaseRegExp.test(inputs.newPassword);
        const digitsPassword = digitsRegExp.test(inputs.newPassword);
        const specialCharPassword = specialCharRegExp.test(inputs.newPassword);
        const minLengthPassword = minLengthRegExp.test(inputs.newPassword);
        let errMsg = "";

        if (!inputs.currentPassword) {
            handleError('Current password is required', 'currentPassword');
            isValid = false;
        }
        if (!inputs.newPassword) {
            handleError('New password is required', 'newPassword');
            isValid = false;
        }

        if (inputs === "newPassword") {
            if (passwordLength === 0) {
                errMsg = "New password is empty";
            } else if (!uppercasePassword) {
                errMsg = "At least one Uppercase";
            } else if (!lowercasePassword) {
                errMsg = "At least one Lowercase";
            } else if (!digitsPassword) {
                errMsg = "At least one digit";
            } else if (!specialCharPassword) {
                errMsg = "At least one Special Characters";
            } else if (!minLengthPassword) {
                errMsg = "At least minumum 8 characters";
            } else {
                errMsg = "";
            }


            handleError(errMsg, 'newPassword');
            isValid = false;
        }


        if (!inputs.confirmNewpassword) {
            handleError('Confirm new password is required', 'confirmNewpassword');
            isValid = false;
        } else if (inputs.confirmNewpassword !== inputs.newPassword) {
            handleError('Confirm new password is not matched', 'confirmNewpassword');
            isValid = false;
        }

        if (isValid) {
            makeChangedPasswordRequest();
        }

    };
    const okDialog = () => {
        setIsShow(false);
        clearInputs();
        //goToLogin();
    };
    //////Api//////////////////////

    const makeChangedPasswordRequest = () => {
        setLoading(true);

        prePaidOperationController.makeChangePasswordRequest(inputs.currentPassword, inputs.confirmNewpassword)
            .then(async (response) => {
                setLoading(false);

                var storageUtils = new StorageUtils();
                let iv = await storageUtils.getIv();
                let pharse = await storageUtils.getPharse();
                const decrypt = aes.decrypt(response.data.salt, iv, pharse, response.data.payload);
                //  console.log("decrypt:"+decrypt);
                let code = decrypt.code;
                if (ApiMessages.SUCCESS_CODE === code) {
                    alertDialog(decrypt.message);

                    // setIsShow(true);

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
                source={require('AmsApp/src/assets/images/brv.png')}
                style={StyleUtils.brvImg}
            />
            <View style={StyleUtils.box}>
                <View style={StyleUtils.topContainer}
                >
                    <Topbar onPress={goToDashboard} />
                </View>
                <View style={StyleUtils.middleContainer}>

                    <View style={styles.mainBodyContainer}>
                        <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>
                            Change Password
                        </Text>

                        <Input
                            onChangeText={text => handleOnchange(text, 'currentPassword')}
                            onFocus={() => handleError(null, 'currentPassword')}
                            iconName={"lock-outline"}
                            label={"Current Password*"}
                            placeholder="Enter current password"
                            error={errors.currentPassword}
                            password={true}
                            maxLength={20}
                            value={inputs.currentPassword}
                        />
                        <Input
                            onChangeText={text => handleOnchange(text, 'newPassword')}
                            onFocus={() => handleError(null, 'newPassword')}
                            iconName={"lock-outline"}
                            label={"New Password*"}
                            placeholder="Enter new password"
                            error={errors.newPassword}
                            password={true}
                            maxLength={20}
                            value={inputs.newPassword}
                        />

                        <Input
                            onChangeText={text => handleOnchange(text, 'confirmNewpassword')}
                            onFocus={() => handleError(null, 'confirmNewpassword')}
                            iconName={"lock-outline"}
                            label={"Confirm New Password*"}
                            placeholder="Enter confirm new password"
                            error={errors.confirmNewpassword}
                            password={true}
                            maxLength={20}
                            value={inputs.confirmNewpassword}
                        />
                        <Button title={"Submit"} onPress={validate} />




                    </View>
                    {isShow && (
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
                            messageTitle={"Registration Successfully."}
                            messageText={null}

                            onPress={() => okDialog()}
                        />

                    )}

                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>


        </SafeAreaView>
    )
}

export default ChangePasswordScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    },
    mainBodyContainer: {
        flex: 0,
        alignContent: 'center',
        justifyContent: 'center',
        padding: 20,
        marginEnd: 10
    }
})