import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import swal from "sweetalert";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import AutoPagintationReport from "./AutoPagintationReport";
import { v4 as uuidv4 } from "uuid";
import { Dialog, Transition } from "@headlessui/react";
import { EyeIcon } from "@heroicons/react/24/solid";
import { NavLink } from "react-router-dom";
import Select from "react-select";
import moment from "moment";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewAccountsInfo() {
  const [accounttype, setAccountType] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [accountno, setAccountno] = useState("");
  const [gltype, setGltype] = useState("");
  const [alldata, setAlldata] = useState([]);
  console.log(alldata);
  const [acno, setAcno] = useState("");
  const [isLoadig, setisLoadig] = useState(false);
  const [checked, setChecked] = useState(true);
  const [errorMessage, setErrorMessage] = useState("");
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
    setGltype("");
    setAccountno("");
    setAcno("");
    setStartdate("");
    setEnddata("");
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
  const atype = [{ strAccountType: "ALL" }, ...type];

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
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAccType,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAll(response.data.glAccountTypeMasters);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };
  // demo
  const handleGltypeChange = (e) => {
    setAccountType("");
    const selectedValue = e.target.value;
    setGltype(selectedValue);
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
      handleSubmit1();
    } else if (acno === "custom") {
      handleSubmit2();
    }
  };

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      if (acno === "ALL") {
        handleSubmit1();
      } else if (acno === "custom") {
        handleSubmit2();
      }
    }
  }, [searchQuery]);

  // Table

  const AccountinfoSearch = async () => {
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
          ApiPathName.accountInfoStatementSearch + `${itemPage}/${tcount}`,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setAlldata(response.data.accountInfoMaster);
          setChecked(true);
        } else {
          handleShowError(response.data.message);
          setChecked(false);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };

  useEffect(() => {
    handleSubmit1();
    setError("");
  }, [tcount, itemPage]);
  const handleSubmit1 = async () => {
    if (gltype === "" || acno === "" || accounttype === "") {
      setError(true);
    } else {
      setisLoadig(true);
      try {
        const plainRequest = {
          isGlAccount: gltype,
          // accountType: accounttype,
          accountType:
            gltype === "Y"
              ? accounttype.strGLAccountType
              : accounttype.strAccountType,
          accountNumber: acno,
        };
        const response = await apiUtils.getPost(
          ApiPathName.viewAccountsInfoData + `${itemPage}/${tcount}`,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setAlldata(response.data.accountInfoMasterList);
          console.log("res" + response.data.accountInfoMasterList);

          setChecked(false);
          setisLoadig(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setAlldata([]);
          setisLoadig(false);
        }
      } catch (error) {
        handleShowError(
          "Sorry, The Server is Under Maintenance. Please Try Again Later"
        );
        setAlldata([]);
        setisLoadig(false);
      }
    }
  };
  useEffect(() => {
    handleSubmit2();
    setError("");
  }, [tcount, itemPage]);
  const handleSubmit2 = async () => {
    if (gltype === "" || accountno === "" || accounttype === "") {
      setError(true);
    } else {
      setisLoadig(true);
      try {
        const plainRequest = {
          isGlAccount: gltype,
          accountType:
            gltype === "Y"
              ? accounttype.strGLAccountType
              : accounttype.strAccountType,
          accountNumber: accountno,
        };
        const response = await apiUtils.getPost(
          ApiPathName.viewAccountsInfoData + `${itemPage}/${tcount}`,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.accountInfoMasterList);

          setChecked(false);
          setisLoadig(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setAlldata([]);
          setisLoadig(false);
        }
      } catch (error) {
        handleShowError(
          "Sorry, the Server is Under Maintenance. Please Try Again  Later"
        );
        setAlldata([]);
        setisLoadig(false);
      }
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
  const [alldata1, setAlldata1] = useState({});

  const searchTransaction = async (accountNumber) => {
    openModal2();
    try {
      const plainRequest = {
        accountNumber: accountNumber,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAccountsInfoData,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata1(response.data.accountInfoData);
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
  let [isOpen2, setIsOpen2] = useState(false);
  const openModal2 = () => {
    setIsOpen2(true);
  };
  // Function to close the modal
  const closeModal2 = () => {
    setIsOpen2(false);
  };
  const [alldata3, setAlldata3] = useState([]);
  let [isOpen, setIsOpen] = useState(false);
  function closeModal() {
    setIsOpen(false);
  }
  function openModal() {
    setIsOpen(true);
  }
  const Viewlimit = async (accountNumber) => {
    openModal();
    try {
      const plainRequest = {
        strAccountNo: accountNumber,
      };
      const response = await apiUtils.getPost(
        ApiPathName.viewTierlimit,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata3(response.data.viewLimitTierAccountMaster);
        openModal();
        // handleShowSuccess(response.data.message);
        // setCheckpoint(1);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  const custId = alldata1.custId;
  const accountType = alldata1.accountType;
  const accountNumber = alldata1.accountNumber;
  const accountOpenedDate = alldata1.accountOpenedDate;
  const closingBalance = alldata1.closingBalance;
  const accountStatus = alldata1.accountStatus;
  let statusText;
  if (accountStatus === "I") {
    statusText = "Inactive";
  } else if (accountStatus === "A") {
    statusText = "Active";
  } else {
    statusText = "";
  }
  const dormantDate = alldata1.dormantDate;
  const dormantStatus = alldata1.dormantStatus;
  const accountName = alldata1.accountName;
  const firstDebitTranType = alldata1.firstDebitTranType;
  const firstDebitDate = alldata1.firstDebitDate;
  const firstDebitAmount = alldata1.firstDebitAmount;
  const lastDebitTranType = alldata1.lastDebitTranType;
  const lastDebitDate = alldata1.lastDebitDate;
  const lastDebitAmount = alldata1.lastDebitAmount;
  const totalDebitTxnCounts = alldata1.totalDebitTxnCounts;
  const totalDebitTxnAmounts = alldata1.totalDebitTxnAmounts;
  const firstCreditTranType = alldata1.firstCreditTranType;
  const firstCreditDate = alldata1.firstCreditDate;
  const firstCreditAmount = alldata1.firstCreditAmount;
  const lastCreditTranType = alldata1.lastCreditTranType;
  const lastCreditDate = alldata1.lastCreditDate;
  const lastCreditAmount = alldata1.lastCreditAmount;
  const totalCreditTxnCounts = alldata1.totalCreditTxnCounts;
  const totalCreditTxnAmounts = alldata1.totalCreditTxnAmounts;
  const totalSettledTxnCount = alldata1.totalSettledTxnCount;
  const totalSettledAmount = alldata1.totalSettledAmount;
  const totalCollectedBalance = alldata1.totalCollectedBalance;
  const totalHoldBalance = alldata1.totalHoldBalance;
  const totalTxnBalance = alldata1.totalTxnBalance;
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
                View Accounts Information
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
                  <div className="grid gap-2 lg:grid-cols-4 px-5">
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Account Catagery
                      </label>
                      <select
                        name="gltype"
                        id="gltype"
                        value={gltype}
                        onChange={handleGltypeChange}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="ALL">ALL</option>
                        <option value="N">Non GL</option>
                        <option value="Y">GL</option>
                      </select>
                      {error && gltype.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select Account Catagery
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    {gltype === "N" ? (
                      <div>
                        <label
                          htmlFor="text"
                          className="block  text-xs font-semibold text-gray-700 dark:text-white "
                        >
                          Account Type
                        </label>
                        <Select
                          className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                          styles={customStyles}
                          defaultValue={accounttype}
                          onChange={setAccountType}
                          options={atype}
                          getOptionLabel={(option) =>
                            option.strAccountType === "ALL"
                              ? "ALL"
                              : option.strAccountDescription
                              ? `${option.strAccountType}-${option.strAccountDescription}`
                              : option.strAccountType
                          }
                          getOptionValue={(option) =>
                            `${option.strAccountType}-${option.strAccountDescription}`
                          }
                        />
                        {error && accounttype.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please Enter Account Type
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                    ) : (
                      ""
                    )}
                    {gltype === "Y" ? (
                      <div>
                        <label
                          htmlFor="text"
                          className="block  text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Account Type{" "}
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
                            Please Enter Account type
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                    ) : (
                      ""
                    )}
                    {gltype === "ALL" ? (
                      <div>
                        <label
                          htmlFor="text"
                          className="block  text-xs font-semibold text-gray-700 dark:text-white"
                        >
                          Account Type{" "}
                        </label>
                        <Select
                          className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                          styles={customStyles}
                          defaultValue={accounttype}
                          onChange={setAccountType}
                          options={alla}
                          getOptionLabel={(option) =>
                            option.strGLAccountType === "ALL"
                              ? "ALL"
                              : `${option.strAccountType}`
                          }
                          getOptionValue={(option) =>
                            `${option.strAccountType}`
                          }
                        />
                        {error && accounttype.length <= 0 ? (
                          <p className="text-red-500   text-xs font-medium">
                            Please Enter Account Type
                          </p>
                        ) : (
                          ""
                        )}
                      </div>
                    ) : (
                      ""
                    )}
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Account Number
                        <span className="text-red-600 px-0.5">*</span>
                      </label>
                      <select
                        id="acno"
                        name="acno"
                        placeholder="acno"
                        autoComplete="off"
                        value={acno}
                        onChange={(e) => AccountnumberHandler(e)}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="ALL">ALL</option>
                        <option value="custom">Custom</option>
                      </select>
                      {error && acno.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select Required Value
                        </p>
                      ) : (
                        ""
                      )}
                    </div>

                    {accnumberOpen && (
                      <>
                        <div>
                          <label
                            htmlFor="number"
                            className="block text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            Enter Account Number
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
                                setErrorMessage(" Only allow numeric digits");
                              } else {
                                setErrorMessage("");
                              }
                              setError("");
                            }}
                            onBlur={() => {
                              if (accountno.length === 0) {
                                setError("Please enter Account Number!");
                                setErrorMessage("");
                                setError("");
                              }
                            }}
                            className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                reCallApi={AccountinfoSearch}
              />
            </div>
          </div>

          <div className="overflow-x-auto  relative shadow-md ">
            <>
              <div className="table-wrp block max-h-[31rem] max-w-[38rem]">
                <table className=" max-h-[35rem] max-w-[38rem] text-xs  text-left text-black dark:text-blue-100">
                  <thead className="w-full text-white border-b sticky top-0   bg-blue-500 ">
                    <th scope="col" className="py-1 px-1  whitespace-nowrap ">
                      Action
                    </th>

                    <th
                      scope="col"
                      className="py-1 px-1  whitespace-nowrap "
                      onClick={() => handleSort("accountNumber")}
                    >
                      Account Number
                      {renderSortArrow("accountNumber")}
                    </th>

                    <th
                      scope="col"
                      className="py-1 px-1 whitespace-nowrap"
                      onClick={() => handleSort("custId")}
                    >
                      Cust Id
                      {renderSortArrow("custId")}
                    </th>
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
                              <button
                                className="border-blue-300  underline  text-blue-700  focus:ring-blue-400"
                                onClick={() =>
                                  searchTransaction(data.accountNumber)
                                }
                              >
                                <EyeIcon className="h-5 text-green-600" />
                              </button>
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              <div className="text-xs text-gray-900">
                                <NavLink
                                  to={
                                    data.accountNumber &&
                                    data.accountNumber.startsWith("999")
                                      ? `/GlAccountsub/${data.accountType}/${data.accountNumber}`
                                      : `/accountstmtsub/${data.accountType}/${data.accountNumber}`
                                  }
                                  className="border-blue-300  underline  text-blue-700  focus:ring-blue-400"
                                >
                                  {data.accountNumber}
                                </NavLink>
                              </div>
                            </td>
                            <td className="px-1 py-1 whitespace-nowrap">
                              {data.custId || "-"}
                            </td>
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
                <div className="table-wrp block max-h-[28rem] w-full">
                  <Dialog.Panel className="w-auto transform overflow-hidden rounded-2xl bg-white p-4 text-left align-middle shadow-xl transition-all">
                    <Dialog.Title
                      as="h3"
                      className="flex text-lg font-medium leading-6 text-black  justify-between bg-blue-300 px-4"
                    >
                      <p className="px-4">
                        <span className="px-1 text-black">
                          View Account Information
                        </span>
                      </p>
                      <p className="px-4 text-xs mt-1">
                        <span className="px-1 text-black">Cust Id:</span>
                        <span className=" text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700 dark:border-gray-600 dark:text-white bg-white ">
                          {custId || "-"}
                        </span>
                      </p>
                      <p className="px-4 text-xs mt-1">
                        <span className="px-1 text-black">Account Name:</span>
                        <span className="  text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700 dark:border-gray-600 dark:text-white bg-white ">
                          {accountName || "-"}
                        </span>
                      </p>
                    </Dialog.Title>

                    <div
                      className="cursor-pointer absolute top-0 right-0 mr-2 border p-1 rounded-md shadow-md border-red-500 bg-red-200 transition duration-150 ease-in-out"
                      onClick={closeModal2}
                    >
                      <svg
                        xmlns="http://www.w3.org/2000/svg"
                        aria-label="Close"
                        className="icon icon-tabler icon-tabler-x"
                        width={8}
                        height={8}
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

                    <div className="overflow-x-auto relative shadow-xs w-auto">
                      <div className="table-wrp block max-h-[33rem] w-auto ">
                        <table class="shadow-md rounded  w-full m-auto ">
                          <thead className="sticky block top-0" scope="col">
                            <tr className="flex text-left ">
                              <th
                                scope="col"
                                className=" w-full p-1 border bg-white border-r-0 border-gray-300 font-normal"
                              >
                                <p className=" mt-auto block text-white bg-indigo-500 text-sm py-1 text-center rounded font-normal">
                                  Debit
                                </p>
                              </th>
                              <th
                                scope="col"
                                className=" w-full p-1 border bg-white rounded-tr border-gray-300 font-normal"
                              >
                                <p className=" mt-auto block text-white bg-indigo-500 text-sm py-1 text-center rounded font-normal">
                                  Credit
                                </p>
                              </th>
                            </tr>
                          </thead>

                          <tbody>
                            <tr className="flex text-left w-auto">
                              <td className="bg-gray-100 border flex justify-between  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700">
                                <p className="px-4">
                                  <span className="px-1 text-black text-xs">
                                    Account Type:
                                  </span>
                                  <span className=" whitespace-nowrap border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700 dark:border-gray-600">
                                    {accountType || "-"}
                                  </span>
                                </p>
                                <p className="px-4">
                                  <span className="px-1 text-black text-xs">
                                    Account Number:
                                  </span>
                                  <span className=" whitespace-nowrap border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {accountNumber || "-"}
                                  </span>
                                </p>
                                <p className="px-4">
                                  <span className="px-1 text-black text-xs">
                                    Account Opened Date:
                                  </span>
                                  <span className="whitespace-nowrap border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {/* {accountOpenedDate || "-"} */}
                                    {accountOpenedDate === null
                                      ? "-"
                                      : moment(accountOpenedDate).format(
                                          "DD-MM-YYYY HH:mm:ss.SSS"
                                        )}
                                  </span>
                                </p>
                                <p className="px-4 ">
                                  <span class="px-1 text-black text-xs">
                                    Closing Balance:
                                  </span>
                                  <span className=" whitespace-nowrap border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {closingBalance || "-"}
                                  </span>
                                </p>
                              </td>
                            </tr>
                            <tr className="flex text-left w-full bg-gray-100">
                              <td className="bg-gray-100 border flex justify-around sm:justify-around border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-500">
                                <p className="px-4 mt-2">
                                  <span className="px-1 text-black text-xs">
                                    Account Status:
                                  </span>
                                  <span className=" border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {statusText || "-"}
                                  </span>
                                </p>
                                <p className="px-4 mt-2">
                                  <span className="px-1 text-black text-xs">
                                    Dormant Date:
                                  </span>
                                  <span className=" border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {dormantDate || "-"}
                                  </span>
                                </p>
                                <p className="px-4 mt-2">
                                  <span className="px-1 text-black text-xs">
                                    Dormant Status:
                                  </span>
                                  <span className=" border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {dormantStatus || "-"}
                                  </span>
                                </p>
                              </td>
                            </tr>

                            <tr className="flex  w-full ">
                              <th
                                scope="col"
                                className=" w-full  border bg-white rounded-tr border-gray-300 font-normal"
                              >
                                <div className="grid gap-2 mb-2 mt-2 lg:grid-cols-3  px-4  ">
                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    First Debit Transactions Type
                                  </div>

                                  <div className=" col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {firstDebitTranType || "-"}
                                  </div>

                                  <div className="  w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    First Debit Date
                                  </div>
                                  <div className=" col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {/* {firstDebitDate || "-"} */}
                                    {firstDebitDate === null
                                      ? "-"
                                      : moment(firstDebitDate).format(
                                          "DD-MM-YYYY HH:mm:ss.SSS"
                                        )}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    First Debit Amount
                                  </div>
                                  <div className=" col-span-2 text-end  w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {firstDebitAmount || "-"}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Debit Transactions Type
                                  </div>
                                  <div className=" col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {lastDebitTranType || "-"}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Debit Date
                                  </div>
                                  <div className=" col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {/* {lastDebitDate || "-"} */}
                                    {lastDebitDate === null
                                      ? "-"
                                      : moment(lastDebitDate).format(
                                          "DD-MM-YYYY HH:mm:ss.SSS"
                                        )}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Debit Amount
                                  </div>
                                  <div className=" col-span-2 text-end  w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {lastDebitAmount || "-"}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Total Debit Transactions Count
                                  </div>
                                  <div className=" col-span-2 text-end   w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {totalDebitTxnCounts || "-"}
                                  </div>

                                  <div className=" w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Total Debit Transactions Amount
                                  </div>
                                  <div className=" col-span-2 text-end  w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {totalDebitTxnAmounts || "-"}
                                  </div>
                                </div>
                              </th>

                              <th
                                scope="col"
                                class="w-full border bg-white rounded-tr border-gray-300 font-normal"
                              >
                                <div className="grid gap-2 mb-2 mt-2  lg:grid-cols-3  px-4  ">
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    First Credit Transactions Type
                                  </div>
                                  <div className="col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {firstCreditTranType || "-"}
                                  </div>
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    First Credit Date
                                  </div>
                                  <div className="col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {/* {firstCreditDate || "-"} */}
                                    {firstCreditDate === null
                                      ? "-"
                                      : moment(firstCreditDate).format(
                                          "DD-MM-YYYY HH:mm:ss.SSS"
                                        )}
                                  </div>
                                  <div className="w-full py-0.5 border-b  text-gray-700 bg-white text-xs font-bold">
                                    First Credit Amount
                                  </div>
                                  <div className="col-span-2 w-full  text-end  break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {firstCreditAmount || "-"}
                                  </div>
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Credit Transactions Type
                                  </div>
                                  <div className="col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {lastCreditTranType || "-"}
                                  </div>
                                  <div className="block w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Credit Date
                                  </div>
                                  <div className=" col-span-2 w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {/* {lastCreditDate || "-"} */}
                                    {lastCreditDate === null
                                      ? "-"
                                      : moment(lastCreditDate).format(
                                          "DD-MM-YYYY HH:mm:ss.SSS"
                                        )}
                                  </div>
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Last Credit Amount
                                  </div>
                                  <div className="col-span-2 w-full text-end  break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {lastCreditAmount || "-"}
                                  </div>
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Total Credit Transactions Count
                                  </div>
                                  <div className="col-span-2 w-full text-end  break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {totalCreditTxnCounts || "-"}
                                  </div>
                                  <div className="w-full py-0.5 border-b text-gray-700 bg-white text-xs font-bold">
                                    Total Credit Transactions Amount
                                  </div>
                                  <div className="col-span-2 text-end w-full break-words border-b py-0.5 text-xs font-normal text-gray-700 bg-white bg-clip-padding">
                                    {totalCreditTxnAmounts || "-"}
                                  </div>
                                </div>
                              </th>
                            </tr>
                            <tr class="flex text-left w-auto">
                              <td class="bg-gray-100 border flex justify-around  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-700">
                                <p class="px-4">
                                  <span class="px-1 text-black text-xs ">
                                    Total Settled Transactions Count:
                                  </span>
                                  <span class="text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {totalSettledTxnCount || "-"}
                                  </span>
                                </p>
                                <p class="px-4">
                                  <span class="px-1 text-black text-xs">
                                    Total Settled Amount:
                                  </span>
                                  <span class="text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {totalSettledAmount || "-"}
                                  </span>
                                </p>
                                <p class="px-4">
                                  <span class="px-1 text-black text-xs">
                                    Total Collected Balance:
                                  </span>
                                  <span class="text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {totalCollectedBalance || "-"}
                                  </span>
                                </p>
                              </td>
                            </tr>
                            <tr class="flex text-left w-auto">
                              <td class="bg-gray-100 border flex justify-around  border-t-0  border-gray-300 w-full border-b-0 u-slab text-blue-500">
                                <p class="px-4 mt-2">
                                  <span class="px-1 text-black text-xs">
                                    Total Hold Balance:
                                  </span>
                                  <span class="text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {totalHoldBalance || "-"}
                                  </span>
                                </p>
                                {gltype !== "Y" && (
                                  <p
                                    class="px-8 mt-2 py-1"
                                    onClick={() => Viewlimit(accountNumber)}
                                  >
                                    <span class="px-4 mt-4 text-blue-600 text-lg  cursor-pointer">
                                      <button className="border-blue-300 shadow-md mt-1   text-blue-700   rounded-full focus:ring-blue-400">
                                        <EyeIcon className="h-4   text-green-600" />
                                      </button>
                                      View Limit
                                    </span>
                                  </p>
                                )}
                                <td className="px-3 py-2.5 whitespace-nowrap"></td>
                                <p className="px-4 mt-2">
                                  <span className="px-1 text-black text-xs">
                                    Total Transactions Balance:
                                  </span>

                                  <span className="text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700">
                                    {totalTxnBalance || "-"}
                                  </span>
                                </p>
                              </td>
                            </tr>
                          </tbody>
                        </table>
                      </div>
                    </div>
                  </Dialog.Panel>
                </div>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>

      {/* View Limit */}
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
                <Dialog.Panel className="w-full max-w-md transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all border-solid border-2 border-indigo-400">
                  <Dialog.Title
                    as="h3"
                    className="text-lg font-medium leading-6 text-gray-900 text-center py-1"
                  >
                    View Limit
                  </Dialog.Title>
                  <div class="grid grid-cols-2 grid-rows-2 gap-1">
                    {alldata3.map((data) => (
                      <>
                        <div class="border p-1 text-xs"> Active Tier:</div>
                        <div class="border p-1 text-xs text-blue-600">
                          {data.strActiveTier || "-"}
                        </div>
                        <div class="border p-1 text-xs">
                          {" "}
                          Daily Assigned Cumulative Limit:
                        </div>
                        <div class="border p-1 text-xs text-blue-600">
                          {" "}
                          {data.dailyAssignCummulativelimit.toFixed(2) || "-"}
                        </div>
                        <div class="border p-1 text-xs">
                          Available Daily Cumulative Limit:
                        </div>
                        <div class="border p-1 text-blue-600  text-xs">
                          {data.availabledailyCummulativelimit.toFixed(2) ||
                            "-"}
                        </div>
                        <div class="border p-1 text-xs">
                          Assigned Cumulative Balance:
                        </div>
                        <div class="border p-1 text-xs text-blue-600">
                          {data.assignCummulativeBalance.toFixed(2) || "-"}
                        </div>
                      </>
                    ))}
                  </div>

                  <div className=" px-4 py-2.5 sm:px-4 sm:flex sm:flex-row-reverse">
                    <button
                      type="button"
                      className="mt-1 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-1.5 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
                      onClick={closeModal}
                    >
                      Close
                    </button>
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
