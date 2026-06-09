import React, { useState, Fragment, useRef, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";

import { v4 as uuidv4 } from "uuid";
import swal from "sweetalert";
import { useParams, useNavigate } from "react-router-dom";
import { utils, write } from "xlsx";
import { useReactToPrint } from "react-to-print";
import { Dialog, Transition } from "@headlessui/react";
import { ArrowLeftIcon, XMarkIcon } from "@heroicons/react/24/solid";
import {
  ArrowDownCircleIcon,
  MagnifyingGlassIcon,
} from "@heroicons/react/24/outline";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import moment from "moment";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function GlAccountsub() {
  const navigate = useNavigate();
  const [error1, setError1] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [error, setError] = useState("");
  const [searchQuery, setSearchQuery] = useState("");
  const { strGLAccountType } = useParams();
  const [GLAccountType, setStrGLAccountType] = useState(strGLAccountType);
  const { strAccountNumber } = useParams();
  const [AccountNumber, setAccountNumber] = useState(strAccountNumber);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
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

  const [checked, setChecked] = useState(true);
  const [dateOpen, setDateOpen] = useState(false);

  const [duration, setDuration] = useState("");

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
  const [data, setData] = useState([]);
  const AccountNo = data.map((t) => t.strAccountNumber)[0];

  // Save the Data

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      handleSubmit();
    }
  }, [searchQuery]);
  useEffect(() => {
    handleSubmit();
    setError("");
  }, [tcount, itemPage]);
  const handleSubmit = async (event) => {
    // event.preventDefault();
    if (duration === "") {
      setError(true);
    } else if (startdate > enddate) {
      swal("please choose lesser date from To Date");
    } else {
      try {
        const plainRequest = {
          fromDate: startdate,
          strAccountNumber: AccountNumber,
          strGLAccountType: GLAccountType,
          toDate: enddate,
        };
        const response = await apiUtils.getPost(
          ApiPathName.getGLAcountStatementList + `${itemPage}/${tcount}`,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setData(response.data.gLAccountStatementList);

          setChecked(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setData([]);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
        setData([]);
      }
    }
  };

  const glsearchdata = async () => {
    if (startdate === "" || enddate === "") {
      setError1(true);
    } else if (startdate > enddate) {
      swal("Please choose  Lesser Date from To Date");
    } else {
      try {
        const plainRequest = {
          keyword: searchQuery,
          fromDate: startdate,
          toDate: enddate,
        };
        const response = await apiUtils.getPost(
          ApiPathName.glAcctStatementSearch,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setData(response.data.glAccountSearchList);
          // showSuccess(response.data.message);

          setChecked(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setData([]);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };
  const handleClick = () => {
    setStartdate("");
    setEnddata("");
    setStrGLAccountType("");
    setAccountNumber("");
  };
  // Download pdf and Excel
  const conponentPDF = useRef();
  const generatePDF = useReactToPrint({
    content: () => conponentPDF.current,
    documentTitle: "TableData",
  });

  const generateExcel = (data) => {
    const worksheet = utils.json_to_sheet(data);
    const workbook = { Sheets: { data: worksheet }, SheetNames: ["data"] };
    const excelBuffer = write(workbook, { bookType: "xlsx", type: "array" });
    const blob = new Blob([excelBuffer], {
      type: "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement("a");
    a.href = url;
    a.download = "gl_account_statements.xlsx";
    a.click();
  };
  // Open Model Function
  let [isOpen, setIsOpen] = useState(false);

  function closeModal() {
    setIsOpen(false);
  }
  function openModal() {
    closeModal();
    setIsOpen(true);
  }
  const [sortOrder, setSortOrder] = useState("asc");
  const [sortColumn, setSortColumn] = useState("");
  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
      setSortColumn(column);
      setSortOrder("asc");
    }
  };
  const sortedData = data.slice(0).sort((a, b) => {
    const dateA = new Date(a.strTransactionDate);
    const dateB = new Date(b.strTransactionDate);
    const timeA = new Date("1970/01/01 " + a.txn_Time);
    const timeB = new Date("1970/01/01 " + b.txn_Time);
    if (dateA.getTime() === dateB.getTime()) {
      return sortOrder === "asc" ? timeA - timeB : timeB - timeA;
    } else {
      return sortOrder === "asc" ? dateA - dateB : dateB - dateA;
    }
  });

  const renderSortArrow = (column) => {
    const arrowStyle = {
      cursor: "pointer",
      transition: "transform 0.2s",
    };

    return (
      <span className="cursor-pointer   text-md hover:bg-blue-500  hover:text-white px-1 mx-1">
        {sortColumn === column ? (sortOrder === "asc" ? "▲" : "▼") : "⇅"}
      </span>
    );
  };

  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                GL Account Statements
              </p>
              {checked !== true && (
                <span className="flex justify-between ml-2">
                  <p className="px-1 flex ">
                    <span className="px-1 w-auto text-white text-sm">
                      Account No :
                    </span>
                    <span className="border border-black text-xs rounder-lg  w-18 black py-0.5 px-1 dark:bg-gray-700 dark:border-gray-600 dark:text-white bg-white">
                      {AccountNo}
                    </span>
                  </p>
                </span>
              )}

              <div className="py-0.5">
                <button
                  title="Click Search Button"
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

        {checked && (
          <div className=" md:col-span-2 lg:col-span-1 ">
            <form className="">
              <div className="overflow-hidden shadow ">
                <div className=" sm:p-1 bg-white ">
                  <div className="grid gap-2 md:grid-cols-3 lg:grid-cols-4 px-1 ">
                    <div>
                      <label
                        htmlFor="text"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Account Type{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        id="accountType"
                        name="accountType"
                        value={GLAccountType}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-gray-100 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter GL Account Type "
                      />
                    </div>

                    <div>
                      <label
                        htmlFor="number"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Account Number{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <div>
                        <input
                          type="text"
                          id="number"
                          disabled
                          value={AccountNumber}
                          placeholder="Enter GL Account Number "
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-gray-100 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        />
                      </div>
                    </div>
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
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                      {error && duration.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select duration
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    {dateOpen && (
                      <>
                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block  text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            Start Date
                            <span className="text-red-600 px-2">*</span>
                          </label>
                          <input
                            type="date"
                            id="startdate"
                            value={startdate}
                            onChange={(e) => setStartdate(e.target.value)}
                            className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            placeholder=""
                          />
                          {/* {error && startdate.length <= 0 ? (
                            <p className="text-red-500   text-xs font-medium">
                              Please Select Start Date
                            </p>
                          ) : (
                            ""
                          )} */}
                        </div>
                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block  text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            End Date
                            <span className="text-red-600 px-2">*</span>
                          </label>
                          <input
                            type="date"
                            id="enddate "
                            value={enddate}
                            onChange={(e) => setEnddata(e.target.value)}
                            className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            placeholder=""
                          />
                          {/* {error && enddate.length <= 0 ? (
                            <p className="text-red-500   text-xs font-medium">
                              Please Select End Date
                            </p>
                          ) : (
                            ""
                          )} */}
                        </div>
                        {/* </div> */}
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
                        onClick={handleClick}
                        className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 px-2 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
                      >
                        <XMarkIcon className="h-5  w-5" />
                      </button>
                      <button
                        title="Clcik Here to download Button"
                        onClick={() => openModal()}
                        className="inline-flex justify-center bg-green-500 hover:bg-green-700 focus:ring-2 focus:ring-green-800 focus:ring-offset-2 px-3 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-green-700 rounded"
                      >
                        <ArrowDownCircleIcon className="h-5 w-5" />
                      </button>

                      <button
                        title="Go Back"
                        type="button"
                        onClick={() => navigate(-1)}
                        className="bg-gray-500 hover:bg-gray-700 focus:ring-2 focus:ring-gray-800   focus:ring-offset-2 text-white font-md px-2 py-1 border border-gray-700 rounded  shadow-lg inner"
                      >
                        <ArrowLeftIcon className="h-5 w-5" />
                      </button>
                    </div>
                  </div>
                </div>
              </div>
            </form>
          </div>
        )}
        {data.length > 0 && (
          <>
            <div className="grid gap-2 grid-cols-12 ">
              <div className="col-span-3 flex px-2 ">
                <div className="px-4">
                  <label
                    htmlFor="startdate"
                    className="block text-xs px-2 font-semibold text-gray-700 dark:text-white"
                  >
                    Start Date
                  </label>

                  <input
                    type="date"
                    id="startdate"
                    value={startdate}
                    onChange={(e) => setStartdate(e.target.value)}
                    className="block w-32 px-3 py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                  />

                  {error1 && startdate.length <= 0 ? (
                    <p className="text-red-500   text-xs font-sm">
                      Please Select Startdate
                    </p>
                  ) : (
                    ""
                  )}
                </div>
                <div>
                  <label
                    htmlFor="enddate"
                    className="block text-xs px-2 font-semibold text-gray-700 dark:text-white"
                  >
                    End Date
                  </label>

                  <input
                    type="date"
                    id="enddate"
                    value={enddate}
                    onChange={(e) => setEnddata(e.target.value)}
                    className="block w-32 px-3 py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                  />

                  {error1 && enddate.length <= 0 ? (
                    <p className="text-red-500   text-xs font-sm">
                      Please Select enddate
                    </p>
                  ) : (
                    ""
                  )}
                </div>
              </div>
              <div className="col-span-9 mt-4 px-2">
                <AutoPagintationReport
                  addPageperData={setItemPage}
                  addCurrentPage={setTcount}
                  searchData={setSearchQuery}
                  pagePerData={itemPage}
                  currentPage={tcount}
                  tcount={data[0]?.strTotalCount}
                  reCallApi={glsearchdata}
                />
              </div>
            </div>

            <div className="overflow-x-auto relative shadow-md  ">
              <div className="table-wrp block max-h-[30rem] max-w-[30rem] ">
                <div ref={conponentPDF} style={{ width: "100%" }}>
                  <table className="w-full text-xs text-left text-clack dark:text-blue-100">
                    <thead className="w-full text-white border-b sticky top-0   bg-blue-500">
                      <th
                        scope="col"
                        className="py-1 px-6 whitespace-nowrap text-xs"
                        onClick={() => handleSort("strTransactionDate")}
                      >
                        Txn Date {renderSortArrow("strTransactionDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-10 whitespace-nowrap text-xs"
                        onClick={() => handleSort("strTxnId")}
                      >
                        Txn Id {renderSortArrow("strTxnId")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-10  whitespace-nowrap text-xs"
                        onClick={() => handleSort("strTranType")}
                      >
                        Txn Type {renderSortArrow("strTranType")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-10 whitespace-nowrap text-xs"
                        onClick={() => handleSort("strAmount")}
                      >
                        Txn Amount{renderSortArrow("strAmount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-10 whitespace-nowrap text-xs"
                        onClick={() => handleSort("strTranMode")}
                      >
                        Txn Mode {renderSortArrow("strTranMode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-10 whitespace-nowrap text-xs"
                        onClick={() => handleSort("strRef")}
                      >
                        Narration {renderSortArrow("strRef")}
                      </th>
                    </thead>
                    <tbody>
                      {sortedData.length > 0 ? (
                        <>
                          {sortedData.map(
                            ({
                              strTransactionDate,
                              strTxnId,
                              strTranType,
                              strTranMode,
                              strAmount,
                              strRef,
                            }) => (
                              <tr
                                key={uuidv4()}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="px-6 py-1 whitespace-nowrap text-xs">
                                  {/* {strTransactionDate || ""} */}
                                  {moment(strTransactionDate).format(
                                    "DD-MM-YYYY HH:mm:ss"
                                  ) || "-"}
                                </td>
                                <td className="px-10 py-1 whitespace-nowrap text-xs">
                                  {strTxnId || ""}
                                </td>
                                <td className="px-10 py-1 whitespace-nowrap text-xs">
                                  {strTranType || ""}
                                </td>
                                <td className="px-10 py-1 text-end whitespace-nowrap text-xs">
                                  {strAmount.toFixed(2) || ""}
                                </td>

                                <td className="px-10 py-1 whitespace-nowrap text-xs">
                                  {strTranMode || ""}
                                </td>
                                <td className="px-10 py-1 whitespace-nowrap text-xs">
                                  {strRef || ""}
                                </td>
                              </tr>
                            )
                          )}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="6" className="px-8 py-1 text-center">
                            <span className="text-sm font-normal text-gray-500">
                              No Data Available.
                            </span>
                          </td>
                        </tr>
                      )}
                    </tbody>
                  </table>
                </div>
              </div>
            </div>
          </>
        )}
      </div>
      {/* <MainPagination itemPageData={setItemPage} tCountData={setTcount} /> */}
      {/* Your existing code here */}

      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}

      {/* Delete model */}
      <Transition appear show={isOpen} as={Fragment}>
        <Dialog as="div" className="relative z-10" onClose={closeModal}>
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

          <div className="fixed inset-0 overflow-y-auto">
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
                <Dialog.Panel className="w-full max-w-md transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    className="text-lg font-medium leading-6 text-gray-900"
                  >
                    Download
                  </Dialog.Title>
                  <div className="mt-2">
                    <p className="text-xs text-gray-500">
                      Are you sure you want to download file's ?
                    </p>
                  </div>
                  <div className=" px-16 py-3 sm:px-16 sm:flex sm:flex-row-reverse">
                    <button
                      title="Clcik Here to Download Pdf"
                      type="button"
                      className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-16 py-2 bg-green-600 text-base font-medium text-white hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500 sm:ml-3 sm:w-auto sm:text-xs"
                      onClick={generatePDF}
                    >
                      PDF
                    </button>
                    <button
                      title="Click Here to Download Excal"
                      type="button"
                      className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-16 py-2 bg-orange-600 text-base font-medium text-white hover:bg-orange-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500 sm:ml-3 sm:w-auto sm:text-xs"
                      onClick={() => generateExcel(data)}
                    >
                      Excel
                    </button>
                    <button
                      title="Cancel Here"
                      type="button"
                      className="mt-1 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-16 py-1 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
                      onClick={closeModal}
                    >
                      Cancel
                    </button>
                  </div>
                </Dialog.Panel>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>
    </AppLayout>
  );
}
