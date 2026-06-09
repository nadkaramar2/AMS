import { StyleSheet, Text, View, PermissionsAndroid } from 'react-native'
import React from 'react'
import ImagePicker from 'react-native-image-crop-picker';
import Button from '../../components/Button';
import { launchImageLibrary } from 'react-native-image-picker';
import { StyleUtils } from '../../utils/StyleUtils';


const ImageCropper = () => {
  const requestCameraPermission = async () => {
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
        fromCamera();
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
      includeBase64: true
    }).then(image => {
      console.log(image);
    }).catch(err => {
      console.log(err);
    });
  };
  const checkPermission = async () => {

    try {

      let permissions = [

        PermissionsAndroid.PERMISSIONS.WRITE_EXTERNAL_STORAGE,
        PermissionsAndroid.PERMISSIONS.CAMERA,
      ]

      let status = await PermissionsAndroid.requestMultiple(permissions)

      if (status = PermissionsAndroid.RESULTS.GRANTED) {
        // granted
        fromGallery();
      } else {
        console.log("not permission ");
      }
    } catch (err) {
      console.warn(err);
    }
  };
  const requestPermission = async () => {
    try {
      console.log('asking for permission')
      const granted = await PermissionsAndroid.requestMultiple(
        [PermissionsAndroid.PERMISSIONS.CAMERA,
        PermissionsAndroid.PERMISSIONS.WRITE_EXTERNAL_STORAGE]
      )
      if (granted['android.permission.CAMERA'] && granted['android.permission.WRITE_EXTERNAL_STORAGE']) {
        console.log("You can use the camera");
        fromGallery();
      } else {
        console.log("Camera permission denied");
      }
    } catch (error) {
      console.log('permission error', error)
    }
  }

  const selectFromGallery = () => {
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
        const source = { uri: response.uri };
      }
    });



  };
  return (
    <View>
      <Button title={"Gallery"} onPress={selectFromGallery} />
      <Button title={"Camera"} onPress={requestCameraPermission} />
    </View>
  )
}

export default ImageCropper

const styles = StyleSheet.create({})