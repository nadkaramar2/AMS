import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { useParams } from "react-router-dom";
import { useNavigate } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function EditApiEndPoint() {
  const navigate = useNavigate();
  const { id } = useParams();
  const [logEnabled, setlogEnabled] = useState("");
  const [error, setError] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [userInfo, setUserInfo] = useState([]);
  const apiEndpoint = userInfo.apiEndpoint;
  const apiEndpointModule = userInfo.apiEndpointModule;
  const apiDescription = userInfo.apiDescription;
  const apiName = userInfo.apiName;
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
  // save form
  const handleSubmit = async (event) => {
    event.preventDefault();

    try {
      const plainRequest = {
        id: id,
        logEnabled: logEnabled,
        logEnabledCount: 1,
        apiEndpoint: userInfo.apiEndpoint,
        apiEndpointModule: userInfo.apiEndpointModule,
        apiName: userInfo.apiName,
        apiDescription: userInfo.apiDescription,
        createdDate: userInfo.createdDate,
        updatedDate: userInfo.updatedDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.updateApiEndPointsData,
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
  };

  // id view
  useEffect(() => {
    viewChannel();
  }, []);
  const viewChannel = async () => {
    try {
      const plainRequest = {
        id: id,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getApiEndPointsDataByID,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setUserInfo(response.data.apiEndPointLogConfig);
        // setTcount(response.data[0].tcount);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  const handleClick = () => {
    setlogEnabled("");
  };
  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Edit Api End Point
              </p>
            </div>
          </div>
        </div>
        <div className="md:col-span-2 lg:col-span-1 ">
          <form className="">
            <div className="overflow-hidden shadow">
              <div className=" px-4 sm:p-2 bg-white ">
                <div className="grid gap-2  lg:grid-cols-1 md:grid-cols-1 px-2">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2  mr-14 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Log Enabled<span className="text-red-600">*</span>
                    </label>
                    <select
                      id="logEnabled"
                      name="logEnabled"
                      value={logEnabled}
                      onChange={(e) => setlogEnabled(e.target.value)}
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value=""> Select </option>
                      <option value="Y"> Yes</option>
                      <option value="N">No</option>
                    </select>
                    {error && logEnabled.length <= 0 ? (
                      <p className="text-red-500   text-sm font-medium">
                        Please Select Log Enabled
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 mr-20 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      API Name
                    </label>
                    <input
                      type="text"
                      id="apiName"
                      defaultValue={apiName}
                      disabled
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                    />
                    {error && apiName.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please enter Api Name
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 mr-14  py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      API End Point
                    </label>
                    <input
                      type="text"
                      id="apiEndpoint"
                      defaultValue={apiEndpoint}
                      disabled
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Description"
                      autoComplete="off"
                    />
                    {error && apiEndpoint.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please enter Transaction Description!
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2  py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Api End Point Module
                    </label>
                    <input
                      type="text"
                      id="apiName"
                      defaultValue={apiEndpointModule}
                      disabled
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                    />
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2  mr-11  py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Api Description
                    </label>
                    <input
                      type="text"
                      id="apiDescription"
                      defaultValue={apiDescription}
                      disabled
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                    />
                  </div>
                </div>
              </div>
            </div>
          </form>
        </div>
      </div>
      <div className="bg-gray-100 px-4 py-1.5 text-right sm:px-4">
        <button
          title="Click Submit Button"
          type="button"
          data-modal-toggle="defaultModal"
          onClick={handleSubmit}
          className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1 px-3  text-sm font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
        >
          Submit
        </button>
        <button
          title="Clear Data"
          type="button"
          onClick={handleClick}
          className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1 px-3 mx-4 text-sm font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
        >
          Clear
        </button>
        <button
          title="Go Back"
          type="button"
          onClick={() => navigate(-1)}
          className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1 px-3 mx-3 text-sm font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
        >
          BACK
        </button>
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
