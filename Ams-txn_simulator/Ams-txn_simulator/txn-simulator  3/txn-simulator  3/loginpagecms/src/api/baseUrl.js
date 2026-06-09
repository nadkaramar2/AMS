import Axios from "axios";
export default Axios.create({
  baseURL: "http://http://103.11.153.212:8080/Card_Management/",
  loadBalanceurl: "http://http://103.11.153.212:8485/AccountManagementAPI/transactionHandler/",
});
