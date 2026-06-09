/* eslint-disable react-hooks/exhaustive-deps */
import React, { Fragment, useEffect, useState } from "react";
import { useSelector } from "react-redux";
import { useNavigate } from "react-router-dom";
// import AuthContext from "../../store/authContext";
import swal from "sweetalert";
import { Dialog, Transition } from "@headlessui/react";
import moment from "moment";

import { logout } from "../../store/authFeatures/authSlice";
import { ExclamationCircleIcon } from "@heroicons/react/24/solid";
import { useDispatch } from "react-redux";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import encryptRequest from "../../components/cryptography/encryptRequest";

var apiUtils = new ApiUtils();
const SessionExpTime = (props) => {
  const { authInfo } = useSelector((state) => state.auth);
  const expTime = props.exp;
  const UserId = authInfo?.userId;
  const token = authInfo?.token;
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  //sessionStorage.setItem("secretkey", sckey);

  console.log("Auth info session exp " + authInfo);

  // const authContext = useContext(AuthContext);
  console.log("ExpTime" + expTime);
  // delete model
  const navigate = useNavigate();
  const dispatch = useDispatch();
  let [isExpOpen, setIsExpOpen] = useState(false);
  function closeDeleteModal() {
    setIsExpOpen(false);
    Signout();
  }
  function openExpModal() {
    setIsExpOpen(true);
  }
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
  function reloadPage() {
    setTimeout(function () {
      // eslint-disable-next-line no-restricted-globals
      window.location.reload();
    }, 1000);
  }
  const [collapseShow, setCollapseShow] = useState("hidden");
  const key = new Date().getMilliseconds();

  let sms = "Logout successful";
  const SignoutHandler = async () => {
    const p = sessionStorage.getItem("Participantid");
    try {
      for (var key in sessionStorage) {
        if (key === "Participantid" && sessionStorage.getItem(key) === p) {
          sessionStorage.removeItem(key);
          break; // Exit the loop once the item is removed
        }
      }
      const plainRequest = {
        strUserId: UserId,
      };
      const response = await apiUtils.getPost(
        ApiPathName.signnOut,
        plainRequest
      );
      console.log("signout");
      console.log(response);
      setIsExpOpen(false);
      navigate("/ams/login", { replace: true });
      dispatch(logout());
      sessionStorage.clear();
      sessionStorage.clear();
      console.log("Logout Successfull");
    } catch (error) {
      reloadPage();

      console.log(error);
    }
  };

  const Signout = () => {
    SignoutHandler();
  };

  const createNewUserInfo = (newToken) => {
    let latesttoken = sessionStorage.getItem("token");
    console.log("new token received: " + newToken);
    return {
      code: authInfo.code,
      token: latesttoken,
      idleTimeOut: authInfo.idleTimeOut,
      status: authInfo.status,
      message: authInfo.message,
      roleId: authInfo.roleId,
      userId: authInfo.userId,
      lastLoginDate: authInfo.lastLoginDate,
    };
  };

  const getRefreshToken = async () => {
    const plainRequest = {
      token: token,
    };
    try {
      const response = await apiUtils.getPost(
        ApiPathName.refresh,
        plainRequest
      );
      console.log("responseRefres");

      console.log(response);
      if (response.data.code === "S0000") {
        // let responseObject = JSON.stringify(response);
        // Assuming the new token is in the response data
        const newToken = response.data?.token;
        sessionStorage.setItem("token", newToken);
        const newUserInfo = createNewUserInfo(newToken);
        sessionStorage.setItem("authInfo", JSON.stringify(newUserInfo));
        let timeoutexp = parseInt(response.data?.idleTimeOut);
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
        // Update the session storage without reloading the page
        sessionStorage.setItem("token", JSON.stringify(newToken));
        sessionStorage.setItem("authInfo", JSON.stringify(newUserInfo));
        sessionStorage.setItem(
          "expirationTime",
          expirationTime.format("YYYY-MM-DDTHH:mm:ss.SSSZ")
        );
      } else {
        await swal(response.data?.error_message);
      }
    } catch (error) {
      console.log(error);
    }
    setIsExpOpen(false);
  };
  const [twoMinutesBeforeExpReached, setTwoMinutesBeforeExpReached] =
    useState(false);

  useEffect(() => {
    if (!expTime) {
      return; // If expTime is empty, exit early and do not start the interval
    }
    const checkExpTime = () => {
      const now = new Date();
      const twoMinutesBeforeExp = new Date(expTime);
      twoMinutesBeforeExp.setTime(
        twoMinutesBeforeExp.getTime() - 2 * 60 * 1000
      );
      if (
        now.getHours() === twoMinutesBeforeExp.getHours() &&
        now.getMinutes() === twoMinutesBeforeExp.getMinutes() &&
        now.getDate() === twoMinutesBeforeExp.getDate() &&
        now.getMonth() === twoMinutesBeforeExp.getMonth() &&
        now.getFullYear() === twoMinutesBeforeExp.getFullYear()
      ) {
        console.log("Two minute Before Model Open true");
        openExpModal();
        clearInterval(timer); // Stop further comparisons
        setTwoMinutesBeforeExpReached(true);
      }
    };
    const timer = setInterval(checkExpTime, 1000); // Check every second
    return () => {
      clearInterval(timer); // Clear interval when component unmounts
    };
  }, [expTime]);

  useEffect(() => {
    if (!expTime || twoMinutesBeforeExpReached) {
      return; // If expTime is empty or the two-minute mark has been reached, exit early and do not start the interval
    }
    const checkExactExpTime = () => {
      const now = new Date();
      const exactExp = new Date(expTime);
      exactExp.setTime(exactExp.getTime());
      // Subtract 2 minutes in milliseconds
      // console.log("now", now);
      // console.log("EXPIRED Time", exactExp);
      // Compare only hours and minutes
      if (
        now.getHours() === exactExp.getHours() &&
        now.getMinutes() === exactExp.getMinutes() &&
        now.getDate() === exactExp.getDate() &&
        now.getMonth() === exactExp.getMonth() &&
        now.getFullYear() === exactExp.getFullYear()
      ) {
        console.log("Expired function run");
        Signout();
        clearInterval(timerforexp); // Stop further comparisons
      }
    };
    const timerforexp = setInterval(checkExactExpTime, 1000); // Check every second
    return () => {
      clearInterval(timerforexp); // Clear interval when component unmounts
    };
  }, [expTime, twoMinutesBeforeExpReached]);

  const [restTiming, setRestTiming] = useState(120);
  useEffect(() => {
    if (isExpOpen === true) {
      const interval = setInterval(() => {
        setRestTiming((prevTime) => {
          const newTime = prevTime - 1;
          if (newTime <= 0) {
            Signout(); // Call Signout function when restTiming goes to negative
            clearInterval(interval); // Clear the interval
            return 0; // Return 0 to stop the countdown
          }
          return newTime;
        });
      }, 1000);

      return () => clearInterval(interval);
    }
  }, [isExpOpen]);
  return (
    <>
      {/* Delete model */}
      <Transition appear show={isExpOpen} as={Fragment}>
        <Dialog
          as="div"
          className="fixed inset-0 z-10 overflow-y-auto "
          // onClose={closeDeleteModal}
          onClose={() => {}}
        >
          <div className="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
            <Transition.Child
              as={Fragment}
              enter="ease-out duration-200"
              enterFrom="opacity-0"
              enterTo="opacity-100"
              leave="ease-in duration-200"
              leaveFrom="opacity-100"
              leaveTo="opacity-0"
            >
              <Dialog.Overlay className="fixed inset-0" />
            </Transition.Child>

            {/* This element is to trick the browser into centering the modal contents. */}
            <span
              className="inline-block h-screen  align-middle"
              aria-hidden="true"
            >
              &#8203;
            </span>
            <Transition.Child
              as={Fragment}
              enter="ease-out duration-300"
              enterFrom="opacity-0 translate-y-4 sm:translate-y-0 sm:scale-95"
              enterTo="opacity-100 translate-y-0 sm:scale-100"
              leave="ease-in duration-200"
              leaveFrom="opacity-100 translate-y-0 sm:scale-100"
              leaveTo="opacity-0 translate-y-4 sm:translate-y-0 sm:scale-95"
            >
              <div className="relative inline-block align-middle bg-white rounded-lg text-left overflow-hidden shadow-md transform transition-all sm:my-8 sm:align-middle sm:max-w-lg sm:w-full">
                <div className="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
                  <div className="sm:flex sm:items-start">
                    <div className="mx-auto flex-shrink-0 flex items-center justify-center h-12 w-12 rounded-full bg-red-100 sm:mx-0 sm:h-10 sm:w-10">
                      <ExclamationCircleIcon
                        className="h-6 w-6 text-red-600"
                        aria-hidden="true"
                      />
                    </div>
                    <div className="mt-3 text-center sm:mt-0 sm:ml-4 sm:text-left">
                      <Dialog.Title
                        as="h3"
                        className="text-lg leading-6 font-medium text-gray-900"
                      >
                        Your Session is About to Expire!
                      </Dialog.Title>
                      <div className="mt-2">
                        <p className="text-sm text-gray-900">
                          Your session is expiring next{" "}
                          <span className="text-red-600 animate-pulse">
                            {" "}
                            {restTiming}{" "}
                          </span>{" "}
                          seconds.
                        </p>
                      </div>
                    </div>
                  </div>
                </div>
                <div className=" px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
                  <button
                    type="button"
                    className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-red-600 text-base font-medium text-white hover:bg-red-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-red-500 sm:ml-3 sm:w-auto sm:text-sm"
                    onClick={getRefreshToken}
                  >
                    Continue
                  </button>
                  <button
                    type="button"
                    className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm"
                    onClick={closeDeleteModal}
                  >
                    Logout
                  </button>
                </div>
              </div>
            </Transition.Child>
          </div>
        </Dialog>
      </Transition>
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

export default SessionExpTime;
