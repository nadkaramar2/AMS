import AsyncStorage from '@react-native-async-storage/async-storage';
import { timeoutPromise } from '../../utils/Tools';
import ApiConstants from '../../constants/ApiConstants';
import { Alert } from 'react-native';
import ApiMessages from '../../messages/ApiMessages';


export const AUTH_LOADING = 'AUTH_LOADING';
export const AUTH_FAILURE = 'AUTH_FAILURE';
export const API_KY = 'API_KY';

//save Api ky Data
const saveDataToStorage = (name, data) => {
    AsyncStorage.setItem(
        name,
        JSON.stringify({
            data,
        }),
    );
};

//apiky
export const Apiky = (deviceId, countryName) => {

    return async (dispatch) => {

        dispatch({
            type: AUTH_LOADING,
        });

        try {
            const response = await timeoutPromise(
                ApiConstants.post('apiky', {
                    device_Id: deviceId,
                    countryName: countryName
                }),
            );
            //console.log(response);
            if (response.status === 200) {
                let code = response.data.response.code

                if (ApiMessages.SUCCESS_CODE === code) {
                    const resData = {
                        iv: response.data.iv,
                        pharse: response.data.pharse,
                        token: response.data.token,

                    };
                    //console.log(resData);

                    saveDataToStorage('apiky', resData);
                    dispatch({
                        type: API_KY,
                        keyData: resData,
                    });
                } else {
                    alert(code);
                    dispatch({
                        type: AUTH_FAILURE,
                    });
                }


                // dispatch(setLogoutTimer(60 * 60 * 1000));


            } else {

                dispatch({
                    type: AUTH_FAILURE,
                });
                alert(response);
                console.log(response);
            }





        } catch (err) {
            throw err;
        }
    };
};


