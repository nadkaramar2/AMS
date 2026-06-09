const ApiMessages = {
   //Api
   SUCCESS_CODE: 'S0000',


   ///account category types
   ACCOUNT_CATEGORY_TYPE_PREPAID: "P",
   ACCOUNT_CATEGORY_TYPE_MERCHANT: "M",
   ACCOUNT_CATEGORY_TYPE_GIFT: "G",
   ACCOUNT_CATEGORY_TYPE_CREDIT: "C",
   ACCOUNT_CATEGORY_TYPE_AGENT: "A",


   //payment
   TXN_TYPE_P_T_P: "P2P",
   TXN_TYPE_M_T_M: "M2M",
   TXN_TYPE_P_T_M: "P2M",


   //Agent
   TXN_TYPE_W_D_L: "WDL",
   TXN_TYPE_D_P_T: "DPT",

   ///transaction type 
   TXN_TYPE_T_P_A: "TPA",
   TXN_TYPE_T_P_O: "TPO",
   ////
   ONLY_ONE_ACCOUNT: "Y",
   MORE_THAN_ONE_ACCOUNT: "N",


   ////


   TXN_LIMIT: "txn_limit",
   TXN_PER_DAY_LIMIT: "txn_per_day_limit",
   TXN_PER_DAY_AVAILABLE_LIMIT: "txn_per_day_available_limit",
   TXN_MONTHLY_LIMIT: "txn_monthly_limit",
   TXN_MONTHLY_AVAILABLE_LIMIT: "txn_monthly_available_limit",

   IS_MULTI_CURRENCY_SUPPORT:'Y',



};
export default ApiMessages;