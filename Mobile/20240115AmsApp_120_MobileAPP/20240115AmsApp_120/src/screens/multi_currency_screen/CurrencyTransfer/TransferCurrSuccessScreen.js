import {
  StyleSheet, View, SafeAreaView, BackHandler, Text,
  ImageBackground, Alert, Dimensions, TouchableOpacity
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

const TransferCurrSuccessScreen = (props) => {


  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);


  const [loading, setLoading] = useState(false);
  const goToDashboard = () => {
    //go to dashboard screen
    props.navigation.goBack();
  };
  const onPressTransfer = () => {
    props.navigation.navigate('TransferCurrencyScreen');

  };
  const onPressOk = () => {
    props.navigation.navigate('Root');
  };
  const data = props.route.params.transferCurrSuccess;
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
          <View style={{ padding: 20, marginEnd: 10, flex: 1 }}>
            <Text style={{ fontSize: 22, alignSelf: 'center', justifyContent: 'center', color: COLORS.dark1, fontWeight: 700 }}>Transfer Successful</Text>
            <View style={styles.mainBodyContainer}>


              <Input

                label={"Transferred From"}

                value={data.fromAcc}
                editable={false}

              />
              <Input

                label={"Transferred To"}

                value={data.toAcc}
                editable={false}

              />
              <Input

                label={"Amount Transfer"}

                value={data.amt}
                editable={false}

              />






            </View>
            <View style={{
              flexDirection: 'row',
              justifyContent: 'space-between'
            }}
            >
              <View style={{ width: '60%' }}>
                <Button title={"Transfer Currency"} onPress={() => { onPressTransfer() }} />
              </View>
              <View style={{ width: '30%' }}>
                <Button title={"OK"} onPress={() => { onPressOk() }} />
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

export default TransferCurrSuccessScreen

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
    marginTop: 50
  }
})