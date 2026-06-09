import React, { useState, useEffect } from "react";
import { ArrowPathIcon, LockClosedIcon } from "@heroicons/react/24/solid";
import { useDispatch, useSelector } from "react-redux";
import { useNavigate } from "react-router-dom";
import TranEco from "../assets/img/montra.png";
import amsApi from "../api/amsApi";
import CustomAlert from "../layout/CustomAlert";
import { Link } from "react-router-dom";
import encryptRequest from "../components/cryptography/encryptRequest";
import decryptRequest from "../components/cryptography/decryptRequest";
import moment from "moment";
import { ApiUtils } from "../utils/ApiUtils";
var apiUtils = new ApiUtils();
const Login = () => {
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const { error, authInfo, loading } = useSelector((state) => state.auth);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [showPassword, setShowPassword] = useState(false);
  const [checkrole, setCheckRole] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [allData, setAllData] = useState([]);
  const [paricipant, setParicipant] = useState("");
  const [sckey, setScKey] = useState("");
  let existancerole = "true";
  const handleShowSuccess = (resMessage) => {
    setAlertTitle("Alert");
    setAlertMessage(resMessage);
    setAlertType("blue");
    setShowAlert(true);
  };
  const handleShowError = (resMessage) => {
    setAlertTitle("Error");
    setAlertMessage(resMessage);
    setAlertType("red");
    setShowAlert(true);
  };
  const handleCloseAlert = () => {
    setShowAlert(false);
  };
  useEffect(() => {
    if (error) {
      handleShowError(error);
    }
    if (authInfo !== null) {
      navigate("/dashboard", { replace: true });
    }
  }, [dispatch, error, authInfo, navigate]);
  const [userId, setUserId] = useState("");
  const [password, setPassword] = useState("");
  const [checkUser, setCheckUser] = useState([]);
  const checkUserIdHandler = async () => {
    try {
      const response = await amsApi.post(
        `/participant_master/getAllParticipantList`,
        {
          loginid: userId,
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );
      if (response.data.code === "S0000") {
        setCheckUser(response.data.isParticipantListEmpty);
        setAllData(response.data.participantMasterObj);
        setCheckRole(response.data.isParticipantListEmpty);
      }
    } catch (error) {}
  };
  useEffect(() => {
    getSecretKeyHandler();
  }, [paricipant]);
  const getSecretKeyHandler = async () => {
    try {
      const response = await amsApi.post(
        `/test/ping`,
        {
          strParticipantSubSystem: "montra_backoffice",
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );
      if (response.data.code === "S0000") {
        const participantFromPing =
          response.data.participantAppInfoMaster.strParticipantId;
        const secretFromPing =
          response.data.participantAppInfoMaster.strSecretKey;
        setScKey(secretFromPing);
        setParicipant(participantFromPing);
        sessionStorage.setItem("secretkey", secretFromPing);
        sessionStorage.setItem("Participantid", participantFromPing);
        sessionStorage.setItem("responsesecretKey", secretFromPing);
      }
    } catch (error) {}
  };
  const secretKey = sckey;
  const loginHandler = async (event) => {
    event.preventDefault();
    const participantId =
      paricipant ||
      sessionStorage.getItem("Participantid") ||
      "";
    const plainRequest = {
      userId,
      password,
      participantId,
    };
    const payload = encryptRequest(JSON.stringify(plainRequest), secretKey);
    try {
      const response = await amsApi.post("LogIn", payload, {
        headers: {
          "Content-Type": "application/json",
        },
      });
      // console.log(Object.keys(response));

      // sessionStorage.setItem("userName", userId);
      if (response.data !== null || response.data !== "") {
        const encryptedData = response?.data?.payload;
        const iv = response?.data?.iv;
        // console.log(`The Encrypted Dat is "${encryptedData}`);
        // console.log(`The Encrypted iv is "${iv}`);
        const decryptedResponse = decryptRequest(iv + encryptedData, secretKey);

        const responseObject = JSON.parse(decryptedResponse);
        if (responseObject.code === "S0000") {
          // console.log("abcx +=" + responseObject);
          // sessionStorage.setItem("Participantid", "SUPERADMIN");

          handleShowSuccess(responseObject.status);
          navigate("/dashboard", { replace: true });
          window.location.reload();
          // sessionStorage.setItem("authInfo", responseObject.token);
          sessionStorage.setItem("authInfo", JSON.stringify(responseObject));
          sessionStorage.setItem("userName", userId);
          let timeoutexp = parseInt(JSON.stringify(responseObject.idleTimeOut));
          // console.log("received from res: " + timeoutexp);
          let expirationTime = moment();
          if (timeoutexp < 60) {
            expirationTime.add(timeoutexp, "minutes");
            console.log("After if condition true: " + expirationTime.format()); // Log the formatted expiration time
          } else {
            let hours = Math.floor(timeoutexp / 60);
            let minutes = timeoutexp % 60;
            expirationTime.add(hours, "hours").add(minutes, "minutes");
            console.log("After if condition false: " + expirationTime.format()); // Log the formatted expiration time
          }
          console.log(
            "Formatted new exp: " +
              expirationTime.format("YYYY-MM-DDTHH:mm:ss.SSSZ")
          );
          sessionStorage.setItem(
            "expirationTime",
            expirationTime.format("YYYY-MM-DDTHH:mm:ss.SSSZ")
          );
          sessionStorage.setItem("token", responseObject.token);
        } else if (responseObject.code === "E0000") {
          handleShowError(responseObject.message);
        } else if (responseObject.code === "400") {
          handleShowError(responseObject.status);
        }
      }
    } catch (error) {
      console.error("Error during login:", error);
      const message =
        error?.response?.data?.message ||
        error?.message ||
        "Unable to reach login server. Check that the backend is running on port 8185.";
      handleShowError(message);
    }
  };
  return (
    <>
      {/* <div className="bg-gray-50 dark:bg-gray-900"> */}
      <div
        className="flex flex-col items-center justify-center  mx-auto lg:h-screen"
        style={{ backgroundColor: "#2b447b" }}
      >
        <div className="flex items-center justify-center py-3 px-4 sm:px-6 lg:px-8 border-2 bg-white  rounded-lg ">
          <div className="max-w-lg w-full space-y-2 ">
            <div className="flex justify-center ">
              <img alt="logo" className="h-16 w-auto  mx-28" src={TranEco} />
            </div>
            <div className="items-center justify-center">
              <h2 className="text-2xl  font-bold mb-4 text-center">
                Login to your account
              </h2>
            </div>{" "}
            <form
              className=" md:space-y-2"
              action="#"
              onSubmit={loginHandler}
              autoComplete="off"
            >
              <div>
                <label
                  htmlFor="userId"
                  className="block text-sm font-semibold leading-6 text-gray-900"
                >
                  Username
                </label>
                <input
                  id="userId"
                  name="userId"
                  type="text"
                  value={userId}
                  onChange={(e) => {
                    setUserId(e.target.value.trim());
                  }}
                  autoSave="off"
                  autoComplete="off"
                  required
                  // ...other attributes

                  //   className="bg-gray-100 border border-gray-500 text-gray-900
                  // text-sm rounded-md focus:ring-blue-500 focus:border-blue-500
                  // block w-full p-1   dark:bg-gray-700 dark:border-gray-600
                  // dark:placeholder-gray-400 dark:text-white
                  // dark:focus:ring-blue-500 dark:focus:border-blue-500"
                  className="block w-full rounded-md border-0 px-3.5 py-1 bg-slate-50 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400  focus:outline-none  focus:z-10 focus:ring-indigo-600 sm:text-sm sm:leading-6"

                  //placeholder="Enter username"
                />
              </div>

              <div className="relative">
                <div>
                  <label
                    htmlFor="password"
                    className="block text-sm font-semibold leading-6 text-gray-900"
                  >
                    Password
                  </label>
                  <input
                    id="password"
                    name="password"
                    type={showPassword ? "text" : "password"}
                    // onKeyUp={checkUserIdHandler}
                    onFocus={checkUserIdHandler}
                    value={password}
                    onChange={(e) => setPassword(e.target.value.trim())}
                    autoComplete="new-password"
                    autoSave="off"
                    //autoComplete="off"
                    //  placeholder="Enter password"
                    // className="bg-gray-100 border border-gray-500 text-gray-900 text-sm rounded-md focus:ring-blue-500 focus:border-blue-500 block w-full p-1 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500"

                    className="block w-full rounded-md border-0 px-3.5 py-1 bg-slate-50 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400  focus:outline-none  focus:z-10 focus:ring-indigo-600 sm:text-sm sm:leading-6"
                    required=""
                  />
                </div>
                <button
                  type="button"
                  onClick={() => setShowPassword(!showPassword)}
                  className="absolute inset-y-0 right-0  top-6 flex items-center pr-2"
                >
                  {showPassword ? (
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      fill="none"
                      viewBox="0 0 24 24"
                      strokeWidth={2}
                      className="w-6 h-6  stroke-indigo-900"
                    >
                      <path
                        strokeLinecap="round"
                        strokeLinejoin="round"
                        d="M3.98 8.223A10.477 10.477 0 001.934 12C3.226 16.338 7.244 19.5 12 19.5c.993 0 1.953-.138 2.863-.395M6.228 6.228A10.45 10.45 0 0112 4.5c4.756 0 8.773 3.162 10.065 7.498a10.523 10.523 0 01-4.293 5.774M6.228 6.228L3 3m3.228 3.228l3.65 3.65m7.894 7.894L21 21m-3.228-3.228l-3.65-3.65m0 0a3 3 0 10-4.243-4.243m4.242 4.242L9.88 9.88"
                      />
                    </svg>
                  ) : (
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      fill="none"
                      viewBox="0 0 24 24"
                      strokeWidth={2}
                      className="w-6 h-6  stroke-indigo-900"
                    >
                      <path
                        strokeLinecap="round"
                        strokeLinejoin="round"
                        d="M2.036 12.322a1.012 1.012 0 010-.639C3.423 7.51 7.36 4.5 12 4.5c4.638 0 8.573 3.007 9.963 7.178.07.207.07.431 0 .639C20.577 16.49 16.64 19.5 12 19.5c-4.638 0-8.573-3.007-9.963-7.178z"
                      />
                      <path
                        strokeLinecap="round"
                        strokeLinejoin="round"
                        d="M15 12a3 3 0 11-6 0 3 3 0 016 0z"
                      />
                    </svg>
                  )}
                </button>
              </div>

              {/* </div> */}
              {userId !== "" &&
                password !== "" &&
                (checkUser === "false" || existancerole !== checkrole) &&
                allData?.length > 0 && (
                  <div>
                    <label className="block text-sm font-semibold leading-6 text-gray-900">
                      Participant
                    </label>
                    <select
                      id="strParticipantId"
                      name="strParticipantId"
                      value={paricipant}
                      onChange={(e) => setParicipant(e.target.value)}
                      className="block w-full rounded-md border-0 px-3.5 py-1 bg-slate-50 text-gray-900 shadow-sm ring-1 ring-inset ring-gray-300 placeholder:text-gray-400  focus:outline-none  focus:z-10 focus:ring-indigo-600 sm:text-sm sm:leading-6"
                      required
                    >
                      <option value="">Select</option>
                      {allData?.map((data) => (
                        <option
                          key={data.strParticipantID}
                          className="capatlize text-md"
                          value={data.strParticipantID || "0"}
                        >
                          {data.strParticipantName || "0"}
                        </option>
                      ))}
                    </select>
                  </div>
                )}

              <div className="flex items-center  justify-end mx-2 underline">
                <Link to={`/password`}>
                  <button className="text-sm font-medium  text-indigo-600  hover:underline dark:text-primary-500">
                    Forgot password?
                  </button>
                </Link>
              </div>
              <div>
                <button
                  title="Login Here"
                  disabled={loading ? true : false}
                  type="submit"
                  className="group relative w-full flex justify-center py-1 px-4 border border-transparent text-base font-medium rounded-md text-white bg-indigo-900 hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 cursor-pointer"
                >
                  <span className="absolute left-0 inset-y-0 flex items-center pl-3">
                    {loading ? (
                      <ArrowPathIcon className="h-5 w-5 text-blue-200 rotate-180  group-hover:text-blue-300" />
                    ) : (
                      <LockClosedIcon
                        className="h-5 w-5 text-blue-200 group-hover:text-blue-300"
                        aria-hidden="true"
                      />
                    )}
                  </span>
                  Login
                </button>
              </div>
            </form>
          </div>
        </div>
      </div>
      {/* </div> */}
      {/* Your existing code here */}

      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}
    </>
  );
};
export default Login;
