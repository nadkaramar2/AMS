
import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground, Alert
} from 'react-native'
import React, { useEffect, useState } from 'react'
import Topbar from '../../components/Topbar';

import COLORS from '../../constants/colors';
import { s } from 'react-native-wind';
const { width, height } = Dimensions.get('window');

const ViewCreditLimit = ({ navigation }) => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  const creditLimits = [
    { id: 1, lable: 'Transaction\nCredit Limit', value: '5000678666' },
    { id: 2, lable: 'Per Day\nCredit Limit', value: '5000678611' },
    { id: 3, lable: 'Per Day Available\nCredit Limit', value: '5000678654' },
    { id: 4, lable: 'Monthly\nCredit Limit', value: '5000678661' },
    { id: 5, lable: 'Monthly Available\nCredit Limit', value: '5000678660' },
    { id: 6, lable: 'Credit \nLimit', value: '5000678668' },
    { id: 7, lable: 'Available\nCredit Limit', value: '5000678661' },

  ];

  return (
    <SafeAreaView>
      <ImageBackground
        source={require('../../assets/images/brv.png')}
        style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
      />
      <View style={{ backgroundColor: 'rgba(248,175,166,0.1)', height: height, width: width }}>
        <View style={{ height: 40, justifyContent: 'center', alignItems: 'center' }}
        >
          <Topbar onPress={goToDashboard} />
        </View>
        <View style={{ backgroundColor: 'rgba(248,175,166,0)', height: height - 80, flexDirection: 'column' }}>
          {/* <View style={{padding:20}}>
                    <Text style={{fontSize:22,alignSelf:'center',justifyContent:'center',
                      color:COLORS.dark1,fontWeight:700}}
                    >View Credit Limit
                    </Text>
                    <View style={styles.mainBodyContainer}>
                    
                      {creditLimits.map((num,i)=>{
                            return(
                                <View style={styles.boxContainer} key={i}>
                                  <View >
                                    <Text style={styles.text}>{num.lable} </Text>
                                  </View>
                                  <View style={styles.box}>
                                    <Text style={styles.text}>{num.value} </Text>
                                  </View>
              
                                </View>

                            );
                          })
                      }
                    
                    
                    
                    
                      
                      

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

export default ViewCreditLimit

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  },
  mainBodyContainer: {

  },
  boxUserDeatils: {
    marginTop: 20,
    marginBottom: 20
  },
  user: {
    flexDirection: 'row'
  },
  userText: {
    color: COLORS.dark1,
    fontWeight: 400,
    fontSize: 14
  },
  boxContainer: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    marginTop: 10,
    marginEnd: 10
  },
  box: {
    backgroundColor: COLORS.white,
    borderRadius: 15,
    padding: 10,
    alignItems: 'center',
    justifyContent: 'center',
    width: '50%'

  },

  text: {
    fontSize: 14,
    color: COLORS.dark1,
    fontWeight: 500
  }
})