import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function AddLevyType() {
  const [error, setError] = useState("");
  const [alldata, setalldata] = useState([]);
  const glAccountTypes = alldata.map((data) => ({
    label: `${data.strGLAccountType} - ${data.strGLAccountNumber || "-"}`,
    value: data.strGLAccountType,
  }));
  const [selectedOption, setSelectedOption] = React.useState(null);
  const mergeOption = () => {
    return selectedOption.map(
      (data) => `${data.strGLAccountType}-${data.strGLAccountNumber}`
    );
  };
  const handleChange = (option) => {
    setSelectedOption(option);
    // Here you can handle the selected option
  };
  const [levyFeeType, setlevyFeeType] = useState("");
  const [levyTypeDescription, setlevyTypeDescription] = useState("");
  const [glAccountType, setglAccountType] = useState("");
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
  const levySubmit = async (event) => {
    event.preventDefault();
    if (levyFeeType === "") {
      setError(true);
    } else {
      try {
        const plainRequest = {
          participantId: participantID,
          levyFeeType: levyFeeType,
          levyTypeDescription: levyTypeDescription,
          glAccountType:
            selectedOption.strGLAccountType +
            " -" +
            selectedOption.strGLAccountNumber,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveLevyFeeTypeData,
          plainRequest
        );

        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          setlevyFeeType("");
          setlevyTypeDescription("");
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
    setlevyFeeType("");
    setlevyTypeDescription("");
    setglAccountType("");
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
                Add Levy Fee Type
              </p>
            </div>
          </div>
        </div>
        <div className=" bg-white sm:rounded-md">
          <form className="">
            <div className="shadow sm:rounded-md">
              <div className="px-4 py-1 sm:p-1 bg-white">
                <div className="grid gap-2  lg:grid-cols-1 md:grid-cols-1 px-8">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3 mr-5 py-1 text-base font-normal text-gray-700 bg-white"
                    >
                      Levy Fee Type
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="levyFeeType"
                      value={levyFeeType}
                      onChange={(e) => setlevyFeeType(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Levy Fee Type"
                    />
                    {error && levyFeeType.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Levy Fee Type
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
                      Levy Description
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="levyTypeDescription"
                      value={levyTypeDescription}
                      onChange={(e) => setlevyTypeDescription(e.target.value)}
                      autoComplete="off"
                      className="block w-64 px-3 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Levy  Description"
                    />
                    {error && levyTypeDescription.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Levy Description
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3  mr-6  text-base font-normal text-gray-700 bg-white  "
                    >
                      Lavy GL Type
                      <span className="text-red-600 px-2 ">*</span>
                    </label>
                    <Select
                      className=" w-64 border mb-4 border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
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
                    {error && selectedOption === null ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Levy GL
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
                  onClick={levySubmit}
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
