import React, { useState, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import { Dialog, Transition } from "@headlessui/react";
import { v4 as uuidv4 } from "uuid";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function AddBankGLMaster() {
  const [accounttype, setAccounttype] = useState("");
  const [accountnumber, setAccountnumber] = useState("");
  const [accountdescr, setAccountdescr] = useState("");
  const [accountname, setAccountName] = useState("");
  const [bankcode, setBankCode] = useState("");
  const [branchcode, setBranchCode] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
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

  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      accounttype === "" ||
      accountnumber === "" ||
      accountname === "" ||
      accountdescr === ""
    ) {
      setError(true);
    } else {
      try {
        const plainRequest = {
          participantId: participantID,
          accountType: accounttype,
          accountNumber: accountnumber,
          accountDescr: accountdescr,
          accountName: accountname,
          bankCode: bankcode,
          branchCode: branchcode,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveBankGLTypeMaster,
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

  const handleClick = () => {
    setAccounttype("");
    setAccountnumber("");
    setAccountdescr("");
    setAccountName("");
    setBankCode("");
    setBranchCode("");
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

  const [data, setData] = useState([]);

  // useEffect(() => {
  //   View();
  // }, []);

  const View = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.viewBankGLTypeMaster,
        plainRequest
      );

      if (response.data.code == "S0000") {
        setData(response.data.viewBankGLTypelist);
        openModal();
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Add Bank GL Master
              </p>
            </div>
          </div>
        </div>

        <div className=" bg-white sm:rounded-md">
          <form className="" onSubmit={handleSubmit}>
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className="px-4  sm:p-2 bg-white">
                <div className="grid gap-4  md:grid-cols-1  px-4 ">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-16 text-sm font-normal text-gray-700 bg-white"
                    >
                      Account Type
                      <span className="text-red-600 ">*</span>
                    </label>
                    <input
                      type="text"
                      id="accounttype"
                      value={accounttype}
                      onChange={(e) => setAccounttype(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded-md transition ease-in-out m-0"
                      placeholder="Enter Account Type"
                      autoComplete="off"
                    />
                    {error && accounttype.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Enter Account Type
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-10 text-sm font-normal text-gray-700 bg-white"
                    >
                      Account Number
                      <span className="text-red-600 px-0.5">*</span>
                    </label>
                    <input
                      type="text"
                      id="AccountNumber"
                      disabled={!accounttype}
                      value={accountnumber}
                      onChange={(e) => {
                        const value = e.target.value;
                        setAccountnumber(value);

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
                        if (accountnumber.length === 0) {
                          setError(" Please Enter Account Number");
                          setErrorMessage("");
                        }
                      }}
                      // onChange={(e) => setAccountnumber(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded-md transition ease-in-out m-0"
                      placeholder="Enter Account Number"
                      autoComplete="off"
                    />
                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && accountnumber.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Enter Account Number
                      </p>
                    ) : null}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-4  text-sm font-normal text-gray-700 bg-white "
                    >
                      Account Description
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <input
                      type="text"
                      id="accountdescr"
                      disabled={!accountnumber}
                      value={accountdescr}
                      onChange={(e) => setAccountdescr(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Account Description"
                      autoComplete="off"
                    />
                    {error && accountdescr.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Account Description
                      </p>
                    ) : (
                      ""
                    )}
                  </div>

                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-12  text-sm font-normal text-gray-700 bg-white "
                    >
                      Account Name
                      <span className="text-red-600 px-1.5">*</span>
                    </label>
                    <input
                      type="text"
                      id="accountname"
                      disabled={!accountdescr}
                      value={accountname}
                      onChange={(e) => setAccountName(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Account Name"
                      autoComplete="off"
                    />
                    {error && accountname.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Account Name
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-20  text-sm font-normal text-gray-700 bg-white "
                    >
                      Bank Code
                      <span className="px-1.5"></span>
                    </label>
                    <input
                      type="text"
                      id="bankcode"
                      // disabled={!accountname}
                      value={bankcode}
                      onChange={(e) => setBankCode(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Bank Code"
                      autoComplete="off"
                    />
                    {error && bankcode.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Bank Code
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-1 py-1 mr-16  text-sm font-normal text-gray-700 bg-white "
                    >
                      Branch Code
                      <span className="px-2"></span>
                    </label>
                    <input
                      type="text"
                      id="BranchCode"
                      // disabled={!bankcode}
                      value={branchcode}
                      onChange={(e) => setBranchCode(e.target.value)}
                      className="block w-60 px-1 py-1 sm:text-xs  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Branch Code"
                      autoComplete="off"
                    />
                  </div>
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
          </form>
        </div>
      </div>

      {/* dailog box */}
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
            <div className="flex min-h-full items-center justify-center p-4 text-center">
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
                    <div className="table-wrp block max-h-[27rem] ">
                      <table className="w-full text-sm text-left text-black dark:text-blue-100">
                        <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                          <tr>
                            <th
                              scope="col"
                              className="py-1.5 px-4 whitespace-nowrap"
                            >
                              id
                            </th>

                            <th
                              scope="col"
                              className="py-1.5 px-4 whitespace-nowrap"
                            >
                              account Type
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-4 whitespace-nowrap"
                            >
                              account Number
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-5 whitespace-nowrap"
                            >
                              account Description
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-5 whitespace-nowrap"
                            >
                              account Name
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-5 whitespace-nowrap"
                            >
                              bank Code
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-5 whitespace-nowrap"
                            >
                              branch Code
                            </th>
                            <th
                              scope="col"
                              className="py-1.5 px-5 whitespace-nowrap"
                            >
                              Account Opened Date
                            </th>
                          </tr>
                        </thead>
                        <tbody>
                          {data.length > 0 ? (
                            <>
                              {data.map((item) => (
                                <tr
                                  key={uuidv4()}
                                  className="border-b dark:border-neutral-500"
                                >
                                  <td className="px-4 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.id || "-"}
                                    </div>
                                  </td>

                                  <td className="px-4 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.accountType || "-"}
                                    </div>
                                  </td>
                                  <td className="px-4 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.accountNumber || "-"}
                                    </div>
                                  </td>
                                  <td className="px-5 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.accountDescr || "-"}
                                    </div>
                                  </td>
                                  <td className="px-5 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.accountName || "-"}
                                    </div>
                                  </td>
                                  <td className="px-5 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.bankCode || "-"}
                                    </div>
                                  </td>
                                  <td className="px-5 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.branchCode || "-"}
                                    </div>
                                  </td>
                                  <td className="px-5 py-1.5 whitespace-nowrap">
                                    <div className="text-sm font-medium text-gray-900">
                                      {item.accountOpenedDate || "-"}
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
