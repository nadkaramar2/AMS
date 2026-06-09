import {
    StyleSheet, Text, View, Dimensions, SafeAreaView, ScrollView, BackHandler,
    Pressable, ImageBackground, Image
} from 'react-native'
import React, { useEffect } from 'react'
import Topbar from '../../components/Topbar';
const { width, height } = Dimensions.get('window');
import CardAccountDetails from '../../components/cards/CardAccountDetails'
import COLORS from '../../constants/colors';
import { StyleUtils } from '../../utils/StyleUtils';

const ViewBalanceScreen = ({ navigation }) => {

    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);

    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
    };

    const goToWallet = () => {
        //go to login screen
        navigation.navigate('WalletBalanceScreen');
    };

    return (

        <SafeAreaView>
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
                    <View style={{ padding: 20 }}>

                        <CardAccountDetails />
                        <Pressable style={{
                            paddingVertical: 20, marginEnd: 10, marginTop: 10, borderRadius: 10,
                            backgroundColor: COLORS.light, flexDirection: 'row', alignItems: 'center',
                            justifyContent: 'space-between'
                        }}
                            onPress={goToWallet}
                        >
                            <Text
                                style={{ fontSize: 18, marginStart: 20, fontWeight: 400, color: COLORS.dark1 }}
                            >View Wallet Balance
                            </Text>
                            <Image
                                style={{ width: 24, height: 18, tintColor: COLORS.darkLight, marginEnd: 10 }}
                                source={require('../../assets/icons/right-arrow.png')}
                            />
                        </Pressable>
                    </View>
                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>

        </SafeAreaView>
    )
}

export default ViewBalanceScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    }
})