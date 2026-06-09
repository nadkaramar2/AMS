import { StyleSheet, Text, View } from 'react-native'
import React from 'react'
import { SafeAreaView } from 'react-native'

const ResponsiveScreen3 = () => {
  const Header = () => {
    return (
      <View style={styles.header}>
        <Text>App Header</Text>
      </View>
    )
  };

  const Boxes = () => {
    return (
      <View style={styles.boxes}>
        <View style={styles.box1}>
          <View style={styles.inner}>
            <Text> box 1</Text>
         

          </View>

        </View>
        <View style={styles.box2}>
          <View style={styles.inner}>
           <Text>  box 2</Text>
          </View>
        </View>

      </View>
    )
  };

  return (
    <SafeAreaView style={styles.container}>
      <Header />
      <Boxes />


    </SafeAreaView>
  )
}

export default ResponsiveScreen3

const styles = StyleSheet.create({
  container: {
    flex: 1
  },
  header: {
    width: '100%',
    height: '10%',
    backgroundColor: 'silver',
    alignItems: 'center',
    justifyContent: 'center'
  },
  boxes: {
    width: '100%',
    height: '90%',
    backgroundColor: 'red',
    padding: 5
  },
  box1: {
    width: '100%',
    height: '90%',
    backgroundColor: 'white',
    padding: 5
  },
  inner: {
    flex: 1,
    backgroundColor: 'silver',
    alignItems: 'center',
    justifyContent: 'center'
  },
  box2: {
    width: '100%',
    height: '10%',
    backgroundColor: 'blue',
    padding: 5
  }


})