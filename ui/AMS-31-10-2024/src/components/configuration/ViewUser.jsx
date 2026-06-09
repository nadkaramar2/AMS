import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { v4 as uuidv4 } from "uuid";
import Select from "react-select";
import moment from "moment";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewUserReport() {
  const [accounttype, setAccountType] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [accountno, setAccountno] = useState("");
  const [roletype, setRoletype] = useState("");
  const [alldata, setAlldata] = useState([]);
  const [acno, setAcno] = useState("");
  const [checked, setChecked] = useState(true);
  const [searchQuery, setSearchQuery] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [error, setError] = useState("");
  const [error1, setError1] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const handleClick = () => {
    setAccountType("");
    setRoletype("");
    setAccountno("");
    setAcno("");
    setStartdate("");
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
  const [type, setType] = useState([]);
  const atype = [{ strRoleName: "ALL" }, ...type];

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
  const [gllist, setGllist] = useState([]);
  const agllist = [{ strGLAccountType: "ALL" }, ...gllist];
  // Gl
  const gl = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGLAccountTypList,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setGllist(response.data.glAccountviewModels);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };
  // All
  const [all, setAll] = useState([]);
  const alla = [{ strAccountType: "ALL" }, ...all];
  const All = async () => {
    try {
      const plainRequest = {
        strParticipantId: "MON232070000001",
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllRoles,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAll(response.data.roleList);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };
  // demo
  const handleRoletypeChange = (e) => {
    setAccountType("");
    const selectedValue = e.target.value;
    setRoletype(selectedValue);
    if (selectedValue === "N") {
      Accounttype();
    } else if (selectedValue === "Y") {
      gl();
    } else if (selectedValue === "ALL") {
      All();
    }
  };
  const [accnumberOpen, setAccnumberOpenOpen] = useState(false);
  const AccountnumberHandler = (e) => {
    setAccnumberOpenOpen(false);
    const selectData1 = e.target.value;
    setAcno(selectData1);
    if (selectData1 === "custom") {
      setAccnumberOpenOpen(true);
      setError(true);
    } else {
      setAccountno("");
    }
  };
  const handleSubmit = (e) => {
    setError(true);
    if (acno === "ALL") {
      // handleSubmit1();
    } else if (acno === "custom") {
      // handleSubmit2();
    }
  };

  // Sort the data based on the chosen column and order
  const [sortColumn, setSortColumn] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");
  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
      setSortColumn(column);
      setSortOrder("asc");
    }
  };
  const sortedData = [...alldata].sort((a, b) => {
    if (sortOrder === "asc") {
      const aValue = a[sortColumn] || "";
      const bValue = b[sortColumn] || "";
      return aValue.toString().localeCompare(bValue.toString());
    } else {
      const aValue = a[sortColumn] || "";
      const bValue = b[sortColumn] || "";
      return bValue.toString().localeCompare(aValue.toString());
    }
  });
  const renderSortArrow = (column) => {
    const arrowStyle = {
      cursor: "pointer",
      transition: "transform 0.2s",
    };
    return (
      <span className="cursor-pointer text-xs hover:bg-blue-500  hover:text-white px-0.5 ">
        {sortColumn === column ? (sortOrder === "asc" ? "▲" : "▼") : "⇅"}
      </span>
    );
  };

  const customStyles = {
    control: (base) => ({
      ...base,
      height: 27,
      minHeight: 25,
    }),
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-1 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal px-4">
                View User
              </p>

              <div className=" px-10 ml-40  flex items-center justify-end  ">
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
        </div>
        {checked && (
          <div className=" md:col-span-2 lg:col-span-1">
            <form className="">
              <div className="shadow  sm:rounded-md ">
                <div className=" px-4  sm:p-1 bg-white">
                  <div className="grid gap-2 lg:grid-cols-5 px-5">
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
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Select
                      </label>
                      <select
                        name="roletype"
                        id="roletype"
                        value={roletype}
                        onChange={handleRoletypeChange}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="R">Role Wise</option>
                        <option value="U">User Wise</option>
                      </select>
                    </div>
                    {roletype === "R" ? (
                      <>
                        <div>
                          <label
                            htmlFor="text"
                            className="block  text-xs font-semibold text-gray-700 dark:text-white "
                          >
                            Role
                          </label>
                          <Select
                            className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                            styles={customStyles}
                            defaultValue={accounttype}
                            onChange={setAccountType}
                            options={atype}
                            getOptionLabel={(option) =>
                              option.strRoleName === "ALL"
                                ? `${option.strRoleName}`
                                : option.strRoleName
                            }
                            getOptionValue={(option) => `${option.strRoleName}`}
                          />
                          {error && accounttype.length <= 0 ? (
                            <p className="text-red-500   text-xs font-normal">
                              Please Enter Role
                            </p>
                          ) : (
                            ""
                          )}
                        </div>
                        <div>
                          <label
                            htmlFor="text"
                            className="block  text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            User Id{" "}
                          </label>
                          <div className="">
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={accounttype}
                              onChange={setAccountType}
                              options={agllist}
                              getOptionLabel={(option) =>
                                option.strGLAccountType === "ALL"
                                  ? "ALL"
                                  : `${option.strGLAccountType}-${option.strGLAccountDescription}`
                              }
                              getOptionValue={(option) =>
                                `${option.strGLAccountType}-${option.strGLAccountDescription}`
                              }
                            />
                          </div>
                          {error && accounttype.length <= 0 ? (
                            <p className="text-red-500   text-xs font-medium">
                              Please Enter User Id
                            </p>
                          ) : (
                            ""
                          )}
                        </div>
                      </>
                    ) : (
                      ""
                    )}
                    {roletype === "U" ? (
                      <div>
                        <label
                          htmlFor="text"
                          className="block  text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          User Id{" "}
                        </label>
                        <div className="">
                          <Select
                            className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                            styles={customStyles}
                            defaultValue={accounttype}
                            onChange={setAccountType}
                            options={agllist}
                            getOptionLabel={(option) =>
                              option.strGLAccountType === "ALL"
                                ? "ALL"
                                : `${option.strGLAccountType}-${option.strGLAccountDescription}`
                            }
                            getOptionValue={(option) =>
                              `${option.strGLAccountType}-${option.strGLAccountDescription}`
                            }
                          />
                        </div>
                        {error && accounttype.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please Enter User Id
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                    ) : (
                      ""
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
      </div>
      {alldata.length > 0 && (
        <>
          <div className="grid gap-2 grid-cols-12 py-1">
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
            </div>
            <div className="col-span-9 mt-1 px-2">
              <AutoPagintationReport
                addPageperData={setItemPage}
                addCurrentPage={setTcount}
                searchData={setSearchQuery}
                pagePerData={itemPage}
                currentPage={tcount}
                tcount={alldata[0]?.strTotalCount}
                // reCallApi={AccountinfoSearch}
              />
            </div>
          </div>

          <div className="overflow-x-auto  relative shadow-md ">
            <>
              <div className="table-wrp block max-h-[31rem] max-w-[38rem]">
                <table className=" max-h-[35rem] max-w-[38rem] text-xs  text-left text-black dark:text-blue-100">
                  <thead className="w-full text-white border-b sticky top-0   bg-blue-500 ">
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("accountOpenedDate")}
                    >
                      Account Opened Date
                      {renderSortArrow("accountOpenedDate")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("closingBalance")}
                    >
                      Closing Balance
                      {renderSortArrow("closingBalance")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstDebitTranType")}
                    >
                      First Debit Tran Type
                      {renderSortArrow("firstDebitTranType")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstDebitDate")}
                    >
                      First Debit Date
                      {renderSortArrow("firstDebitDate")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstDebitAmount")}
                    >
                      First Debit Amount
                      {renderSortArrow("firstDebitAmount")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstCreditTranType")}
                    >
                      First Credit TranType
                      {renderSortArrow("firstCreditTranType")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstCreditDate")}
                    >
                      First Credit Date
                      {renderSortArrow("firstCreditDate")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("firstCreditAmount")}
                    >
                      First Credit Amount
                      {renderSortArrow("firstCreditAmount")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastDebitTranType")}
                    >
                      Last Debit Tran Type
                      {renderSortArrow("lastDebitTranType")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastDebitDate")}
                    >
                      Last Debit Date
                      {renderSortArrow("lastDebitDate")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastDebitAmount")}
                    >
                      Last Debit Amount
                      {renderSortArrow("lastDebitAmount")}
                    </th>

                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastCreditTranType")}
                    >
                      Last Credit Tran Type
                      {renderSortArrow("lastCreditTranType")}
                    </th>

                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastCreditDate")}
                    >
                      Last Credit Date
                      {renderSortArrow("lastCreditDate")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("lastCreditAmount")}
                    >
                      Last Credit Amount
                      {renderSortArrow("lastCreditAmount")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalDebitTxnCounts")}
                    >
                      Total Debit Txn Counts
                      {renderSortArrow("totalDebitTxnCounts")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalDebitTxnAmounts")}
                    >
                      Total Debit Txn Amounts
                      {renderSortArrow("totalDebitTxnAmounts")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalCreditTxnCounts")}
                    >
                      Total Credit Txn Counts
                      {renderSortArrow("totalCreditTxnCounts")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalCreditTxnAmounts")}
                    >
                      Total Credit Txn Amounts
                      {renderSortArrow("totalCreditTxnAmounts")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalSettledTxnCount")}
                    >
                      Total Settled Txn Count
                      {renderSortArrow("totalSettledTxnCount")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1 whitespace-nowrap "
                      onClick={() => handleSort("totalSettledAmount")}
                    >
                      Total Settled Amount
                      {renderSortArrow("totalSettledAmount")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalCollectedBalance")}
                    >
                      Total Collected Balance
                      {renderSortArrow("totalCollectedBalance")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("totalTxnBalance")}
                    >
                      Total Txn Balance
                      {renderSortArrow("totalTxnBalance")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("accountStatus")}
                    >
                      Account Status
                      {renderSortArrow("accountStatus")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("dormantStatus")}
                    >
                      Dormant Status
                      {renderSortArrow("dormantStatus")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("dormantDate")}
                    >
                      Dormant Date
                      {renderSortArrow("dormantDate")}
                    </th>
                  </thead>
                  <tbody>
                    {sortedData.length > 0 ? (
                      <>
                        {sortedData.map((data) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.accountOpenedDate || "-"} */}
                              {moment(data.accountOpenedDate).format(
                                "DD-MM-YYYY HH:mm:ss"
                              ) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.closingBalance.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap ">
                              {data.firstDebitTranType || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.firstDebitDate || "-"} */}
                              {data.firstDebitDate === null
                                ? "-"
                                : moment(data.firstDebitDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>

                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.firstDebitAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap ">
                              {data.firstCreditTranType || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.firstCreditDate || "-"} */}
                              {data.firstCreditDate === null
                                ? "-"
                                : moment(data.firstCreditDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.firstCreditAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {data.lastDebitTranType || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.lastDebitDate || "-"} */}
                              {data.lastDebitDate === null
                                ? "-"
                                : moment(data.lastDebitDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.lastDebitAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {data.lastCreditTranType || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.lastCreditDate || "-"} */}
                              {data.lastCreditDate === null
                                ? "-"
                                : moment(data.lastCreditDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.lastCreditAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalDebitTxnCounts || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalDebitTxnAmounts.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalCreditTxnCounts || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalCreditTxnAmounts.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalSettledTxnCount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalSettledAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalCollectedBalance.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap text-end">
                              {data.totalTxnBalance.toFixed(2) || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {data.accountStatus || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {data.dormantStatus || "-"}
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {/* {data.dormantDate || "-"} */}
                              {data.dormantDate === null
                                ? "-"
                                : moment(data.dormantDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>
                          </tr>
                        ))}
                      </>
                    ) : (
                      <tr>
                        <td colSpan="14" className="px-1 py-1 text-center">
                          <span className="text-sm font-sm text-gray-500">
                            No Data Available.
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
