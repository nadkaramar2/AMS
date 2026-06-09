import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";

import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import { XMarkIcon } from "@heroicons/react/24/solid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import swal from "sweetalert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import moment from "moment";

var apiUtils = new ApiUtils();
export default function ViewTillManagerTxn() {
  const [error, setError] = useState("");
  const [alldata, setAlldata] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [isLoadig, setisLoadig] = useState(false);
  const [tillAccountNumber, settillAccountNumber] = useState("");
  const [selectionAcc, setselectionAcc] = useState("");

  const [checked, setChecked] = useState(true);
  // Filter the acceptData array based on the searchKeyword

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
    settillAccountNumber("");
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

  const [error1, setError1] = useState("");

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      handleSubmit();
    }
  }, [searchQuery]);
  const Search = async () => {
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
          ApiPathName.tillManagerTxnSearch,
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
    }
  };

  useEffect(() => {
    handleSubmit();
  }, [tcount, itemPage]);
  const handleSubmit = async (event) => {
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
          tillAccountNumber: tillAccountNumber,
          fromDate: startdate,
          toDate: enddate,
          pageSize: itemPage,
          pageNumber: tcount,
        };
        const response = await apiUtils.getPost(
          ApiPathName.viewAllTillManagerTxn,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.merchantTxnAllAccount);
          // handleShowSuccess(response.data.message);
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };

  const [sortColumn, setSortColumn] = useState(""); // State to track the sorted column
  const [sortOrder, setSortOrder] = useState("asc"); // State to track sorting order
  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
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
        <div className="w-full shadow-md mt-2">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Till Manager Transaction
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
              <div className=" px-1  sm:p-2 bg-white  ">
                <div className="grid gap-4  md:grid-cols-5  px-9">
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
                      onChange={(e) => setselectionAcc(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">ALL</option>
                      <option value="C">Custom</option>
                    </select>
                  </div>
                  {selectionAcc === "C" && (
                    <div>
                      <label
                        htmlFor="number"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Till Account Number
                        <span className="text-red-600 px-1">*</span>
                      </label>

                      <input
                        type="text"
                        id="tillAccountNumber"
                        value={tillAccountNumber}
                        onChange={(e) => settillAccountNumber(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter Till Account No "
                        autoComplete="off"
                      />
                    </div>
                  )}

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
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          placeholder=""
                        />
                        {/* {error && startdate.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please Select From Date
                          </p>
                        ) : (
                          ""
                        )} */}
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
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          placeholder=""
                        />
                        {/* {error && enddate.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please select End Date
                          </p>
                        ) : (
                          ""
                        )} */}
                      </div>
                    </>
                  )}
                  <div className=" mt-3">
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
              <div className="col-span-9 mt-4 px-2">
                <AutoPagintationReport
                  addPageperData={setItemPage}
                  addCurrentPage={setTcount}
                  searchData={setSearchQuery}
                  pagePerData={itemPage}
                  currentPage={tcount}
                  tcount={alldata[0]?.strTotalCount}
                  reCallApi={Search}
                />
              </div>
            </div>
            <div className="overflow-x-auto relative shadow-md ">
              <>
                {" "}
                <div className="table-wrp block max-h-[30rem] max-w-[19rem] ">
                  <table className="w-full  text-xs  text-left text-black dark:text-blue-100">
                    <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("associateAccountNumber")}
                      >
                        Till Account Number
                        {renderSortArrow("associateAccountNumber")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranDate")}
                      >
                        Transaction Date {renderSortArrow("tranDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1  px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("transactionType")}
                      >
                        Transaction Type {renderSortArrow("transactionType")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("transactionId")}
                      >
                        Transaction Id {renderSortArrow("transactionId")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("pgTxnId")}
                      >
                        PG Txn Id {renderSortArrow("pgTxnId")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("transactionAmount")}
                      >
                        Transaction Amount{" "}
                        {renderSortArrow("transactionAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("mscAmount")}
                      >
                        MSC Amount
                        {renderSortArrow("mscAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("mscVatAmount")}
                      >
                        MSC Vat Amount
                        {renderSortArrow("mscVatAmount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("levyFeeAmount")}
                      >
                        Levy Fee Amount
                        {renderSortArrow("levyFeeAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("convenienceFeeAmount")}
                      >
                        Convenience Fee Amount
                        {renderSortArrow("convenienceFeeAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("convenienceFeeVatAmount")}
                      >
                        Convenience Fee Vat Amount
                        {renderSortArrow("convenienceFeeVatAmount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranMode")}
                      >
                        Transaction Mode {renderSortArrow("tranMode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranSettled")}
                      >
                        Transaction Settled
                        {renderSortArrow("tranSettled")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranSettlementStatus")}
                      >
                        Transaction Settlement Status
                        {renderSortArrow("tranSettlementStatus")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranSettlementDate")}
                      >
                        Transaction Settlement Date
                        {renderSortArrow("tranSettlementDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("settledAmount")}
                      >
                        Settled Amount
                        {renderSortArrow("settledAmount")}
                      </th>

                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranHold")}
                      >
                        Transaction Hold
                        {renderSortArrow("tranHold")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranHoldAmount")}
                      >
                        Transaction Hold Amount
                        {renderSortArrow("tranHoldAmount")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("tranHoldDate")}
                      >
                        Transaction Hold Date
                        {renderSortArrow("tranHoldDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("authCode")}
                      >
                        Auth Code {renderSortArrow("authCode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("bankRefNo")}
                      >
                        Bank Ref No
                        {renderSortArrow("bankRefNo")}
                      </th>
                      <th
                        scope="col"
                        className="  px-1 py-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("entityInfo")}
                      >
                        Entity Info{renderSortArrow("entityInfo")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("entityNumber")}
                      >
                        Entity Number {renderSortArrow("entityNumber")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("paymentProcessSource")}
                      >
                        Payment Process Source
                        {renderSortArrow("paymentProcessSource")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap text-xs"
                        onClick={() => handleSort("processorSource")}
                      >
                        Processor Source
                        {renderSortArrow("processorSource")}
                      </th>
                    </thead>
                    <tbody>
                      {sortedData.length > 0 ? (
                        <>
                          {sortedData.map(
                            ({
                              associateAccountNumber,
                              tranDate,
                              transactionType,
                              transactionId,
                              pgTxnId,
                              transactionAmount,
                              mscAmount,
                              mscVatAmount,
                              levyFeeAmount,
                              convenienceFeeAmount,
                              convenienceFeeVatAmount,
                              tranMode,
                              tranSettled,
                              tranSettlementStatus,
                              tranSettlementDate,
                              settledAmount,
                              tranHold,
                              tranHoldAmount,
                              tranHoldDate,
                              authCode,
                              bankRefNo,
                              entityInfo,
                              entityNumber,
                              paymentProcessSource,
                              processorSource,
                            }) => (
                              <tr
                                key={uuidv4()}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {associateAccountNumber || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {/* {tranDate || "-"} */}
                                  {moment(tranDate).format(
                                    "DD-MM-YYYY HH:mm:ss"
                                  ) || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionType || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {transactionId || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {pgTxnId || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap  text-end text-xs">
                                  {transactionAmount || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-end text-xs ">
                                  {mscAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-end text-xs">
                                  {mscVatAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-end text-xs">
                                  {levyFeeAmount || "-"}
                                </td>
                                <td className="  px-1 py-1 text-end  whitespace-nowrap text-xs">
                                  {convenienceFeeAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1 text-end  whitespace-nowraptext-xs ">
                                  {convenienceFeeVatAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap text-xs">
                                  {tranMode || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-center text-xs">
                                  {tranSettled || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {tranSettlementStatus || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {tranSettlementDate || "-"}
                                </td>
                                <td className="  px-1 py-1 text-end whitespace-nowrap text-xs">
                                  {settledAmount || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-center  text-xs">
                                  {tranHold || "-"}
                                </td>
                                <td className="  px-1 py-1 text-end whitespace-nowrap text-xs">
                                  {tranHoldAmount.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {/* {tranHoldDate || "-"} */}
                                  {tranHoldDate === null
                                    ? "-"
                                    : moment(tranHoldDate).format(
                                        "DD-MM-YYYY HH:mm:ss.SSS"
                                      )}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {authCode || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {bankRefNo || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {entityInfo || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {entityNumber || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {paymentProcessSource || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap text-xs">
                                  {processorSource || "-"}
                                </td>
                              </tr>
                            )
                          )}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="12" className=" px-1 py-1 text-center">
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
    </AppLayout>
  );
}
