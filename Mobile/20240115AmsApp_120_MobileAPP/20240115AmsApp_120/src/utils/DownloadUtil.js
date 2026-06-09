import { Alert } from "react-native";
import ApiConstants from "../constants/ApiConstants";
import { StorageUtils } from "./StorageUtils";
import { useNavigation } from '@react-navigation/native';
import STRING from "../constants/string";

var storageUtils = new StorageUtils();


export class DownloadUtil {

  ///request  post method  with token
  async requestForPostMethod(path, payload, salt) {
    var token = await storageUtils.getToken();


    return ApiConstants.post(path, {
      "salt": salt,
      "payload": payload
    }, {
      headers: {

        Authorization: token,
        'apikey': STRING.API_KEY
      }

    },

    ).then(res => res);

  }
  // async requestForPostMethod(path,payload){
  //   var token=await storageUtils.getToken();


  //  return ApiConstants.post(path,{

  //       payload:payload
  //   },{
  //       headers: { 

  //           Authorization: token 
  //       }

  //   }).then(  res=>res.data);

  // }  


  ///request  Get method  with token
  async requestForGetMethod(path) {
    var token = await storageUtils.getToken();
    //console.log(token);

    return ApiConstants.get(path, {
      headers: {

        Authorization: token,
        'apikey': STRING.API_KEY

      }

    }).then(res => res);

  }

  ///request  post method  with token for upload

  async requestForPostMethodUpload(path, formData) {

    var token = await storageUtils.getToken();



    let config = {
      headers: {

        'Content-Type': 'multipart/form-data',
        'Authorization': token,
        'apikey': STRING.API_KEY

      }
    }

    return ApiConstants.post(path, formData, config)
      .then(res => res);

  };

}