import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { v4 as uuidv4 } from "uuid";
import swal from "sweetalert";
import { XMarkIcon } from "@heroicons/react/24/solid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function RewardStatements() {
  const [checked, setChecked] = useState(true);
  const [dateOpen, setDateOpen] = useState(false);
  const [duration, setDuration] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [searchQuery, setSearchQuery] = useState("");
  const [checkpoint, setCheckpoint] = useState(0);
  const [itemPage, setItemPage] = useState("10");
  const [tcount, setTcount] = useState("1");
  const [custid, setCustid] = useState("");
  const [accountno, setAccountno] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [alldata, setallData] = useState([]);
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
  // dration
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

  useEffect(() => {
    handleSubmit();
    setError("");
  }, [tcount, itemPage]);
  const handleSubmit = async () => {
    if (
      startdate === "" ||
      startdate.length === 0 ||
      enddate === "" ||
      enddate.length === 0 ||
      accountno === "" ||
      custid === ""
    ) {
      setError(true);
    } else if (startdate > enddate) {
      swal("please choose lesser date from To Date");
    } else {
      try {
        const plainRequest = {
          custId: custid,
          accountNumber: accountno,
          fromDate: startdate,
          toDate: enddate,
          pageSize: itemPage,
          pageNumber: tcount,
        };
        const response = await apiUtils.getPost(
          ApiPathName.statement1,
          plainRequest
        );
    
        if (response.data.code === "S0000") {
          setallData(response.data.transactions);
          // showSuccess(response.data.message);
          setCheckpoint(1);
          setChecked(false);
        } else {
          handleShowError(response.data.message);

          setChecked(true);

          //   handleClick();
          setallData([]);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
        setallData([]);
      }
    }
  };

  const Search = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.rewardPointAccountStatementSearch,
        plainRequest
      );
      //   keyword: searchQuery,
      // };
      //      const response = await apiUtils.getPost(
      //        ApiPathName.rewardPointAccountStatementSearch
      //        plainRequest
      //      );
      if (response.data.code === "S0000") {
        setallData(response.data.rewardPointAccountStatement);
        // showSuccess(response.data.message);
        setCheckpoint(1);
        setChecked(false);
      } else {
        handleShowError(response.data.message);
        setChecked(true);
        setallData([]);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const handleClick = () => {
    setStartdate("");
    setEnddata("");
    setAccountno("");
    setCustid("");
    setError("");
    setDuration("");
  };

  // sorted table data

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

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Reward Account Statement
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
            <form className="">
              <div className="overflow-hidden shadow sm:rounded-md ">
                <div className=" px-4  sm:p-1 bg-white ">
                  <div className="grid gap-4 lg:grid-cols-4 px-5">
                    <div>
                      <label
                        htmlFor="text"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Cust Id <span className="text-red-600 px-2">*</span>
                      </label>

                      <input
                        type="text"
                        id="account number "
                        value={custid}
                        onChange={(e) => setCustid(e.target.value)}
                        autoComplete="off"
                        placeholder="Customer Id"
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      />
                      {error && custid.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Enter Custid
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
                        className="block w-full px-3 py-1 text-sm  font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        placeholder="Enter Account Number"
                      />

                      {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && accountno.length <= 0 ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Enter Account Number!
                        </p>
                      ) : null}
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
                            className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                          {error && custid.length <= 0 ? (
                            <p className="text-red-500   text-xs font-medium">
                              Please Enter From date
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
                            id="account number "
                            value={enddate}
                            onChange={(e) => setEnddata(e.target.value)}
                            className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                          {error && enddate.length <= 0 ? (
                            <p className="text-red-500   text-xs font-medium">
                              Please Enter To date
                            </p>
                          ) : (
                            ""
                          )}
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
        )}

        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={alldata[0]?.strTotalCount}
          reCallApi={Search}
        />

        {/* table */}

        <div className="bg-white overflow-x-auto relative shadow-md ">
          <div className="table-wrp block max-h-[32rem] ">
            <div>
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("transactionDate")}
                  >
                    Txn Date {renderSortArrow("transactionDate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("transactionType")}
                  >
                    Txn Type {renderSortArrow("transactionType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("transactionId")}
                  >
                    Txn Id {renderSortArrow("transactionId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("txnMode")}
                  >
                    Txn Mode {renderSortArrow("txnMode")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("transactionStatus")}
                  >
                    Txn Status {renderSortArrow("transactionStatus")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("points")}
                  >
                    Points {renderSortArrow("points")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("pointstype")}
                  >
                    Points Type {renderSortArrow("pointstype")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("pointsdescr")}
                  >
                    Points Descr {renderSortArrow("pointsdescr")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3.5 whitespace-nowrap"
                    onClick={() => handleSort("entityInfo")}
                  >
                    Entity Info {renderSortArrow("entityInfo")}
                  </th>
                </thead>

                <tbody>
                  {sortedData.length > 0 ? (
                    <>
                      {sortedData
                        .filter(
                          (data) =>
                            data.txnMode
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.transactionStatus
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.transactionId
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.transactionType
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.transactionDate
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.points
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.pointstype
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.pointsdescr
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase()) ||
                            data.entityInfo
                              .toLowerCase()
                              .includes(searchQuery.toLowerCase())
                        )
                        .map((data) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="px-3.5 py-2.5 whitespace-nowrap">
                              {data.transactionDate || "-"}
                            </td>
                            <td className="px-3.5 py-1 whitespace-nowrap">
                              {data.transactionType || "-"}
                            </td>
                            <td className="px-3.5 py-1 whitespace-nowrap">
                              {data.transactionId || "-"}
                            </td>
                            <td className="whitespace-nowrap px-3.5 py-2.5">
                              {data.txnMode || "-"}
                            </td>

                            <td className="px-3.5 py-1 whitespace-nowrap">
                              {data.transactionStatus || "-"}
                            </td>

                            <td className="px-3.5 py-1 whitespace-nowrap">
                              {data.points || "-"}
                            </td>
                            <td className="px-3.5 py-1  whitespace-nowrap">
                              {data.pointstype || "-"}
                            </td>
                            <td className="px-3.5 py-1  whitespace-nowrap">
                              {data.pointsdescr || "-"}
                            </td>

                            <td className="px-3.5 py-1 whitespace-nowrap">
                              {data.entityInfo || "-"}
                            </td>
                          </tr>
                        ))}
                    </>
                  ) : (
                    <tr>
                      <td colSpan="8" className="px-3.5 py-1 text-center">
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
        {/* <MainPagination itemPageData={setItemPage} tCountData={setTcount} /> */}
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
