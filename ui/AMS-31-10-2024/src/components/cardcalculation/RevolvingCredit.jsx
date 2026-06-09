import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import Swal from "sweetalert2";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function RevolvingCredit() {
  const [type, setType] = useState([]);
  const [accounttype, setAccountType] = useState("");
  const [Billingcycle, setBillingcycle] = useState("");
  const [Graceperiod, setGracePeriod] = useState("");
  const [minamount, setMinAmount] = useState("");
  const [interestrate, setInterestRate] = useState("");
  const [penultyrate, setPenultyRate] = useState("");
  const [latepayment, setLatePayment] = useState("");
  const [deliquencydays, setDeliquencyDays] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [errorMessage1, setErrorMessage1] = useState("");
  const [errorMessage2, setErrorMessage2] = useState("");
  const [errorMessage3, setErrorMessage3] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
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
  const showSuccess = (resMessage) => {
    Swal.fire({
      title: "Success",
      text: resMessage,
      allowOutsideClick: false,
      icon: "success",
      confirmButtonText: "OK",
    });
  };
  const showError = (resMessage) => {
    Swal.fire({
      text: resMessage,
      allowOutsideClick: false,
      icon: "error",
      title: "Oops...",
      confirmButtonText: "OK",
    });
  };

  useEffect(() => {
    Accounttype();
  }, []);

  const Accounttype = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAccountBalancAndName,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setType(response.data.getYCrditAccounType);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error);
    }
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      Billingcycle === "" ||
      Billingcycle.length === 0 ||
      accounttype === "" ||
      accounttype.length === 0 ||
      Graceperiod === "" ||
      minamount === "" ||
      interestrate === "" ||
      penultyrate === "" ||
      latepayment === "" ||
      deliquencydays === ""
    ) {
      setError(true);
    } else {
      try {
        const plainRequest = {
          strAccountType: accounttype,
        };
        const response = await apiUtils.getPost(
          ApiPathName.validateRevolvngCreditCard,
          plainRequest
        );
        if (response.data.code !== "S0000") {
          // const response1 = await amsApi.post(
          //   `revolvingCreditCard/addRevolvngCreditCard`,
          //   {
          //     strAccountType: accounttype,
          //     strBillingCycleDate: Billingcycle,
          //     strGracePeriodInDays: Graceperiod,
          //     strMadRate: minamount,
          //     strInterestRate: interestrate,
          //     strPenultyInterestRate: penultyrate,
          //     strLatePaymentFees: latepayment,
          //     strDeliquencyDays: deliquencydays,
          //   }
          // );
          const plainRequest = {
            strAccountType: accounttype,
            strBillingCycleDate: Billingcycle,
            strGracePeriodInDays: Graceperiod,
            strMadRate: minamount,
            strInterestRate: interestrate,
            strPenultyInterestRate: penultyrate,
            strLatePaymentFees: latepayment,
            strDeliquencyDays: deliquencydays,
          };
          const response1 = await apiUtils.getPost(
            ApiPathName.addRevolvngCreditCard,
            plainRequest
          );

          if (response1.data.code === "S0000") {
            handleShowSuccess(response1.data.message);
            setError("");
            setAccountType("");
            setBillingcycle("");
            setGracePeriod("");
            setMinAmount("");
            setInterestRate("");
            setPenultyRate("");
            setLatePayment("");
            setDeliquencyDays("");
          } else {
            handleShowError(response1.data.message);
          }
        } else {
          handleShowSuccess(response.data.message);
        }
      } catch (error) {
        handleShowError("Already Configured - Failed.");
      }
    }
  };

  const handleClick = () => {
    setAccountType("");
    setBillingcycle("");
    setGracePeriod("");
    setMinAmount("");
    setInterestRate("");
    setPenultyRate("");
    setLatePayment("");
    setDeliquencyDays("");
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-4 sm:px-10  bg-blue-200">
            <div className=" flex  items-center justify-between">
              <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                Revolving Credit Card Calculation
              </p>
            </div>
          </div>
          <div className=" md:col-span-2 lg:col-span-1  ">
            <form className="" onSubmit={handleSubmit}>
              <div className="overflow-hidden shadow ">
                <div className=" px-4 sm:p-2 bg-white  ">
                  <div className="grid gap-2  lg:grid-cols-1 px-4">
                    <div className="flex">
                      <label
                        htmlFor="GL Account Type"
                        className="block w-auto px-3 py-1 mr-28 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Account Type{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        id="accountType"
                        name="accountType"
                        value={accounttype}
                        onChange={(e) => setAccountType(e.target.value)}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        {type.map((data) => (
                          <option value={data.strAccountType}>
                            {data.strAccountType || "-"} -
                            {data.strDescription || "-"}
                          </option>
                        ))}
                      </select>
                      {error && accounttype.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please enter Account Type
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="GL Account Description"
                        className="block w-auto px-3 py-1 mr-20 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Billing Cycle Date{""}
                        <span className="text-red-600 px-3">*</span>
                      </label>

                      <input
                        type="text"
                        minLength={2}
                        maxLength={2}
                        value={Billingcycle}
                        // onChange={(e) => setBillingcycle(e.target.value)}
                        // pattern="[0-9]*" // Only allow numeric digits
                        onChange={(e) => {
                          const value = e.target.value;
                          setBillingcycle(value);

                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            setErrorMessage(
                              " Only allow numeric digits"
                              // "Please enter only numeric values"
                            );
                          } else {
                            setErrorMessage("");
                          }
                          setError("");
                        }}
                        onBlur={() => {
                          if (Billingcycle.length === 0) {
                            setError("Please Enter Billing Cycle Date!");
                            setErrorMessage("");
                          }
                        }}
                        placeholder="Enter Billingcycle"
                        autoComplete="off"
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                      {errorMessage ? (
                        <p className="text-red-500 text-sm font-medium">
                          {errorMessage}
                        </p>
                      ) : error && Billingcycle.length <= 0 ? (
                        <p className="text-red-500 text-sm font-medium">
                          Please Enter Billing Cycle Date!
                        </p>
                      ) : null}
                    </div>

                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 mr-16 ml-1 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Grace Period In Days{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="text"
                        minLength={3}
                        maxLength={3}
                        value={Graceperiod}
                        // onChange={(e) => setGracePeriod(e.target.value)}
                        onChange={(e) => {
                          const value = e.target.value;
                          setGracePeriod(value);

                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            setErrorMessage1(
                              " Only allow numeric digits"
                              // "Please enter only numeric values"
                            );
                          } else {
                            setErrorMessage1("");
                          }
                          setError("");
                        }}
                        onBlur={() => {
                          if (Graceperiod.length === 0) {
                            setError("Please Enter Grace Period!");
                            setErrorMessage1("");
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Grace Period In Days"
                        autoComplete="off"
                      />
                      {errorMessage1 ? (
                        <p className="text-red-500 text-sm font-medium">
                          {errorMessage1}
                        </p>
                      ) : error && Graceperiod.length <= 0 ? (
                        <p className="text-red-500 text-sm font-medium">
                          Please Enter Grace Period!
                        </p>
                      ) : null}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 mr-1 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Minimum Amount Due on TAD{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="text"
                        value={minamount + "%"}
                        onChange={(e) => {
                          const inputValue = e.target.value.replace("%", "");

                          if (
                            inputValue === "" ||
                            (parseFloat(inputValue) >= 0 &&
                              parseFloat(inputValue) <= 100)
                          ) {
                            setMinAmount(inputValue);
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Minimum Amount Due on TAD(%)"
                        autoComplete="off"
                      />
                      {error && minamount.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please Enter MAD on TAD!
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 mr-28 ml-1 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Interest Rate{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <input
                        type="percentage"
                        id="percentage"
                        value={interestrate + "%"}
                        onChange={(e) => {
                          const inputValue = e.target.value.replace("%", "");

                          if (
                            inputValue === "" ||
                            (parseFloat(inputValue) >= 0 &&
                              parseFloat(inputValue) <= 100)
                          ) {
                            setInterestRate(inputValue);
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Interest Rate (%)"
                        autoComplete="off"
                      />
                      {error && interestrate.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please Enter Interest Rate!
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 mr-16 ml-1 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Penalty Interest Rate{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="text"
                        value={penultyrate + "%"}
                        onChange={(e) => {
                          const inputValue = e.target.value.replace("%", "");

                          if (
                            inputValue === "" ||
                            (parseFloat(inputValue) >= 0 &&
                              parseFloat(inputValue) <= 100)
                          ) {
                            setPenultyRate(inputValue);
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Penulty Interest Rate "
                        autoComplete="off"
                      />
                      {error && penultyrate.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please Enter Penulty Interest Rate!
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 mr-20 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Late Payment Fees{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="text"
                        maxLength={4}
                        value={latepayment}
                        // onChange={(e) => setLatePayment(e.target.value)}
                        onChange={(e) => {
                          const value = e.target.value;
                          setLatePayment(value);

                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            setErrorMessage2(
                              " Only allow numeric digits"
                              // "Please enter only numeric values"
                            );
                          } else {
                            setErrorMessage2("");
                          }
                          setError("");
                        }}
                        onBlur={() => {
                          if (latepayment.length === 0) {
                            setError("Please Enter Late Payment Fees!");
                            setErrorMessage2("");
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Late Payment Fees"
                        autoComplete="off"
                      />
                      {errorMessage2 ? (
                        <p className="text-red-500 text-sm font-medium">
                          {errorMessage2}
                        </p>
                      ) : error && latepayment.length <= 0 ? (
                        <p className="text-red-500 text-sm font-medium">
                          Please Enter Grace Period!
                        </p>
                      ) : null}
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-3 py-1 ml-1 mr-20 text-sm font-normal text-gray-700 bg-white  "
                      >
                        Delinquency Days{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="text"
                        value={deliquencydays}
                        // onChange={(e) => setDeliquencyDays(e.target.value)}
                        onChange={(e) => {
                          const value = e.target.value;
                          setDeliquencyDays(value);

                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            setErrorMessage3(
                              " Only allow numeric digits"
                              // "Please enter only numeric values"
                            );
                          } else {
                            setErrorMessage3("");
                          }
                          setError("");
                        }}
                        onBlur={() => {
                          if (deliquencydays.length === 0) {
                            setError("Please Enter Deliquency Days!");
                            setErrorMessage3("");
                          }
                        }}
                        className="block w-60 px-3 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Delinquency Days"
                        autoComplete="off"
                      />
                      {errorMessage3 ? (
                        <p className="text-red-500 text-sm font-medium">
                          {errorMessage3}
                        </p>
                      ) : error && deliquencydays.length <= 0 ? (
                        <p className="text-red-500 text-sm font-medium">
                          Please Enter Deliquency Days!
                        </p>
                      ) : null}
                      {/* {error && deliquencydays.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please Enter Deliquency Days!
                        </p>
                      ) : (
                        ""
                      )} */}
                    </div>
                  </div>
                </div>
                <div className="bg-gray-100 px-4 py-2 text-right sm:px-2 ">
                  <button
                    title="Click Submit Button"
                    type="submit"
                    data-modal-toggle="defaultModal"
                    className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1 px-3 mx-2  text-sm font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                  >
                    Submit
                  </button>
                  <button
                    title="Clear Data"
                    type="button"
                    onClick={handleClick}
                    className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1 px-3 mx-2 text-sm font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                  >
                    Clear
                  </button>
                </div>
              </div>
            </form>
          </div>
        </div>
      </div>

      {/* Your existing code here */}

      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}
    </AppLayout>
  );
}
