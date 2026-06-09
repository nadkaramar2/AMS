import { StyleSheet, Text, View, Alert, SafeAreaView } from 'react-native'
import React from 'react'

const UpdateCreditLimit = ({ navigation }) => {
  const goToDashboard = () => {
    //go to login screen
    navigation.goBack();
  };
  return (
    <SafeAreaView>
      {
        Alert.alert('Alert', 'Coming Soon', [

          { text: 'OK', onPress: () => goToDashboard() },
        ])
      }

    </SafeAreaView>

  )
}

export default UpdateCreditLimit

const styles = StyleSheet.create({})