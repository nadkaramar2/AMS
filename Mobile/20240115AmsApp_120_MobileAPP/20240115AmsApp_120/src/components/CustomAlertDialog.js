import { StyleSheet, Text, View, useWindowDimensions, TouchableOpacity, BackHandler } from 'react-native'
import React, { useEffect } from 'react'
import COLORS from '../constants/colors';
import Icon from 'react-native-vector-icons/MaterialCommunityIcons'



/***
 * @CustomComponent used for two button  alert dialog 
 * 
 * **** */
const CustomAlertDialog = ({ iconName, title, message, showDialog = false,
    showConfirmButton = false, confirmText, onConfirmPressed = () => { },
    showCancelButton = false, cancelText, onCancelPressed = () => { } }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);


    const { width, height } = useWindowDimensions();


    return (
        showDialog && (
            <View style={[styles.container, { height, width }]}>
                <View style={styles.dialogContainer}>
                    <View style={[styles.titleContainer]}>
                        <Icon
                            name={iconName}
                            style={{ color: COLORS.white, fontSize: 24, marginLeft: 10 }}
                        />
                        <Text style={{ color: COLORS.white, marginLeft: 10, fontSize: 24, alignItems: 'center', justifyContent: 'center' }}>{title}</Text>
                    </View>
                    <View style={[styles.msgContainer]}>
                        <Text style={{ marginLeft: 10, fontSize: 18, color: COLORS.dark1 }}>{message}</Text>
                    </View>


                    <View style={[styles.buttonContainer]}>

                        {showCancelButton && (
                            <TouchableOpacity
                                onPress={onCancelPressed}
                            >
                                <Text style={{ color: COLORS.dark1, fontSize: 24 }}>{cancelText}</Text>

                            </TouchableOpacity>

                        )}
                        {showConfirmButton && (
                            <TouchableOpacity
                                onPress={onConfirmPressed}
                            >
                                <Text style={{ color: COLORS.dark1, fontSize: 24 }}>{confirmText}</Text>

                            </TouchableOpacity>

                        )}



                    </View>


                </View>
            </View>

        )

    )
}

export default CustomAlertDialog

const styles = StyleSheet.create({
    container: {
        position: 'absolute',
        zIndex: 10,
        backgroundColor: COLORS.black2,
        justifyContent: 'center',
    },
    dialogContainer: {
        height: "25%",
        backgroundColor: COLORS.white,
        marginHorizontal: 30,
        borderRadius: 5,
        // flexDirection:'row',
        alignItems: 'center',
        // paddingHorizontal:20
    },
    titleContainer: {
        backgroundColor: COLORS.dark1,
        flex: 1,
        flexDirection: 'row',
        width: '100%',
        alignItems: 'center',
        justifyContent: 'flex-start',
        borderTopRightRadius: 5,
        borderTopLeftRadius: 5


    },
    msgContainer: {
        backgroundColor: COLORS.white,
        flex: 2,
        width: '100%'

    },
    buttonContainer: {
        borderTopColor: COLORS.dark1,
        borderTopWidth: 0.5,
        borderStyle: 'solid',
        flex: 1,
        flexDirection: 'row',

        width: '100%',
        alignItems: 'center',
        justifyContent: 'space-around'
    }
})