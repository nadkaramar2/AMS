import amsApi from "../../api/amsApi";
import AppLayout from "../../layout/AppLayout";
import React, { useState } from "react";
import CustomAlert from "../../layout/CustomAlert";
export default function AddExternalServiceURL() {
  const [error, setError] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [serviceUrl, setserviceUrl] = useState("");
  const [serviceName, setserviceName] = useState("");
  const [serviceDescr, setserviceDescr] = useState("");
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
  const apiEndPoint = async (event) => {
    event.preventDefault();
    if (serviceUrl === "") {
      setError(true);
    } else {
      try {
        const response = await amsApi.post(
          `/externalServiceUri/saveExtServiceUrl`,
          {
            participantId: participantID,
            serviceName: serviceName,
            serviceUrl: serviceUrl,
            serviceDescr: serviceDescr,
          }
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
    setserviceName("");
    setserviceUrl("");
    setserviceDescr("");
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
                Add External Service URL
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
                      className="block w-auto px-2 mr-9 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Service Name
                      <span className="text-red-600 px-3 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="serviceName"
                      value={serviceName}
                      onChange={(e) => setserviceName(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Service Name"
                    />
                    {error && serviceName.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Service Name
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
                      Service URL
                      <span className="text-red-600 px-3 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="serviceUrl"
                      value={serviceUrl}
                      onChange={(e) => setserviceUrl(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Service URL"
                    />
                    {error && serviceUrl.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Service URL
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
                      Service Description
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="serviceDescr"
                      value={serviceDescr}
                      onChange={(e) => setserviceDescr(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Service Description"
                    />
                    {error && serviceDescr.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Service Description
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

// import React from 'react'

// const AddExternalServiceURL = () => {
//   return (
//     <div>AddExternalServiceURL</div>
//   )
// }

// export default AddExternalServiceURL
