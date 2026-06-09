import { StyleSheet, Text, View, useWindowDimensions, TouchableOpacity, Image, BackHandler } from 'react-native'
import React, { useEffect } from 'react'
import COLORS from '../constants/colors';


/***
 * @CustomComponent used for alert dialog with image
 * 
 * **** */

const ImageAlertDialog = ({ imageName, imageHeight, imageWidth, messageTitle, messageText, onPress = () => { } }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, [])
    const { width, height } = useWindowDimensions();

    return (
        <View style={[styles.container, { height, width }]}>
            <View style={styles.dialogContainer}>
                <View style={styles.imgContainer}>
                    <Image source={imageName} resizeMode='stretch' style={{ tintColor: COLORS.dark1, width: imageWidth, height: imageHeight, position: "relative" }} />
                </View>
                <View style={[styles.msgContainer]}>
                    <Text style={{ fontSize: 18 }}> {messageTitle}</Text>
                    <Text style={{ fontSize: 12 }}>{messageText}</Text>
                </View>
                <View style={[styles.buttonContainer]}>
                    <TouchableOpacity
                        style={{ backgroundColor: COLORS.dark1, padding: 5, borderRadius: 15, width: "50%" }}
                        onPress={onPress}
                    >
                        <Text style={{ color: COLORS.white, fontSize: 24, alignSelf: 'center' }}>Ok</Text>

                    </TouchableOpacity>

                </View>

            </View>


        </View>
    )
}

export default ImageAlertDialog

const styles = StyleSheet.create({
    container: {
        position: 'absolute',
        zIndex: 10,
        backgroundColor: COLORS.black2,
        justifyContent: 'center'
    },
    dialogContainer: {
        height: "55%",
        backgroundColor: COLORS.white,
        marginHorizontal: 50,
        borderRadius: 5,
        // flexDirection:'row',
        alignItems: 'center',
        // paddingHorizontal:20
    },
    imgContainer: {
        flex: 2,
        marginTop: 10
    },
    msgContainer: {
        backgroundColor: COLORS.white,
        flex: 0,
        flexDirection: 'column',
        alignItems: 'center',
        width: '100%'

    },
    buttonContainer: {

        flex: 1,

        marginTop: 10,
        width: '100%',
        alignItems: 'center',
        justifyContent: 'space-around'
    }

})