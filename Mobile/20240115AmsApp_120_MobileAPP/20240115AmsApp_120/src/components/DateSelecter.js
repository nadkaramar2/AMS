// import { StyleSheet, Text, Pressable, View, Image, TextInput } from 'react-native'
// import React, { useState } from 'react'
// import COLORS from '../constants/colors';
// import DatePicker, { getToday } from 'react-native-modern-datepicker';
// import Icon from 'react-native-vector-icons/MaterialCommunityIcons'


// const DateSelecter = ({
//   label,
//   date,
//   error,
//   minimumDate,
//   onFocus = () => { },
//   onPressSave = () => { },
//   onPressCancel = () => { },
//   ...props
// }) => {
 
//   const [isFocused, setIsFocused] = useState(false);
//   const [dateDialog, setDateDialog] = useState(false);
//   const [errorShow, setErrorShow] = useState(true);



//   const show = () => {
//     setDateDialog(true);
//     setErrorShow(false);


//   };
//   const hide = () => {
//     setDateDialog(false);
//     onPressCancel();

//   };
//   const save = () => {
//     setDateDialog(false);

//     onPressSave;
//   };

//   return (
//     <View style={{ marginBottom: 20 }}>

//       <Text style={styles.label}>{label}</Text>
//       <Pressable
//         style={[styles.inputContainer, {
//           borderColor: error
//             ? COLORS.red
//             : isFocused
//               ? COLORS.dark1
//               : COLORS.light,
//           alignItems: 'center',

//         }]}
//         onFocus={() => {
//           onFocus();
//           setIsFocused(true);
//         }}
//         onBlur={() => setIsFocused(false)}

//         onPress={show}
//       >

//         <Icon
//           name={"calendar-blank-outline"}
//           style={{ color: COLORS.dark1, fontSize: 22, marginRight: 10 }}
//         />
//         <Text style={styles.label}>
//           {date}
//         </Text>
//       </Pressable>
//       {
//         dateDialog && (
//           <View >


//             <DatePicker

//               mode="calendar"
              
              
             
//               minimumDate={minimumDate}
//               maximumDate={getToday()}
//               onFocus={() => {
//                 onFocus();
//                 setIsFocused(true);
//               }}
//               onBlur={() => setIsFocused(false)}
//               style={{ color: COLORS.dark1, flex: 1 }}
//               {...props}
//               options={{
//                 mainColor: COLORS.dark1,
//               }}
              

//             />


//             <View style={{
//               flexDirection: 'row', justifyContent: 'space-between',
//               backgroundColor: COLORS.white, paddingHorizontal: 30, paddingVertical: 10
//             }}
//             >
//               <Text
//                 style={styles.buttonText}
//                 onPress={hide}
//               >Cancel</Text>
//               <Text
//                 style={styles.buttonText}
//                 onPress={save}
//               > Save</Text>

//             </View>







//           </View>
//         )
//       }







//       {errorShow && (
//         <Text style={{ marginTop: 7, color: COLORS.red, fontSize: 12 }}>
//           {error}
//         </Text>
//       )}

//     </View>
//   )
// }

// export default DateSelecter

// const styles = StyleSheet.create({
//   label: {
//     color: COLORS.dark1,
//     fontSize: 14,
//     marginVertical: 5
//   },
//   inputContainer: {
//     height: 55,
//     backgroundColor: COLORS.light,
//     flexDirection: 'row',
//     borderWidth: 0.5,
//     paddingHorizontal: 15,
//     borderRadius: 15,
//     elevation: 5
//   },

//   buttonText: {
//     fontSize: 18,
//     color: COLORS.dark1,
//     fontWeight: 700
//   },
// })



import React, {useState} from 'react';
import {
  SafeAreaView,
  Platform,
  StyleSheet,
  Text,
  Pressable,
  View,
} from 'react-native';
import DateTimePicker from '@react-native-community/datetimepicker';
import COLORS from '../constants/colors';
import Button from './Button';
import moment from 'moment';
const DateSelecter = ({
    label,
    error,
    minimumDate,
    date,
    onFocus = () => {},

    onSelectedChange=(date) =>{},
      ...props
}) => {
  const [datep, setDate] = useState(new Date());
  const [showPicker, setShowPicker] = useState(false);
  const [selectedDate, setSelectedDate] = useState('Select Date');
  const [errorShow, setErrorShow] = useState(true);
  const [isFocused, setIsFocused] = useState(false);
  const [errorBoader, setErrorBoader] = useState(error);
 
 


 

  const showDatePicker = () => {
    setShowPicker(true);
  };

  const handleDateChange = (event, selectedDate) => {

    setShowPicker(Platform.OS === 'ios');
   
    if (selectedDate) {
      setDate(selectedDate);
      setSelectedDate(selectedDate.toLocaleDateString());
      
      onSelectedChange(moment(event.nativeEvent.timestamp).format('YYYY/MM/DD'));
    }
  };

  const show = () => {
    //setDateDialog(true);
    showDatePicker();
    setErrorShow(false);
   
  };
  const theme = {
    calendarBackground: '#f5f5f5',
    textSectionTitleColor: '#000',
    selectedDayBackgroundColor: '#ff0000',
    selectedDayTextColor: '#fff',
    todayTextColor: '#00ff00',
    dayTextColor: '#000',
    textDisabledColor: '#999',
    dotColor: '#00f',
    selectedDotColor: '#000',
    arrowColor: '#000',
    monthTextColor: '#000',
    indicatorColor: '#000',
    textDayFontFamily: 'monospace',
    textMonthFontFamily: 'monospace',
    textDayHeaderFontFamily: 'monospace',
    textDayFontWeight: '300',
    textMonthFontWeight: 'bold',
    textDayHeaderFontWeight: '300',
    textDayFontSize: 16,
    textMonthFontSize: 16,
    textDayHeaderFontSize: 16,
  };
  return (
    <View style={{marginBottom: 20}}>
      <Text style={styles.label}>{label}</Text>
      <Pressable
        style={[
          styles.inputContainer,
          {
            borderColor: error
              ? COLORS.red
              : isFocused
              ? COLORS.dark1
              : COLORS.light,
            alignItems: 'center',
          },
        ]}
        onFocus={() => {
          onFocus();
          setIsFocused(true);
        }}
        onBlur={() => setIsFocused(false)}
        onPress={show}>
        <Text style={styles.label}>{ moment(date, "YYYY/MM/DD", true).format("YYYY/MM/DD") === date?moment(date, "YYYY/MM/DD").format("DD/MM/YYYY"):date}</Text>
      </Pressable>

      {showPicker && (
        <DateTimePicker
          value={datep}
          mode="date"
          display="calendar"
          onChange={handleDateChange}
          
        
          minimumDate={minimumDate?moment(minimumDate, "YYYY/MM/DD").toDate():null}  
          maximumDate={new Date()} // Set maximum date to today
          theme={theme} // Apply custom theme
        
          
          onFocus={() => {
            onFocus();
            setIsFocused(true);
          }}
          onBlur={() => setIsFocused(false)}
          {...props}
          
       //   themeVariant="light" // Add this line to use the custom theme
       //   theme="AppTheme" // Add this line to use the custom theme
         
        />
      )}
      {errorShow && (
        <Text style={{marginTop: 7, color: COLORS.red, fontSize: 12}}>
          {error}
        </Text>
      )}
    </View>
  );
};

export default DateSelecter;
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
  },

  buttonText: {
    fontSize: 18,
    color: COLORS.dark1,
    fontWeight: 700
  },
});
