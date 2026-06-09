import {
    StyleSheet, View, Dimensions, BackHandler, Pressable, Image,
    SafeAreaView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';
import Loader from '../../components/Loader';
import { StyleUtils } from '../../utils/StyleUtils';
import Input from '../../components/Input';
import Button from '../../components/Button';
import { Text } from 'react-native-paper';
import COLORS from '../../constants/colors';

//icon
import bankIcon from '../../assets/images/other_bank.png';
import upiIcon from '../../assets/icons/female.png';
import debitIcon from '../../assets/icons/debit-card.png';
import currecyIcon from '../../assets/icons/currency-rupee.png';
import STRING from '../../constants/string';




const { width, height } = Dimensions.get('window');


const LoadBalanceInAccount = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [showScreen, setShowScreen] = useState({
        loadBalance: false,
        loadType: false,
        loadedFromBankAccount: false,
        loadedFromDebitCard: false,
        loadedFromUPI: true
    });
    const [inputs, setInputs] = useState({
        amount: '',
        loadFrom: '',
        upi:''

    });
    const [errors, setErrors] = useState({});
    const [loading, setLoading] = useState(false);
    const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);

    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
    };
    const handleOnchange = (text, input) => {
        if (input === 'amount') {
            setInputs(prevState => ({ ...prevState, [input]: text.replace(/[^0-9]/g, '') }));
        } else {
            setInputs(prevState => ({ ...prevState, [input]: text }));
        }

    };
    const handleError = (error, input) => {

        setErrors(prevState => ({ ...prevState, [input]: error }));
    };


    const clearInputs = () => {

        setInputs(prevState => ({ ...prevState, ['amount']: '' }));
        setInputs(prevState => ({ ...prevState, ['upi']: '' }));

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
            setShowScreen({
                loadBalance: false,
                loadType: true
            });
        }
    };
    const validateLoadFrom = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!inputs.loadFrom) {
            handleError('This is required', 'loadFrom');
            isValid = false;
        }
        if (isValid) {
            console.log(inputs.loadFrom);
            if (inputs.loadFrom === 'BankAccount') {
                setShowScreen({
                    loadBalance: false,
                    loadType: false,
                    loadedFromBankAccount: true
                });

            } else if (inputs.loadFrom === 'DebitCard') {
                setShowScreen({
                    loadBalance: false,
                    loadType: false,
                    loadedFromDebitCard: true
                });

            } else {
                setShowScreen({
                    loadBalance: false,
                    loadType: false,
                    loadedFromUPI: true
                });

            }
        }
    };

    const validateUpiId = async () => {
        // Keyboard.dismiss();
        let isValid = true;
        

        if (!inputs.upi) {
            handleError('Upi id is required', 'upi');
            isValid = false;
        }
        // if (!inputs.upi.match('[a-zA-Z0-9.\-_]{2,256}@[a-zA-Z]{2,64}')) {
            
        //     handleError('Valid upi id is required', 'upi');
        //     isValid = false;
        // }
        if (isValid) {
            // clearInputs();s
            // setShowScreen({
            //     loadBalance: false,
            //     loadType: true
            // });

            console.log(inputs.upi);
            clearInputs();
        }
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
                            showScreen.loadBalance && (
                                <View style={styles.mainBodyContainer}>

                                    <Input
                                        keyboardType="numeric"
                                        onChangeText={text => handleOnchange(text, 'amount')}
                                        onFocus={() => handleError(null, 'amount')}

                                        label={"Load Balance*"}
                                        placeholder="Enter the amount"
                                        error={errors.amount}
                                        maxLength={maxAmtLenVal}
                                        value={inputs.amount}

                                    />
                                    <Button title={"Next"} onPress={validateAmount} />

                                </View>
                            )
                        }
                        {
                            showScreen.loadType && (
                                <View style={styles.mainBodyContainer}>
                                    <View >
                                        <Text style={{ color: COLORS.dark1 }}>Load Balance Amount</Text>
                                        <View style={{ flexDirection: 'row' }}>
                                            <Image
                                                source={currecyIcon}
                                                style={{ height: 48, width: 48, marginEnd: 10 }}
                                            />
                                            <Text style={{ color: COLORS.dark1, fontSize: 36, alignSelf: 'center' }}>{inputs.amount}</Text>
                                        </View>


                                    </View>
                                    <View style={{ marginTop: 20 }}>

                                        {/* load from  start */}
                                        <View >
                                            <Text style={{ color: COLORS.dark1, fontSize: 24 }}>Load Balance From </Text>
                                            <View style={{ flexDirection: 'column', marginTop: 10 }}>


                                                <Pressable
                                                    style={{
                                                        flexDirection: 'row', margin: 5,
                                                        alignItems: 'center', justifyContent: 'flex-start'
                                                    }}
                                                    onPress={() => {
                                                        handleOnchange('BankAccount', 'loadFrom');
                                                        handleError(null, 'loadFrom');
                                                    }
                                                    }

                                                >
                                                    <View style={{
                                                        width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                                                        justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                                                    }}>
                                                        <View style={inputs.loadFrom === 'BankAccount' ? styles.code2 : styles.code1} />
                                                    </View>
                                                    <Text style={{ color: COLORS.dark1, marginHorizontal: 10 }}>BANK ACCOUNT</Text>

                                                    <Image
                                                        source={bankIcon}
                                                        style={{ height: 24, width: 24, marginHorizontal: 10 }}
                                                    />


                                                </Pressable>
                                                <View style={[styles.horizontalLine, { marginVertical: 10 }]} />
                                                <Pressable
                                                    style={{
                                                        flexDirection: 'row', margin: 5,
                                                        alignItems: 'center', justifyContent: 'flex-start'
                                                    }}
                                                    onPress={() => {
                                                        handleOnchange('DebitCard', 'loadFrom');
                                                        handleError(null, 'loadFrom');
                                                    }
                                                    }

                                                >
                                                    <View
                                                        style={{
                                                            width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                                                            justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                                                        }}
                                                    >
                                                        <View style={inputs.loadFrom === 'DebitCard' ? styles.code2 : styles.code1} />
                                                    </View>
                                                    <Text style={{ color: COLORS.dark1, marginHorizontal: 10 }}>DEBIT CARD</Text>
                                                    <Image
                                                        source={debitIcon}
                                                        style={{ height: 24, width: 24, marginHorizontal: 10 }}
                                                    />

                                                </Pressable>
                                                <View style={[styles.horizontalLine, { marginVertical: 10 }]} />
                                                <Pressable
                                                    style={{
                                                        flexDirection: 'row', margin: 5,
                                                        alignItems: 'center', justifyContent: 'flex-start'
                                                    }}
                                                    onPress={() => {
                                                        handleOnchange('UPI', 'loadFrom');
                                                        handleError(null, 'loadFrom');
                                                    }
                                                    }

                                                >
                                                    <View style={{
                                                        width: 25, height: 25, borderRadius: 25, alignItems: 'center',
                                                        justifyContent: 'center', backgroundColor: COLORS.white, borderWidth: 1
                                                    }}>
                                                        <View style={inputs.loadFrom === 'UPI' ? styles.code2 : styles.code1} />
                                                    </View>

                                                    {/* <Image
                                                        source={upiIcon}
                                                        style={{ tintColor: COLORS.dark1, height: 24, width: 24, marginHorizontal: 10 }}
                                                    /> */}
                                                    <Text style={{ color: COLORS.dark1, marginHorizontal: 10 }}>UPI</Text>

                                                </Pressable>
                                                {/* <View style={[styles.horizontalLine, {marginVertical:10}]} /> */}

                                            </View>
                                            {
                                                errors.loadFrom && (
                                                    <Text style={{ color: COLORS.red, fontSize: 12 ,marginTop:5}}>{errors.loadFrom}</Text>
                                                )
                                            }

                                        </View>
                                        {/* Load from  end */}
                                        <Button title={"Next"} onPress={validateLoadFrom} />
                                    </View>

                                </View>
                            )
                        }
                        {
                            showScreen.loadedFromUPI && (
                                <View style={styles.mainBodyContainer}>
                                     <Input
                                       
                                        onChangeText={text => handleOnchange(text, 'upi')}
                                        onFocus={() => handleError(null, 'upi')}

                                        label={"UPI ID*"}
                                        placeholder="Enter the UPI ID"
                                        error={errors.upi}
                                        //maxLength={maxAmtLenVal}
                                        value={inputs.upi}

                                    />
                                    <Button title={"Next"} onPress={validateUpiId} />

                                </View>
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

export default LoadBalanceInAccount

const styles = StyleSheet.create({
    horizontalLine: {
        borderColor: 'rgba(0,0,95,0.3)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: '100%'

    },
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
    code1: {
        width: 15,
        height: 15,
        borderRadius: 25,
        //  borderWidth:1,
        backgroundColor: COLORS.white

    },
    code2: {
        width: 15,
        height: 15,
        borderRadius: 25,
        borderWidth: 1,
        backgroundColor: COLORS.dark1

    }

})
