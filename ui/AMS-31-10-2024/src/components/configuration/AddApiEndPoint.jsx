import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function AddApiEndPoint() {
  const [error, setError] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [apiEndpoint, setapiEndpoint] = useState("");
  const [apiName, setapiName] = useState("");
  const [apiEndpointModule, setapiEndpointModule] = useState("");
  const [apiDescription, setapiDescription] = useState("");
  const [logEnabled, setlogEnabled] = useState("");
  const [alldata1, setalldata1] = useState([]);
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

  // view
  useEffect(() => {
    categoryListModelsListByTaxConfig();
  }, []);
  const categoryListModelsListByTaxConfig = async () => {
    try {
      const plainRequest = {
        participantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getApiEndPointModules,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setalldata1(response.data.apiEndPointsModuleList);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  // save form
  const apiEndPoint = async (event) => {
    event.preventDefault();
    if (apiEndpoint === "") {
      setError(true);
    } else {
      try {
        const plainRequest = {
          participantId: participantID,
          apiName: apiName,
          apiEndpoint: apiEndpoint,
          apiEndpointModule: apiEndpointModule,
          apiDescription: apiDescription,
          logEnabled: logEnabled,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveApiEndPoint,
          plainRequest
        );
        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          handleClick("");
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };
  const handleClick = () => {
    setapiName("");
    setapiEndpoint("");
    setapiName("");
    setapiDescription("");
    setlogEnabled("");
    setapiEndpointModule("");
  };
  const customStyles = {
    control: (base) => ({
      ...base,
      height: 33,
      minHeight: 25,
    }),
  };

  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Add Api End Point
              </p>
            </div>
          </div>
        </div>
        <div className=" bg-white sm:rounded-md">
          <form className="">
            <div className="shadow sm:rounded-md">
              <div className="px-4 py-2 sm:p-2 bg-white">
                <div className="grid gap-2  lg:grid-cols-1 md:grid-cols-1 px-8">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 mr-20 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      API Name
                      <span className="text-red-600 px-3 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="apiName"
                      value={apiName}
                      onChange={(e) => setapiName(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Api Name"
                    />
                    {error && apiName.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter API Name
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3  py-1 text-base font-normal text-gray-700 bg-white mr-12 "
                    >
                      Api End Point
                      <span className="text-red-600 px-3 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="apiEndpoint"
                      value={apiEndpoint}
                      onChange={(e) => setapiEndpoint(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter APi End Point"
                    />
                    {error && apiEndpoint.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter APi End Point
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3  py-1 text-base font-normal text-gray-700 bg-white  "
                    >
                      Api End Point module
                      <span className="text-red-600 px-2 ">*</span>
                    </label>

                    <div>
                      <select
                        name="apiEndpointModule"
                        id="apiEndpointModule"
                        value={apiEndpointModule}
                        onChange={(e) => setapiEndpointModule(e.target.value)}
                        className="block w-64 px-3 py-1 sm:text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter APi End Point Module"
                      >
                        <option value="">Select</option>
                        {alldata1.map((data) => (
                          <option
                            className="capatlize text-sm"
                            value={data.apiEndpointModule}
                          >
                            {data.apiEndpointModule}
                          </option>
                        ))}
                      </select>
                    </div>
                    {error && apiEndpointModule.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter APi End Point Module
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3  py-1 text-base font-normal text-gray-700 bg-white mr-11 "
                    >
                      Api Description
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="apiDescription"
                      value={apiDescription}
                      onChange={(e) => setapiDescription(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter APi Description"
                    />
                    {error && apiDescription.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter APi Description
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3  py-1 text-base font-normal text-gray-700 bg-white mr-16 "
                    >
                      Log Enabled
                      <span className="text-red-600 px-2 ">*</span>
                    </label>

                    <select
                      type="text"
                      id="logEnabled"
                      value={logEnabled}
                      onChange={(e) => setlogEnabled(e.target.value)}
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Log Enabled"
                      autoComplete="off"
                    >
                      <option value="">Select</option>
                      <option value="N">No</option>
                      <option value="Y"> Yes</option>
                    </select>
                    {/* <input
                      type="text"
                      id="logEnabled"
                      value={logEnabled}
                      onChange={(e) => setlogEnabled(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Log Enabled"
                    /> */}
                    {error && logEnabled.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Log Enabled
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                </div>
              </div>
              <div className="bg-gray-100 px-4 py-2 text-right sm:px-2 ">
                <button
                  title="Click Submit Button"
                  type="button"
                  onClick={apiEndPoint}
                  data-modal-toggle="defaultModal"
                  className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1.5 px-5  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                >
                  Submit
                </button>
                <button
                  button
                  title="Clear Data"
                  type="button"
                  onClick={handleClick}
                  className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1.5 px-5 mx-4 text-xs font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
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
