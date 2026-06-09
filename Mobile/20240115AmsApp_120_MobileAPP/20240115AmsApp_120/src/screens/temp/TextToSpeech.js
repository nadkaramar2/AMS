import { StyleSheet, Text, View ,Platform, UIManager, findNodeHandle} from 'react-native'
import React, { useEffect } from 'react';
import Tts from 'react-native-tts';
import { AppUtil } from '../../utils/AppUtil';
var appUtil = new AppUtil();
const TextToSpeech = () => {
 
  useEffect(() => {
    appUtil.textToSpleech("Transaction successful");
   // convertToSpeech("Transaction successful");
  }, []);
  const convertToSpeech = (text) => {
    Tts.speak(text);
  };
  
  return (
    <View>
    
      <Text>TextToSpeech</Text>
    </View>
  )
}

export default TextToSpeech

const styles = StyleSheet.create({})