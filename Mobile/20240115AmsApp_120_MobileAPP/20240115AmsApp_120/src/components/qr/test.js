import { StyleSheet, Text, View } from 'react-native'
import React, { useState } from 'react'
import QrScreen from './QrScreen'

const test = () => {
  const [isSchowQrScreen, setIsSchowQrScreen] = useState(false);
  const fetch = (data) => {
    if (data.length !== 0) {
      console.log(data);
      setIsSchowQrScreen(false);
    }
  };

  return (
    <View>
      {
        isSchowQrScreen && (
          <QrScreen
            data={data => fetch(data)}
          />

        )
      }


    </View>



  )
}

export default test

const styles = StyleSheet.create({})