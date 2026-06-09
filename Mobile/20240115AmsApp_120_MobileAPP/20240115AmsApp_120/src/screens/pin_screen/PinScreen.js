import {
  StyleSheet, Text, View, Dimensions, SafeAreaView, BackHandler,
  ScrollView, ImageBackground
} from 'react-native'
import React, { useState, useEffect } from 'react'
import Otp from '../../components/Otp'
import Topbar from 'AmsApp/src/components/Topbar';
import CustomAlertDialog from '../../components/CustomAlertDialog';
import { StyleUtils } from '../../utils/StyleUtils';

const { width, height } = Dimensions.get('window');
const PinScreen = () => {
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);
  const [pin, setPin] = useState({
    passCode: ['', '', '', '']
  });
  const [isShow, setIsShow] = useState(false);
  const [isDisbleButton, setIsDisbleButton] = useState(true);
  const _onChange = (num, input) => {
    setPin(prevState => ({ ...prevState, [input]: num }));
    if (pin.passCode[0] && pin.passCode[1] && pin.passCode[2] && pin.passCode[3]) {
      setIsDisbleButton(false);
    } else {
      setIsDisbleButton(true);
    }
  };


  const _onPressSave = () => {
    console.log(pin.passCode);
    console.log(pin.passCode[0]);
    console.log(pin.passCode[1]);
    console.log(pin.passCode[2]);
    console.log(pin.passCode[3]);
    setIsShow(true);

  };
  const okDialog = () => {
    setIsShow(false);
    clear();
  };
  const clear = () => {
    setPin(prevState => ({ ...prevState, ['passCode']: ['', '', '', '', '', ''] }));
    setIsDisbleButton(true);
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
          <Topbar />
        </View>
        <View style={StyleUtils.middleContainer}>
          <View style={{ padding: 20 }}>



            <Otp
              label={"Enter your pin"}
              NoOfPin={pin.passCode}
              onChange={pin => _onChange(pin, 'passCode')}
              onPressSave={() => _onPressSave()}
              isDisbleOnPressSave={isDisbleButton}

            />
            {isShow && (
              <CustomAlertDialog
                showDialog={isShow}
                title={"Alert"}
                message={"Pin is:\t" + pin.passCode}
                showConfirmButton={true}
                confirmText={"Ok"}
                onConfirmPressed={() => okDialog()}

              />


            )}

          </View>
        </View>
        <View style={[styles.h, { marginTop: 0 }]}></View>
        <View style={styles.h}></View>

      </View>

    </SafeAreaView>

  )
}

export default PinScreen

const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})