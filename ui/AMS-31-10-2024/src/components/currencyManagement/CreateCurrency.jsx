import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import Swal from "sweetalert2";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function CreateCurrency() {
  const [alldataCountry, setalldataCountry] = useState([]);
  const [alldata2, setalldata2] = useState([]);
  const [alldata, setAlldata] = useState([]);
  const [country, setcountry] = useState("");
  const [currencyCode, setcurrencyCode] = useState("");
  const [currencySymbol, setcurrencySymbol] = useState("");
  const [currencyDescr, setcurrencyDescr] = useState("");
  const [baseCountry, setbaseCountry] = useState("");
  const [status, setstatus] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [glAccountType, setglAccountType] = useState("");
  const userId = sessionStorage.getItem("userName");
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
  // COUNTRY
  useEffect(() => {
    countryName();
  }, [country]);

  const countryName = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getCountrylist,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldataCountry(response.data.countryList);
      } else {
      }
    } catch (error) {}
  };
  // GL Account Creation List
  useEffect(() => {
    gLAccountlist();
  }, []);

  const gLAccountlist = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccTypeAccNumbr,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldata2(response.data.gLAccountCreationlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    gLAccountCreationlist();
  }, [setcountry]);

  const gLAccountCreationlist = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getACTypeListByParticiptWise,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.accountTypeMasterlistData);
      } else {
        // showSuccess(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  // save form
  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      country === "" ||
      country.length === 0 ||
      currencyCode === "" ||
      currencyCode.length === 0 ||
      currencyDescr === "" ||
      baseCountry === ""
    ) {
      setError(true);
    } else {
      try {
        const plainRequest = {
          country: country,
          currencyCode: currencyCode,
          currencySymbol: currencySymbol,
          currencyDescr: currencyDescr,
          baseCountry: baseCountry,
          status: status,
          glAccountType: glAccountType.split("-")[0],
          glAccountNumber: glAccountType.split("-")[1],
          createdBy: userId,
        };
        const response = await apiUtils.getPost(
          ApiPathName.addCurrency,
          plainRequest
        );

        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          handleClick();
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };

  const handleClick = () => {
    setcountry("");
    setcurrencyCode("");
    setcurrencyDescr("");
    setstatus("");
    setbaseCountry("");
    setglAccountType("");
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal px-4">
                Add Currency
              </p>
            </div>
          </div>
        </div>
        <div className="md:col-span-2 lg:col-span-1 sm:rounded-md bg-white">
          <form className="">
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className=" px-4 py-2 sm:p-2 bg-white  ">
                <div className="grid gap-2 mb-2 px-8 mt12 md:grid-cols-3 ">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Country <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="country"
                      id="country"
                      value={country}
                      onChange={(e) => setcountry(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      {alldataCountry.map((data) => (
                        <option
                          className="capatlize text-sm"
                          value={data.countryId}
                        >
                          {data.countryName}
                        </option>
                      ))}
                    </select>
                    {error && country.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Country
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Currency Code <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      maxLength={4}
                      id="currencyCode"
                      value={currencyCode}
                      onChange={(e) => {
                        const value = e.target.value.toUpperCase();
                        setcurrencyCode(value);
                        const regex = /^[a-zA-Z]+$/;
                        if (!regex.test(value)) {
                          setErrorMessage("Input can't be numeric");
                          setErrorMessage("");
                        }
                        setError("");
                      }}
                      onBlur={() => {
                        if (currencyCode.length === 0) {
                          setError("Please Enter Currency Code");
                          setErrorMessage("");
                        }
                      }}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Currency Code"
                    />
                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && currencyCode.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Enter Currency Code
                      </p>
                    ) : null}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Currency Symbol
                    </label>
                    <input
                      minLength={1}
                      maxLength={3}
                      type="text"
                      id="currencySymbol"
                      value={currencySymbol}
                      onChange={(e) => setcurrencySymbol(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Currency Symbol"
                    />
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Currency Description
                      <span className="text-red-600">*</span>
                    </label>
                    <input
                      type="text"
                      id="currencyDescr"
                      value={currencyDescr}
                      onChange={(e) => setcurrencyDescr(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Currency Descr"
                    />
                    {error && currencyDescr.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Currency Desc
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Base Country<span className="text-red-600">*</span>
                    </label>
                    <select
                      id="baseCountry"
                      name="baseCountry"
                      value={baseCountry}
                      onChange={(e) => setbaseCountry(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value=""> Select </option>
                      <option value="Y"> Yes</option>
                      <option value="N">No</option>
                    </select>
                    {error && baseCountry.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Base Country
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Status<span className="text-red-600">*</span>
                    </label>
                    <select
                      id="status"
                      name="status"
                      value={status}
                      onChange={(e) => setstatus(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value=""> Select </option>
                      <option value="Active"> Active </option>
                      <option value="InActive">InActive</option>
                    </select>
                    {error && status.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Status
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      GL Account Type{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="glAccountType"
                      id="glAccountType"
                      value={glAccountType}
                      onChange={(e) => setglAccountType(e.target.value)}
                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      {alldata2.map((data) => (
                        <option className="capatlize text-sm">
                          {data.strGLAccountType}-{data.strGLAccountNumber}
                        </option>
                      ))}
                    </select>
                    {error && glAccountType.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select GL Account Type!
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  {glAccountType !== "" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        GL Account Number{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <input
                        name="glAccountNumber"
                        id="glAccountNumber"
                        value={glAccountType.split("-")[1]}
                        // onChange={(e) => setglAccountNumber(e.target.value)}
                        className="block w-full px-3 py-1 text-base font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>
                  )}
                </div>
              </div>
              <div className="bg-gray-100 px-4 py-1 text-right sm:px-6 ">
                <button
                  title="Click Submit Button"
                  type="button"
                  data-modal-toggle="defaultModal"
                  onClick={handleSubmit}
                  className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1.5 px-3  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                >
                  Submit
                </button>
                <button
                  title="Clear Data"
                  type="button"
                  onClick={handleClick}
                  className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1.5 px-3 mx-4 text-xs font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                >
                  Clear
                </button>
              </div>
            </div>
          </form>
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
