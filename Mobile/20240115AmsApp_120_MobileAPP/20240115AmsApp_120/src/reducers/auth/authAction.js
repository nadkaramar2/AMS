import AsyncStorage from '@react-native-async-storage/async-storage';
import { timeoutPromise } from '../../utils/Tools';
import ApiConstants from '../../constants/ApiConstants';
import { Alert } from 'react-native';


export const AUTH_LOADING = 'AUTH_LOADING';
export const AUTH_FAILURE = 'AUTH_FAILURE';
export const LOGIN = 'LOGIN';
export const LOGOUT = 'LOGOUT';


// create data storage

const saveDataToStorage = (name, data) => {
    AsyncStorage.setItem(
        name,
        JSON.stringify({
            data,
        }),
    );
};

//Login
export const Login = (userId, password) => {
    return async (dispatch) => {
        dispatch({
            type: AUTH_LOADING,
        });

        try {
            const response = await timeoutPromise(
                ApiConstants.post('signIn', {
                    userId,
                    password
                }),
            );
            if (!response.ok) {
                const errorResData = await response.json();
                dispatch({
                    type: AUTH_FAILURE,
                });
                throw new Erorr(errorResData.err);
            }
            const resData = await response.json();
            saveDataToStorage('user', resData);
            // dispatch(setLogoutTimer(60 * 60 * 1000));
            dispatch({
                type: LOGIN,
                user: resData,
            });



        } catch (err) {
            throw err;
        }
    };
};


//Logout
export const Logout = () => {
    return (dispatch) => {
        clearLogoutTimer();//clear setTimeout when logout
        AsyncStorage.removeItem('user');
        dispatch({
            type: LOGOUT,
            user: {},
        });
    };
};

//Auto log out
let timer;
const clearLogoutTimer = () => {
    if (timer) {
        clearTimeout(timer);
    }
};

// setLogoutTimer()
const setLogoutTimer = (expirationTime) => {
    return (dispatch) => {
        timer = setTimeout(async () => {
            await dispatch(Logout());
            Alert.alert('Logout section expired');

        }, expirationTime);
    };

};

