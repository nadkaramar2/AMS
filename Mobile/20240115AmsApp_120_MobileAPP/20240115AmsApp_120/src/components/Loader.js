import { ActivityIndicator, StyleSheet, Text, View, useWindowDimensions } from 'react-native'
import React from 'react'
import COLORS from '../constants/colors'


/***
 * @CustomComponent used for loader
 * 
 * **** */

const Loader = ({ visible = false }) => {
    const { width, height } = useWindowDimensions();
    return (
        visible && (
            <View style={[styles.container, { height, width }]}>
                <View style={styles.loader}>
                    <ActivityIndicator size={'large'} color={COLORS.dark1} />
                    <Text style={{ marginLeft: 10, fontSize: 16 }}>Please wait...</Text>
                </View>
            </View>

        )

    )
}

export default Loader

const styles = StyleSheet.create({
    container: {
        position: 'absolute',
        zIndex: 10,
        backgroundColor: COLORS.black2,
        justifyContent: 'center',
    },
    loader: {
        height: 70,
        backgroundColor: COLORS.white,
        marginHorizontal: 50,
        borderRadius: 5,
        flexDirection: 'row',
        alignItems: 'center',
        paddingHorizontal: 20

    }
})