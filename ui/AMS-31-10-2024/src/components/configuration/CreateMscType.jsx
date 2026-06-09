import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function CreateMscType() {
  const [error, setError] = useState("");
  const [alldata, setalldata] = useState([]);
  const [mscType, setmscType] = useState("");
  const [selectedOption2, setSelectedOption2] = useState(null);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [alldatatype, setalldatatype] = useState([]);
  let participantID = sessionStorage.getItem("Participantid");
  const [selectedOption, setSelectedOption] = React.useState(null);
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
  const msctypeSubmit = async (event) => {
    event.preventDefault();
    if (mscType === "") {
      setError(true);
    } else {
      try {
        const plainRequest = {
          participantId: participantID,
          mscType: mscType,
          glAccountType:
            selectedOption.strGLAccountType +
            " -" +
            selectedOption.strGLAccountNumber,
          mscVatType: selectedOption2.mscVatType,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveMscTypeMaster,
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
  useEffect(() => {
    mscVatTypeData();
  }, []);

  const mscVatTypeData = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getMscVatType,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldatatype(response.data.mscVatTypeList);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

  const handleClick = () => {
    setmscType("");
    setSelectedOption();
    setSelectedOption2();
    // setmscVatType("");
  };
  // demo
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
          <div className="px-4 sm:px-10 rounded-t-lg ">
            <div className=" flex  items-center justify-between">
              <p className="text-base  sm:text-sm text-black :text-2xm  leading-normal py-1">
                Add MSC Type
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
                      className="block w-auto px-3 mr-11 py-1 text-xs font-normal text-gray-700 bg-white  "
                    >
                      MSC Type<span className="text-red-600 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="mscType"
                      value={mscType}
                      onChange={(e) => setmscType(e.target.value)}
                      autoComplete="off"
                      className="block w-60 px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter MSC Type"
                    />
                    {error && mscType.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter MSC Type
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 py-1 mr-7 text-xs font-normal text-gray-700 bg-white  "
                    >
                      MSC Vat Type
                      <span className="text-red-600 mr-1 ">*</span>
                    </label>
                    <Select
                      className=" w-60 border  border-gray-500 rounded transition ease-in-out m-0 text-xs"
                      styles={customStyles}
                      defaultValue={selectedOption2}
                      onChange={setSelectedOption2}
                      options={alldatatype}
                      getOptionLabel={(alldatatype) =>
                        `${alldatatype.mscVatType}`
                      }
                      getOptionValue={(options) => `${options.mscVatType}`}
                    />
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-2 py-1 mr-14 text-xs font-normal text-gray-700 bg-white  "
                    >
                      GL Type {""}
                      <span className="text-red-600 ml-1 ">*</span>
                    </label>
                    <Select
                      className=" w-60 border  border-gray-500 rounded transition ease-in-out m-0 text-xs"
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
                  </div>
                </div>
              </div>
              <div className="bg-gray-100 px-4 py-2 text-right sm:px-2">
                <button
                  title="Click Submit Button"
                  type="button"
                  onClick={msctypeSubmit}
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
