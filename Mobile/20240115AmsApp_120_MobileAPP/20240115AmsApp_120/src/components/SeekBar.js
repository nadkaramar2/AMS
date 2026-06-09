import { StyleSheet, Text, View } from 'react-native'
import React, { useState } from 'react'
import { Slider, NativeBaseProvider } from "native-base";
import COLORS from '../constants/colors';

const SeekBar = ({
  minSeekValue,
  maxSeekValue,
  onSeekChange = () => { },
  ...props
}) => {
  const [onChangeValue, setOnChangeValue] = useState(minSeekValue);
  return (
    <View style={styles.container}>
      <NativeBaseProvider>

        <Slider
          w="95%"
          defaultValue={parseInt(minSeekValue)}
          maxValue={parseInt(maxSeekValue)}
          step={10}
          colorScheme={COLORS.dark1}

          onChange={v => {
            setOnChangeValue(Math.floor(v));
            onSeekChange(String(Math.floor(v)));
          }}
          {...props}
        >

          <Slider.Track>
            <Slider.FilledTrack />
          </Slider.Track>
          <Slider.Thumb />
        </Slider>
      </NativeBaseProvider>
    </View>

  )
}

export default SeekBar

const styles = StyleSheet.create({
  container: {
    marginVertical: 20,

    width: "100%"
  }
})