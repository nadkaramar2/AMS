
import 'react-native-gesture-handler';
import { GestureHandlerRootView } from 'react-native-gesture-handler';
import { StyleSheet } from 'react-native'
import React from 'react'
import AppNavigation from './src/navigations/AppNavigation';

//Redux
import { Provider } from 'react-redux';
import store from './src/reducers/Store';


const App = () => {


  

  return (
    <Provider  store={store}>
        <AppNavigation/>
        {/* <GestureHandlerRootView>
          <AppNavigation/>

       </GestureHandlerRootView> */}

    </Provider>
  
  )
}

export default App

const styles = StyleSheet.create({
  
})