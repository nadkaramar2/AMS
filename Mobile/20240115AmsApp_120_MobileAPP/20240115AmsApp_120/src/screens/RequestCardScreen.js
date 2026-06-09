
import {
    StyleSheet, Text, View, Dimensions, BackHandler,
    SafeAreaView, ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../components/Topbar';

import COLORS from '../constants/colors';
import Button from '../components/Button';
import DropDown from '../components/DropDown';
import Loader from '../components/Loader';
import { StyleUtils } from '../utils/StyleUtils';
import STRING from '../constants/string';

const { width, height } = Dimensions.get('window');


const RequestCardScreen = ({ navigation }) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [cardTypeName, setCardTypeName] = useState('');
    const [errors, setErrors] = useState({});
    const [loading, setLoading] = useState(false);

    const goToDashboard = () => {
        //go to login screen
        navigation.goBack();
    };
    const handleOnchange = (text, input) => {

        setCardTypeName(text);
    };
    const handleError = (error, input) => {
        setErrors(prevState => ({ ...prevState, [input]: error }));
    };

    const clearInputs = () => {
        setCardTypeName('');

    };
    const validate = async () => {
        // Keyboard.dismiss();
        let isValid = true;

        if (!cardTypeName) {
            handleError('Account type is required', 'cardTypeName');
            isValid = false;
        }
        if (isValid) {
            clearInputs();

        }

    };

    const cardTypeData = [
        { label: 'Gold', value: '1' },
        { label: 'General ', value: '2' },
        { label: 'Platinum', value: '3' }

    ];
    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [

            { text: 'OK', onPress: () => goToDashboard() },
        ]);

    };

    return (
        <SafeAreaView>
            <Loader visible={loading} />
            <ImageBackground
                source={require('../assets/images/brv.png')}
                style={StyleUtils.brvImg}
            />
            <View style={StyleUtils.box}>
                <View style={StyleUtils.topContainer}
                >
                    <Topbar onPress={goToDashboard} />
                </View>
                <View style={StyleUtils.middleContainer}>
                    {/* <View style={{padding:20,flex:0,justifyContent:'center'}}>
                <Text style={{fontSize:22,alignSelf:'center',justifyContent:'center',color:COLORS.dark1,fontWeight:700}}>Request Card </Text>
                <View style={styles.mainBodyContainer}>
                    <DropDown 
                      label={"Card Type*"}
                      placeholder="Select Card Type"
                      data={cardTypeData}
                      value={cardTypeName}
                      labelField="label"
                      valueField="value"
                      error={errors.cardTypeName}
                      onChange={text => handleOnchange(text, 'cardTypeName')}
                      onFocus={() => handleError(null, 'cardTypeName')}
                     
                    /> 
                    
                  <Button title={"Submit"}  onPress={validate}/>
                 
                  
                  

                </View>
                
            </View> */}
                    {

                        Alert.alert('Alert', 'Coming Soon', [

                            { text: 'OK', onPress: () => goToDashboard() },
                        ])


                    }
                </View>
                <View style={[styles.h, { marginTop: 2 }]}></View>
                <View style={styles.h}></View>

            </View>


        </SafeAreaView>

    )
}

export default RequestCardScreen

const styles = StyleSheet.create({
    h: {
        borderColor: 'rgba(0,0,95,1)',
        borderWidth: 0.3,
        borderStyle: 'solid',
        width: width,
        marginTop: 5

    },
    mainBodyContainer: {
        marginEnd: 10
    }
})