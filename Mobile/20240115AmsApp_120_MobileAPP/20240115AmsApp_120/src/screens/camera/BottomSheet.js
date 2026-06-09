import { StyleSheet, Text, View, Dimensions, Animated, PermissionsAndroid, Image } from 'react-native'
import React, { useState } from 'react'
import COLORS from '../../constants/colors';
import Button from '../../components/Button';
import ImagePicker from 'react-native-image-crop-picker';
import { launchImageLibrary } from 'react-native-image-picker';
import { StyleUtils } from '../../utils/StyleUtils';

const { width, height } = Dimensions.get('window');



var toValue = height;
const BottomSheet = ({
  lable,
  userPhotoStatus,
  onPress = () => { },
  ...props }) => {
  const photo = userPhotoStatus;
  const [uri, setUri] = React.useState(props.source?.uri || undefined);
  const [bounceValue, setBounceValue] = useState(new Animated.Value(toValue));
  const [fileData, setFileData] = useState('');

  const openSubView = () => {
    toValue = 0;
    setBounceValue(new Animated.Value(toValue));
    Animated.spring(
      bounceValue,
      {
        toValue: toValue,
        velocity: 3,
        tension: 2,
        friction: 8,
        useNativeDriver: true,
      }
    ).start();


  };
  const closeSubView = () => {

    toValue = height;
    setBounceValue(new Animated.Value(toValue));
    Animated.spring(
      bounceValue,
      {
        toValue: toValue,
        velocity: 3,
        tension: 2,
        friction: 8,
        useNativeDriver: true,
      }
    ).start();



  };


  const requestCameraPermission = async (takePhotoFrom) => {
    closeSubView();
    try {
      const granted = await PermissionsAndroid.request(
        PermissionsAndroid.PERMISSIONS.CAMERA,
        {
          title: 'Cool Photo App Camera Permission',
          message:
            'Cool Photo App needs access to your camera ' +
            'so you can take awesome pictures.',
          buttonNeutral: 'Ask Me Later',
          buttonNegative: 'Cancel',
          buttonPositive: 'OK',
        },
      );
      if (granted === PermissionsAndroid.RESULTS.GRANTED) {
        console.log('You can use the camera');
        if (takePhotoFrom === "camera") {
          fromCamera();
        } else if (takePhotoFrom === "gallery") {
          fromGallery();
        }


      } else {
        console.log('Camera permission denied');
      }
    } catch (err) {
      console.warn(err);
    }
  };


  const fromCamera = () => {
    //camera
    ImagePicker.openCamera({
      width: 300,
      height: 400,
      cropping: true,
      // includeBase64:true,
      freeStyleCropEnabled: true,
      compressImageQuality: 0.2,
    }).then(image => {
      // console.log(image);
      // console.log(image.mime);
      // console.log(image.filename);
      let obj = {
        uri: image.path,
        name: "photo.jpg",
        type: image.mime,
        size: image.size,

      };
      setFileData(JSON.stringify(obj));
      setUri(image.path);
      props.onChange?.(image);
    }).catch(err => {
      console.log(err);
    });

  };


  const selectFromGallery = () => {
    closeSubView();
    //gallery
    /* ImagePicker.openPicker({
        width: 300,
        height: 400,
        cropping: true,
        includeBase64:true
      }).then(image => {
        console.log(image);
      }).catch(err=>{ 
        console.log(err);
    });   */
    const options = {
      title: 'Select Image',
      //includeBase64:true,
      //compressImageQuality: 0.2,
      storageOptions: {
        skipBackup: true,
        path: 'images',

      },
    };
    launchImageLibrary(options, (response) => {
      console.log('Response = ', response);

      if (response.didCancel) {
        console.log('User cancelled image picker');
      } else if (response.error) {
        console.log('ImagePicker Error: ', response.error);
      } else if (response.customButton) {
        console.log('User tapped custom button: ', response.customButton);
      } else {
        let source = response.assets[0].uri;
        //const source = { uri: response.uri };
        // let source = { uri: 'data:image/jpeg;base64,' + response.data };
        // console.log(response);
        let obj = {
          uri: response.assets[0].uri,
          name: response.assets[0].fileName,
          type: response.assets[0].type,
          size: response.assets[0].fileSize,

        };
        setFileData(JSON.stringify(obj));
        setUri(source);
        props.onChange?.(response.uri);
      }
    });



  };

  return (
    <View style={styles.container}>
      <Image
        {...props}
        source={uri ? { uri } : photo ? require('AmsApp/src/assets/icons/user_photo.png') : require('AmsApp/src/assets/icons/user_proof.png')}
        // source={userphto?require('AmsApp/src/assets/icons/user_photo.png'):require('AmsApp/src/assets/icons/user_proof.png')}
        style={{ marginTop: 20, height: 200, width: 200, alignSelf: 'center', justifyContent: 'center' }}
      />
      <Button title={uri ? "Upload" : lable} onPress={() => { uri ? onPress(fileData) : openSubView() }} />
      <Animated.View
        style={[styles.subView,
        { transform: [{ translateY: bounceValue }] }]}
      >
        <Text
          style=
          {
            {
              marginTop: 10, fontSize: 22,
              alignSelf: 'center', justifyContent: 'center',

            }
          }
        >Take Photo From</Text>
        <View style={{ marginHorizontal: 20 }}>
          <Button title={"Camera"} onPress={() => { requestCameraPermission("camera") }} />
          <Button title={"Gallery"} onPress={() => { selectFromGallery("gallery") }} />
          <Button title={"Cancel"} onPress={() => { closeSubView() }} />

        </View>



      </Animated.View>
    </View>
  )
}

export default BottomSheet

const styles = StyleSheet.create({
  container: {
    flex: 1,
    // justifyContent: 'center',
    //alignItems: 'center',
    // backgroundColor: '#F5FCFF',
    paddingHorizontal: 20
  },
  subView: {
    position: "absolute",
    bottom: 0,
    left: 0,
    right: 0,
    borderTopRightRadius: 25,
    borderTopLeftRadius: 25,
    backgroundColor: COLORS.black2,
    height: '50%'
  }
})