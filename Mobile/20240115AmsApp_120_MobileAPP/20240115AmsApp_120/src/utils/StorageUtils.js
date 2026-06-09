import AsyncStorage from "@react-native-async-storage/async-storage";


export const IV_KEY = 'iv';
export const PHARSE_KEY = 'pharse';
export const TOKEN_KEY = 'token';
export const APP_NAME = "PLIANLCIATR";
export const USER_DETAILS = "user_details";
export const USER_MOBILE_NO = "user_mobile_number";
export const ACCOUNT_NUMBER = "account_number";
export const ACCOUNT_TYPE = "account_type";
export const ACCOUNT_CATEGORY_TYPE = "account_category_type";
export const ACCOUNT_USER_QR = "account_user_qr";
export const ACCOUNT_MAIN_BALANCE = "account_main_balance";
export const USER_CUST_ID = "user_cust_id";
export const SEND_PAY_TXN_TYPE = "send_pay_txn_type";
export const IS_ONLY_ONE_ACCOUNT = "is_only_one_account";
export const TIER_STATUS = "tier_status";
export const MULTI_CURRENCY_SUPPORT = "multi_currency_support";
export const ACCOUNT_TYPE_DESCRIPTION = "account_type_description";
export class StorageUtils {

    saveIv(iv) {

        AsyncStorage.setItem(IV_KEY, iv);
    }

    async getIv() {
        return await AsyncStorage.getItem(IV_KEY);
    }

    savePharse(pharse) {
        AsyncStorage.setItem(PHARSE_KEY, pharse);
    }
    async getPharse() {
        return await AsyncStorage.getItem(PHARSE_KEY);
    }

    saveToken(token) {
        AsyncStorage.setItem(TOKEN_KEY, token);
    }
    async getToken() {
        return await AsyncStorage.getItem(TOKEN_KEY);
    }
    saveUserCustIdDetails(custId) {
        AsyncStorage.setItem(USER_CUST_ID, custId);
    }
    async getUserCustIdDetails() {
        return await AsyncStorage.getItem(USER_CUST_ID);
    }

    saveUserDetail(userDetail) {

        AsyncStorage.setItem(USER_DETAILS, userDetail);
    }

    async getUserDetail() {
        return await AsyncStorage.getItem(USER_DETAILS);
    }

    saveUserMobile(userMobile) {
        AsyncStorage.setItem(USER_MOBILE_NO, userMobile);
    }

    async getUserMobile() {
        return await AsyncStorage.getItem(USER_MOBILE_NO);
    }

    saveAccountNumber(accountNumber) {
        AsyncStorage.setItem(ACCOUNT_NUMBER, accountNumber);
    }
    async getAccountNumber() {
        return await AsyncStorage.getItem(ACCOUNT_NUMBER);
    }
    saveAccountType(accountType) {
        AsyncStorage.setItem(ACCOUNT_TYPE, accountType);
    }
    async getAccountType() {
        return await AsyncStorage.getItem(ACCOUNT_TYPE);
    }
    saveAccountCategoryType(accountCategoryType) {
        AsyncStorage.setItem(ACCOUNT_CATEGORY_TYPE, accountCategoryType);
    }
    async getAccountCategoryType() {
        return await AsyncStorage.getItem(ACCOUNT_CATEGORY_TYPE);
    }
    saveAccountUserQr(accountQr) {
        AsyncStorage.setItem(ACCOUNT_USER_QR, accountQr);
    }
    async getAccountUserQr() {
        return await AsyncStorage.getItem(ACCOUNT_USER_QR);
    }
    saveAccountMainBalance(accountMainBalance) {
        AsyncStorage.setItem(ACCOUNT_MAIN_BALANCE, accountMainBalance);
    }
    async getAccountMainBalance() {
        return await AsyncStorage.getItem(ACCOUNT_MAIN_BALANCE);
    }
    saveSendPayTxnType(sendPayTxnType) {
        AsyncStorage.setItem(SEND_PAY_TXN_TYPE, sendPayTxnType);
    }
    async getSendPayTxnType() {
        return await AsyncStorage.getItem(SEND_PAY_TXN_TYPE);
    }
    saveIsOneAccount(oneAcc) {
        AsyncStorage.setItem(IS_ONLY_ONE_ACCOUNT, oneAcc);
    }
    async getIsOneAccount() {
        return await AsyncStorage.getItem(IS_ONLY_ONE_ACCOUNT);
    }
    saveTierStatus(tierStatus) {
        AsyncStorage.setItem(TIER_STATUS, tierStatus);
    }
    async getTierStatus() {
        return await AsyncStorage.getItem(TIER_STATUS);
    }
    saveMultiCurrencySupportStatus(isMultiCurrencySupport) {
        AsyncStorage.setItem(MULTI_CURRENCY_SUPPORT, isMultiCurrencySupport);
    }
    async getMultiCurrencySupportStatus() {
        return await AsyncStorage.getItem(MULTI_CURRENCY_SUPPORT);
    }
    saveAccountTypeDescription(accountTypeDescription) {
        AsyncStorage.setItem(ACCOUNT_TYPE_DESCRIPTION, accountTypeDescription);
    }
    async getAccountTypeDescription() {
        return await AsyncStorage.getItem(ACCOUNT_TYPE_DESCRIPTION);
    }

    ////////////////////////////////////////////////
    ClearAll() {
        /*      
            this.saveIv("");
            this.savePharse("");
            this.saveToken("");
            this.saveUserCustIdDetail("");
            this.saveUserDetail("");
            this.saveUserMobile("");
            this.saveAccountNumber("");
            this.saveAccountType("");
            this.saveAccountCategoryType("");
            this.saveAccountUserQr("");
            this.saveAccountMainBalance("");
            this.saveSendPayTxnType("");
            this.saveIsOneAccount("");
            this.saveTierStatus(""); 
                
        */
        return AsyncStorage.clear();



    }





}

