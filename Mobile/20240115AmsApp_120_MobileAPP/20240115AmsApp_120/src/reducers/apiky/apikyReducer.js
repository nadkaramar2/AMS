import AsyncStorage from '@react-native-async-storage/async-storage';
import {
    AUTH_LOADING,
    API_KY,
    AUTH_FAILURE,
} from './apikyAction';

const initialState = {
    keyData: {},

    isLoading: false,
    error: false,
};

export const ApikyReducer = (state = initialState, action) => {

    switch (action.type) {
        case AUTH_LOADING: {
            return {
                ...state,
                isLoading: true,
                // error: false,
            };
        }
        case API_KY:
            return {
                keyData: action.keyData,

                isLoading: false,
            };
        case AUTH_FAILURE:
            return {
                ...state,
                isLoading: false,
            };


    }
    return state;

};