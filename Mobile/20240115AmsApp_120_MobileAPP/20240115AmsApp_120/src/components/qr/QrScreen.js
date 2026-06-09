
'use strict';
import { StyleSheet, Text, View, Dimensions, TouchableOpacity, Image } from 'react-native'
import React, { useState } from 'react'

import QRCodeScanner from 'react-native-qrcode-scanner';
import COLORS from '../../constants/colors';
import Topbar from '../Topbar';
const deviceWidth = Dimensions.get('screen').width;
const deviceHeight = Dimensions.get('screen').height;


const QrScreen = ({
    scandata = () => { }
}) => {

    const onSuccess = (e) => {


        scandata(e.data);



    }

    return (
        <View style={styles.scrollViewStyle}>


            <QRCodeScanner
                reactivate={true}
                showMarker={true}
                //  ref={(node) => { scanner = node }}
                onRead={onSuccess}
                topContent={
                    <Text style={styles.centerText}>
                        Scan Your QR  {"\n"}Inside The Green  Border
                    </Text>
                }

            />



        </View>

    )
}

export default QrScreen

const styles = StyleSheet.create({
    scrollViewStyle: {
        flex: 1,
        justifyContent: 'flex-start',
        backgroundColor: COLORS.dark1
    },
    centerText: {
        flex: 1,
        textAlign: 'center',
        fontSize: 18,
        padding: 0,
        color: 'white'
    }


})