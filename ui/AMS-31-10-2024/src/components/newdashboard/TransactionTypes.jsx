import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import { Dialog, Transition } from "@headlessui/react";
import { useNavigate } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import icon8 from "../../assets/dashboard_icons/images_red.png";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
function Dashboard() {
  const navigate = useNavigate();

  const navigateToAccountgls = () => {
    navigate("/systemtally/accountgls");
  };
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
  const getPreviousDate = (currentDate, minusDate) => {
    const dateParts = currentDate.split("-");
    const year = parseInt(dateParts[0]);
    const month = parseInt(dateParts[1]) - 1;
    const day = parseInt(dateParts[2]);
    const currentDateObj = new Date(year, month, day);
    const previousDateObj = new Date(currentDateObj);
    previousDateObj.setDate(currentDateObj.getDate() - minusDate);
    const yearPrevious = previousDateObj.getFullYear();
    const monthPrevious = String(previousDateObj.getMonth() + 1).padStart(
      2,
      "0"
    );
    const dayPrevious = String(previousDateObj.getDate()).padStart(2, "0");
    return `${yearPrevious}-${monthPrevious}-${dayPrevious}`;
  };

  const currentDate = new Date(date);
  const previousMonthStartDate = new Date(
    currentDate.getFullYear(),
    currentDate.getMonth() - 1,
    1
  );
  const lastDayOfPreviousMonth = new Date(
    currentDate.getFullYear(),
    currentDate.getMonth(),
    0
  );
  const formattedPreviousMonthStartDate = `${previousMonthStartDate.getFullYear()}-${(
    previousMonthStartDate.getMonth() + 1
  )
    .toString()
    .padStart(2, "0")}-01`;
  const formattedLastDayOfPreviousMonth = `${lastDayOfPreviousMonth.getFullYear()}-${(
    lastDayOfPreviousMonth.getMonth() + 1
  )
    .toString()
    .padStart(2, "0")}-${lastDayOfPreviousMonth.getDate()}`;
  const daysInCurrentMonth = `${String(current.getDate()).padStart(2, "0")}`;
  function endOfMonth(date) {
    return new Date(date.getFullYear(), date.getMonth() + 0, 0);
  }
  function startOfMonth(date) {
    return new Date(date.getFullYear(), date.getMonth() - 1, 1);
  }

  let [isOpenT, setIsOpenT] = useState(false);
  function closeModalT() {
    setIsOpenT(false);
  }
  function openModalT() {
    setIsOpenT(true);
  }

  // non Trna type
  let [isOpenN, setIsOpenN] = useState(false);
  function closeModalN() {
    setIsOpenN(false);
  }
  function openModalN() {
    setIsOpenN(true);
  }

  // const year = date.getFullYear().toString();
  const formatDate1 = (dateString) => {
    if (!dateString) return "-";

    const date = new Date(Date.parse(dateString));
    const day = date.getDate().toString().padStart(2, "0");
    const month = (date.getMonth() + 1).toString().padStart(2, "0");
    const year = date.getFullYear().toString();

    return `${day}-${month}-${year}`;
  };
  const [innerdurationt, setIneerDurationT] = useState("");

  // const [startdatetran, setStartdateTran] = useState("");
  // const [enddatetran, setEnddateTran] = useState("");
  const [startdatetran, setStartdateTran] = useState(
    new Date().toISOString().split("T")[0]
  );
  const [enddatetran, setEnddateTran] = useState(
    new Date().toISOString().split("T")[0]
  );

  const [durationtran, setDurationtran] = useState("0");

  const [dateOpentran, setDateOpenTran] = useState(false);
  const [activeTab, setActiveTab] = useState("tab1");

  // seleting tran type
  const [strantype, setSTrantype] = useState({});

  const txnTypeKeyword = strantype.txnTypeKeyword || 0;
  const tranTypeCount = strantype.tranTypeCount || 0;
  const totalDebitTxnAmount = strantype.totalDebitTxnAmount || 0;
  const totalCreditTxnAmount = strantype.totalCreditTxnAmount || 0;

  const [showInput, setShowInput] = useState(false);
  const [inputValue, setInputValue] = useState("");

  // const handleTabClick = (tabId) => {
  //   setActiveTab(tabId);
  //   Ttrantype(startdatetran, enddatetran);
  // };

  const handleTabClick = (tabId) => {
    setActiveTab(tabId);
    setShowInput(false);
    setInputValue("");
    setSTrantype("");

    if (tabId === "tab1") {
      Ttrantype(startdatetran, enddatetran);
    } else if (tabId === "tab2") {
      Ntrantype1(startdatetran, enddatetran);
    }
  };

  const handleTabClick1 = (tab, tabId) => {
    if (tab === "tab3") {
      setShowInput(true);
      setActiveTab(tabId);
    }
    setActiveTab(tab);
  };

  const handleRefreshTab3Data = () => {
    setShowInput(true);
    setActiveTab("tab3");
    SelectTrantype(inputValue.strTxnTypeKeyWord);
  };

  const handleRequest = () => {
    if (activeTab === "tab1") {
      Ttrantype(startdatetran, enddatetran);
      closeModalTran();
    } else if (activeTab === "tab2") {
      Ntrantype1(startdatetran, enddatetran);
      closeModalTran();
    } else if (activeTab === "tab3") {
      SelectTrantype(inputValue.strTxnTypeKeyWord);
      closeModalTran();
    }
  };

  let [Opentran, setOpenTran] = useState(false);
  function closeModalTran() {
    // setStartdateTran("");
    // setEnddateTran("");
    setOpenTran(false);
  }

  function openModalTran() {
    setOpenTran(true);
  }

  // select Tran type
  const DurationHandlerTran = (e) => {
    setDateOpenTran(false);
    const selectData = e.target.value;

    setDurationtran(selectData);
    if (selectData === "0") {
      setStartdateTran(date);
      setEnddateTran(date);
      Ttrantype(date, date, selectData);
      Ntrantype1(date, date, selectData);
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(inputValue.strTxnTypeKeyWord, date, date, selectData);
      }
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(formatDate(yesterday));
      Ttrantype(formatDate(yesterday), formatDate(yesterday), selectData);
      Ntrantype1(formatDate(yesterday), formatDate(yesterday), selectData);
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(
          inputValue.strTxnTypeKeyWord,
          formatDate(yesterday),
          formatDate(yesterday),
          selectData
        );
      }
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
      Ttrantype(formatDate(yesterday), date, selectData);
      Ntrantype1(formatDate(yesterday), date, selectData);
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(
          inputValue.strTxnTypeKeyWord,
          (formatDate(yesterday), date, selectData)
        );
      }
    } else if (selectData === "10") {
      remainDays(9);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
      Ttrantype(formatDate(yesterday), date, selectData);
      Ntrantype1(formatDate(yesterday), date, selectData);
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(
          inputValue.strTxnTypeKeyWord,
          (formatDate(yesterday), date, selectData)
        );
      }
    } else if (selectData === "custom") {
      setDateOpenTran(true);
      openModalTran();
    } else if (selectData === "cMonth") {
      // remainDays(parseInt(daysInCurrentMonth) - 1);
      // setStartdateTran(formatDate(yesterday));
      // setEnddateTran(date);
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
      Ttrantype(formatDate(yesterday), date, selectData);
      Ntrantype1(formatDate(yesterday), date, selectData);
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(
          inputValue.strTxnTypeKeyWord,
          (formatDate(yesterday), date, selectData)
        );
      }
    } else if (selectData === "pMonth") {
      setStartdateTran(formatDate(startOfMonth(current)));
      setEnddateTran(formatDate(endOfMonth(current)));
      Ttrantype(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      Ntrantype1(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      if (inputValue && inputValue.strTxnTypeKeyWord) {
        SelectTrantype(
          inputValue.strTxnTypeKeyWord,
          (formattedPreviousMonthStartDate,
          formattedLastDayOfPreviousMonth,
          selectData)
        );
      }
    }
  };

  const SelectTrantype = async () => {
    if (inputValue === "") {
      //  handleShowError("please Enter Transaction Type");
    } else {
      try {
        const plainRequest = {
          txnTypeKeyword: inputValue.strTxnTypeKeyWord,
          fromDate: startdatetran,
          toDate: enddatetran,
        };
        const response = await apiUtils.getPost(
          ApiPathName.getTransactingTransactionTypes,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setSTrantype(response.data.transactionType);
        } else {
          // showError(response.data.message);
        }
      } catch (error) {
        handleShowError(
          " Sorry, the server is under mentaines. Please try again later "
        );
      }
    }
  };

  // Transacting tran type

  const [innerdateOpenT, setIneerDateOpenT] = useState(false);
  const [startdatet, setStartdateT] = useState("");
  const [enddatet, setEnddataT] = useState("");
  const [accountTypeReft, setAccountTypeReT] = useState("");

  const [acctypet, setAcctypeT] = useState("");
  const [ttrantype, setTTrantype] = useState([]);

  const InnerDurationHandlerT = (e, accT) => {
    setIneerDateOpenT(false);
    const selectData = e.target.value;
    setIneerDurationT(selectData);
    setAccountTypeReT(accT);
    if (selectData === "0") {
      setStartdateT(date);
      setEnddataT(date);
      TtrantypeSecond(accT, date, date, selectData);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateT(formatDate(yesterday));
      setEnddataT(formatDate(yesterday));
      TtrantypeSecond(
        accT,
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateT(formatDate(yesterday));
      setEnddataT(date);
      TtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdateT(formatDate(yesterday));
      setEnddataT(date);
      TtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "custom") {
      setIneerDateOpenT(true);
      openModalT();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateT(formatDate(yesterday));
      setEnddataT(date);
      TtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "pMonth") {
      setStartdateT(formatDate(startOfMonth(current)));
      setEnddataT(formatDate(endOfMonth(current)));
      TtrantypeSecond(
        accT,
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  useEffect(() => {
    const startdatetran = new Date().toISOString().split("T")[0];
    const enddatetran = new Date().toISOString().split("T")[0];
    Ttrantype(startdatetran, enddatetran);
  }, []);

  // const Ttrantype = async (startdatetran, enddatetran,dateOption) => {
  const Ttrantype = async (startdatetran, enddatetran) => {
    console.log("ww" + startdatetran);
    console.log("ss" + enddatetran);
    try {
      const plainRequest = {
        txnTypeKeyword: "",
        fromDate: startdatetran,
        toDate: enddatetran,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactingTransactionTypes,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setTTrantype(
          response.data.transactionTypeResponse.map((item) => ({
            ...item,
            startDatet: startdatetran,
            endDatet: enddatetran,
            durationt: durationtran,
          }))
        );
      } else {
        setTTrantype([]);
      }
    } catch (error) {
      // handleShowError(
      //   "Data not found "
      // );
    }
  };

  const handleClickSubmitT = () => {
    TtrantypeSecond(accountTypeReft, startdatet, enddatet, "custom");
    closeModalT();
  };
  const TtrantypeSecond = async (accType1, fromT, toT, selectData) => {
    try {
      const plainRequest = {
        txnTypeKeyword: accType1,
        fromDate: fromT,
        toDate: toT,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactingTransactionTypes,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setTTrantype(
          ttrantype.map((item) =>
            item.txnTypeKeyword === accType1
              ? {
                  ...item,
                  txnTypeKeyword: accType1,
                  totalCreditTxnAmount:
                    response.data.transactionType.totalCreditTxnAmount,
                  totalDebitTxnAmount:
                    response.data.transactionType.totalDebitTxnAmount,
                  tranTypeCount: response.data.transactionType.tranTypeCount,
                  txnTypeKeyword: response.data.transactionType.txnTypeKeyword,
                  startDatet: fromT,
                  endDatet: toT,
                  durationt: selectData,
                }
              : { ...item }
          )
        );
      } else {
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  const [innerdurationN, setIneerDurationN] = useState("");
  const [innerdateOpenN, setIneerDateOpenN] = useState(false);
  const [startdateN, setStartdateN] = useState("");
  const [enddateN, setEnddataN] = useState("");
  const [accountTypeRefN, setAccountTypeReN] = useState("");

  const [acctypeN, setAcctypeN] = useState("");
  const [Ntrantype, setNTrantype] = useState([]);

  useEffect(() => {
    const startdatetran = new Date().toISOString().split("T")[0];
    const enddatetran = new Date().toISOString().split("T")[0];
    Ntrantype1(startdatetran, enddatetran);
  }, []);

  const Ntrantype1 = async (startdatetran, enddatetran) => {
    try {
      const plainRequest = {
        txnTypeKeyword: "",
        fromDate: startdatetran,
        toDate: enddatetran,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getNonTransactingTransactionTypes,
        plainRequest
      );
      console.log(plainRequest);
      if (response.data.code === "S0000") {
        setNTrantype(
          response.data.transactionTypeResponse.map((item) => ({
            ...item,
            startDatet: startdatetran,
            endDatet: enddatetran,
            durationt: durationtran,
          }))
        );
      } else {
        setNTrantype([]);
      }
    } catch (error) {
      // handleShowError(
      //   "Data not found "
      // );
    }
  };

  const handleClickSubmitN = () => {
    NtrantypeSecond(accountTypeRefN, startdateN, enddateN, "custom");
    closeModalN();
  };
  const NtrantypeSecond = async (accType1, fromN, toN, selectData) => {
    try {
      const plainRequest = {
        txnTypeKeyword: accType1,
        fromDate: fromN,
        toDate: toN,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getNonTransactingTransactionTypes,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setNTrantype(
          Ntrantype.map((item) =>
            item.txnTypeKeyword === accType1
              ? {
                  ...item,
                  txnTypeKeyword: accType1,
                  totalCreditTxnAmount:
                    response.data.transactionType.totalCreditTxnAmount,
                  totalDebitTxnAmount:
                    response.data.transactionType.totalDebitTxnAmount,
                  tranTypeCount: response.data.transactionType.tranTypeCount,
                  txnTypeKeyword: response.data.transactionType.txnTypeKeyword,
                  startDatet: fromN,
                  endDatet: toN,
                  durationt: selectData,
                }
              : { ...item }
          )
        );
      } else {
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  const InnerDurationHandlerN = (e, accT) => {
    setIneerDateOpenN(false);
    const selectData = e.target.value;
    setIneerDurationN(selectData);
    setAccountTypeReN(accT);
    if (selectData === "0") {
      setStartdateN(date);
      setEnddataN(date);
      NtrantypeSecond(accT, date, date, selectData);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateN(formatDate(yesterday));
      setEnddataN(formatDate(yesterday));
      NtrantypeSecond(
        accT,
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateT(formatDate(yesterday));
      setEnddataT(date);
      NtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdateT(formatDate(yesterday));
      setEnddataT(date);
      NtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "custom") {
      setIneerDateOpenN(true);
      openModalN();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateN(formatDate(yesterday));
      setEnddataN(date);
      NtrantypeSecond(accT, formatDate(yesterday), date, selectData);
    } else if (selectData === "pMonth") {
      setStartdateN(formatDate(startOfMonth(current)));
      setEnddataN(formatDate(endOfMonth(current)));
      NtrantypeSecond(
        accT,
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  const [alldataType, setAlldataType] = useState([]);
  useEffect(() => {
    category();
  }, []);
  const category = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAcountTxnType,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldataType(response.data.txnReportlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  const customStyles = {
    control: (base) => ({
      ...base,
      height: 28,
      minHeight: 26,
    }),
  };

  const [open, setOpen] = useState(true);
  sessionStorage.setItem("OpenModelt", open);
  const refreshPage1 = () => {
    setOpen(!open);

    if (activeTab === "tab1") {
      handleTabClick("tab1", startdatetran, enddatetran);
    } else if (activeTab === "tab2") {
      handleTabClick("tab2", startdatetran, enddatetran);
    } else if (activeTab === "tab3") {
      SelectTrantype(inputValue.strTxnTypeKeyWord);
    }
  };

  //  useEffect(() => {
  //    SelectTrantype();
  //  }, [startdatetran]);
  useEffect(() => {
    refreshPage1();
  }, [startdatetran]);
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-screen p-2 sticky top-0">
        <div className="w-full shadow-md mt-2 mb-20">
          <div className=" space-x-2   text-white border border-sky-700 bg-[#4D5684] focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-md px-2 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800">
            <div className="grid gap-2 grid-cols-11 ">
              <div className="flex justify-start">
                <button
                  title=" Previous  page"
                  type="button"
                  onClick={() => navigate(-1)}
                  className="bg-white hover:bg-white focus:ring-2 focus:ring-gray-800 focus:ring-offset-2 text-blue-700  py-0.5 text-sm  px-2 mx-2 border border-gray-700 rounded"
                >
                  Back
                </button>
              </div>
              <div className="flex justify-between col-span-9  space-x-4">
                <div className="">Transaction Types</div>
                <div className="flex justify-start">
                  <div className="px-2 text-sm">
                    <span className="px-1 font-normal">From Date:</span>
                    {startdatetran
                      ? `${startdatetran.split("-").reverse().join("-")}`
                      : "-"}
                  </div>
                  {/* <div className="px-2 text-sm ">
                    <span className="px-1 font-normal ">To Date:</span>
                    {enddatetran || "-"}
                  </div> */}
                  <div className="px-2 text-sm">
                    <span className="px-1 font-normal">To Date:</span>
                    {enddatetran
                      ? `${enddatetran.split("-").reverse().join("-")}`
                      : "-"}
                  </div>
                </div>
              </div>
              <div className="flex justify-end">
                <button
                  onClick={refreshPage1}
                  className="flex justify-center items-center"
                >
                  {" "}
                  <img
                    alt="img loading.."
                    src={icon8}
                    className={`cursor-pointer duration-500 h-6 w-7 ${
                      open && "rotate-[360deg]"
                    }`}
                  />
                  {/* <img className="w-7 h-6 " src={icon8} alt="logo" /> */}
                </button>
              </div>
            </div>
          </div>

          <div className="grid grid-cols-5 gap-2 px-4  ">
            <div className="mt-1 px-2 ">
              <select
                id="durationtran"
                name="durationtran"
                value={durationtran}
                onChange={(e) => DurationHandlerTran(e)}
                className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
              >
                <option value=" ">-- As on Date --</option>
                <option value="0">Today</option>
                <option value="1">Yesterday</option>
                <option value="7">Last 7 Days</option>
                <option value="10">Last 10 Days</option>
                <option value="cMonth">Current Month</option>
                <option value="pMonth">Previous Month</option>
                <option value="custom">Custom</option>
              </select>
            </div>
            <div className="col-span-4 border-b  border-gray-200 dark:border-gray-700 ">
              <ul
                className="relative flex flex-wrap  space-x-2 list-none rounded-xl bg-blue-gray-50/60"
                data-tabs="tabs"
                role="list"
              >
                <li
                  className={`flex-auto text-center ${
                    activeTab === "tab1" ? "active" : ""
                  }`}
                >
                  <button
                    className={`py-1 w-full flex items-center justify-center px-1 text-sm font-normal text-black border rounded border-b-4 ${
                      activeTab === "tab1"
                        ? "bg-blue-200 dark:bg-gray-800"
                        : "bg-[#FCFFF9] dark:bg-gray-800"
                    }`}
                    onClick={() => handleTabClick("tab1")}
                  >
                    Transacting Transaction Types
                  </button>
                </li>

                <li
                  className={`flex-auto text-center ${
                    activeTab === "tab2" ? "active" : ""
                  }`}
                >
                  <button
                    className={`py-1 w-full flex items-center justify-center px-1 text-sm font-normal text-black border rounded border-b-4 ${
                      activeTab === "tab2"
                        ? "bg-blue-200 dark:bg-gray-800"
                        : "bg-[#FCFFF9] dark:bg-gray-800"
                    }`}
                    onClick={() => handleTabClick("tab2")}
                  >
                    Non-Transacting Transaction Types
                  </button>
                </li>
                <li
                  className={`flex-auto text-center ${
                    activeTab === "tab3" ? "active" : ""
                  }`}
                >
                  <div className="flex items-center justify-center">
                    {showInput ? (
                      // <input
                      //   type="text"
                      //   value={inputValue}
                      //   onChange={(e) => setInputValue(e.target.value)}
                      //   placeholder="Enter value..."
                      //   className="w-full px-2 py-1 mb-0 border rounded-sm"
                      // />
                      <Select
                        className="w-full mb-0 border rounded-sm text-sm text-start border-gray-500  transition ease-in-out m-0"
                        styles={customStyles}
                        defaultValue={inputValue}
                        onChange={setInputValue}
                        options={alldataType}
                        getOptionLabel={(alldataType) =>
                          `${alldataType.strTxnTypeKeyWord}`
                        }
                        getOptionValue={(options) =>
                          `${options.strTxnTypeKeyWord}`
                        }
                      />
                    ) : (
                      <button
                        className="py-1 w-full flex items-center justify-center  px-1 text-sm font-normal  text-black  bg-[#FCFFF9] border rounded  border-b-4 dark:bg-gray-800"
                        onClick={() => handleTabClick1("tab3")}
                      >
                        Select Transaction Type
                      </button>
                    )}
                    <button
                      type="button"
                      title="Search"
                      onClick={handleRefreshTab3Data}
                      className="text-sm bg-blue-500 mx-1 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white font-normal py-0.5 px-2  border border-blue-700 rounded shadow-lg inner"
                    >
                      <svg
                        xmlns="http://www.w3.org/2000/svg"
                        fill="none"
                        viewBox="0 0 24 24"
                        strokeWidth={1.5}
                        stroke="currentColor"
                        className="w-5 h-6"
                      >
                        <path
                          strokeLinecap="round"
                          strokeLinejoin="round"
                          d="M21 21l-5.197-5.197m0 0A7.5 7.5 0 105.196 5.196a7.5 7.5 0 0010.607 10.607z"
                        />
                      </svg>
                    </button>
                  </div>
                </li>
              </ul>
            </div>
          </div>

          <div data-tab-content="" className="p-4">
            <div
              className={`block ${
                activeTab === "tab1" ? "opacity-100" : "hidden"
              }`}
              id="tab1"
            >
              <div className="overflow-x-auto  relative shadow-md ">
                <div className="table-wrap block max-h-[28rem] ">
                  <table className="w-full text-xs  text-center font-normal ">
                    <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Transaction Types</div>
                      </th>

                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap"
                      >
                        <div>Duration </div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-2 whitespace-nowrap "
                      >
                        <div>Tran Type Count</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Total Debit Txn Amount</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Total Credit Txn Amount</div>
                      </th>
                    </thead>
                    <tbody>
                      {" "}
                      {ttrantype.length > 0 ? (
                        <>
                          {ttrantype.map((item, index) => (
                            <tr
                              key={item.txnTypeKeyword + index}
                              className="border-b dark:border-neutral-500"
                            >
                              <td className="px-2 py-2.5 ">
                                <div className="bg-white text-start  ">
                                  {item.txnTypeKeyword || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2.5 text-center whitespace-nowrap">
                                <select
                                  id="durationt"
                                  name="durationt"
                                  value={item.durationt}
                                  onChange={(e) =>
                                    InnerDurationHandlerT(
                                      e,
                                      item.txnTypeKeyword
                                    )
                                  }
                                  className="text-blue-500 hover:bg-gray-100 hover:text-black  "
                                >
                                  <option value=" ">As on Date</option>
                                  <option value="0">Today</option>
                                  <option value="1">Yesterday</option>
                                  <option value="7">Last 7 Days</option>
                                  <option value="10">Last 10 Days</option>
                                  <option value="cMonth">Current Month</option>
                                  <option value="pMonth">Previous Month</option>
                                  <option value="custom">Custom</option>
                                </select>
                              </td>

                              <td className="px-2 py-2.5 whitespace-nowrap ">
                                <div className="bg-white text-end  ">
                                  {item.tranTypeCount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2.5  whitespace-nowrap ">
                                <div className="bg-white text-end  ">
                                  {item.totalDebitTxnAmount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2.5  whitespace-nowrap ">
                                <div className="bg-white text-end  ">
                                  {item.totalCreditTxnAmount || "0"}
                                </div>
                              </td>
                            </tr>
                          ))}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="9" className="px-2 py-1 text-center">
                            <span className="text-base font-sm text-gray-500">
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

            <div
              className={`block ${
                activeTab === "tab2" ? "opacity-100" : "hidden"
              }`}
              id="tab2"
            >
              <div className="overflow-x-auto  relative shadow-md ">
                <div className="table-wrap block max-h-[28rem]">
                  <table className="w-full text-xs  text-center font-normal ">
                    <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                      <th
                        scope="col"
                        className="py-2.5 px-1  whitespace-nowrap "
                      >
                        <div>Transaction Types</div>
                      </th>

                      <th
                        scope="col"
                        className="py-2.5 px-1  whitespace-nowrap"
                      >
                        <div>Duration </div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-1  whitespace-nowrap "
                      >
                        <div>Tran Type Count</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-1  whitespace-nowrap "
                      >
                        <div>Total Debit Txn Amount</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-1  whitespace-nowrap "
                      >
                        <div>Total Credit Txn Amount</div>
                      </th>
                    </thead>
                    <tbody>
                      {Ntrantype.length > 0 ? (
                        <>
                          {Ntrantype.map((item, index) => (
                            <tr
                              key={item.txnTypeKeyword + index}
                              className="border-b dark:border-neutral-500"
                            >
                              <td className="px-1 py-2.5   ">
                                {/* <input
                                  type="text"
                                  value={item.txnTypeKeyword || "0"}
                                  disabled
                                  className="bg-white text-start"
                                /> */}
                                <div className="bg-white text-start  ">
                                  {item.txnTypeKeyword || "0"}
                                </div>
                              </td>
                              <td className="px-1 py-2.5  ">
                                <select
                                  id="durationt"
                                  name="durationt"
                                  value={item.durationt}
                                  onChange={(e) =>
                                    InnerDurationHandlerN(
                                      e,
                                      item.txnTypeKeyword
                                    )
                                  }
                                  className="text-blue-500 hover:bg-gray-100 hover:text-black  "
                                >
                                  <option value=" ">As on Date</option>
                                  <option value="0">Today</option>
                                  <option value="1">Yesterday</option>
                                  <option value="7">Last 7 Days</option>
                                  <option value="10">Last 10 Days</option>
                                  <option value="cMonth">Current Month</option>
                                  <option value="pMonth">Previous Month</option>
                                  <option value="custom">Custom</option>
                                </select>
                              </td>

                              <td className="px-1 py-2.5  ">
                                {/* <input
                                  type="text"
                                  disabled
                                  value={item.tranTypeCount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className=" bg-white text-end"
                                /> */}
                                <div className="bg-white text-end  ">
                                  {item.tranTypeCount || "0"}
                                </div>
                              </td>
                              <td className="px-1 py-2.5  ">
                                <div className="bg-white text-end  ">
                                  {item.totalDebitTxnAmount || "0"}
                                </div>
                                {/* <input
                                  type="text"
                                  disabled
                                  value={item.totalDebitTxnAmount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="text-end bg-white"
                                /> */}
                              </td>
                              <td className="px-1 py-2.5 ">
                                <div className="text-end bg-white">
                                  {item.totalCreditTxnAmount || "0"}
                                </div>
                                {/* <input
                                  type="text"
                                  disabled
                                  value={item.totalCreditTxnAmount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="text-end bg-white"
                                /> */}
                              </td>
                            </tr>
                          ))}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="9" className="px-2 py-1 text-center">
                            <span className="text-base font-sm text-gray-500">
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
            <div
              className={`block ${
                activeTab === "tab3" ? "opacity-100" : "hidden"
              }`}
              id="tab3"
            >
              <div className="overflow-x-auto  relative shadow-md ">
                <div className="table-wrap block max-h-[28rem]">
                  <table className="w-full text-xs  text-center font-normal ">
                    <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Transaction Types</div>
                      </th>

                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Tran Type Count</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Total Debit Txn Amount</div>
                      </th>
                      <th
                        scope="col"
                        className="py-2.5 px-2  whitespace-nowrap "
                      >
                        <div>Total Credit Txn Amount</div>
                      </th>
                    </thead>
                    <tbody>
                      <>
                        <tr className="border-b dark:border-neutral-500">
                          <td className="px-2 py-2.5 ">
                            <div className="bg-white text-start  ">
                              {txnTypeKeyword || "0"}
                            </div>
                          </td>

                          <td className="px-2 py-2.5 whitespace-nowrap ">
                            <div className="bg-white text-end  ">
                              {tranTypeCount || "0"}
                            </div>
                          </td>
                          <td className="px-2 py-2.5  whitespace-nowrap ">
                            <div className="bg-white text-end  ">
                              {totalDebitTxnAmount || "0"}
                            </div>
                          </td>
                          <td className="px-2 py-2.5  whitespace-nowrap ">
                            <div className="bg-white text-end  ">
                              {totalCreditTxnAmount || "0"}
                            </div>
                          </td>
                        </tr>
                      </>
                    </tbody>
                  </table>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      {innerdateOpenT && (
        <>
          <Transition appear show={isOpenT} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModalT}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden  bg-white p-6 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="flex justify-center bg-gray-200 text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="overflow-hidden shadow ">
                        <div className="bg-slate-100 px-4 py-2 sm:p-2">
                          <div className="w-auto z-auto font-bold text-blue-700">
                            <form className="space-y-4">
                              <div className="grid grid-cols-2 gap-6  space-y-2">
                                <div>
                                  <label
                                    htmlFor="fromdate"
                                    className="block w-full  py-2  text-xs font-normal  text-black"
                                  >
                                    Start Date
                                  </label>
                                  <input
                                    type="date"
                                    id="startdatet"
                                    value={startdatet}
                                    onChange={(e) =>
                                      setStartdateT(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="username"
                                  />
                                </div>
                                <div>
                                  <label
                                    htmlFor="todate"
                                    className="block w-full  py-1  text-xs font-normal  text-black  "
                                  >
                                    End Date
                                  </label>
                                  <input
                                    type="date"
                                    id="enddatet"
                                    value={enddatet}
                                    onChange={(e) =>
                                      setEnddataT(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleClickSubmitT}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>

                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalT}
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
        </>
      )}

      {innerdateOpenN && (
        <>
          <Transition appear show={isOpenN} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModalN}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden  bg-white p-6 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="flex justify-center bg-gray-200 text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="overflow-hidden shadow ">
                        <div className="bg-slate-100 px-4 py-2 sm:p-2">
                          <div className="w-auto z-auto font-bold text-blue-700">
                            <form className="space-y-4">
                              <div className="grid grid-cols-2 gap-6  space-y-2">
                                <div>
                                  <label
                                    htmlFor="fromdate"
                                    className="block w-full  py-2  text-xs font-normal  text-black  "
                                  >
                                    Start Date
                                  </label>
                                  <input
                                    type="date"
                                    id="startdatet"
                                    value={startdateN}
                                    onChange={(e) =>
                                      setStartdateN(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="username"
                                  />
                                </div>
                                <div>
                                  <label
                                    htmlFor="todate"
                                    className="block w-full  py-1  text-xs font-normal  text-black  "
                                  >
                                    End Date
                                  </label>
                                  <input
                                    type="date"
                                    id="enddateN"
                                    value={enddateN}
                                    onChange={(e) =>
                                      setEnddataN(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleClickSubmitN}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalN}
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
        </>
      )}

      {dateOpentran && (
        <>
          <Transition appear show={Opentran} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModalTran}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden  bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="flex justify-center bg-gray-200 text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="overflow-hidden shadow ">
                        <div className="bg-slate-100 px-4 py-2 sm:p-2">
                          <div className="w-auto z-auto font-bold text-blue-700">
                            <form className="space-y-4">
                              <div className="grid grid-cols-2 gap-6  space-y-2">
                                <div>
                                  <label
                                    htmlFor="fromdate"
                                    className="block w-full  py-2  text-xs font-normal  text-black "
                                  >
                                    Start Date
                                  </label>
                                  <input
                                    type="date"
                                    id="startdatetran"
                                    value={startdatetran}
                                    onChange={(e) =>
                                      setStartdateTran(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="username"
                                  />
                                </div>
                                <div>
                                  <label
                                    htmlFor="todate"
                                    className="block w-full  py-1  text-xs font-normal  text-black  "
                                  >
                                    End Date
                                  </label>
                                  <input
                                    type="date"
                                    id="enddatetran"
                                    value={enddatetran}
                                    onChange={(e) =>
                                      setEnddateTran(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-2 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleRequest}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalTran}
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
export default Dashboard;
