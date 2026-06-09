import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { XMarkIcon } from "@heroicons/react/24/solid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function EmailStatement() {
  const [showhide, setShowhide] = useState("");
  const [autoStrId, setautoStrId] = useState(false);
  const [accounttype, setAccountType] = useState("");
  const [type, setType] = useState([]);
  const [emailData, setemailData] = useState([]);
  const [accountno, setAccountno] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [checked, setChecked] = useState(true);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [statementRequestId, setstatementRequestId] = useState("");
  const [selectedOption, setSelectedOption] = React.useState(null);
  const customStyles = {
    control: (base) => ({
      ...base,
      height: 30,
      minHeight: 20,
    }),
  };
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
  useEffect(() => {
    Emailstatement();
  }, []);

  const Emailstatement = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getACTypeListByParticipntWise,
        plainRequest
      );

      if (response.data.code === "S0000") {
        emailData(response.data.accountTypeMasterlistData);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  useEffect(() => {
    Accounttype();
  }, []);

  const Accounttype = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getACTypeListByParticipntWise,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setType(response.data.accountTypeMasterlistData);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  const [list, setList] = useState({});
  const emailIdData = list.emailId;
  const statementtId = list.fileName;
  const fromDate = list.fromDate;
  const toDate = list.toDate;
  const statementEmailStatus = list.statementEmailStatus;

  const handleRowClick = (statementtId) => {
    // Assuming pdfPath contains the full URL to the PDF file
    window.open(statementtId, "_blank");
  };
  // useEffect(() => {
  //   handleSubmit();
  //   setError("");
  // }, []);

  const handleSubmit = async () => {
    // event.preventDefault();
    if (statementRequestId === "" && accountno === "") {
      error("Please Fill value first");
    } else {
      try {
        const plainRequest = {
          accountType: accounttype,
          accountNumber: accountno,
          statementRequestId:
            statementRequestId === ""
              ? selectedOption.statementRequestId
              : statementRequestId,
        };
        const response = await apiUtils.getPost(
          ApiPathName.getEmailStatment,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setList(response.data.emailStatement);

          setChecked(false);
          // handleShowSuccess(response.data.message);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setList([]);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
        setChecked(true);
      }
    }
  };
  useEffect(() => {
    if (accounttype !== "" && accountno > 9) {
      handleAutoStrSubmit();
    }
  }, [accounttype, accountno]);
  const [alldataStrid, setAllDataStrid] = useState([]);

  const handleAutoStrSubmit = async () => {
    // event.preventDefault();
    setautoStrId(false);

    try {
      const plainRequest = {
        accountType: accounttype,
        accountNumber: accountno,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getStrID,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAllDataStrid(response.data.emailStatementStrIdList);

        setautoStrId(true);
        // handleShowSuccess(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
      setChecked(true);
    }
  };

  const handleClick = () => {
    setAccountType("");
    setAccountno("");
    setstatementRequestId("");
  };

  // UI in and out field
  const handlesshowhide = (event) => {
    const getuser = event.target.value;
    setShowhide(getuser);
    if (getuser === "Yes") {
      setList([]);
      setAccountType("");
      setAccountno("");
      setSelectedOption(null);
    } else {
      setList([]);
      setstatementRequestId("");
    }
  };

  const pdfHandler = () => {
    if (statementtId === "" || statementtId === null) {
      handleShowError("Statement PDF not generated for selected strID ");
    }
    if (statementEmailStatus === "Pending") {
      handleShowError("PDF Status Pending");
    }
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          {/* <div className="px-4 sm:px-8 bg-blue-200 ">
            <div className=" flex  items-center justify-between">
              <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                Email Statement
              </p> */}
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Email Statement
              </p>
            </div>
          </div>
        </div>

        <div className=" md:col-span-2 lg:col-span-1  ">
          <form className="">
            <div className="shadow sm:rounded-md ">
              <div className=" px-4  sm:p-1 bg-white ">
                <div className="grid gap-3 lg:grid-cols-5 px-5">
                  <div>
                    <label
                      htmlFor="Email Statement"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Email Statement
                    </label>
                    <select
                      id="emailstatement"
                      name="emailstatement"
                      onChange={(e) => handlesshowhide(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      <option value="Yes">Based On Account</option>
                      <option value="No">Based On STR ID</option>
                    </select>
                  </div>
                  {showhide === "Yes" && (
                    <>
                      <div>
                        <label
                          htmlFor="text"
                          className="block  text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Account Type{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>

                        <select
                          id="accountType"
                          name="accountType"
                          value={accounttype}
                          onChange={(e) => setAccountType(e.target.value)}
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        >
                          <option value="">Select</option>

                          {type.map((data) => (
                            <option value={data.strAccountType}>
                              {data.strAccountType}-{data.strDescription}
                            </option>
                          ))}
                        </select>
                        {error && accounttype.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please Select Account Type
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                      <div>
                        <label
                          htmlFor="number"
                          className="block text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Account Number{""}
                          <span className="text-red-600 px-2">*</span>
                        </label>

                        <input
                          type="text"
                          id="text"
                          autoComplete="off"
                          value={accountno}
                          onChange={(e) => {
                            const value = e.target.value;

                            setAccountno(value);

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
                            if (accountno.length === 0) {
                              setError("Please enter Account Number!");

                              setErrorMessage("");
                            }
                          }}
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          placeholder="Enter Account Number"
                        />

                        {errorMessage ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage}
                          </p>
                        ) : error && accountno.length <= 0 ? (
                          <p className="text-red-500 text-xs font-medium">
                            Please enter Account Number!
                          </p>
                        ) : null}
                      </div>

                      {/* {autoStrId && ( */}
                      <div>
                        <label
                          htmlFor="number"
                          className="block text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          STRID
                          <span className="text-red-600 px-2">*</span>
                        </label>

                        <Select
                          className=" w-44 border  border-gray-500 rounded transition ease-in-out m-0  sm:text-xs"
                          styles={customStyles}
                          defaultValue={selectedOption}
                          onChange={setSelectedOption}
                          options={alldataStrid}
                          getOptionLabel={(alldataStrid) =>
                            `${alldataStrid.statementRequestId}`
                          }
                          getOptionValue={(options) =>
                            `${options.statementRequestId}`
                          }
                        />
                      </div>
                    </>
                  )}
                  {showhide === "No" && (
                    <div>
                      <label
                        htmlFor="number"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        STRID
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="text"
                        id="Processor Name"
                        value={statementRequestId}
                        onChange={(e) => setstatementRequestId(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter STR ID"
                        autoComplete="off"
                      />
                    </div>
                  )}
                  <div className="mt-2 py-1">
                    <button
                      title="Click Search Button"
                      type="button"
                      onClick={handleSubmit}
                      data-modal-toggle="defaultModal"
                      className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-md px-2 py-1 border border-blue-700 rounded  shadow-lg inner"
                    >
                      <MagnifyingGlassIcon className="h-5 w-5" />
                    </button>
                    <button
                      title="Clear Data"
                      type="button"
                      onClick={handleClick}
                      className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 px-2 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
                    >
                      <XMarkIcon className="h-5  w-5" />
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </form>
        </div>

        <div className="overflow-x-auto relative shadow-md ">
          <>
            <div className="table-wrp block max-h-[32rem] ">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                  <th scope="col" className="py-1 px-2 whitespace-nowrap ">
                    From Date
                  </th>
                  <th scope="col" className="py-1 px-2 whitespace-nowrap ">
                    To Date
                  </th>

                  <th scope="col" className="py-1 px-2 whitespace-nowrap ">
                    Email Id
                  </th>
                  <th scope="col" className="py-1 px-2  whitespace-nowrap">
                    File Name
                  </th>
                </thead>
                <tbody>
                  <>
                    <tr
                      // key={uuidv4()}
                      className="border-b dark:border-neutral-500"
                    >
                      <td className="px-2 py-1 whitespace-nowrap">
                        {fromDate}
                      </td>
                      <td className="px-2 py-1 whitespace-nowrap">{toDate}</td>

                      <td className="px-2 py-1 whitespace-nowrap">
                        {emailIdData}
                      </td>
                      <td className="px-2 py-1 whitespace-nowrap hover:bg-blue-100 text-bold">
                        <div className="text-smclassName text-gray-900">
                          {(statementtId === "" || statementtId === null) && (
                            <button
                              className="text-green-700 cursor-pointer"
                              onClick={pdfHandler}
                            >
                              View PDF Statement
                            </button>
                          )}
                          {statementtId !== undefined &&
                            statementtId !== "" &&
                            statementtId !== null && (
                              <a
                                className="text-green-700 cursor-pointer"
                                href={statementtId}
                                target="_blank"
                                rel="noopener noreferrer"
                                onClick={pdfHandler}
                              >
                                View PDF Statement
                              </a>
                            )}
                        </div>
                      </td>
                    </tr>
                  </>
                  {/* ))} */}
                </tbody>
              </table>
            </div>

            {/* )} */}
          </>
        </div>

        {/* table */}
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
