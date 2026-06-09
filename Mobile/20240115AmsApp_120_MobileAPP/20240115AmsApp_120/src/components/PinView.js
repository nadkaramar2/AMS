import { Image, SafeAreaView, StyleSheet, Text, Dimensions, TouchableOpacity, View } from 'react-native'
import React, { useState, Component } from 'react'
import COLORS from '../constants/colors';

const { width, height } = Dimensions.get('window');
export default class PinView extends Component {
    constructor(props) {
        super(props);
        this.state = {
            passCode: ['', '', '', '']
        };
    }
    _onPressNumber = num => {
        let tempCode = this.state.passCode;
        for (var i = 0; i < tempCode.length; i++) {
            if (tempCode[i] !== '') {
                continue;
            } else {
                tempCode[i] = num;

                break;
            }

        }
        this.setState({ passCode: tempCode });


    }
    _onPressCancel = () => {
        let tempCode = this.state.passCode;
        for (var i = tempCode.length - 1; i >= 0; i--) {
            if (tempCode[i] !== '') {
                tempCode[i] = '';

                break;
            } else {
                continue;
            }

        }
        this.setState({ passCode: tempCode });
    }
    _onPressSave = () => {
        console.log("pin digit 1:" + this.state.passCode[0]);
        console.log("pin digit 2:" + this.state.passCode[1]);
        console.log("pin digit 3:" + this.state.passCode[2]);
        console.log("pin digit 4:" + this.state.passCode[3]);

    }
    render() {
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
                            <Text style={styles.pinText}>Enter Pin</Text>
                        </View>
                        <View style={styles.codeContainer}>
                            {this.state.passCode.map(p => {
                                let style = p !== '' ? styles.code2 : styles.code1;
                                return (<View style={style}></View>);
                            })}

                        </View>

                    </View>
                </View>
                <View style={{ alignItems: 'center', justifyContent: 'center' }}>
                    <View style={styles.numbersContainer}>
                        {numbers.map(num => {
                            return (
                                <TouchableOpacity style={styles.number} key={num.id}
                                    onPress={() => this._onPressNumber(num.id)}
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
                        <TouchableOpacity style={styles.number}
                            onPress={() => this._onPressSave()}
                        >
                            <Image source={require('../assets/icons/check.png')} style={{ height: 70, width: 83 }} />

                        </TouchableOpacity>

                    </View>


                </View>

            </SafeAreaView>

        )
    }
}





const styles = StyleSheet.create({
    container: {
        backgroundColor: COLORS.light1,
        height: height
    },
    swipe: {
        height: 173,
        alignItems: 'center',
        justifyContent: 'center'
    },
    pinText: {
        fontSize: 22,
        letterSpacing: 0.34,
        lineHeight: 25
    },
    codeContainer: {
        marginTop: 12,
        flexDirection: 'row',
        alignItems: 'center',
        justifyContent: 'space-between'
    },
    code1: {
        width: 20,
        height: 20,
        borderRadius: 20,
        borderWidth: 1,
        backgroundColor: COLORS.white
    },
    code2: {
        width: 20,
        height: 20,
        borderRadius: 20,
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
    },




})