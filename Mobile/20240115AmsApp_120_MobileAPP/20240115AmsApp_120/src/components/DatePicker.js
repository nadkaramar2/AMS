import { StyleSheet, Text, View, SafeAreaView, Pressable } from 'react-native'
import React from 'react'
import { DatePickerModal } from 'react-native-paper-dates'
import { SafeAreaProvider } from 'react-native-safe-area-context'
import { Button } from 'react-native-paper';
import COLORS from '../constants/colors';

const DatePicker = ({
  label,
  date,
  error,
  minimumDate,
  onFocus = () => { },
  onPressSave = () => { },
  onPressCancel = () => { },
  ...props }) => {
  const [open, setOpen] = React.useState(false);
  const [isFocused, setIsFocused] = React.useState(false);

  const onDismissSingle = React.useCallback(() => {
    setOpen(false);
  }, [setOpen]);
  const onConfirmSingle = React.useCallback(
    (params) => {
      setOpen(false);

      console.log(params.date);
    },
    [setOpen]
  );
  return (
    <SafeAreaProvider>
      <View>
        <Text style={styles.label}>{label}</Text>
        <Pressable style={[styles.inputContainer, {
          borderColor: error
            ? COLORS.red
            : isFocused
              ? COLORS.dark1
              : COLORS.light,
          alignItems: 'center',

        }]}
          onPress={() => setOpen(true)}
          onFocus={() => {
            onFocus();
            setIsFocused(true);
          }}
          onBlur={() => setIsFocused(false)}
        >

          {/* <Button onPress={() => setOpen(true)} uppercase={false} mode="outlined">
          Pick single date
        </Button> */}
          <DatePickerModal

            mode='single'
            visible={open}
            onDismiss={onDismissSingle}
            date={date}
            onConfirm={onConfirmSingle}
          


          />

        </Pressable>
        {error && (
          <Text style={{ marginTop: 7, color: COLORS.red, fontSize: 12 }}>
            {error}
          </Text>
        )}


      </View>





    </SafeAreaProvider>



  )
}

export default DatePicker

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