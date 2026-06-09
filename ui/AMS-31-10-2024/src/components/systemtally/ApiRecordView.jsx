import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import AutoPagintationReport from "../../components/reports/AutoPagintationReport";
import { v4 as uuidv4 } from "uuid";
import { EyeIcon } from "@heroicons/react/24/solid";
import { Dialog, Transition } from "@headlessui/react";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import moment from "moment";
import swal from "sweetalert";

var apiUtils = new ApiUtils();
export default function ApiRecordView() {
  const secretKey = sessionStorage.getItem("secretkey");
  const [searchQuery, setSearchQuery] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [error, setError] = useState("");
  const [alldata, setalldata] = useState([]);
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [responseData, setResponseData] = useState([]);
  const [strResponseCode, setstrResponseCode] = useState("");
  const [tranId, settranId] = useState("");
  const [tranCode, settranCode] = useState("");
  const [status, setstatus] = useState("");
  const [trcode, settrcode] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [error1, setError1] = useState("");
  const [listAccountDebit, setListAccountDebit] = useState([]);
  const [listAccountCredit, setListAccountCrebit] = useState([]);
  const [listGLAccountCredit, setlistGLAccountCredit] = useState([]);
  const [listGLAccountDebit, setlistGLAccountDebit] = useState([]);
  const [listAccountMasterDebit, setlistAccountMasterDebit] = useState([]);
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
    setDuration("");
    settrcode("");

    setStartdate("");
    setEnddata("");
  };
  const [checked, setChecked] = useState(true);
  const [dateOpen, setDateOpen] = useState(false);
  useEffect(() => {
    setDuration("");
  }, [checked]);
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

  // search API
  // Dropdown Txn type

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      if (trcode === "ALL") {
        handleSubmit();
      } else if (trcode === "specific") {
        handleSubmit1();
      }
    }
  }, [searchQuery]);
  const transactiontallySearch = async () => {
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
          ApiPathName.txnTallySearch,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setalldata(response.data.txnTallySearchlist);
          // showSuccess(response.data.message);
        } else {
          handleShowError(response.data.message);
          setalldata([]);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };
  // Dropdown Response Code
  useEffect(() => {
    responseCode();
  }, []);
  const responseCode = async () => {
    try {
      const response = apiUtils.getGet(ApiPathName.getResponseCode);
      if (response.data.code === "S0000") {
        setResponseData(response.data.responseCode);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  let [isOpen2, setIsOpen2] = useState(false);
  const openModal2 = () => {
    setIsOpen2(true);
  };
  // Function to close the modal
  const closeModal2 = () => {
    setIsOpen2(false);
  };
  const [alldata1, setAlldata1] = useState([]);
  const searchTransaction = async (tranId) => {
    // openModal2();
    const plainRequest = {
      tranId: tranId,
    };

    try {
      const response = await apiUtils.getPost(
        ApiPathName.viewApiRecordByTxnId,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata1(response.data.apiDataRecord);
        setListAccountDebit(
          response.data.accountStatementObj.accountStatement[0].debitArr
        );
        setListAccountCrebit(
          response.data.accountStatementObj.accountStatement[0].creditArr
        );
        setlistGLAccountCredit(
          response.data.accountStatementObj.glAccountStatement[0].creditArr
        );
        setlistGLAccountDebit(
          response.data.accountStatementObj.glAccountStatement[0].debitArr
        );
        setlistAccountMasterDebit(response.data.accountTranMaster);
        openModal2();
        // handleShowSuccess(response.data.message);
        // setCheckpoint(1);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const handleSubmit = async (event) => {
    try {
      const plainRequest = {
        tranId: tranId,
        tranCode: trcode === "ALL" ? trcode : tranCode,
        status: status,
        tranRespCode: strResponseCode,
        fromDate: startdate,
        toDate: enddate,
      };
      const responseObject = await apiUtils.getPost(
        ApiPathName.getViewApiRecordList,
        plainRequest
      );

      if (responseObject.data.code === "S0000") {
        setalldata(responseObject.data?.getApiRecordTallyList);
      } else {
        handleShowError(responseObject.data.message);
        setalldata([]);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
      setChecked(false);
      setalldata([]);
    }
  };

  const [trancodeOpen, settrancodeOpen] = useState(false);
  const TrancodeHandler = (e) => {
    settrancodeOpen(false);
    const selectData1 = e.target.value;
    settrcode(selectData1);
    if (selectData1 === "specific") {
      settrancodeOpen(true);
      setError(true);
    }
  };
  const handleSubmit1 = (e) => {
    setError(true);
    if (trcode === "ALL") {
      handleSubmit();
    } else if (trcode === "specific") {
      handleSubmit1();
    }
  };
  // Sorted Tabled data by Date and time wise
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
  const sortedData = alldata.slice(0).sort((a, b) => {
    const dateA = new Date(a.txn_Date);
    const dateB = new Date(b.txn_Date);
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
      <span className="cursor-pointer text-md hover:bg-blue-500  hover:text-white px-1 mx-1">
        {sortColumn === column ? (sortOrder === "asc" ? "▲" : "▼") : "⇅"}
      </span>
    );
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Transaction Tally View
              </p>
              <div className="py-1">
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
          <div className="bg-white sm:rounded-md">
            {/* <form action="#" method="POST" onSubmit={handleSubmit}> */}
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className="px-4   bg-white  ">
                <div className="grid gap-4 lg:grid-cols-6 px-4">
                  <div>
                    <label
                      htmlFor="duration"
                      className="block  text-xs font-semibold text-gray-700 dark:text-white"
                    >
                      Duration
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <select
                      id="duration"
                      name="duration"
                      value={duration}
                      onChange={(e) => DurationHandler(e)}
                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                        Please select Duration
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
                          className="block text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Start Date
                          <span className="text-red-600 px-1">*</span>
                        </label>
                        <input
                          type="date"
                          id="account number "
                          value={startdate}
                          onChange={(e) => setStartdate(e.target.value)}
                          className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                          <span className="text-red-600 px-1">*</span>
                        </label>
                        <input
                          type="date"
                          value={enddate}
                          onChange={(e) => setEnddata(e.target.value)}
                          className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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

                  {tranId === "" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Tran Code
                        <span className="text-red-600 px-0.5">*</span>
                      </label>
                      <select
                        id="trcode"
                        name="trcode"
                        placeholder="trcode"
                        autoComplete="off"
                        value={trcode}
                        onChange={(e) => TrancodeHandler(e)}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="ALL">ALL</option>
                        <option value="specific">Specific</option>
                      </select>
                      {error && trcode.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select Required Value
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                  )}
                  {trancodeOpen && (
                    <div>
                      <label
                        htmlFor="number"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Enter Tran Code
                      </label>
                      <input
                        type="text"
                        id="tranCode"
                        autoComplete="off"
                        value={tranCode}
                        onChange={(e) => {
                          const value = e.target.value;
                          settranCode(value);
                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            // setErrorMessage(" Only allow numeric digits");
                          } else {
                            // setErrorMessage("");
                          }
                          setError("");
                        }}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter Tran Code"
                      />
                    </div>
                  )}
                  {trcode === "" && (
                    <div>
                      <label
                        htmlFor="number"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Enter Tran ID
                      </label>
                      <input
                        type="text"
                        id="tranId"
                        autoComplete="off"
                        value={tranId}
                        onChange={(e) => {
                          const value = e.target.value;
                          settranId(value);
                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            // setErrorMessage(" Only allow numeric digits");
                          } else {
                            // setErrorMessage("");
                          }
                          setError("");
                        }}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter Tran ID"
                      />
                    </div>
                  )}
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700 dark:text-white"
                    >
                      Status
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <select
                      id="status"
                      name="status"
                      value={status}
                      onChange={(e) => setstatus(e.target.value)}
                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                    >
                      <option value="">Select</option>
                      <option value="ALL"> ALL</option>
                      <option value="Tallied">Tallied</option>
                      <option value="UnTallied">UnTallied</option>
                      <option value="UnTalliedT">UnTalliedT</option>
                      <option value="UnTalliedA">UnTalliedA</option>
                    </select>
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700 dark:text-white"
                    >
                      Response Code
                      <span className="text-red-600 px-1">*</span>
                    </label>
                    <select
                      id="strResponseCode"
                      name="strResponseCode"
                      value={strResponseCode}
                      onChange={(e) => setstrResponseCode(e.target.value)}
                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                    >
                      <option value="">Select</option>
                      <option value="ALL"> ALL</option>
                      <option value="00">Success</option>
                      <option value="Decline">Decline</option>
                      {[...responseData].map(({ strRespCode }) => (
                        <option value={strRespCode}>
                          {strRespCode || "-"}
                        </option>
                      ))}
                    </select>
                  </div>
                  <div className="mt-3">
                    <button
                      title="Click Search Button"
                      type="submit"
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
          </div>
        )}
        {alldata.length > 0 && (
          <>
            <div className="grid gap-2 grid-cols-12 ">
              <div className="col-span-3 flex  px-2 ">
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
              <div className="col-span-9 mt-1 px-2">
                <AutoPagintationReport
                  addPageperData={setItemPage}
                  addCurrentPage={setTcount}
                  searchData={setSearchQuery}
                  pagePerData={itemPage}
                  currentPage={tcount}
                  tcount={alldata[0]?.strTotalCount}
                  reCallApi={transactiontallySearch}
                />
              </div>
            </div>

            <div className="overflow-x-auto relative shadow-md mt-1 ">
              <div className="table-wrp block  max-h-[30rem] max-w-[27rem]">
                <div>
                  <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                    <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                      <th scope="col" className="py-1 px-1 whitespace-nowrap  ">
                        Action
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("date")}
                      >
                        Date
                        {renderSortArrow("date")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("tranId")}
                      >
                        Txn Id
                        {renderSortArrow("tranId")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("tranCode")}
                      >
                        {""}
                        Tran Code
                        {renderSortArrow("tranCode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("montraTranId")}
                      >
                        Montra Tran Id
                        {renderSortArrow("montraTranId")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("tranAmount")}
                      >
                        Tran Amount
                        {renderSortArrow("tranAmount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("feeAmount")}
                      >
                        Fee Amount
                        {renderSortArrow("feeAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("vatAmount")}
                      >
                        Vat Amount
                        {renderSortArrow("vatAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("levyAmount")}
                      >
                        Levy Amount
                        {renderSortArrow("levyAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("mscFeeAmount")}
                      >
                        MSC Fee Amount
                        {renderSortArrow("mscFeeAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("mscVatAmount")}
                      >
                        MSC Vat Amount
                        {renderSortArrow("mscVatAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("convenienceFeeAmount")}
                      >
                        Convenience Fee Amount
                        {renderSortArrow("convenienceFeeAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("convenienceVatAmount")}
                      >
                        Convenience Vat Amount
                        {renderSortArrow("convenienceVatAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("agentParkedAmount")}
                      >
                        Agent Parked Amount
                        {renderSortArrow("agentParkedAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("total_amount")}
                      >
                        Total Amount
                        {renderSortArrow("total_amount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("senderAccount")}
                      >
                        Sender Account
                        {renderSortArrow("senderAccount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("recipientAccount")}
                      >
                        Recipient Account
                        {renderSortArrow("recipientAccount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("status")}
                      >
                        Status
                        {renderSortArrow("status")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("tran_resp_code")}
                      >
                        Tran Response Code
                        {renderSortArrow("tranRespCode")}
                      </th>
                    </thead>
                    <tbody>
                      {sortedData.length > 0 ? (
                        <>
                          {sortedData.map(
                            ({
                              tranId,
                              date,
                              tranCode,
                              montraTranId,
                              tranAmount,
                              feeAmount,
                              vatAmount,
                              levyAmount,
                              mscFeeAmount,
                              mscVatAmount,
                              convenienceFeeAmount,
                              convenienceVatAmount,
                              agentParkedAmount,
                              totalAmount,
                              recipientAccount,
                              senderAccount,
                              status,
                              tranRespCode,
                            }) => (
                              <tr
                                key={uuidv4()}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="px-1 whitespace-nowrap">
                                  <button
                                    className="    text-blue-700 "
                                    onClick={() => searchTransaction(tranId)}
                                  >
                                    <EyeIcon className="h-4 text-green-600" />
                                  </button>
                                </td>

                                <td className="whitespace-nowrap px-1 py-1">
                                  {/* {date || "-"} */}
                                  {moment(date).format("DD-MM-YYYY HH:mm:ss") ||
                                    "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1">
                                  {tranId || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1   ">
                                  {tranCode || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1  ">
                                  {montraTranId || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {tranAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {feeAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap  text-end px-1 py-1">
                                  {vatAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {levyAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {mscFeeAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {mscVatAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {convenienceFeeAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {convenienceVatAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {agentParkedAmount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1 text-end">
                                  {totalAmount || "-"}
                                </td>

                                <td className="whitespace-nowrap px-1 py-1">
                                  {senderAccount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1">
                                  {recipientAccount || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1">
                                  {status || "-"}
                                </td>
                                <td className="whitespace-nowrap px-1 py-1">
                                  {tranRespCode || "-"}
                                </td>
                              </tr>
                            )
                          )}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="10" className="px-7 py-1 text-center">
                            <span className="text-sm font-normal text-gray-500">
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
          </>
        )}
      </div>

      <Transition appear show={isOpen2} as={Fragment}>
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
          {Object.keys(alldata1).length > 1 && (
            <div className="fixed inset-0 overflow-auto mt-14">
              <div className="flex min-h-full items-center justify-center overflow-y-auto text-center">
                <Transition.Child
                  as={Fragment}
                  enter="ease-out duration-300"
                  enterFrom="opacity-0 scale-95"
                  enterTo="opacity-100 scale-100"
                  leave="ease-in duration-200"
                  leaveFrom="opacity-100 scale-100"
                  leaveTo="opacity-0 scale-95"
                >
                  <div className="table-wrp block   ">
                    <Dialog.Panel className="w-full max-w-96  transform overflow-hidden rounded-2xl bg-white text-left align-middle shadow-xl transition-all border-solid border-2 border-indigo-400">
                      <Dialog.Title
                        as="h2"
                        className="flex text-center font-medium leading-2 text-black  bg-white px-2 justify-between"
                      >
                        <div className=" flex  items-start mt-2 ">
                          <button
                            title="Go Back"
                            type="button"
                            onClick={closeModal2}
                            className="inline-flex justify-center rounded-md border border-gray-400 bg-white py-1 px-3 mx-4 text-xs font-medium text-black shadow-sm hover:bg-gray-200 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                          >
                            BACK
                          </button>
                        </div>
                        <div className=" flex   items-center justify-center  mt-1 text-gray-700   bg-white focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center mb-1 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800">
                          <div className="flex space-x-2 font-bold px-72  ">
                            {" "}
                            API RECORD VIEW
                          </div>
                        </div>

                        <div className="py-1">
                          <p className="px-1 text-sm ">
                            <span className="px-1 text-gray-800">
                              Transaction Tally Status:
                            </span>
                            <span className="  text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700 dark:border-gray-600 dark:text-white bg-white ">
                              {alldata1.status || "-"}
                            </span>
                          </p>
                          <p className="px-1 text-sm mt-1">
                            <span className="px-1 text-gray-800">
                              Transaction Response Code:
                            </span>
                            <span className="  text-xsm rounder-lg black py-0.5 px-2 dark:bg-gray-700 dark:border-gray-600 dark:text-white bg-white ">
                              {alldata1.tranRespCode || "-"}
                            </span>
                          </p>
                        </div>
                      </Dialog.Title>

                      <div className="overflow-x-auto relative shadow-md w-auto">
                        <div className="table-wrp block max-h-[33rem] w-auto ">
                          <table class="shadow-md rounded  w-full m-auto  ">
                            <thead className="sticky block top-0" scope="col">
                              <td className="bg-gray-100 border flex justify-between  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700">
                                <tr className="flex px-10 mt-1">
                                  <div className="flex ">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Date
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.txnDate}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex px-2">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Time
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.txnTime}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex px-4 ">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Tran Code
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.tranCode}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-96  px-3 ml-4   py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                </tr>
                              </td>
                              <td className="bg-gray-100 border flex justify-between  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700 ">
                                <tr className="flex px-10 mt-1">
                                  <div className="flex ">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Transaction Id
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.tranId}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-80  ml-5 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex px-7">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Montra Transaction Id
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.montraTranId}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-80 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                </tr>
                              </td>
                              <td className="bg-gray-100 border flex justify-between  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700  ">
                                <tr className="flex px-10 mt-1 py-1">
                                  <div className="flex ">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Sender Account No
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.senderAccount}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-auto px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Recipient Account No
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.recipientAccount}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-auto px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                </tr>
                              </td>
                            </thead>
                          </table>
                        </div>
                      </div>

                      <div className="overflow-x-auto relative shadow-md ">
                        <>
                          <div className="table-wrp block  ">
                            <table className="w-full text-xs text-center text-clack dark:text-blue-200 font-normal border-separate border-spacing-x-0.5 border-spacing-y-1">
                              <thead className="text-xs border-b sticky top-0 text-white  bg-custom-blue dark:text-white">
                                <tr>
                                  <th scope="col" className="py-1  px-1">
                                    Transaction Amount
                                  </th>
                                  <th scope="col" className="py-1  px-1">
                                    Fee Amount
                                  </th>
                                  <th scope="col" className="py-1 px-1">
                                    Vat Amount
                                  </th>
                                  <th scope="col" className="py-1  px-1">
                                    Levy Amount
                                  </th>
                                  <th scope="col" className="py-1  px-1">
                                    MSC Fee Amount
                                  </th>
                                  <th scope="col" className="py-1  px-1">
                                    MSC Vat Amount
                                  </th>

                                  <th scope="col" className="py-1  px-1">
                                    Convenience Fee Amount
                                  </th>

                                  <th scope="col" className="py-1  px-1">
                                    Convenience Vat Amount
                                  </th>

                                  <th scope="col" className="py-1  px-1">
                                    Total Amount
                                  </th>
                                </tr>
                              </thead>
                              <tbody>
                                {Object.keys(alldata1).length > 1 && (
                                  <tr className="bg-blue-100 border-b  hover:bg-blue-200 border-blue-400">
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.tranAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.feeAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900">
                                        {alldata1.vatAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900">
                                        {alldata1.levyAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.mscFeeAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.mscVatAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.mscVatAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 ">
                                        {alldata1.convenienceVatAmount}
                                      </span>
                                    </td>
                                    <td className="px-2 py-1  whitespace-nowrap text-end">
                                      <span className="text-sm font-medium text-gray-900 text-end">
                                        {alldata1.totalAmount}
                                      </span>
                                    </td>
                                  </tr>
                                )}
                              </tbody>
                            </table>
                          </div>
                        </>
                      </div>
                      <div className="overflow-x-auto relative shadow-md w-auto2">
                        <div className="table-wrp block max-h-[33rem] w-auto  ">
                          <table class="shadow-md rounded  w-full m-auto  ">
                            <thead className="sticky block top-0" scope="col">
                              <td className="bg-gray-100 border flex justify-between  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700">
                                <tr className="flex px-10  py-1">
                                  <div className="flex ">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Transfer In Amount
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.transferInAmount}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-32 px-1 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0  text-end"
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex px-3">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Transfer Out Amount
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.transferOutAmount}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-32 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0  text-end"
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex px-3">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Two Leg Transaction
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.isTwoLegTxn}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-32 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0 "
                                      placeholder=""
                                    />
                                  </div>
                                  <div className="flex">
                                    <label
                                      htmlFor="GL Account Description"
                                      className="block text-sm text-wrap font-semibold text-gray-700 dark:text-white px-2"
                                    >
                                      Agent Parked Amt
                                    </label>
                                    <input
                                      type="text"
                                      value={alldata1.agentParkedAmount}
                                      disabled
                                      // onChange={(e) => setEnddata(e.target.value)  }
                                      className="block w-32 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-300 rounded transition ease-in-out m-0  text-end"
                                      placeholder=""
                                    />
                                  </div>
                                </tr>
                              </td>
                            </thead>
                          </table>
                        </div>
                      </div>
                      {/* View Credit */}
                      <div className="overflow-x-auto relative shadow-md w-auto">
                        <div className="table-wrp block max-h-[33rem] w-auto ">
                          <table class="shadow-md rounded  w-full m-auto ">
                            <thead className="sticky block top-0" scope="col">
                              <tr className="flex text-left ">
                                <th
                                  scope="col"
                                  className=" w-full p-1 border bg-white border-r-0 border-gray-300 font-normal"
                                >
                                  <p
                                    className=" mt-auto block px-2 text-blue-600
                                   bg-blue-100 text-sm  text-center rounded font-normal"
                                  >
                                    Account Statement Entries
                                  </p>
                                  <div className=" flex bg-blue-300 justify-between px-3 text-black">
                                    <p className=" mt-auto block text-xs  rounded font-normal ">
                                      Debit (From)
                                    </p>
                                    <p className=" mt-auto block  text-xs  rounded font-normal">
                                      Credit (To)
                                    </p>
                                  </div>

                                  <div className="flex flex-row items-start justify-between   gap-1 bg-gray-200">
                                    <table className="w-full  bg-white">
                                      <thead className="text-xs border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap"
                                        >
                                          Ac No
                                        </th>
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap text-right"
                                        >
                                          Amount
                                        </th>
                                      </thead>
                                      <tbody>
                                        {listAccountDebit.length > 0 ? (
                                          listAccountDebit.map((data) => (
                                            <tr
                                              key={uuidv4()}
                                              className="border-b dark:border-neutral-500"
                                            >
                                              <td className="whitespace-nowrap px-1 py-1">
                                                <span className="text-xs text-gray-900">
                                                  {data.accountNumber || "-"}
                                                </span>
                                              </td>
                                              <td className="whitespace-nowrap px-1 py-1 text-end">
                                                <span className="text-xs text-gray-900 ">
                                                  {data.tranAmount || "-"}
                                                </span>
                                              </td>
                                            </tr>
                                          ))
                                        ) : (
                                          <tr>
                                            <td
                                              colSpan="10"
                                              className="px-9 py-1 text-center"
                                            >
                                              <span className="text-sm font-normal text-gray-500">
                                                No Accounting Entries
                                              </span>
                                            </td>
                                          </tr>
                                        )}
                                      </tbody>
                                    </table>
                                    <table className="w-full border border-gray-300 bg-white">
                                      <thead className="text-xs border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap"
                                        >
                                          Ac No
                                        </th>
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap text-end"
                                        >
                                          Amount
                                        </th>
                                      </thead>
                                      <tbody>
                                        {listAccountCredit.length > 0 ? (
                                          listAccountCredit.map((data) => (
                                            <tr
                                              key={uuidv4()}
                                              className="border-b dark:border-neutral-500"
                                            >
                                              <td className="whitespace-nowrap px-1 py-1">
                                                <span className="text-xs text-gray-900">
                                                  {data.accountNumber || "-"}
                                                </span>
                                              </td>
                                              <td className="whitespace-nowrap px-1 py-1 text-end">
                                                <span className="text-xs  text-gray-900 ">
                                                  {data.tranAmount || "-"}
                                                </span>
                                              </td>
                                            </tr>
                                          ))
                                        ) : (
                                          <tr>
                                            <td
                                              colSpan="10"
                                              className="px-9 py-1 text-center"
                                            >
                                              <span className="text-sm font-normal text-gray-500">
                                                No Accounting Entries
                                              </span>
                                            </td>
                                          </tr>
                                        )}
                                      </tbody>
                                    </table>
                                  </div>
                                </th>

                                <th
                                  scope="col"
                                  className=" w-full p-1 border bg-white border-r-0 border-gray-300 font-normal"
                                >
                                  <p className=" mt-auto block px-2  text-blue-500 bg-blue-100 text-sm text-center rounded font-norma l">
                                    GL Account Statement Entries
                                  </p>
                                  <div className=" flex bg-blue-300 justify-between px-2 text-black">
                                    <p className=" mt-auto block text-xs  rounded font-normal  ">
                                      Debit (From)
                                    </p>
                                    <p className=" mt-auto block  text-xs  rounded font-normal">
                                      Credit (To)
                                    </p>
                                  </div>
                                  <div className="flex flex-row items-start justify-between gap-1 bg-gray-200">
                                    <table className="w-full  bg-white">
                                      <thead className="text-xs border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap"
                                        >
                                          Ac No
                                        </th>
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap text-end"
                                        >
                                          Amount
                                        </th>
                                      </thead>
                                      <tbody>
                                        {listGLAccountDebit.length > 0 ? (
                                          listGLAccountDebit.map((data) => (
                                            <tr
                                              key={uuidv4()}
                                              className="border-b dark:border-neutral-500"
                                            >
                                              <td className="whitespace-nowrap px-1 py-1">
                                                <span className="text-xs text-gray-900">
                                                  {data.accountNumber || "-"}
                                                </span>
                                              </td>
                                              <td className="whitespace-nowrap px-1 py-1  text-end">
                                                <span className="text-xs text-gray-900 ">
                                                  {data.tranAmount || "-"}
                                                </span>
                                              </td>
                                            </tr>
                                          ))
                                        ) : (
                                          <tr>
                                            <td
                                              colSpan="10"
                                              className="px-9 py-1 text-center"
                                            >
                                              <span className="text-sm font-normal text-gray-500">
                                                No GL Accounting Entries
                                              </span>
                                            </td>
                                          </tr>
                                        )}
                                      </tbody>
                                    </table>
                                    <table className="w-full border border-gray-300 bg-white">
                                      <thead className="text-xs border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap"
                                        >
                                          Ac No
                                        </th>
                                        <th
                                          scope="col"
                                          className="py-1 px-1 whitespace-nowrap text-end "
                                        >
                                          Amount
                                        </th>
                                      </thead>
                                      <tbody>
                                        {listGLAccountCredit.length > 0 ? (
                                          listGLAccountCredit.map((data) => (
                                            <tr
                                              key={uuidv4()}
                                              className="border-b dark:border-neutral-500"
                                            >
                                              <td className="whitespace-nowrap px-1 py-1">
                                                <span className="text-xs  text-gray-900">
                                                  {data.accountNumber || "-"}
                                                </span>
                                              </td>
                                              <td className="whitespace-nowrap px-1 py-1 text-end">
                                                <span className="text-xs  text-gray-900">
                                                  {data.tranAmount || "-"}
                                                </span>
                                              </td>
                                            </tr>
                                          ))
                                        ) : (
                                          <tr>
                                            <td
                                              colSpan="10"
                                              className="px-9 py-1 text-center"
                                            >
                                              <span className="text-sm font-normal text-gray-500">
                                                No GL Accounting Entries
                                              </span>
                                            </td>
                                          </tr>
                                        )}
                                      </tbody>
                                    </table>
                                  </div>
                                </th>
                              </tr>
                            </thead>
                          </table>
                        </div>
                      </div>
                      <div className="overflow-x-auto relative shadow-md w-auto flex justify-center">
                        <div className="table-wrp block max-h-[33rem] w-auto">
                          <table class="shadow-md rounded  w-96 m-auto">
                            <thead className="sticky block top-0" scope="col">
                              <tr className="flex text-left">
                                <th
                                  scope="col"
                                  className=" w-full p-1 border bg-white border-r-0 border-gray-300 font-normal"
                                >
                                  <p className=" mt-auto block px-2 text-blue-600 bg-blue-100 text-sm  text-center rounded font-normal">
                                    Transaction Master Entries
                                  </p>
                                  <div className=" flex bg-blue-300 justify-between px-1 text-black">
                                    <p className=" mt-auto block text-xs  rounded font-normal ">
                                      From Account
                                    </p>
                                    <p className=" mt-auto block  text-xs  rounded font-normal px-2 ">
                                      To Account
                                    </p>
                                    <p className=" mt-auto block  text-xs rounded font-normal ">
                                      Amount
                                    </p>
                                  </div>
                                  <div className="flex">
                                    <table className="w-full text-xs text-black dark:text-blue-100  ">
                                      <tbody>
                                        {listAccountMasterDebit.map((data) => (
                                          <tr
                                            key={uuidv4()}
                                            className="border-b flex justify-between dark:border-neutral-500 "
                                          >
                                            <td className="whitespace-nowrap px-1 py-1">
                                              {data.strFrom_account_number ||
                                                "-"}
                                            </td>
                                            <td className="whitespace-nowrap  px-1 py-1">
                                              <span className="text-xs text-gray-900">
                                                {data.strTo_account_number ||
                                                  "-"}
                                              </span>
                                            </td>
                                            <td className="whitespace-nowrap  py-1 text-end  ">
                                              <span className="text-xs text-gray-900">
                                                {data.strTransaction_amount ||
                                                  "-"}
                                              </span>
                                            </td>
                                          </tr>
                                        ))}
                                      </tbody>
                                    </table>
                                  </div>
                                </th>
                              </tr>
                            </thead>
                          </table>
                        </div>
                      </div>
                    </Dialog.Panel>
                  </div>
                </Transition.Child>
              </div>
            </div>
          )}
        </Dialog>
      </Transition>
      {/* Your existing code here */}
      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}
      {/* </div> */}
    </AppLayout>
  );
}
