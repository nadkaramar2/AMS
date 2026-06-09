import { StyleSheet, Text, View, Dimensions, SafeAreaView, ScrollView, ImageBackground } from 'react-native'
import React, { Component } from 'react'
import Topbar from './Topbar';
const { width, height } = Dimensions.get('window');

export default class ScreenDisign extends Component {
  render() {
    return (
      <SafeAreaView>
        <ImageBackground
          source={require('../assets/images/brv.png')}
          style={{ position: 'absolute', height: height, width: width, marginBottom: -10, marginStart: 10 }}
        />
        <View style={{ backgroundColor: 'rgba(248,175,166,0.1)', height: height, width: width }}>
          <View style={{ height: 40, justifyContent: 'center', alignItems: 'center' }}
          >
            <Topbar />
          </View>
          <View style={{ backgroundColor: 'rgba(248,175,166,0)', height: height - 80, flexDirection: 'column' }}>
            <View style={{ padding: 20 }}>

              <Text>Login Here</Text>
            </View>
          </View>
          <View style={[styles.h, { marginTop: 2 }]}></View>
          <View style={styles.h}></View>

        </View>

      </SafeAreaView>
    )
  }
}
const styles = StyleSheet.create({
  h: {
    borderColor: 'rgba(0,0,95,1)',
    borderWidth: 0.3,
    borderStyle: 'solid',
    width: width,
    marginTop: 5

  }
})