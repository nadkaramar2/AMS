import Axios from "axios";
export default Axios.create({
  loadBalanceUrl : "http://localhost:8080/Card_Management/",
});
