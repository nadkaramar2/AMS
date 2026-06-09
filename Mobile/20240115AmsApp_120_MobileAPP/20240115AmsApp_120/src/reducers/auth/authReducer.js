import AsyncStorage from '@react-native-async-storage/async-storage';
import {
    AUTH_LOADING,
    LOGIN,
    LOGOUT,
    AUTH_FAILURE,
} from './authAction';
import UserMessages from '../../messages/user';


const initialState = {
    user: {},
    notification: {},
    isLoading: false,
    error: false,
};

export const authReducer = (state = initialState, action) => {
    //set user  if token doesn't expire yet
    const userInformation = async () => {
        const getUser = await AsyncStorage.getItem('user');
        if (!getUser) {
            return initialState;
        }
        const parsedUser = await JSON.parse(getUser);
        return (initialState.user = parsedUser.data);
    };

    userInformation();

    switch (action.type) {
        case AUTH_LOADING: {
            return {
                ...state,
                isLoading: true,
                // error: false,
            };
        }
        case LOGIN:
            return {
                user: action.user,
                notification: UserMessages['user.login.success'],
                isLoading: false,
            };
        case AUTH_FAILURE:
            return {
                ...state,
                isLoading: false,
            };

        case LOGOUT:
            return {
                ...state,
                user: {},
                notification: UserMessages['user.logout.sucesss'],
                isLoading: false,
            };
        default:
            return state;
    }

};

