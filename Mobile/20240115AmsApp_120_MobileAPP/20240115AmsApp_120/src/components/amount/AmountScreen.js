import { StyleSheet, Text, TextInput, View } from 'react-native'
import React, { useState } from 'react'

const AmountScreen = () => {
  const [maxAmtLenVal, setMaxAmtLenVal] = useState(7);
  const [input, setInput] = useState('');

  const handleOnchange = (numberInput) => {



    let newValue = numberInput.replace(/[^0-9.]/g, '').replace(/(\..*?)\..*/g, '$1');
    newValue =
      newValue.indexOf('.') !== -1
        ? newValue.slice(0, newValue.indexOf('.') + 3)
        : newValue;

    if (newValue.indexOf('.') !== -1) {
      var len = newValue.length + 1;
      setMaxAmtLenVal(len);
    } else {
      setMaxAmtLenVal(7);
    }

    setInput(newValue);



  }
  return (
    <View>
      <Text>AmountScreen</Text>
      <TextInput
        style={styles.input}
        keyboardType="numeric"

        onChangeText={text => handleOnchange(text)}
        maxLength={maxAmtLenVal}
        value={input}

      />
    </View>
  )
}

export default AmountScreen

const styles = StyleSheet.create({
  input: {
    height: 40,
    margin: 12,
    borderWidth: 1,
    padding: 10
  }
})