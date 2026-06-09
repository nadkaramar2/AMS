import { StyleSheet, Text, View } from 'react-native'
import React, { useState } from 'react'
import { Dropdown } from 'react-native-element-dropdown';
import COLORS from '../constants/colors';


/***
 * @CustomComponent used for dropdown list
 * 
 * **** */
const DropDown = ({
  label,
  data,
  error,
  onFocus = () => { },
  ...props
}) => {
  const [isFocused, setIsFocused] = useState(false);


  return (
    <View style={{ marginBottom: 20 }}>
      <Text style={styles.label}>{label}</Text>
      <View style={[styles.inputContainer, {
        borderColor: error
          ? COLORS.red
          : isFocused
            ? COLORS.dark1
            : COLORS.light,
        alignItems: 'center',

      }]}>
        <Dropdown

          data={data}

          search

          onFocus={() => {
            onFocus();
            setIsFocused(true);
          }}
          onBlur={() => setIsFocused(false)}
          style={{ color: COLORS.dark1, flex: 1 }}
          {...props}
          placeholderStyle={{ color: COLORS.black2 }}
          selectedTextStyle={{ color: COLORS.dark1 }}
          itemTextStyle={{ color: COLORS.black2 }}


        />

      </View>

      {error && (
        <Text style={{ marginTop: 7, color: COLORS.red, fontSize: 12 }}>
          {error}
        </Text>
      )}

    </View>
  )
}

export default DropDown

const styles = StyleSheet.create({
  label: {
    color: COLORS.dark1,
    fontSize: 14,
    marginVertical: 5
  },
  inputContainer: {
    height: 55,
    backgroundColor: COLORS.light,
    flexDirection: 'row',
    borderWidth: 0.5,
    paddingHorizontal: 15,
    borderRadius: 15,
    elevation: 5
  }
})