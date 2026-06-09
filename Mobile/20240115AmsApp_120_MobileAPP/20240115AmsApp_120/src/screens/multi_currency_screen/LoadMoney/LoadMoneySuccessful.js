import {
    StyleSheet, View, SafeAreaView, BackHandler,Text,
    ImageBackground, Alert, Dimensions
} from 'react-native'
import React, { useEffect, useState } from 'react'
import COLORS from '../../../constants/colors';
import Button from '../../../components/Button';

import Loader from '../../../components/Loader';
import { StyleUtils } from '../../../utils/StyleUtils';

import STRING from '../../../constants/string';
import Topbar from '../../../components/Topbar';
import DropDown from '../../../components/DropDown';
import Input from '../../../components/Input';
import { StorageUtils } from '../../../utils/StorageUtils';

const { width, height } = Dimensions.get('window');
var storageUtil = new StorageUtils();

const LoadMoneySuccessful = (props,{navigation}) => {
    useEffect(() => {
        const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
        return () => backHandler.remove()
    }, []);
    const [loading, setLoading] = useState(false);
    const goToDashboard= () => {
      //go to dashboard screen
     // props.navigation.navigate('LoadMoneySuccessful');
     props.navigation.navigate('Root');
    };
    const onPressOK= () => {
      
        props.navigation.navigate('Root');
    };
    const onPressLoadMoney= () => {
      
      props.navigation.navigate('LoadMoneyScreen');
    };
    const data=props.route.params.successLoadMoneyTxnResData;
    console.log(data);
    const alertDialog = (message) => {
        Alert.alert(STRING.ALERT, message, [

            { text: 'OK', onPress: () => goToDashboard() },
        ]);

    };
  return (
    <SafeAreaView>
      <Loader visible={loading} />
      <ImageBackground
        source={require('../../../assets/images/brv.png')}
        style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
      />
      <View style={StyleUtils.box}>
        <View style={StyleUtils.topContainer}
        >
          <Topbar
            visible={false}
            onPress={goToDashboard}
          />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ paddingHorizontal: 20, marginEnd: 10, flex: 1 }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Load Money Successful</Text>
            <View style={styles.mainBodyContainer}>
            <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>Requested{ " "+data.transaferToCurrency+" "+'Amount'} </Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.requestAmount}</Text></View>

              </View>
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>Converted Amount</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.convertedAmount}</Text></View>

              </View>
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>Transfer to Currency</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.transaferToCurrency}</Text></View>

              </View>
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>Fee Amount in INR</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.feeAmount}</Text></View>

              </View>
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>GST Amount in INR</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.gstAmount}</Text></View>

              </View>
            
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>TCS Amount INR</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.tcsAmount}</Text></View>

              </View>
              <View style={styles.box}>
                <View style={styles.labelBox}><Text style={styles.text}>Amount Loaded{ " "+data.transaferToCurrency}</Text></View>
                <View style={styles.valueBox}><Text  style={styles.text}>{data.amountLoaded}</Text></View>

              </View>
              
            




            </View>
            <View style={{
             flexDirection:'row',
             justifyContent:'space-between'
            }}
            >
                <View style={{width:'45%'}}>
                    <Button title={"Load Money"}  onPress={()=>onPressLoadMoney()}/>
                </View>
                <View style={{width:'45%'}}>
                    <Button title={"OK"}  onPress={()=>onPressOK()}/>
                </View>
               
            


            </View>

          </View>
         
        </View>
        <View style={[styles.h, { marginTop: 2 }]}></View>
        <View style={styles.h}></View>

      </View>


    </SafeAreaView>
  )
}

export default LoadMoneySuccessful

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {
    flex: 1,
    marginTop:10,
    marginHorizontal:20
   
  },
  box:{
    marginTop:10,flexDirection:'row',justifyContent:'space-between'
  },
  labelBox:{
    borderColor:COLORS.dark1,borderWidth:1,borderRadius:10,backgroundColor:COLORS.darkLight,padding:10,width:'50%',alignItems:'center'
  },
  valueBox:{
    borderColor:COLORS.dark1,borderWidth:1,borderRadius:10,backgroundColor:COLORS.white,padding:10,width:'40%',alignItems:'flex-end'
  },
  text:{
    color:COLORS.dark1,
    fontWeight:'600'
  }
})