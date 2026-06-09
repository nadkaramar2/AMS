import { StyleSheet, Text, View, Dimensions, ImageBackground, Image } from 'react-native'
import React from 'react'
import COLORS from '../constants/colors';
import STRING from '../constants/string';
import { StyleUtils } from '../utils/StyleUtils';

const { width, height } = Dimensions.get('window');
const SplashScreen = () => {
  return (
    <View >
      <ImageBackground source={require('../assets/images/brbg.png')}
        resizeMode='stretch' style={styles.imageBackground} />
      <View style={styles.container}>

        <Image source={require('../assets/images/app_logo.png')} style={{ width: 200, height: 130, position: "relative" }} />
        <Text style={[styles.text, { fontSize: 18 }]}>{STRING.app_version}</Text>
        <Text style={styles.text}>Customer App</Text>
      </View>
      <View style={styles.bottomContainer} >
        <Text style={styles.text}>Powered By</Text>
        <Text style={styles.text}>Sequro Technologies Pvt Ltd </Text>
      </View>

    </View>
  )
}

export default SplashScreen

const styles = StyleSheet.create({
  container: {

    alignItems: 'center',
    justifyContent: 'center',
    height: height - 120

  },
  imageBackground: {
    position: 'absolute',
    width: width,
    height: height

  },
  bottomContainer: {
    alignItems: 'center',
    justifyContent: 'center'


  },
  text: {
    color: COLORS.dark1,
    fontWeight: '500'
  }

})