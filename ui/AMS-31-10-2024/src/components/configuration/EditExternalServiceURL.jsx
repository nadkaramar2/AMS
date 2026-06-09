import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";

import { useParams } from "react-router-dom";
import { useNavigate } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function EditExternalServiceURL() {
  const navigate = useNavigate();
  const { id } = useParams();
  const [serviceDescr, setserviceDescr] = useState("");
  const [serviceUrl, setserviceUrl] = useState("");
  const [error, setError] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [userInfo, setUserInfo] = useState([]);
  const serviceName = userInfo.serviceName;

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
        serviceName: serviceName,
        serviceUrl: userInfo.serviceUrl,
        serviceDescr: userInfo.serviceDescr,
      };
      const response = await apiUtils.getPost(
        ApiPathName.updateExtServiceUrlData,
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
    viewExternalService();
  }, []);
  const viewExternalService = async () => {
    try {
      const plainRequest = {
        id: id,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getExtSeriveUrlDataByID,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setUserInfo(response.data.externalServiceUrlMaster);
        // setTcount(response.data[0].tcount);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  const handleClick = () => {
    setserviceUrl("");
    setserviceDescr("");
  };
  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md">
          <div className="px-4 sm:px-10  bg-blue-200">
            <div className=" flex  items-center justify-between">
              <p className="text-base  sm:text-sm text-black :text-2xm  leading-normal py-1">
                Edit External Service URI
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
                      className="block w-auto px-2 mr-14     py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Service URL
                    </label>
                    <input
                      type="text"
                      id="serviceUrl"
                      value={serviceUrl}
                      onChange={(e) => setserviceUrl(e.target.value)}
                      className="block w-64 px-3 py-1  sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                      placeholder="Enter Service URL"
                    />
                    {error && serviceUrl.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please enter Srvice URL
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 mr-1    py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Service Description
                    </label>
                    <input
                      type="text"
                      id="serviceDescr"
                      value={serviceDescr}
                      onChange={(e) => setserviceDescr(e.target.value)}
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                      placeholder="Enter Service Description"
                    />
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 mr-10 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Service Name
                    </label>
                    <input
                      type="text"
                      id="serviceName"
                      defaultValue={serviceName}
                      disabled
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      autoComplete="off"
                    />
                    {error && serviceName.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Service Name
                      </p>
                    ) : (
                      ""
                    )}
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
