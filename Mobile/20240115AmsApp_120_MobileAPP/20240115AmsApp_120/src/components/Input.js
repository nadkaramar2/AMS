import { StyleSheet, Text, View, TextInput } from 'react-native'
import React, { useState } from 'react'
import COLORS from '../constants/colors'
import Icon from 'react-native-vector-icons/MaterialCommunityIcons'



/***
 * @CustomComponent used for input 
 * 
 * **** */


const Input = ({
  label,
  iconName,
  error,
  password,
  maxLength,
  onFocus = () => { },
  ...props }
) => {
  const [hidePassword, setHidePassword] = useState(password);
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
        <Icon
          name={iconName}
          style={{ color: COLORS.dark1, fontSize: 22, marginRight: 10 }}
        />
        <TextInput
          autoCorrect={false}
          onFocus={() => {
            onFocus();
            setIsFocused(true);
          }}
          onBlur={() => setIsFocused(false)}
          secureTextEntry={hidePassword}
          style={{ color: COLORS.dark1, flex: 1 }}
          {...props}
          maxLength={maxLength}
          placeholderTextColor={COLORS.black2}
        />
        {password && (
          <Icon
            onPress={() => setHidePassword(!hidePassword)}
            name={hidePassword ? 'eye-outline' : 'eye-off-outline'}
            style={{ color: COLORS.dark1, fontSize: 22 }}
          />
        )}

      </View>
      {error && (
        <Text style={{ marginTop: 7, color: COLORS.red, fontSize: 12 }}>
          {error}
        </Text>
      )}

    </View>
  )
}

export default Input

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