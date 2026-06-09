import Axios from 'react-native-axios'
export default Axios.create({
  // baseURL:"http://103.11.153.212:8485/AccountManagementAPI/", //old android
    baseURL: "http://103.11.153.212:8285/AccountManagementAPI/", //new  react
   //  baseURL: "http://103.11.153.212:8185/AccountManagementAPI/", //new  react sunny say change port no 2023-10-07


  // baseURL: "https://amspoc.montra.org/AccountManagementAPI/NGN/", //nigeria

});