import { StyleSheet, Text, View, TouchableOpacity, Image, Dimensions } from 'react-native'
import React from 'react'
import backImg from '../assets/icons/back.png';
import COLORS from '../constants/colors';

const { width, height } = Dimensions.get('window');

/***
 * @CustomComponent used for title bar
 * 
 * **** */

const Topbar = ({ visible = true, onPress = () => { } }) => {
    return (
        <View style={styles.topbarContainer}>

            <TouchableOpacity onPress={onPress}>
                <Image
                    source={backImg}
                    style={{ tintColor: visible ? COLORS.dark1 : COLORS.white, height: 24, width: 24, marginLeft: 10 }}
                />
            </TouchableOpacity>

            <Image
                source={require('../assets/images/app_logo.png')}
                style={{ tintColor: '#000', height: 40, width: 80 }}
            />

        </View>
    )
}

export default Topbar

const styles = StyleSheet.create({
    topbarContainer: {
        width: width,
        height: 45,
        backgroundColor: '#FFF',
        flexDirection: 'row',
        alignItems: 'center',
        justifyContent: 'space-between'



    },
})