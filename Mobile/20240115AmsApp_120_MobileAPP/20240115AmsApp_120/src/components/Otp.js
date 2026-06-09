import { Image, SafeAreaView, StyleSheet, Text, Dimensions, TouchableOpacity, View, Pressable } from 'react-native'
import React, { useState } from 'react'
import COLORS from '../constants/colors'
const { width, height } = Dimensions.get('window');


/***
 * @CustomComponent used for pin / opt 
 * 
 * **** */



const Otp = ({
    label,
    hint,
    PressableHint,
    NoOfPin,
    onPressSave = () => { },
    isDisbleOnPressSave,
    onChange = (pin) => { },
    onPressHint = () => { },

}) => {





    _onPressNumber = num => {

        let tempCode = NoOfPin;
        for (var i = 0; i < tempCode.length; i++) {
            if (tempCode[i] !== '') {
                continue;
            } else {
                tempCode[i] = num;

                break;
            }

        }
        NoOfPin = tempCode;
        onChange(NoOfPin);
    }

    _onPressCancel = () => {
        //onPressCancel();
        let tempCode = NoOfPin;
        for (var i = tempCode.length - 1; i >= 0; i--) {
            if (tempCode[i] !== '') {
                tempCode[i] = '';

                break;
            } else {
                continue;
            }

        }
        NoOfPin = tempCode;
        onChange(NoOfPin);
    }

    _onPressSave = () => {



        onPressSave();

    }
    let numbers = [
        { id: 1 },
        { id: 2 },
        { id: 3 },
        { id: 4 },
        { id: 5 },
        { id: 6 },
        { id: 7 },
        { id: 8 },
        { id: 9 },
        { id: 0 },

    ];


    return (
        <SafeAreaView style={styles.container}>
            <View style={styles.swipe}>
                <View style={{ marginTop: 70 }}>
                    <View>
                        <Text style={styles.pinText}>{label}</Text>
                        <Text style={{ marginVertical: 5, alignSelf: 'center', justifyContent: 'center' }}>{hint}</Text>
                        <Pressable onPress={() => onPressHint()}>
                            <Text style={{ marginVertical: 5, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontSize: 16 }}>{PressableHint}</Text>
                        </Pressable>
                    </View>
                    <View>
                        <View style={styles.codeContainer}>
                            {NoOfPin.map(p => {

                                let style = p !== '' ? styles.code2 : styles.code1;
                                return (
                                    <View style={styles.pinBox} >
                                        <View style={style}  ></View>
                                    </View>
                                );
                            })}




                        </View>

                    </View>


                </View>
            </View>
            <View style={{ alignItems: 'center', justifyContent: 'center' }}>
                <View style={styles.numbersContainer}>
                    {numbers.map(num => {
                        return (
                            <TouchableOpacity style={styles.number}
                                onPress={() => _onPressNumber(num.id)}
                            >
                                <Text style={styles.numberText}>{num.id}</Text>
                            </TouchableOpacity>
                        );
                    })}

                    <TouchableOpacity style={styles.number}
                        onPress={() => this._onPressCancel()}
                    >
                        <Image source={require('../assets/icons/backspace.png')} style={{ tintColor: COLORS.dark1 }} />

                    </TouchableOpacity>
                    <TouchableOpacity
                        style={[styles.number]}
                        onPress={() => this._onPressSave()}
                        disabled={isDisbleOnPressSave}

                    >

                        <Image source={require('../assets/icons/check.png')} style={{ height: 70, width: 83, tintColor: isDisbleOnPressSave ? COLORS.grey : COLORS.dark1 }} />

                    </TouchableOpacity>

                </View>


            </View>

        </SafeAreaView>
    )
}

export default Otp

const styles = StyleSheet.create({
    container: {
        // backgroundColor:COLORS.light1,
        height: height,
    },
    swipe: {
        height: 173,
        // alignItems:'center',
        // justifyContent:'center'
    },
    pinText: {
        color: COLORS.dark1,
        fontWeight: '700',
        marginHorizontal: 20,
        alignSelf: 'center',
        justifyContent: 'center',
        fontSize: 22,
        letterSpacing: 0.34,
        lineHeight: 25
    },
    codeContainer: {
        marginTop: 12,
        flexDirection: 'row',
        alignItems: 'center',
        justifyContent: 'space-evenly'
    },
    pinBox: {
        backgroundColor: COLORS.white,
        width: 45,
        height: 45,
        borderWidth: 1,
        borderColor: COLORS.dark1,
        borderRadius: 10,
        alignItems: 'center',
        justifyContent: 'center'
    },
    code1: {
        width: 25,
        height: 25,
        borderRadius: 25,
        // borderWidth:1,
        backgroundColor: COLORS.white
    },
    code2: {
        width: 25,
        height: 25,
        borderRadius: 25,
        borderWidth: 1,
        backgroundColor: COLORS.dark1
    },
    number: {
        width: 75,
        height: 75,
        borderRadius: 75,
        margin: 8,
        backgroundColor: COLORS.light1,
        justifyContent: 'center',
        alignItems: 'center'
    },
    numbersContainer: {
        flexDirection: 'row',
        flexWrap: 'wrap',
        marginTop: 58,
        width: 282,
        height: 384,
        alignItems: 'center',
        justifyContent: 'center'
    },
    numberText: {
        fontSize: 36,
        letterSpacing: 0,
        textAlign: 'center',
        color: COLORS.dark1
    }


})