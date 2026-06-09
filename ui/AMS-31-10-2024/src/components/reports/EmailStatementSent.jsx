import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect, Fragment } from "react";
import amsApi from "../../api/amsApi";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import { XMarkIcon } from "@heroicons/react/24/solid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { Dialog, Transition } from "@headlessui/react";
import swal from "sweetalert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function EmailStatementSentData() {
  const [checked, setChecked] = useState(true);
  const [error, setError] = useState("");
  const [alldata, setAlldata] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [statementEmailStatus, setstatementEmailStatus] = useState("");
  const [statementEmailStatus1, setstatementEmailStatus1] = useState("");
  // Function to handle changes in the search input field
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [isLoadig, setisLoadig] = useState(false);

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
  const handleClick = () => {
    setStartdate("");
    setEnddata("");
    setDuration("");
  };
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
  const [list, setList] = useState({});
  const [statementtId, setstatementtId] = useState("");
  const handleSubmitData = async (statementRequestId) => {
    try {
      const plainRequest = {
        statementRequestId: statementRequestId,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getEmailStatment,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setList(response.data.emailStatement);
        setstatementtId(response.data.emailStatement.fileName);
        setstatementEmailStatus1(
          response.data.emailStatement.statementEmailStatus
        );
        openModal();
        setChecked(false);
      } else {
        handleShowError(response.data.message);
        setChecked(true);
        setList([]);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
      setChecked(true);
    }
  };

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllEmailStatmentsSearch,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.emailStatementMasterList);
        setChecked(false);
      } else {
        handleShowError(response.data.message);
        setChecked(true);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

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
      swal("please choose lesser date from To Date");
    } else {
      setisLoadig(true);
      try {
        const plainRequest = {
          frDate: startdate,
          tDate: enddate,
          frTime: "00:00:00",
          toTime: "23:59:59",
          statementEmailStatus: statementEmailStatus,
        };
        const response = await apiUtils.getPost(
          ApiPathName.getAllEmailStatments + `${itemPage}/${tcount}`,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.emailStatementMasterList);
          // handleShowSuccess(response.data.message);
          setChecked(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setAlldata([]);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };
  // sorted tabled data
  const [sortColumn, setSortColumn] = useState(""); // State to track the sorted column
  const [sortOrder, setSortOrder] = useState("asc"); // State to track sorting order
  const handleSort = (column) => {
    if (column === sortColumn) {
      // If clicking on the same column, toggle the sorting order
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
      // If clicking on a different column, set the new column and default to ascending order
      setSortColumn(column);
      setSortOrder("asc");
    }
  };
  // Sort the data based on the chosen column and order
  const sortedData = [...alldata].sort((a, b) => {
    if (sortOrder === "asc") {
      const aValue = a[sortColumn] || "";
      const bValue = b[sortColumn] || "";
      return aValue.localeCompare(bValue);
    } else {
      const aValue = a[sortColumn] || "";
      const bValue = b[sortColumn] || "";
      return bValue.localeCompare(aValue);
    }
  });
  const [isOpen, setIsOpen] = useState(false);
  // Function to open the modal
  const openModal = () => {
    setIsOpen(true);
  };

  // Function to close the modal
  const closeModal = () => {
    setIsOpen(false);
  };
  const pdfHandler = () => {
    setIsOpen(false);
    if (statementtId === "" || statementtId === null) {
      handleShowError("Statement PDF not generated for selected strID ");
    }
    if (statementEmailStatus1 === "Pending") {
      handleShowError("PDF Status Pending");
    }
  };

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
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Email Statement Sent
              </p>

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
          <div className=" md:col-span-2 lg:col-span-1  ">
            <div className="overflow-hidden shadow ">
              <div className=" px-2  sm:p-2 bg-white  ">
                <div className="grid gap-4  md:grid-cols-5  px-9">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Email Status
                    </label>
                    <select
                      name="statementEmailStatus"
                      id="statementEmailStatus"
                      value={statementEmailStatus}
                      onChange={(e) => setstatementEmailStatus(e.target.value)}
                      className="block w-full px-4 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      <option value="ALL">ALL</option>
                      <option value="Completed">Sent</option>
                      <option value="pending">Pending</option>
                    </select>
                    {error && statementEmailStatus.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select Email Status
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div>
                    <label
                      htmlFor="duration"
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
                      className="block w-full px-4 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                          className="block w-full px-4 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          placeholder=""
                        />
                        {error && startdate.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please select From Date
                          </p>
                        ) : (
                          ""
                        )}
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
                          value={enddate}
                          onChange={(e) => setEnddata(e.target.value)}
                          className="block w-full px-4 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          placeholder=""
                        />
                        {error && enddate.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please select End Date
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                    </>
                  )}
                  <div className="mt-1">
                    <button
                      title="Click Search Button"
                      type="submit"
                      onClick={handleSubmit}
                      data-modal-toggle="defaultModal"
                      className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-md py-2 px-5 border border-blue-700 rounded  shadow-lg inner"
                    >
                      <MagnifyingGlassIcon className="h-2.5 w-3" />
                    </button>
                    <button
                      title="Clear Data"
                      type="button"
                      onClick={handleClick}
                      className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 py-2 px-5 mx-2 my-3 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
                    >
                      <XMarkIcon className="h-2.5 w-3" />
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </div>
        )}
        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={alldata[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />
        <div className="overflow-x-auto relative shadow-md ">
          <div className="table-wrp block max-h-[30rem] max-w-[28rem] ">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                <th
                  scope="col"
                  className="py-1 px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("pgstatementRequestIdTxnId")}
                >
                  STR Id {renderSortArrow("statementRequestId")}
                </th>
                <th
                  scope="col"
                  className="  px-4 py-1 whitespace-nowrap text-xs"
                  onClick={() => handleSort("statementRequestDate")}
                >
                  Statement Request Date And Time
                  {renderSortArrow("statementRequestDate")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("accountType")}
                >
                  Account Type {renderSortArrow("accountType")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("accountNumber")}
                >
                  Account Number {renderSortArrow("accountNumber")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("fromDate")}
                >
                  Transaction From Date {renderSortArrow("fromDate")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("toDate")}
                >
                  Transaction To date {renderSortArrow("toDate")}
                </th>

                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("statementEmailStatus")}
                >
                  Status Of request {renderSortArrow("statementEmailStatus")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  onClick={() => handleSort("emailId")}
                >
                  Email ID{renderSortArrow("emailId")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-4 whitespace-nowrap text-xs"
                  text-xs
                  onClick={() => handleSort("statementEmailedDate")}
                >
                  Email Sent Date And Time{" "}
                  {renderSortArrow("statementEmailedDate")}
                </th>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map(
                      ({
                        statementRequestId,
                        statementRequestDate,
                        accountType,
                        accountNumber,
                        fromDate,
                        toDate,
                        statementEmailStatus,
                        emailId,
                        statementEmailedDate,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="  px-4 py-1 whitespace-nowrap text-xs">
                            <button
                              className="border-blue-300  underline  text-blue-700  focus:ring-blue-400"
                              onClick={() =>
                                handleSubmitData(statementRequestId)
                              }
                            >
                              {statementRequestId || "-"}
                            </button>
                          </td>
                          <td className="  px-4 py-1 whitespace-nowrap text-xs">
                            {statementRequestDate || "-"}
                          </td>
                          <td className="  px-4 py-1 whitespace-nowrap text-xs">
                            {accountType || "-"}
                          </td>
                          <td className="  px-4 py-1 whitespace-nowrap text-xs">
                            {accountNumber || "-"}
                          </td>
                          <td className="  px-4 py-1  whitespace-nowrap text-xs ">
                            {fromDate || "-"}
                          </td>
                          <td className="  px-4 py-1  whitespace-nowrap text-xs">
                            {toDate || "-"}
                          </td>
                          <td className="  px-4 py-1  whitespace-nowrap text-xs">
                            {statementEmailStatus || "-"}
                          </td>
                          <td className="  px-4 py-1  whitespace-nowrap text-xs">
                            {emailId || "-"}
                          </td>
                          <td className="  px-4 py-1  whitespace-nowrap text-xs">
                            {statementEmailedDate || "-"}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="12" className=" px-2 py-1 text-center">
                      <span className="text-sm font-normal text-gray-500 ">
                        No data available.
                      </span>
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </div>
      </div>

      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}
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
                    View PDF
                  </Dialog.Title>
                  <div className="mt-2">
                    <p className="text-xs text-gray-500">
                      Are you sure you want to View PDF Details ?
                    </p>
                  </div>
                  <div className=" px-9 py-1 sm:px-9 sm:flex sm:flex-row-reverse">
                    {(statementtId === "" || statementtId === null) && (
                      <button
                        className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-9 py-2 bg-white text-base font-medium text-green-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
                        onClick={pdfHandler}
                      >
                        View
                      </button>
                    )}
                    {statementtId !== undefined &&
                      statementtId !== "" &&
                      statementtId !== null && (
                        <a
                          className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-9 py-2 bg-white text-base font-medium text-green-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
                          href={statementtId}
                          target="_blank"
                          rel="noopener noreferrer"
                          onClick={pdfHandler}
                        >
                          View
                        </a>
                      )}
                    <button
                      type="button"
                      className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-9 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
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
