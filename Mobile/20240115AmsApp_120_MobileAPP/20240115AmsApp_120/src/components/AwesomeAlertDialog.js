import { StyleSheet, Text, View } from 'react-native'
import React, { useState } from 'react'
import AwesomeAlert from 'react-native-awesome-alerts';



/***
 * @CustomComponent used for OK alert dialog 
 * 
 * **** */



const AwesomeAlertDialog = ({ visible = false, onPress = () => { } }) => {


  return (

    <View style={styles.container}>
      <AwesomeAlert
        show={visible}
        showProgress={false}
        title="AwesomeAlert"
        message="I have a message for you!"
        closeOnTouchOutside={true}
        closeOnHardwareBackPress={false}
        // showCancelButton={true}
        showConfirmButton={true}
        //cancelText="No, cancel"
        confirmText="OK"
        confirmButtonColor="#DD6B55"
        /*  onCancelPressed={() => {
          
         }} */
        onConfirmPressed={onPress}
      />

    </View>
  )
}

export default AwesomeAlertDialog

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    justifyContent: 'center',
    backgroundColor: '#fff',
  },
  button: {
    margin: 10,
    paddingHorizontal: 10,
    paddingVertical: 7,
    borderRadius: 5,
    backgroundColor: "#AEDEF4",
  },
  text: {
    color: '#fff',
    fontSize: 15
  }
})