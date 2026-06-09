import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";

import { v4 as uuidv4 } from "uuid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import moment from "moment";

import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function ViewMerchantTxnStatement() {
  const [alldata, setAlldata] = useState([]);
  const [alldataTcount, setalldataTcount] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [selectionAcc, setselectionAcc] = useState("");
  const [accountno, setAccountno] = useState("");
  const [checked, setChecked] = useState(true);
  const [dateOpen, setDateOpen] = useState(false);
  const [duration, setDuration] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [searchQuery, setSearchQuery] = useState("");
  // Function to handle changes in the search input field
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  // duraration
  const yesterday = new Date();
  function remainDays(leftDate) {
    yesterday.setDate(yesterday.getDate() - leftDate);
  }
  function padTo2Digits(num) {
    return num.toString().padStart(2, "0");
  }
  function formatDate(date) {
    return [
      date.getFullYear(),
      padTo2Digits(date.getMonth() + 1),
      padTo2Digits(date.getDate()),
    ].join("-");
  }
  const current = new Date();
  const date = `${current.getFullYear()}-${String(
    current.getMonth() + 1
  ).padStart(2, "0")}-${String(current.getDate()).padStart(2, "0")}`;
  const daysInCurrentMonth = `${String(current.getDate()).padStart(2, "0")}`;
  function endOfMonth(date) {
    return new Date(date.getFullYear(), date.getMonth() + 0, 0);
  }
  function startOfMonth(date) {
    return new Date(date.getFullYear(), date.getMonth() - 1, 1);
  }
  const DurationHandler = (e) => {
    setDateOpen(false);
    const selectData = e.target.value;
    setDuration(selectData);
    if (selectData === "0") {
      setStartdate(date);
      setEnddata(date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdate(formatDate(yesterday));
      setEnddata(formatDate(yesterday));
    } else if (selectData === "7") {
      remainDays(7);
      setStartdate(formatDate(yesterday));
      setEnddata(date);
    } else if (selectData === "10") {
      remainDays(10);
      setStartdate(formatDate(yesterday));
      setEnddata(date);
    } else if (selectData === "custom") {
      setDateOpen(true);
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdate(formatDate(yesterday));
      setEnddata(date);
    } else if (selectData === "pMonth") {
      setStartdate(formatDate(startOfMonth(current)));

      setEnddata(formatDate(endOfMonth(current)));
    }
  };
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

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      handleSubmit();
    }
  }, [searchQuery]);
  useEffect(() => {
    handleSubmit();
    setError("");
  }, [tcount, itemPage]);
  const handleSubmit = async () => {
    if (
      startdate === "" ||
      startdate.length === 0 ||
      enddate === "" ||
      enddate.length === 0
    ) {
      setError(true);
    } else if (startdate > enddate) {
      handleShowError("please choose lesser Date from To Date");
    } else {
      try {
        const plainRequest = {
          accountNumber: accountno,
          fromDate: startdate,
          toDate: enddate,
          pageSize: itemPage,
          pageNumber: tcount,
        };
        const response = await apiUtils.getPost(
          ApiPathName.viewMerchantTxns,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.merchantTransactionCollectedList);

          setChecked(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setAlldata([]);
        }
      } catch (error) {
        handleShowError(
          "Sorry, The Server is Under Maintenance. Please Try Again Later"
        );
      }
    }
  };

  const Search = async () => {
    try {
      const plainRequest = { keyword: searchQuery };
      const response = await apiUtils.getPost(
        ApiPathName.viewMerchantTxnsSearch,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.merchantTransactionMasterList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Merchant Txn Statement
              </p>
              <div className="flex justify-end rounded-md border border-transparent px-1  text-sm font-medium text-white ">
                <div className="px-3 py-0.5">
                  <button
                    title="Hide and show"
                    type="submit"
                    onClick={() => setChecked(!checked)}
                    data-modal-toggle="defaultModal"
                    className="bg-blue-500 hover:bg-blue-700 focus:ring-1 focus:ring-blue-800   focus:ring-offset-2 text-white font-md  text-xs border px-1 py-1 border-blue-700 rounded  shadow-lg inner w-20"
                  >
                    {checked ? "Hide" : "Show"}
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>
        {checked && (
          <div className=" md:col-span-1 lg:col-span-1  ">
            <form className="">
              <div className="overflow-hidden shadow sm:rounded-md ">
                <div className=" px-2  bg-white ">
                  <div className="grid gap-4 lg:grid-cols-5 px-2">
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Selection
                      </label>
                      <select
                        name="selectionAcc"
                        id="selectionAcc"
                        value={selectionAcc}
                        // onChange={setAccountno}
                        onChange={(e) => setselectionAcc(e.target.value)}
                        className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        {/* <option value="">Select</option> */}
                        <option value=""> ALL </option>
                        <option value="C"> Custom </option>
                      </select>
                      {/* {error && accountno.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select Account No
                        </p>
                      ) : (
                        ""
                      )} */}
                    </div>
                    {selectionAcc === "C" && (
                      <div>
                        <label
                          htmlFor="number"
                          className="block text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Account number
                          <span className="text-red-600 px-2">*</span>
                        </label>

                        <input
                          type="text"
                          id="text"
                          autoComplete="off"
                          value={accountno}
                          // onChange={(e) => setAccountno(e.target.value)}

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
                          className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                    )}
                    <div>
                      <label
                        htmlFor="text"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Duration
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        id="duration"
                        name="duration"
                        value={duration}
                        onChange={(e) => DurationHandler(e)}
                        className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      >
                        <option value="">Select</option>
                        <option value="0">Today</option>
                        <option value="1">Yesterday</option>
                        <option value="7">Last 7 Days</option>
                        <option value="10">Last 10 Days</option>
                        <option value="cMonth">Current Month</option>
                        <option value="pMonth">Previous Month</option>
                        <option value="custom">Custom</option>
                      </select>
                    </div>
                    {dateOpen && (
                      <>
                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            Start Date
                            <span className="text-red-600 px-2">*</span>
                          </label>
                          <input
                            type="date"
                            id="account number "
                            value={startdate}
                            onChange={(e) => setStartdate(e.target.value)}
                            className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                        </div>
                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            End Date
                            <span className="text-red-600 px-2">*</span>
                          </label>
                          <input
                            type="date"
                            id="account number "
                            value={enddate}
                            onChange={(e) => setEnddata(e.target.value)}
                            className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                        </div>
                      </>
                    )}
                    <div className="mt-3">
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
                        // onClick={handleClick}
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
        )}

        {alldata.length > 0 && (
          <>
            <AutoPagintationReport
              addPageperData={setItemPage}
              addCurrentPage={setTcount}
              searchData={setSearchQuery}
              pagePerData={itemPage}
              currentPage={tcount}
              tcount={alldata[0]?.strTotalCount}
              reCallApi={Search}
            />
            <div className="overflow-x-auto relative shadow-md ">
              <>
                {" "}
                <div className="table-wrp block max-h-[31rem] max-w-[27rem] ">
                  <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                    <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        Merchant Account Number
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                      >
                        Till Manager
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                      >
                        Transactions Date
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        Transactions Id
                      </th>
                      <th
                        scope="col"
                        className="  px-1 py-1 whitespace-nowrap text-xs"
                      >
                        Transactions Status
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        Transactions Mode
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1   whitespace-nowrap text-xs"
                      >
                        PG Transactions Id
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                      >
                        Amount
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        MSC Amount
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        Transaction Type
                      </th>

                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                      >
                        Entity Info
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        Entity No
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                      >
                        CID
                      </th>
                    </thead>
                    <tbody>
                      {alldata.length > 0 ? (
                        <>
                          {alldata.map(
                            ({
                              accountNumber,
                              associateAccountNumber,
                              transactionId,
                              transactionStatus,
                              transactionMode,
                              pgTxnId,
                              amount,
                              mscAmount,
                              transactionType,
                              transactionDate,
                              entityInfo,
                              entityNumber,
                              cid,
                            }) => (
                              <tr
                                key={uuidv4()}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {accountNumber || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-xs ">
                                  {associateAccountNumber || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {/* {transactionDate || "-"} */}
                                  {moment(transactionDate).format(
                                    "DD-MM-YYYY HH:mm:ss"
                                  ) || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionId || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionStatus || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionMode || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {pgTxnId || "-"}
                                </td>
                                <td className="  px-1 py-1 text-right whitespace-nowrap text-xs">
                                  {amount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1 text-right whitespace-nowrap text-xs ">
                                  {mscAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionType || "-"}
                                </td>

                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {entityInfo || "-"}
                                </td>

                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {entityNumber || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {cid || "-"}
                                </td>
                              </tr>
                            )
                          )}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="10" className=" px-6 py-1 text-center">
                            <span className="text-sm font-normal text-gray-500 ">
                              No data available.
                            </span>
                          </td>
                        </tr>
                      )}
                    </tbody>
                  </table>
                </div>
              </>
            </div>
          </>
        )}
      </div>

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

// import AppLayout from "../../layout/AppLayout";
// import React, { useState, useEffect } from "react";
// import { v4 as uuidv4 } from "uuid";
// import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
// import { XMarkIcon } from "@heroicons/react/24/solid";
// import CustomAlert from "../../layout/CustomAlert";
// import AutoPagintationReport from "./AutoPagintationReport";
// import { ApiPathName } from "../../api/ApiPathName";
// import { ApiUtils } from "../../utils/ApiUtils";

// var apiUtils = new ApiUtils();
// export default function ViewMerchantTxnStatement() {
//   const [alldata, setAlldata] = useState([]);
//   const [alldataTcount, setalldataTcount] = useState("");
//   const [startdate, setStartdate] = useState("");
//   const [enddate, setEnddata] = useState("");
//   const [selectionAcc, setselectionAcc] = useState("");
//   const [accountno, setAccountno] = useState("");
//   const [checked, setChecked] = useState(true);
//   const [dateOpen, setDateOpen] = useState(false);
//   const [duration, setDuration] = useState("");
//   const [error, setError] = useState("");
//   const [errorMessage, setErrorMessage] = useState("");
//   const [checkpoint, setCheckpoint] = useState(0);
//   const [searchQuery, setSearchQuery] = useState("");
//   // Function to handle changes in the search input field
//   const [itemPage, setItemPage] = useState(20);
//   const [tcount, setTcount] = useState(1);
//   // duraration
//   const yesterday = new Date();
//   function remainDays(leftDate) {
//     yesterday.setDate(yesterday.getDate() - leftDate);
//   }
//   function padTo2Digits(num) {
//     return num.toString().padStart(2, "0");
//   }
//   function formatDate(date) {
//     return [
//       date.getFullYear(),
//       padTo2Digits(date.getMonth() + 1),
//       padTo2Digits(date.getDate()),
//     ].join("-");
//   }
//   const current = new Date();
//   const date = `${current.getFullYear()}-${String(
//     current.getMonth() + 1
//   ).padStart(2, "0")}-${String(current.getDate()).padStart(2, "0")}`;
//   const daysInCurrentMonth = `${String(current.getDate()).padStart(2, "0")}`;
//   function endOfMonth(date) {
//     return new Date(date.getFullYear(), date.getMonth() + 0, 0);
//   }
//   function startOfMonth(date) {
//     return new Date(date.getFullYear(), date.getMonth() - 1, 1);
//   }
//   const DurationHandler = (e) => {
//     setDateOpen(false);
//     const selectData = e.target.value;
//     setDuration(selectData);
//     if (selectData === "0") {
//       setStartdate(date);
//       setEnddata(date);
//     } else if (selectData === "1") {
//       remainDays(1);
//       setStartdate(formatDate(yesterday));
//       setEnddata(formatDate(yesterday));
//     } else if (selectData === "7") {
//       remainDays(7);
//       setStartdate(formatDate(yesterday));
//       setEnddata(date);
//     } else if (selectData === "10") {
//       remainDays(10);
//       setStartdate(formatDate(yesterday));
//       setEnddata(date);
//     } else if (selectData === "custom") {
//       setDateOpen(true);
//     } else if (selectData === "cMonth") {
//       remainDays(parseInt(daysInCurrentMonth) - 1);
//       setStartdate(formatDate(yesterday));
//       setEnddata(date);
//     } else if (selectData === "pMonth") {
//       setStartdate(formatDate(startOfMonth(current)));

//       setEnddata(formatDate(endOfMonth(current)));
//     }
//   };
//   const [showAlert, setShowAlert] = useState(false);
//   const [alertTitle, setAlertTitle] = useState("");
//   const [alertMessage, setAlertMessage] = useState("");
//   const [alertType, setAlertType] = useState("");
//   const handleShowSuccess = (resMessage) => {
//     setAlertTitle("Alert");
//     setAlertMessage(resMessage);
//     setAlertType("blue");
//     setShowAlert(true);
//   };
//   const handleShowError = (resMessage) => {
//     setAlertTitle("Error");
//     setAlertMessage(resMessage);
//     setAlertType("red");
//     setShowAlert(true);
//   };
//   const handleCloseAlert = () => {
//     setShowAlert(false);
//   };
//   useEffect(() => {
//     handleSubmit();
//     setError("");
//   }, [tcount, itemPage]);
//   const handleSubmit = async () => {
//     if (
//       startdate === "" ||
//       startdate.length === 0 ||
//       enddate === "" ||
//       enddate.length === 0
//     ) {
//       setError(true);
//     } else if (startdate > enddate) {
//       handleShowError("please choose lesser Date from To Date");
//     } else {
//       try {
//         const plainRequest = {
//           accountNumber: accountno,
//           fromDate: startdate,
//           toDate: enddate,
//           pageSize: itemPage,
//           pageNumber: tcount,
//         };
//         const response = await apiUtils.getPost(
//           ApiPathName.viewMerchantTxns,
//           plainRequest
//         );
//         if (response.data.code === "S0000") {
//           setAlldata(response.data.merchantTransactionCollectedList);
//           setalldataTcount(response.data.transactionCount);
//           setCheckpoint(1);
//           setChecked(false);
//         } else {
//           handleShowError(response.data.message);
//           setChecked(true);
//           setAlldata([]);
//         }
//       } catch (error) {
//         handleShowError(
//           "Sorry, The Server is Under Maintenance. Please Try Again Later"
//         );
//       }
//     }
//   };
//   return (
//     <AppLayout>
//       <div className="max-w-full mx-auto h-full scale-96">
//         <div className="w-full shadow-md mt-2 bg-blue-200">
//           <div className="px-1 sm:px-1 bg-blue-800">
//             <div className=" flex  items-center justify-between">
//               <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
//                 View Merchant Txn Statement
//               </p>
//               <div className="flex justify-end rounded-md border border-transparent px-1  text-sm font-medium text-white ">
//                 <div className="px-3 py-0.5">
//                   <button
//                     title="Hide and show"
//                     type="submit"
//                     onClick={() => setChecked(!checked)}
//                     data-modal-toggle="defaultModal"
//                     className="bg-blue-500 hover:bg-blue-700 focus:ring-1 focus:ring-blue-800   focus:ring-offset-2 text-white font-md  text-xs border px-1 py-1 border-blue-700 rounded  shadow-lg inner w-20"
//                   >
//                     {checked ? "Hide" : "Show"}
//                   </button>
//                 </div>
//               </div>
//             </div>
//           </div>
//         </div>
//         {checked && (
//           <div className=" md:col-span-1 lg:col-span-1  ">
//             <form className="">
//               <div className="overflow-hidden shadow sm:rounded-md ">
//                 <div className=" px-2  bg-white ">
//                   <div className="grid gap-4 lg:grid-cols-5 px-2">
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         Selection
//                       </label>
//                       <select
//                         name="selectionAcc"
//                         id="selectionAcc"
//                         value={selectionAcc}
//                         // onChange={setAccountno}
//                         onChange={(e) => setselectionAcc(e.target.value)}
//                         className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       >
//                         {/* <option value="">Select</option> */}
//                         <option value=""> ALL </option>
//                         <option value="C"> Custom </option>
//                       </select>
//                       {/* {error && accountno.length <= 0 ? (
//                         <p className="text-red-500   text-xs font-medium">
//                           Please Select Account No
//                         </p>
//                       ) : (
//                         ""
//                       )} */}
//                     </div>
//                     {selectionAcc === "C" && (
//                       <div>
//                         <label
//                           htmlFor="number"
//                           className="block text-xs font-semibold text-gray-700 dark:text-white"
//                         >
//                           Account number
//                           <span className="text-red-600 px-2">*</span>
//                         </label>

//                         <input
//                           type="text"
//                           id="text"
//                           autoComplete="off"
//                           value={accountno}
//                           // onChange={(e) => setAccountno(e.target.value)}

//                           onChange={(e) => {
//                             const value = e.target.value;

//                             setAccountno(value);

//                             const regex = /^[0-9]*$/;

//                             if (!regex.test(value)) {
//                               setErrorMessage(
//                                 " Only allow numeric digits"

//                                 // "Please enter only numeric values"
//                               );
//                             } else {
//                               setErrorMessage("");
//                             }

//                             setError("");
//                           }}
//                           onBlur={() => {
//                             if (accountno.length === 0) {
//                               setError("Please enter Account Number!");

//                               setErrorMessage("");
//                             }
//                           }}
//                           className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
//                           placeholder="Enter Account Number"
//                         />

//                         {errorMessage ? (
//                           <p className="text-red-500 text-xs font-medium">
//                             {errorMessage}
//                           </p>
//                         ) : error && accountno.length <= 0 ? (
//                           <p className="text-red-500 text-xs font-medium">
//                             Please enter Account Number!
//                           </p>
//                         ) : null}
//                       </div>
//                     )}
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block  text-xs font-semibold text-gray-700 dark:text-white"
//                       >
//                         Duration
//                         <span className="text-red-600 px-2">*</span>
//                       </label>
//                       <select
//                         id="duration"
//                         name="duration"
//                         value={duration}
//                         onChange={(e) => DurationHandler(e)}
//                         className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
//                       >
//                         <option value="">Select</option>
//                         <option value="0">Today</option>
//                         <option value="1">Yesterday</option>
//                         <option value="7">Last 7 Days</option>
//                         <option value="10">Last 10 Days</option>
//                         <option value="cMonth">Current Month</option>
//                         <option value="pMonth">Previous Month</option>
//                         <option value="custom">Custom</option>
//                       </select>
//                     </div>
//                     {dateOpen && (
//                       <>
//                         <div>
//                           <label
//                             htmlFor="GL Account Description"
//                             className="block text-xs font-semibold text-gray-700 dark:text-white"
//                           >
//                             Start Date
//                             <span className="text-red-600 px-2">*</span>
//                           </label>
//                           <input
//                             type="date"
//                             id="account number "
//                             value={startdate}
//                             onChange={(e) => setStartdate(e.target.value)}
//                             className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
//                           />
//                         </div>
//                         <div>
//                           <label
//                             htmlFor="GL Account Description"
//                             className="block text-xs font-semibold text-gray-700 dark:text-white"
//                           >
//                             End Date
//                             <span className="text-red-600 px-2">*</span>
//                           </label>
//                           <input
//                             type="date"
//                             id="account number "
//                             value={enddate}
//                             onChange={(e) => setEnddata(e.target.value)}
//                             className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
//                           />
//                         </div>
//                       </>
//                     )}
//                     <div className="mt-3">
//                       <button
//                         title="Click Search Button"
//                         type="button"
//                         onClick={handleSubmit}
//                         data-modal-toggle="defaultModal"
//                         className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-md px-2 py-1 border border-blue-700 rounded  shadow-lg inner"
//                       >
//                         <MagnifyingGlassIcon className="h-5 w-5" />
//                       </button>
//                       <button
//                         title="Clear Data"
//                         type="button"
//                         // onClick={handleClick}
//                         className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 px-2 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
//                       >
//                         <XMarkIcon className="h-5  w-5" />
//                       </button>
//                     </div>
//                   </div>
//                 </div>
//               </div>
//             </form>
//           </div>
//         )}
//         {alldata.length > 0 && (
//           <>
//             {/* <AutoPagintation
//               addPageperData={setItemPage}
//               addCurrentPage={setTcount}
//               pagePerData={itemPage}
//               currentPage={tcount}
//               tcount={parseInt(alldataTcount)}
//               reCallApi={handleSubmit}
//             /> */}
//             <AutoPagintationReport
//               addPageperData={setItemPage}
//               addCurrentPage={setTcount}
//               searchData={setSearchQuery}
//               pagePerData={itemPage}
//               currentPage={tcount}
//               tcount={parseInt(alldataTcount)}
//               reCallApi={handleSubmit}
//             />
//             <div className="overflow-x-auto relative shadow-md ">
//               <>
//                 {" "}
//                 <div className="table-wrp block max-h-[32rem] max-w-[27rem] ">
//                   <table className="w-full text-xs  text-left text-black dark:text-blue-100">
//                     <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
//                       <th scope="col" className="py-1 px-1 whitespace-nowrap">
//                         Merchant Account Number
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Till Manager
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Transactions Date
//                       </th>
//                       <th scope="col" className="py-1 px-1 whitespace-nowrap">
//                         Transactions Id
//                       </th>
//                       <th scope="col" className="  px-1 py-1 whitespace-nowrap">
//                         Transactions Status
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Transactions Mode
//                       </th>
//                       <th
//                         scope="col"
//                         className="py-1   px-1   whitespace-nowrap"
//                       >
//                         PG Transactions Id
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Amount
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         MSC Amount
//                       </th>
//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Transaction Type
//                       </th>

//                       <th scope="col" className="py-1   px-1 whitespace-nowrap">
//                         Entity Info
//                       </th>
//                       <th scope="col" className="py-1 px-1 whitespace-nowrap">
//                         Entity No
//                       </th>
//                       <th scope="col" className="py-1 px-1 whitespace-nowrap">
//                         CID
//                       </th>
//                     </thead>
//                     <tbody>
//                       {alldata.length > 0 ? (
//                         <>
//                           {alldata.map(
//                             ({
//                               accountNumber,
//                               associateAccountNumber,
//                               transactionId,
//                               transactionStatus,
//                               transactionMode,
//                               pgTxnId,
//                               amount,
//                               mscAmount,
//                               transactionType,
//                               transactionDate,
//                               entityInfo,
//                               entityNumber,
//                               cid,
//                             }) => (
//                               <tr
//                                 key={uuidv4()}
//                                 className="border-b dark:border-neutral-500"
//                               >
//                                 <td className="  px-1 py-1  whitespace-nowrap ">
//                                   {accountNumber || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1  whitespace-nowrap ">
//                                   {associateAccountNumber || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1  whitespace-nowrap ">
//                                   {transactionDate || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 whitespace-nowrap">
//                                   {transactionId || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 whitespace-nowrap">
//                                   {transactionStatus || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 whitespace-nowrap">
//                                   {transactionMode || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1  whitespace-nowrap">
//                                   {pgTxnId || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 text-right whitespace-nowrap ">
//                                   {amount.toFixed(2) || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 text-right whitespace-nowrap ">
//                                   {mscAmount.toFixed(2) || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 whitespace-nowrap ">
//                                   {transactionType || "-"}
//                                 </td>

//                                 <td className="  px-1 py-1 whitespace-nowrap ">
//                                   {entityInfo || "-"}
//                                 </td>

//                                 <td className="  px-1 py-1  whitespace-nowrap ">
//                                   {entityNumber || "-"}
//                                 </td>
//                                 <td className="  px-1 py-1 whitespace-nowrap ">
//                                   {cid || "-"}
//                                 </td>
//                               </tr>
//                             )
//                           )}
//                         </>
//                       ) : (
//                         <tr>
//                           <td colSpan="10" className=" px-6 py-1 text-center">
//                             <span className="text-sm font-normal text-gray-500 ">
//                               No data available.
//                             </span>
//                           </td>
//                         </tr>
//                       )}
//                     </tbody>
//                   </table>
//                 </div>
//               </>
//             </div>
//           </>
//         )}
//       </div>
//       {/* <MainPagination itemPageData={setItemPage} tCountData={setTcount} /> */}
//       {/* Your existing code here */}

//       {showAlert && (
//         <CustomAlert
//           title={alertTitle}
//           message={alertMessage}
//           type={alertType}
//           onClose={handleCloseAlert}
//         />
//       )}
//     </AppLayout>
//   );
// }
