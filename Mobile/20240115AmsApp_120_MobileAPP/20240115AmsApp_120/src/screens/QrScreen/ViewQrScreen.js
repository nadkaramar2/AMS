import {
  StyleSheet, Text, View, Dimensions,
  Image, BackHandler, Pressable, TouchableOpacity
} from 'react-native'
import React, { useEffect, useState } from 'react'
import COLORS from '../../constants/colors';
import imageName from '../../assets/images/dummy-qr.png';
import { StorageUtils } from '../../utils/StorageUtils';
import { useIsFocused } from '@react-navigation/native';




const { width, height } = Dimensions.get('window');
var storageUtil = new StorageUtils();

const ViewQrScreen = ({ navigation }) => {
  const [custData, setCustData] = useState({
    accNo: '',
    name: '',
    id: '',
    qr: ''
  });
  // useEffect(() => {
  //   async function getInitialData(){



  //    setCustData({
  //     id:await storageUtil.getUserCustIdDetails(),
  //     name:await storageUtil.getUserDetail(),
  //     accNo:await storageUtil.getAccountNumber(),
  //     qr:await storageUtil.getAccountUserQr()
  //    });

  //   }
  //   getInitialData();


  //  }, []);
  const isFocused = useIsFocused();

  useEffect(() => {

    if (isFocused) {
      getInitialData();

    }

  }, [isFocused]);
  const getInitialData = async () => {
    setCustData({
      id: await storageUtil.getUserCustIdDetails(),
      name: await storageUtil.getUserDetail(),
      accNo: await storageUtil.getAccountNumber(),
      qr: await storageUtil.getAccountUserQr()
    });
  };
  useEffect(() => {
    const backHandler = BackHandler.addEventListener('hardwareBackPress', () => true)
    return () => backHandler.remove()
  }, []);

  const goToDashboard = () => {
    //go to screen
    navigation.goBack();
  };

  return (
    <Pressable onPress={goToDashboard}>
      <View style={[styles.container, { height, width }]}>
        <View style={{
          backgroundColor: COLORS.white, height: '10%', width: '50%',
          borderTopLeftRadius: 15, borderTopRightRadius: 15, justifyContent: 'center',
          alignSelf: 'center'
        }}
        >
          <Image
            source={require('AmsApp/src/assets/images/app_logo.png')}
            style={[styles.sideMenuProfileIcon, { backgroundColor: COLORS.white, height: "70%", width: "70%", alignSelf: 'center' }]}
          />

        </View>
        <View style={styles.dialogContainer}>
          <View >
            <View style={{ flexDirection: 'row' }}>
              <Text style={{ fontSize: 12 }}>Cust Id: </Text>
              <Text style={styles.textStyle}>{custData.id}</Text>

            </View>
            <View style={{ flexDirection: 'row', width: "100%" }}>
              <Text style={{ fontSize: 12 }}>Account No.:</Text>
              <Text style={styles.textStyle}>{custData.accNo}</Text>

            </View>
            <View style={{ flexDirection: 'row', width: "80%" }}>
              <Text style={{ fontSize: 12, }}>Cust Name:</Text>
              <Text style={styles.textStyle}>{custData.name}</Text>

            </View>



          </View>
          <View style={styles.imgContainer}>
            {/* <View  style={styles.qrImg}>
                    <Image source={imageName} resizeMode='stretch' style={{width:200,height:200,position:"relative"}}/>
                  
                  </View> */}
            {
              custData.qr !== '' && (

                <Image source={{ uri: custData.qr }}
                  // resizeMode='stretch' 
                  style={{ width: '100%', height: '100%', position: "relative" }} />
              )
            }
            {/* <Image source={{uri:"http://103.11.153.212:8485/AccountManagementAPI/image/qrcode/download/1100000042_qrImg.png"}} 
                      // resizeMode='stretch' 
                       style={{width:'100%',height:'100%',position:"relative"}}/>
                     */}


          </View>
          <Pressable style={{ alignSelf: 'center', justifyContent: 'center' }} onPress={() => { goToDashboard() }} >
            <Text style={{ fontSize: 18, color: COLORS.dark1 }}>
              Close
            </Text>
          </Pressable>




        </View>


      </View>

    </Pressable>

  )
}

export default ViewQrScreen

const styles = StyleSheet.create({
  container: {
    position: 'absolute',
    zIndex: 10,
    backgroundColor: COLORS.black2,
    justifyContent: 'center'
  },

  dialogContainer: {
    height: "60%",

    backgroundColor: COLORS.white,
    marginHorizontal: 40,
    borderRadius: 5,
    // flexDirection:'row',
    // alignItems:'center',
    padding: 20
  },
  imgContainer: {
    flex: 1,
    marginTop: 20,
    //backgroundColor:COLORS.dark1,
    justifyContent: 'center',
    alignItems: 'center',
    borderRadius: 15
  },
  qrImg: {
    height: 200, width: 200,

    backgroundColor: COLORS.white

  },
  textStyle: {
    fontSize: 12,
    color: COLORS.dark1,
    fontWeight: 700
  }
})