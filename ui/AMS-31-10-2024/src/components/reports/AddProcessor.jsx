import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";

import { Dialog, Transition } from "@headlessui/react";
import { v4 as uuidv4 } from "uuid";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function AddProcessor() {
  const [processorId, setProcessorId] = useState("");
  const [processorname, setProcessorName] = useState("");
  const [processorfees, setProcessorfees] = useState("");
  const [DGlAccountNumber, setDGlAccountNumber] = useState("");
  const splitData = DGlAccountNumber.split("-");
  const [CGlAccountNumber, setCGlAccountNumber] = useState("");
  const splitData1 = CGlAccountNumber.split("-");
  // Added by Pramod Shirke on 03-01-2014
  const [walletDGlAccountNumber, setWalletDebitGlAccountNumber] = useState("");
  const walletSplitData = walletDGlAccountNumber.split("-");
  const [walletCGlAccountNumber, setWalletCreditGlAccountNumber] = useState("");
  const walletSplitData1 = walletCGlAccountNumber.split("-");
  const [PostingAtAms, setPostingAtAms] = useState("N");
  const [PostingAtBank, setPostingAtBank] = useState("N");
  const [alldata2, setalldata2] = useState([]);
  const [walletAccNumber, setWalletalldata2] = useState([]);
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [timeWithSeconds, setTimeWithSeconds] = useState("");
  const [selectedOption, setSelectedOption] = useState("");
  const [selectedOption3, setSelectedOption3] = useState("");

  // Added by sagar
  const handleTimeChange = (event) => {
    const { name, value } = event.target;
    setTimeWithSeconds(value);
    const formattedTime = value + ":00";
    setTimeWithSeconds(formattedTime);
  };

  // Added by sagar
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
  const handleSubmit = async (event) => {
    event.preventDefault();
    if (processorId === "" || processorname === "" || processorfees === "") {
      //setError(true);
    } else {
      let bankdebitAcNO = "";
      let bankcrebitAcNO = "";

      let walletdebitAcNO = "";
      let walletcrebitAcNO = "";

      if (PostingAtBank === "Y") {
        if (
          splitData != null &&
          splitData[1] != null &&
          splitData[1].trim() > 0
        ) {
          bankdebitAcNO = splitData[1].trim();
        }
        if (
          splitData1 != null &&
          splitData1[1] != null &&
          splitData1[1].trim() > 0
        ) {
          bankcrebitAcNO = splitData1[1].trim();
        }
      }
      if (PostingAtAms === "Y") {
        if (
          walletSplitData != null &&
          walletSplitData[1] != null &&
          walletSplitData[1].trim() > 0
        ) {
          walletdebitAcNO = walletSplitData[1].trim();
        }
        if (
          walletSplitData1 != null &&
          walletSplitData1[1] != null &&
          walletSplitData1[1].trim() > 0
        ) {
          walletcrebitAcNO = walletSplitData1[1].trim();
        }
      }

      console.log("bankdebitAcNO ==>>>", bankdebitAcNO);
      console.log("bankcrebitAcNO ==>>>", bankcrebitAcNO);
      console.log("walletdebitAcNO ==>>>", walletdebitAcNO);
      console.log("walletcrebitAcNO ==>>>", walletcrebitAcNO);

      try {
        const plainRequest = {
          participantId: participantID,
          processorId: processorId,
          processorName: processorname,
          processorFees: processorfees,
          bankDebitGlAccountNumber: bankdebitAcNO,
          bankCreditGlAccountNumber: bankcrebitAcNO,
          walletDebitGlAccountNumber:
            PostingAtAms === "Y" ? selectedOption3.strGLAccountNumber : "",

          walletCreditGlAccountNumber:
            PostingAtAms === "Y" ? selectedOption.strGLAccountNumber : "",
          isStage3TxnPostingAtAms: PostingAtAms,
          isStage3TxnPostingAtBank: PostingAtBank,
          settlementTime: timeWithSeconds,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveprocessorTypeMaster,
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
        handleShowError(
          "Sorry, the server is under mentaines. Please try again later"
        );
      }
    }
  };

  useEffect(() => {
    gLAccountCreationlist();
    walletGlAccNumberList();
  }, []);

  const gLAccountCreationlist = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getBankGlType,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldata2(response.data.bankGLlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // Added by Pramod S on 03-01-2024
  const walletGlAccNumberList = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccTypeAccNumberList,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setWalletalldata2(response.data.gLAccountCreationlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  // Added by Pramod S on 03-01-2024

  const handleClick = () => {
    setProcessorId("");
    setProcessorfees("");
    setProcessorName("");

    setDGlAccountNumber("");
    setCGlAccountNumber("");

    // Added by Pramod On 03-01-2024
    setWalletDebitGlAccountNumber("");
    setWalletCreditGlAccountNumber("");
    //
    setPostingAtAms("");
    setPostingAtBank("");
    setTimeWithSeconds("");
  };

  const [isOpen, setIsOpen] = useState(false);

  // Function to open the modal
  const openModal = () => {
    setIsOpen(true);
  };

  // Function to close the modal
  const closeModal = () => {
    setIsOpen(false);
  };

  const [resdata, setResData] = useState([]);
  // useEffect(() => {
  //   View();
  // }, []);

  const View = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.viewProcessorTypeMaster,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setResData(response.data.viewProcessorTypelist);
        openModal();
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError();
      // "Sorry, the server is under mentaines. Please try again later"
    }
  };

  const customStyles = {
    control: (base) => ({
      ...base,
      height: 28,
      minHeight: 25,
    }),
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-800">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Add Processor Master
              </p>
            </div>
          </div>
        </div>
        <form className="" onSubmit={handleSubmit}>
          <div className=" bg-white sm:rounded-md">
            <div className=" sm:rounded-md">
              <div className="px-4  sm:p-2 bg-white">
                <div className="grid gap-3  md:grid-cols-1  px-4 ">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-28  text-sm font-normal text-gray-700 bg-white "
                    >
                      Processor Id
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="processorId"
                      value={processorId}
                      onChange={(e) => setProcessorId(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Processor Id"
                      autoComplete="off"
                    />
                    {error && processorId.length <= 0 ? (
                      <p className="text-red-500  text-xs font-medium">
                        Please Enter Processor Id
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-24 text-sm font-normal text-gray-700 bg-white "
                    >
                      Processor Name
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <input
                      type="text"
                      id="Processor Name"
                      disabled={!processorId}
                      value={processorname}
                      onChange={(e) => setProcessorName(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Processor Name"
                      autoComplete="off"
                    />
                    {error && processorname.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter processor name
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-28  text-sm font-normal text-gray-700 bg-white "
                    >
                      Processor Fees
                      <span className="text-red-600 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="ProcessorFees"
                      disabled={!processorname}
                      value={processorfees + "%"}
                      onChange={(e) => {
                        const inputValue = e.target.value.replace("%", "");
                        if (
                          inputValue === "" ||
                          (parseFloat(inputValue) >= 0 &&
                            parseFloat(inputValue) <= 100)
                        ) {
                          setProcessorfees(inputValue);
                        }
                      }}
                      // onChange={(e) => setProcessorfees(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Processor Fees"
                      autoComplete="off"
                    />

                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && processorfees.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Enter Processor Fees
                      </p>
                    ) : null}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-24  text-sm font-normal text-gray-700 bg-white "
                    >
                      Settlement Time
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <input
                      type="time"
                      id="timeWithSeconds"
                      value={timeWithSeconds}
                      onChange={handleTimeChange}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Settlement Time and date"
                      autoComplete="off"
                    />
                    {error && timeWithSeconds.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Settlement Time and Date
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-11 text-sm font-normal text-gray-700 bg-white "
                    >
                      Stage3 Txn Posting At Bank
                    </label>
                    <select
                      type="text"
                      id="PostingAtBank"
                      value={PostingAtBank}
                      onChange={(e) => setPostingAtBank(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Is Stage3 Txn PostingAtBank"
                      autoComplete="off"
                    >
                      <option value="N">No</option>
                      <option value="Y"> Yes</option>
                    </select>
                  </div>

                  {PostingAtBank === "Y" && (
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-1 py-1 mr-4  text-sm font-normal text-gray-700 bg-white "
                      >
                        Bank Debit GL Account Number
                      </label>
                      <select
                        type="text"
                        id="DGlAccountNumber"
                        value={DGlAccountNumber}
                        onChange={(e) => setDGlAccountNumber(e.target.value)}
                        className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Bank Debit Gl Account Number"
                        autoComplete="off"
                      >
                        <option value="">Select</option>
                        {alldata2.map((data) => (
                          <option className="capatlize text-md] max-w-[20rem]">
                            {data.accountType}
                          </option>
                        ))}
                      </select>
                    </div>
                  )}

                  {PostingAtBank === "Y" && (
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-1 py-1 mr-3  text-sm font-normal text-gray-700 bg-white "
                      >
                        Bank Credit GL Account Number
                      </label>
                      <select
                        type="text"
                        id="CGlAccountNumber"
                        value={CGlAccountNumber}
                        onChange={(e) => setCGlAccountNumber(e.target.value)}
                        className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter Bank Credit Gl AccountNumber"
                        autoComplete="off"
                      >
                        <option value="">Select</option>
                        {alldata2.map((data) => (
                          <option className="capatlize text-md] max-w-[20rem]">
                            {data.accountType}
                          </option>
                        ))}
                      </select>
                    </div>
                  )}
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-12  text-sm font-normal text-gray-700 bg-white "
                    >
                      Stage3 Txn Posting At Ams
                    </label>
                    <select
                      type="text"
                      id="PostingAtAms"
                      value={PostingAtAms}
                      onChange={(e) => setPostingAtAms(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Stage3 Txn PostingAtAms"
                      autoComplete="off"
                    >
                      <option value="N">No</option>
                      <option value="Y"> Yes</option>
                    </select>
                  </div>

                  {PostingAtAms === "Y" && (
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-1 py-1 mr-2.5  text-sm font-normal text-gray-700 bg-white "
                      >
                        Wallet Debit GL Account Number
                      </label>
                      <Select
                        className=" w-60 border mb-1 border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={selectedOption3}
                        onChange={setSelectedOption3}
                        options={walletAccNumber}
                        getOptionLabel={(walletAccNumber) =>
                          `${walletAccNumber.strGLAccountType}-${walletAccNumber.strGLAccountNumber}`
                        }
                        getOptionValue={(options) =>
                          `${options.strGLAccountType}-${options.strGLAccountNumber}`
                        }
                      />
                      {/* <select
                        type="text"
                        id="walletDGlAccountNumber"
                        value={walletDGlAccountNumber}
                        onChange={(e) =>
                          setWalletDebitGlAccountNumber(e.target.value)
                        }
                        className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder="Enter wallet Debit Gl Account Number"
                        autoComplete="off"
                      >
                        <option value="">Select</option>
                        {walletAccNumber.map((data) => (
                          <option className="capatlize text-md] max-w-[20rem]">
                            {data.strGLAccountType} -{""}
                            {data.strGLAccountNumber || "-"}
                          </option>
                        ))}
                      </select> */}
                    </div>
                  )}
                  {PostingAtAms === "Y" && (
                    <div className="flex">
                      <label
                        htmlFor="text"
                        className="block w-auto px-1 py-1 mr-2  text-sm font-normal text-gray-700 bg-white "
                      >
                        Wallet Credit GL Account Number
                      </label>
                      <Select
                        className=" w-60 border mb-1 border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={selectedOption}
                        onChange={setSelectedOption}
                        options={walletAccNumber}
                        getOptionLabel={(walletAccNumber) =>
                          `${walletAccNumber.strGLAccountType}-${walletAccNumber.strGLAccountNumber}`
                        }
                        getOptionValue={(options) =>
                          `${options.strGLAccountType}-${options.strGLAccountNumber}`
                        }
                      />
                    </div>
                  )}
                </div>
              </div>
              <div className="bg-gray-100 px-4 py-1 text-right sm:px-2 ">
                <button
                  title="Click Submit Button"
                  type="submit"
                  className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm   py-1 px-2 border border-blue-700 rounded"
                >
                  Submit
                </button>
                <button
                  title="Clear Data"
                  type="button"
                  onClick={handleClick}
                  className="bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-red-700 rounded"
                >
                  Clear
                </button>
                <button
                  title="open modal"
                  type="button"
                  onClick={View}
                  className="bg-green-500 hover:bg-green-700 focus:ring-2 focus:ring-green-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-green-700 rounded"
                >
                  View
                </button>
              </div>
            </div>
          </div>
        </form>
      </div>
      <Transition appear show={isOpen} as={Fragment}>
        <Dialog as="div" className="relative z-10" onClose={() => {}}>
          <Transition.Child
            as={Fragment}
            enter="ease-out duration-300"
            enterFrom="opacity-0"
            enterTo="opacity-100"
            leave="ease-in duration-200"
            leaveFrom="opacity-100"
            leaveTo="opacity-0"
          >
            <div className="fixed inset-0 bg-black bg-opacity-25" />
          </Transition.Child>
          <div className="fixed inset-0 overflow-hidden">
            <div className="flex min-h-full items-center justify-center p-4 text-center mt-2.5">
              <Transition.Child
                as={Fragment}
                enter="ease-out duration-300"
                enterFrom="opacity-0 scale-95"
                enterTo="opacity-100 scale-100"
                leave="ease-in duration-200"
                leaveFrom="opacity-100 scale-100"
                leaveTo="opacity-0 scale-95"
              >
                <Dialog.Panel className="w-auto transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    className="text-md font-medium leading-6 text-white bg-indigo-500 flex justify-center "
                  >
                    View Bank GL TypeMaster
                  </Dialog.Title>
                  <div
                    className="cursor-pointer absolute top-0 right-0 mt-2.5 mr-3 border p-1 rounded-md shadow-md border-red-500 bg-red-200 transition duration-150 ease-in-out "
                    onClick={closeModal}
                  >
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      aria-label="Close"
                      className="icon icon-tabler icon-tabler-x"
                      width={10}
                      height={10}
                      viewBox="0 0 24 24"
                      strokeWidth="2.5"
                      stroke="#dc2626"
                      fill="none"
                      strokeLinecap="round"
                      strokeLinejoin="round"
                    >
                      <path stroke="none" d="M0 0h24v24H0z" />
                      <line x1={18} y1={6} x2={6} y2={18} />
                      <line x1={6} y1={6} x2={18} y2={18} />
                    </svg>
                  </div>
                  <div className="overflow-x-auto relative shadow-md  ">
                    <div className="table-wrp block max-h-[32rem] ">
                      <table className="w-full text-sm text-left text-black dark:text-blue-100">
                        <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                          <tr>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              created Date
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              id
                            </th>

                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              processor Id
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              processor Name
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              processor Fees
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              settlement Time
                            </th>

                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Stage3 Txn Posting At Ams
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Wallet Debit Gl Account Number
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Wallet Credit Gl Account Number
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Stage3 Txn Posting At Bank
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Bank Debit Gl Account Number
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-6 whitespace-nowrap"
                            >
                              Bank Credit Gl Account Number
                            </th>
                          </tr>
                        </thead>
                        <tbody>
                          {resdata.length > 0 ? (
                            <>
                              {resdata.map((item) => (
                                <tr
                                  key={uuidv4()}
                                  className="border-b dark:border-neutral-500"
                                >
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.createdDate || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.id || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.processorId || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.processorName || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap text-end">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.processorFees || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.settlementTime || "-"}
                                    </div>
                                  </td>

                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.isStage3TxnPostingAtAms || "-"}
                                    </div>
                                  </td>

                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.walletDebitGlAccountNumber || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.walletCreditGlAccountNumber || "-"}
                                    </div>
                                  </td>

                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.isStage3TxnPostingAtBank || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.bankDebitGlAccountNumber || "-"}
                                    </div>
                                  </td>
                                  <td className="px-6 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.bankCreditGlAccountNumber || "-"}
                                    </div>
                                  </td>
                                </tr>
                              ))}
                            </>
                          ) : (
                            <tr>
                              <td
                                colSpan="12"
                                className="px-6 py-4 text-center"
                              >
                                <span className="text-sm font-medium text-gray-500">
                                  No data available.
                                </span>
                              </td>
                            </tr>
                          )}
                        </tbody>
                      </table>
                    </div>
                  </div>
                </Dialog.Panel>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>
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
