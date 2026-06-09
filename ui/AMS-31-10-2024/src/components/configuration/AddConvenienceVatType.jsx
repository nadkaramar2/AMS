import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function AddConvenienceVatType() {
  const [error, setError] = useState("");
  const [alldata, setalldata] = useState([]);
  const [convenienceVatType, setconvenienceVatType] = useState("");
  const [convenienceVatGlType, setconvenienceVatGlType] = useState("");
  const [convenienceVatTypeDescription, setconvenienceVatTypeDescription] =
    useState("");
  const [selectedOption, setSelectedOption] = React.useState(null);

  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  let participantID = sessionStorage.getItem("Participantid");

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
  const convenienceSubmit = async (event) => {
    event.preventDefault();
    if (convenienceVatType === "") {
      setError(true);
    } else {
      try {
        const plainRequest = {
          convenienceVatType: convenienceVatType,
          convenienceVatTypeDescription: convenienceVatTypeDescription,
          convenienceVatGlType:
            selectedOption.strGLAccountType +
            " -" +
            selectedOption.strGLAccountNumber,
          participantId: participantID,
        };
        const response = await apiUtils.getPost(
          ApiPathName.addConvenienceVatType,
          plainRequest
        );

        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          setconvenienceVatType("");
          setconvenienceVatTypeDescription("");
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };
  // GL Account Creation List
  useEffect(() => {
    gLAccountCreationlist();
  }, []);

  const gLAccountCreationlist = async () => {
    try {
      const plainRequest = {
        strThirdPartyAllow: "Y",
      };
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccTypeAccNumberList,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldata(response.data.gLAccountCreationlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  const handleClick = () => {
    setconvenienceVatType("");
    setconvenienceVatTypeDescription("");
    setconvenienceVatGlType("");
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
                Add Convenience Vat Type Master
              </p>
            </div>
          </div>
        </div>
        <div className=" bg-white sm:rounded-md">
          <form className="">
            <div className=" shadow sm:rounded-md">
              <div className="px-4 py-2 sm:p-2 bg-white">
                <div className="grid gap-2  lg:grid-cols-1 md:grid-cols-1 px-8">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3 mr-12 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Convenience Vat Type
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="convenienceVatType"
                      value={convenienceVatType}
                      onChange={(e) => setconvenienceVatType(e.target.value)}
                      autoComplete="off"
                      className="block w-60 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Convenience Vat Type"
                    />
                    {error && convenienceVatType.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Convenience Vat Type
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
                      Convenience Vat Description
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="convenienceVatTypeDescription"
                      value={convenienceVatTypeDescription}
                      onChange={(e) =>
                        setconvenienceVatTypeDescription(e.target.value)
                      }
                      autoComplete="off"
                      className="block w-60 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Convenience Vat Description"
                    />
                    {error && convenienceVatTypeDescription.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Convenience Vat Description
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3 py-1 mr-16 text-base font-normal text-gray-700 bg-white  "
                    >
                      Convenience Vat GL
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    {/* <select
                      name="convenienceVatGlType"
                      id="convenienceVatGlType"
                      value={convenienceVatGlType}
                      onChange={(e) => setconvenienceVatGlType(e.target.value)}
                      className="block w-60 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>

                      {alldata.map((data) => (
                        <option className="capatlize text-md] max-w-[20rem]">
                          {data.strGLAccountType} -{""}
                          {data.strGLAccountNumber || "-"}
                        </option>
                      ))}
                    </select> */}

                    <Select
                      className=" w-60 border border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                      styles={customStyles}
                      defaultValue={selectedOption}
                      onChange={setSelectedOption}
                      options={alldata}
                      getOptionLabel={(alldata) =>
                        `${alldata.strGLAccountType}-${alldata.strGLAccountNumber}`
                      }
                      getOptionValue={(options) =>
                        `${options.strGLAccountType}-${options.strGLAccountNumber}`
                      }
                    />
                    {error && selectedOption.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Convenience Gl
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
                  onClick={convenienceSubmit}
                  data-modal-toggle="defaultModal"
                  className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm   py-1 px-2 border border-blue-700 rounded"
                >
                  Submit
                </button>
                <button
                  button
                  title="Clear Data"
                  type="button"
                  onClick={handleClick}
                  className="bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-red-700 rounded"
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
