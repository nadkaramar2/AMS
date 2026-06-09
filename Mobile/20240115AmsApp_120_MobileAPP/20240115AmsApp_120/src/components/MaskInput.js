import { StyleSheet, Text, View } from 'react-native'
import React, { useState } from 'react'
import MaskInput, { Masks } from 'react-native-mask-input';
import COLORS from '../constants/colors';
const InputMask = ({ lable, error, onFocus = () => { }, ...props }) => {
    const [isFocused, setIsFocused] = useState(false);

    return (
        <View style={{ marginBottom: 20 }}>


            <Text style={styles.label}>{lable}</Text>
            <View style={[styles.inputContainer, {
                borderColor: error
                    ? COLORS.red
                    : isFocused
                        ? COLORS.dark1
                        : COLORS.light,
                alignItems: 'center',

            }]}>
                <MaskInput

                    mask={Masks.DATE_YYYYMMDD}
                    {...props}
                    onFocus={() => {
                        onFocus();
                        setIsFocused(true);
                    }}
                    onBlur={() => setIsFocused(false)}

                    style={{ color: COLORS.dark1, flex: 1 }}

                /></View>
            {error && (
                <Text style={{ marginTop: 7, color: COLORS.red, fontSize: 12 }}>
                    {error}
                </Text>
            )}

        </View>
    )
}

export default InputMask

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

/***
 * 
 * example
 *  <InputMask
                  lable={'DOB* YYYY/MM/DD'}
                  value={selectDate}
                  onChangeText={ setSelectDate}
                  onFocus={() => handleError(null, 'selectDate')}
                  error={errors.selectDate}
                  placeholder="Enter DOB as YYYY/MM/DD"
                 keyboardType='numeric'
                />
 * 
 * 
 * 
 * **** */