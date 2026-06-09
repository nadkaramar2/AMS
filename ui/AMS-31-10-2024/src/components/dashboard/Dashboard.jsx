import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { Dialog, Transition } from "@headlessui/react";
import { useNavigate } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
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

  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [dateOpen, setDateOpen] = useState(false);
  const [duration, setDuration] = useState("");

  const DurationHandler = (e) => {
    setDateOpen(false);
    const selectData = e.target.value;
    setDuration(selectData);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);

    if (selectData === "") {
      AccounttypeWithDate("", "", selectData);
    } else if (selectData === "0") {
      setStartdate(date);
      setEnddata(date);
      AccounttypeWithDate(date, date);
    } else if (selectData === "1") {
      AccounttypeWithDate(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 6);
      AccounttypeWithDate(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 9);
      AccounttypeWithDate(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpen(true);
      openModals();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      AccounttypeWithDate(formatDate(firstDayOfMonth), formattedCurrentDate);
    } else if (selectData === "pMonth") {
      const lastDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        0
      );
      const firstDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth() - 1,
        1
      );
      AccounttypeWithDate(
        formatDate(firstDayOfPreviousMonth),
        formatDate(lastDayOfPreviousMonth)
      );
    }
  };

  const [innerduration, setIneerDuration] = useState("");
  const [innerdateOpen, setIneerDateOpen] = useState(false);
  const [startdate1, setStartdate1] = useState("");
  const [enddate1, setEnddata1] = useState("");
  const [accountTypeRef, setAccountTypeRef] = useState("");
  const [data, setData] = useState([]);
  const [dataEdit, setDataEdit] = useState([]);
  const [acctype, setAcctype] = useState("");

  const InnerDurationHandler = (e, accT) => {
    setIneerDateOpen(false);
    const selectData = e.target.value;
    setIneerDuration(selectData);
    setAccountTypeRef(accT);

    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);

    if (selectData === "") {
      AccounTypeCount(accT, "", "", selectData);
    } else if (selectData === "0") {
      AccounTypeCount(
        accT,
        formattedCurrentDate,
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "1") {
      const yesterday = new Date(currentDate);
      yesterday.setDate(currentDate.getDate() - 1);
      AccounTypeCount(
        accT,
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
    } else if (selectData === "7") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 6);
      AccounTypeCount(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "10") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 9);
      AccounTypeCount(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "custom") {
      setIneerDateOpen(true);
      openModal();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      AccounTypeCount(
        accT,
        formatDate(firstDayOfMonth),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "pMonth") {
      AccounTypeCount(
        accT,
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  const [tcount, setTcount] = useState("");
  const [allcount, setAllcount] = useState([]);
  useEffect(() => {
    Accounttype();
  }, []);
  const Accounttype = async () => {
    try {
      const plainRequest = {
        strStatus: "",
        fromDate: startdate,
        toDate: enddate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTotalAccounts,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcount(response.data.count);
        setAllcount(response.data.allAccountsCount);

        closeModals();
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const AccounttypeWithDate = async (startedDate, endDate) => {
    // setTcount("");
    //           setAllcount([]);
    try {
      const plainRequest = {
        strStatus: "",
        fromDate: startedDate,
        toDate: endDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTotalAccounts,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcount(response.data.count);
        setAllcount(response.data.allAccountsCount);

        closeModals();
      } else if (
        response.data.code === "E0000" &&
        response.data.count === "0"
      ) {
        setTcount("0");
        setAllcount([0]);
      } else {
        // Handle other error cases
      }

      //  setTcount("");
      //             setAllcount([]);
      // }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    AccounTypeCountFirst();
  }, []);

  const AccounTypeCountFirst = async () => {
    try {
      const plainRequest = { strAccountType: "", fromDate: "", toDate: "" };
      const response = await apiUtils.getPost(
        ApiPathName.getAllAccounTypeCountAndClosingBalance,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setDataEdit(
          response.data.dashboardAccountTypeResponseList.map((item) => ({
            ...item,
            startDate: "",
            endDate: "",
            duration: "",
          }))
        );
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };
  const AccounTypeCount = async (accType, fromD, toD, selectData) => {
    try {
      const plainRequest = {
        strAccountType: accType,
        fromDate: fromD,
        toDate: toD,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllAccounTypeCountAndClosingBalance,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setData(response.data);
        setDataEdit(
          dataEdit.map((item) =>
            item.accountType === accType
              ? {
                  ...item,
                  accountType: accType,
                  accountTypeData:
                    response.data.dashboardAccountTypeResponseList.map(
                      (itemData) => itemData.accountTypeData
                    )[0],
                  startDate: fromD,
                  endDate: toD,
                  duration: selectData,
                }
              : { ...item }
          )
        );
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  const handleClickSubmit = () => {
    AccounTypeCount(accountTypeRef, startdate1, enddate1, "custom");
    closeModal();
  };
  // const handleRefresh = () => {
  //   window.location.reload();
  // };

  const [show, setShow] = useState(false);
  function toggleShow() {
    setShow(!show);
  }

  //Total Transaction
  const [show1, setShow1] = useState(false);
  function toggleShow1() {
    setShow1(!show1);
  }

  // Transaction types
  const [show2, setShow2] = useState(false);
  function toggleShow2() {
    setShow2(!show2);
  }

  // pool and control accounts
  const [show3, setShow3] = useState(false);
  function toggleShow3() {
    setShow3(!show3);
  }

  // Transfer in /out
  const [showIO, setShowIO] = useState(false);
  function toggleShowIO() {
    setShowIO(!showIO);
  }
  // Decline tran
  const [showD, setShowD] = useState(false);
  function toggleShowD() {
    setShowD(!showD);
  }

  //
  let [isOpen, setIsOpen] = useState(false);
  function closeModal() {
    setIsOpen(false);
    setStartdate1("");
    setEnddata1("");
  }

  function openModal() {
    setIsOpen(true);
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

  let [Open3, setOpen3] = useState(false);
  function closeModal3() {
    setOpen3(false);
    setStartdate2("");
    setEnddate2("");
  }

  function openModal3() {
    setOpen3(true);
  }

  let [Open, setOpen] = useState(false);
  function closeModals() {
    setOpen(false);
    setStartdate("");
    setEnddata("");
  }

  function openModals() {
    setOpen(true);
  }

  let [OpenD, setOpenD] = useState(false);
  function closeModalD() {
    setOpenD(false);
    setStartdateD("");
    setEnddateD("");
  }

  function openModalD() {
    setOpenD(true);
  }

  let [Openio, setOpenio] = useState(false);
  function closeModalio() {
    setOpenio(false);
    // setStartdateD("");
    // setEnddateD("");
  }

  function openModalio() {
    setOpenio(true);
  }

  const [startdate2, setStartdate2] = useState("");

  const [enddate2, setEnddate2] = useState("");
  const [duration2, setDuration2] = useState("");
  const [dateOpen2, setDateOpen2] = useState(false);

  const [tdata, setTdata] = useState({});
  const totalTxnCount = tdata.totalSuccessTxnCount;

  const totalDebitTxnCount = tdata.totalDebitTxnCount;
  const toalDebitTxnAmount = tdata.totalDebitTxnAmount;
  const totalCreditTxnCount = tdata.totalCreditTxnCount;
  const toalCreditTxnAmount = tdata.totalCreditTxnAmount;

  const DurationHandler2 = (e) => {
    setDateOpen2(false);
    const selectData = e.target.value;
    setDuration2(selectData);
    if (selectData === "0") {
      setStartdate2(date);
      setEnddate2(date);
      getTransactionData(date, date);
    } else if (selectData === "1") {
      getTransactionData(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 6);

      getTransactionData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 9);

      getTransactionData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpen2(true);
      openModal3();
    } else if (selectData === "cMonth") {
      getTransactionData(getPreviousDate(date, current.getDate()), date);
    } else if (selectData === "pMonth") {
      getTransactionData(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth
      );
    }
  };

  const TransactionData = () => {
    getTransactionData(startdate2, enddate2, "custom");
    closeModal3();
  };
  const getTransactionData = async (startdate2, enddate2) => {
    // setTdata([]);
    try {
      const plainRequest = {
        fromDate: startdate2,
        toDate: enddate2,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionData,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setTdata(response.data);
      } else {
        setTdata([0]);
      }
    } catch (error) {}
  };

  useEffect(() => {
    getTransactionData1();
  }, []);

  const getTransactionData1 = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);

    try {
      const plainRequest = { fromDate: fromDate, toDate: toDate };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionData,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setTdata(response.data);
      } else {
        setTdata([0]);
      }
    } catch (error) {}
  };

  const [startdateD, setStartdateD] = useState("");
  const [enddateD, setEnddateD] = useState("");
  const [durationD, setDurationD] = useState("");
  const [dateOpenD, setDateOpenD] = useState(false);

  const DurationHandlerD = (e) => {
    setDateOpenD(false);
    const selectData = e.target.value;
    setDurationD(selectData);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);

    if (selectData === "0") {
      setStartdateD(date);
      setEnddateD(date);
      getTransactionDataD(date, date);
    } else if (selectData === "1") {
      getTransactionDataD(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 6);

      getTransactionDataD(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 9);

      getTransactionDataD(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpenD(true);
      openModalD();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      //  AccounttypeWithDate(formatDate(firstDayOfMonth), formattedCurrentDate);
      getTransactionDataD(formatDate(firstDayOfMonth), formattedCurrentDate);
      // getTransactionDataD(getPreviousDate(date, current.getDate()), date);
    } else if (selectData === "pMonth") {
      const lastDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        0
      );
      const firstDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth() - 1,
        1
      );
      getTransactionDataD(
        formatDate(firstDayOfPreviousMonth),
        formatDate(lastDayOfPreviousMonth)
      );
      // getTransactionDataD(
      //   formattedPreviousMonthStartDate,
      //   formattedLastDayOfPreviousMonth
      // );
    }
  };

  const [TdataD, setTdataD] = useState([]);
  const [Tcount, setTcounts] = useState("");

  const TransactionDataD = () => {
    getTransactionDataD(startdateD, enddateD, "custom");
    setDurationD("");
    closeModalD();
  };
  const getTransactionDataD = async (startdateD, enddateD) => {
    try {
      const plainRequest = {
        participantId: participantID,
        fromDate: startdateD,
        toDate: enddateD,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getDeclinedTransactionCode,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcounts(response.data.count);
        setTdataD(response.data.dataList);
      } else {
        setTdataD([0]);
        setTcounts("0");
        // Handle other cases or errors here
      }
    } catch (error) {}
  };

  useEffect(() => {
    getTransactionDataD1();
    setDurationD("");
  }, []);

  const getTransactionDataD1 = async () => {
    // setTdataD([]);
    // setTcounts("");
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    try {
      const plainRequest = {
        participantId: participantID,
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getDeclinedTransactionCode,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcounts(response.data.count);
        setTdataD(response.data.dataList);
      } else {
        setTdataD([0]);
        setTcounts("0");
      }
    } catch (error) {}
  };

  const [pcdata, setPcData] = useState([]);
  const controlAccountBalance = pcdata.controlAccountBalance;
  const poolAccountBalance = pcdata.poolAccountBalance;

  useEffect(() => {
    getPoolAndControlAccountBalance();
  }, []);
  const getPoolAndControlAccountBalance = async () => {
    try {
      const plainRequest = { participantId: participantID };
      const response = await apiUtils.getPost(
        ApiPathName.getPoolAndControlAccountBalance,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setPcData(response.data.data);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
    }
  };

  const [startdatetran, setStartdateTran] = useState("");
  const [enddatetran, setEnddateTran] = useState("");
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
    setShowInput(true); // Show input field for tab 3
    setActiveTab("tab3"); // Set active tab to tab 3
    // setInputValue(""); // Reset input value
    SelectTrantype(inputValue); // Call SelectTrantype with updated inputValue
  };

  const handleRequest = () => {
    closeModalTran();
  };

  let [Opentran, setOpenTran] = useState(false);
  function closeModalTran() {
    setOpenTran(false);
  }

  function openModalTran() {
    setOpenTran(true);
  }

  // select Tran type
  useEffect(() => {
    const today = new Date();
    setStartdateTran(formatDate(today));
    setEnddateTran(formatDate(today));
  }, []);

  const DurationHandlerTran = (e) => {
    setDateOpenTran(false);
    const selectData = e.target.value;
    setDurationtran(selectData);
    if (selectData === "0") {
      setStartdateTran(date);
      setEnddateTran(date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(formatDate(yesterday));
    } else if (selectData === "7") {
      remainDays(7);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
    } else if (selectData === "10") {
      remainDays(10);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
    } else if (selectData === "custom") {
      setDateOpenTran(true);
      openModalTran();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
    } else if (selectData === "pMonth") {
      setStartdateTran(formatDate(startOfMonth(current)));
      setEnddateTran(formatDate(endOfMonth(current)));
    }
  };

  const SelectTrantype = async () => {
    try {
      const plainRequest = {
        txnTypeKeyword: inputValue,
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
  };

  // Transacting tran type
  const [innerdurationt, setIneerDurationT] = useState("");
  const [innerdateOpenT, setIneerDateOpenT] = useState(false);
  const [startdatet, setStartdateT] = useState("");
  const [enddatet, setEnddataT] = useState("");
  const [accountTypeReft, setAccountTypeReT] = useState("");

  const [acctypet, setAcctypeT] = useState("");
  const [ttrantype, setTTrantype] = useState([]);
  console.log(ttrantype);

  useEffect(() => {
    const startdatetran = new Date().toISOString().split("T")[0];
    const enddatetran = new Date().toISOString().split("T")[0];
    Ttrantype(startdatetran, enddatetran);
  }, []);

  const Ttrantype = async (startdatetran, enddatetran) => {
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

  const InnerDurationHandlerT = (e, accT) => {
    setIneerDateOpenT(false);
    const selectData = e.target.value;
    console.log(selectData);
    console.log(accT);
    // setIneerDurationT(selectData);
    setAccountTypeReT(accT);

    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "0") {
      TtrantypeSecond(
        accT,
        formattedCurrentDate,
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "1") {
      const yesterday = new Date(currentDate);
      yesterday.setDate(currentDate.getDate() - 1);
      TtrantypeSecond(
        accT,
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
    } else if (selectData === "7") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 6);
      TtrantypeSecond(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "10") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 9);
      TtrantypeSecond(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "custom") {
      setIneerDateOpenT(true);
      openModalT();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      TtrantypeSecond(
        accT,
        formatDate(firstDayOfMonth),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "pMonth") {
      TtrantypeSecond(
        accT,
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  const [innerdurationN, setIneerDurationN] = useState("");
  const [innerdateOpenN, setIneerDateOpenN] = useState(false);
  const [startdateN, setStartdateN] = useState("");
  const [enddateN, setEnddataN] = useState("");
  const [accountTypeRefN, setAccountTypeReN] = useState("");

  const [acctypeN, setAcctypeN] = useState("");
  const [Ntrantype, setNTrantype] = useState([]);
  console.log(ttrantype);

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
    console.log(selectData);
    console.log(accT);
    // setIneerDurationT(selectData);
    setAccountTypeReN(accT);

    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "0") {
      NtrantypeSecond(
        accT,
        formattedCurrentDate,
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "1") {
      const yesterday = new Date(currentDate);
      yesterday.setDate(currentDate.getDate() - 1);
      NtrantypeSecond(
        accT,
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
    } else if (selectData === "7") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 6);
      NtrantypeSecond(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "10") {
      const fromDate = new Date(currentDate);
      fromDate.setDate(currentDate.getDate() - 9);
      NtrantypeSecond(
        accT,
        formatDate(fromDate),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "custom") {
      setIneerDateOpenN(true);
      openModalN();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      NtrantypeSecond(
        accT,
        formatDate(firstDayOfMonth),
        formattedCurrentDate,
        selectData
      );
    } else if (selectData === "pMonth") {
      NtrantypeSecond(
        accT,
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  // Tran In/out

  const [startdateio, setStartdateio] = useState("");
  const [enddateio, setEnddateio] = useState("");
  const [durationio, setDurationio] = useState("");
  const [dateOpenio, setDateOpenio] = useState(false);
  const DurationHandlerio = (e) => {
    setDateOpenio(false);
    const selectData = e.target.value;
    setDurationio(selectData);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);

    if (selectData === "0") {
      setStartdateio(date);
      setEnddateio(date);
      TransferInOut(date, date);
    } else if (selectData === "1") {
      TransferInOut(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 6);

      TransferInOut(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 9);

      TransferInOut(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpenio(true);
      openModalio();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );

      TransferInOut(formatDate(firstDayOfMonth), formattedCurrentDate);
    } else if (selectData === "pMonth") {
      const lastDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        0
      );
      const firstDayOfPreviousMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth() - 1,
        1
      );
      TransferInOut(
        formatDate(firstDayOfPreviousMonth),
        formatDate(lastDayOfPreviousMonth)
      );
    }
  };

  const [Tdataio, setTdataio] = useState([]);

  const Transferio = () => {
    TransferInOut(startdateio, enddateio, "custom");
    // setDurationio("");
    closeModalio();
  };
  const TransferInOut = async (startdateio, enddateio) => {
    try {
      const plainRequest = { fromDate: startdateio, toDate: enddateio };
      const response = await apiUtils.getPost(
        ApiPathName.getTransferInAndOut,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdataio(response.data.dataList);
      } else {
      }
    } catch (error) {}
  };

  useEffect(() => {
    Transferinout();
    setDurationio("");
  }, []);

  const Transferinout = async () => {
    // setTdataD([]);
    // setTcounts("");
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    try {
      const plainRequest = { fromDate: fromDate, toDate: toDate };
      const response = await apiUtils.getPost(
        ApiPathName.getTransferInAndOut,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdataio(response.data.dataList);
      } else {
        // setTdataio([0]);
        // setTcounts("0");
      }
    } catch (error) {}
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-screen p-2 overflow-auto">
        <div className="w-full shadow-md mt-2 mb-20">
          <div className=" flex items-center justify-center   mt-1 text-white border border-sky-700 bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800">
            <div className="flex space-x-2"> Total Accounts</div>
          </div>
          <div className=" md:col-span-2 lg:col-span-1  ">
            <form className="">
              <div className="overflow-x-auto shadow sm:rounded-md ">
                <div className=" px-4  sm:p-2 bg-white ">
                  <div className="grid gap-4 lg:grid-cols-6 px-4 mb-1">
                    <div className="">
                      <input
                        type="text"
                        value=" Total Accounts"
                        disabled
                        className="block w-full px-3 py-1 bg-gray-300 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>
                    <div>
                      <select
                        id="duration"
                        name="duration"
                        value={duration}
                        onChange={(e) => DurationHandler(e)}
                        className="block w-full px-2 py-1 text-xs font-normal text-black bg-sky-100 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      >
                        <option value="">As on Date</option>
                        <option value="0">Today</option>
                        <option value="1">Yesterday</option>
                        <option value="7">Last 7 Days</option>
                        <option value="10">Last 10 Days</option>
                        <option value="cMonth">Current Month</option>
                        <option value="pMonth">Previous Month</option>
                        <option value="custom">Custom</option>
                      </select>
                    </div>

                    <div className="flex col-span-2 space-x-1 ">
                      <div>
                        <input
                          type="text"
                          id="tcount"
                          value={tcount || 0}
                          disabled
                          autoComplete="off"
                          className="block w-full px-3 py-1 text-xs text-end font-normal bg-cyan-600 text-white  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                  </div>
                  <div className="grid gap-2 lg:grid-cols-4 px-4 mt-2">
                    {allcount.map((item) => (
                      <>
                        <div className="flex space-x-1">
                          <label
                            htmlFor="TotalActiveAccounts"
                            className="block w-full px-3 py-1 bg-gray-300 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            Total Active Accounts
                          </label>

                          <input
                            type="text"
                            id="Active"
                            value={item.Active || 0}
                            autoComplete="off"
                            disabled
                            className="block w-24 px-3 py-1 text-xs font-normal text-end text-white bg-cyan-600 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          />
                        </div>
                        <div className="flex  space-x-1">
                          <label
                            htmlFor="TotalDormantAccounts"
                            className="block w-full px-3 py-1 bg-gray-300 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            Total Dormant Accounts
                          </label>
                          <input
                            type="text"
                            id="TotalDormantAccounts"
                            value={item.Dormant || 0}
                            autoComplete="off"
                            disabled
                            className="block w-24 px-3 py-1 text-xs font-normal text-white text-end bg-cyan-600 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          />
                        </div>
                        <div className="flex  space-x-1">
                          <label
                            htmlFor="TotalClosedAccounts"
                            className="block w-full px-3 py-1 bg-gray-300 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            Total Closed Accounts
                          </label>
                          <input
                            type="text"
                            id="ClosedAccounts"
                            value={item.PreClosure || 0}
                            autoComplete="off"
                            disabled
                            className="block w-24 px-3 py-1 text-xs font-normal text-white text-end bg-cyan-600 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          />
                        </div>

                        <div className="flex space-x-1">
                          <label
                            htmlFor="TotalClosedAccounts"
                            className="block w-full px-3 py-1 bg-gray-300 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            Total Pre-Closure Accounts
                          </label>
                          <input
                            type="text"
                            id="TotalClosedAccounts"
                            defaultValue={item.Closed || 0}
                            autoComplete="off"
                            placeholder="0"
                            className="block w-24 px-3 py-1 text-xs font-normal text-end text-white bg-cyan-600 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          />
                        </div>
                      </>
                    ))}
                  </div>
                </div>
              </div>
            </form>
          </div>

          <div
            onClick={toggleShow}
            className=" flex items-center  space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-500 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-1 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
          >
            <p>Account Types</p>
            {show ? <span>&#9660;</span> : <span>&#9650;</span>}
          </div>

          {show && (
            <div className="overflow-auto md:col-span-2 lg:col-span-1  ">
              <form className="">
                <div className=" px-2  sm:p-2 bg-white ">
                  <table className="w-full text-xs text-left text-clack dark:text-blue-100 ">
                    <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                      <th
                        scope="col"
                        className="py-2.5 px-7 whitespace-nowrap "
                      >
                        Account Types
                      </th>
                      <th
                        scope="col"
                        className="py-2.5  px-11  whitespace-nowrap "
                      >
                        Duration
                      </th>
                      <th scope="col" className="py-2.5    whitespace-nowrap ">
                        Total Accounts Count
                      </th>
                      <th scope="col" className="py-2.5 whitespace-nowrap ">
                        Total Closing Balance
                      </th>
                    </thead>
                    <tbody></tbody>
                  </table>
                  <div className="grid grid-cols-6">
                    <div className=" col-span-7">
                      {dataEdit.map((item) => (
                        <div key={item.accountType}>
                          <div className="grid grid-cols-4 gap-1 px-4 mt-1">
                            <div className="">
                              <input
                                type="text"
                                value={item.accountType}
                                disabled
                                onChange={(e) => setAcctype(e.target.value)}
                                className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                              />
                            </div>
                            <select
                              id="innerduration"
                              name="innerduration"
                              value={item.duration}
                              onChange={(e) =>
                                InnerDurationHandler(e, item.accountType)
                              }
                              className="block w-full px-8 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                            >
                              <option value="">As on Date</option>
                              <option value="0">Today</option>
                              <option value="1">Yesterday</option>
                              <option value="7">Last 7 Days</option>
                              <option value="10">Last 10 Days</option>
                              <option value="cMonth">Current Month</option>
                              <option value="pMonth">Previous Month</option>
                              <option value="custom">Custom</option>
                            </select>

                            <div className="">
                              <input
                                type="text"
                                disabled
                                id={`accountCount_${item.accountType}`}
                                autoComplete="off"
                                placeholder="Count"
                                value={item.accountTypeData.totalAccountCount}
                                className="block w-full px-2 py-1 text-end text-xs font-normal text-gray-600 bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                              />
                            </div>

                            <div className="">
                              <input
                                type="text"
                                disabled
                                id={`totalBalance_${item.accountType}`}
                                autoComplete="off"
                                placeholder="Total Balance"
                                value={item.accountTypeData.totalClosingBalance}
                                className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                              />
                            </div>
                          </div>
                        </div>
                      ))}
                    </div>
                  </div>
                </div>
              </form>
            </div>
          )}
          <div className="overflow-x-auto shadow sm:rounded-md ">
            <div
              onClick={toggleShow1}
              className=" flex items-center  space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
            >
              <p> Total Successful Transactions</p>
              {show1 ? <span>&#9660;</span> : <span>&#9650;</span>}
            </div>
            {show1 && (
              <div className="grid grid-cols-6 px-2">
                <div className=" col-span-11">
                  <div className="grid grid-cols-3 gap-1 px-4">
                    <div className="">
                      <input
                        type="text"
                        value="Total Transaction Count"
                        disabled
                        className="block w-full px-1 py-1 text-xs font-normal text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                      />
                    </div>
                    <div className="">
                      <select
                        id="duration2"
                        name="duration2"
                        value={duration2}
                        onChange={(e) => DurationHandler2(e)}
                        className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      >
                        <option value="0">Today</option>
                        <option value="1">Yesterday</option>
                        <option value="7">Last 7 Days</option>
                        <option value="10">Last 10 Days</option>
                        <option value="cMonth">Current Month</option>
                        <option value="pMonth">Previous Month</option>
                        <option value="custom">Custom</option>
                      </select>
                    </div>
                    <div className="">
                      <input
                        type="text"
                        disabled
                        value={totalTxnCount || "0"}
                        autoComplete="off"
                        placeholder="Count"
                        className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      />
                    </div>
                  </div>

                  <div className="grid grid-cols-4 gap-2 px-4 mt-1">
                    <div className="">
                      <input
                        type="text"
                        value="Total Debit Transaction Count"
                        disabled
                        className="block w-full  py-1 text-xs font-normal text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                      />
                    </div>
                    <div className="">
                      <input
                        type="text"
                        disabled
                        value={totalDebitTxnCount || "0"}
                        autoComplete="off"
                        placeholder="Count"
                        className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      />
                    </div>
                    <div>
                      <label
                        htmlFor="Total Debit Transaction Amount"
                        className="block w-full py-1 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                      >
                        Total Debit Transaction Amount
                      </label>
                    </div>
                    <div className="">
                      <input
                        type="text"
                        disabled
                        value={toalDebitTxnAmount || "0"}
                        autoComplete="off"
                        placeholder="Count"
                        className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      />
                    </div>
                  </div>
                  <div className="grid grid-cols-4 gap-2 px-4 mt-1">
                    <div className="">
                      <input
                        type="text"
                        value="Total Credit Transaction Count"
                        disabled
                        className="block w-full  py-1 text-xs  bg-white font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                      />
                    </div>

                    <div className="">
                      <input
                        type="text"
                        disabled
                        value={totalCreditTxnCount || "0"}
                        autoComplete="off"
                        placeholder="Count"
                        className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      />
                    </div>
                    <div>
                      <label
                        htmlFor="Total Credit Transaction Amount"
                        className="block w-full py-1 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                      >
                        Total Credit Transaction Amount
                      </label>
                    </div>
                    <div className="">
                      <input
                        type="text"
                        disabled
                        value={toalCreditTxnAmount || "0"}
                        autoComplete="off"
                        placeholder="Count"
                        className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                      />
                    </div>
                  </div>
                </div>
              </div>
            )}
          </div>

          <div className="overflow-x-auto shadow sm:rounded-md ">
            <div
              onClick={toggleShowD}
              className=" flex items-center  space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
            >
              <p> Declined Transaction</p>
              {showD ? <span>&#9660;</span> : <span>&#9650;</span>}
            </div>

            {showD && (
              <div className="overflow-auto md:col-span-2 lg:col-span-1  ">
                <form className="">
                  <div className=" px-2  sm:p-2 bg-white ">
                    <div className="grid gap-2 grid-cols-2 px-4 mb-1">
                      <div>
                        <select
                          id="durationD"
                          name="durationD"
                          value={durationD}
                          onChange={(e) => DurationHandlerD(e)}
                          className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                        >
                          <option value="0">Today</option>
                          <option value="1">Yesterday</option>
                          <option value="7">Last 7 Days</option>
                          <option value="10">Last 10 Days</option>
                          <option value="cMonth">Current Month</option>
                          <option value="pMonth">Previous Month</option>
                          <option value="custom">Custom</option>
                        </select>
                      </div>
                      {/* <div className="flex col-span-2 space-x-1 "> */}
                      <div>
                        <input
                          type="text"
                          id="Tcount "
                          value={Tcount || "0"}
                          disabled
                          autoComplete="off"
                          placeholder="Count"
                          className="block w-full px-3 py-1 text-xs text-end font-normal bg-white text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                        />
                        {/* </div> */}
                      </div>
                    </div>
                    <div className=" grid grid-cols-6">
                      <div className=" col-span-7">
                        {/* <div className="grid grid-cols-4 gap-4 px-4 mt-1">
                          <div className="">
                            <input
                              value="Response code "
                              className="block w-full px-2 py-1 text-xs font-normal bg-white text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                            />
                          </div>
                          <div className="">
                            <input
                              value="Response Description "
                              className="block w-full px-2 py-1 text-xs font-normal bg-white text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                            />
                          </div>
                          <div className="">
                            <input
                              value="Transaction Count"
                              className="block w-full px-2 py-1 text-xs font-normal bg-gray-300 text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>
                          <div className="">
                            <input
                              value="Declined Txn Amount"
                              className="block w-full px-2 py-1 text-xs font-normal bg-gray-300 text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>
                        </div> */}
                        <table className="w-full text-xs text-left text-clack dark:text-blue-100 ">
                          <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                            <th
                              scope="col"
                              className="py-2.5 px-7 whitespace-nowrap "
                            >
                              Response code
                            </th>
                            <th
                              scope="col"
                              className="py-2.5    whitespace-nowrap "
                            >
                              Response Description
                            </th>
                            <th
                              scope="col"
                              className="py-2.5    whitespace-nowrap "
                            >
                              Transaction Count
                            </th>
                            <th
                              scope="col"
                              className="py-2.5 whitespace-nowrap "
                            >
                              Declined Txn Amount
                            </th>
                          </thead>
                          <tbody></tbody>
                        </table>
                      </div>
                    </div>

                    <div className="grid grid-cols-6">
                      <div className=" col-span-7">
                        {TdataD.map((item, index) => (
                          <div key={index}>
                            <div className="grid grid-cols-4 gap-2 px-4 mt-1">
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.responseCode || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1  text-xs font-bold text-black text-center bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div className="col">
                                <input
                                  type="text"
                                  disabled
                                  value={item.responseCodeDescr || "-"}
                                  autoComplete="off"
                                  placeholder="Response Code Descr..."
                                  className="block w-full px-2 py-1 text-start text-xs font-bold text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.txnCount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  value={item.declinedTxnAmount || "0"}
                                  disabled
                                  autoComplete="off"
                                  placeholder="Total Balance"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                            </div>
                          </div>
                        ))}
                      </div>
                    </div>
                  </div>
                </form>
              </div>
            )}
          </div>

          <div className="overflow-x-auto shadow sm:rounded-md ">
            <div
              onClick={toggleShow2}
              className=" flex items-center  space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
            >
              <p>Transaction Types</p>
              {show2 ? <span>&#9660;</span> : <span>&#9650;</span>}
            </div>

            {show2 && (
              <>
                <div className="grid grid-cols-4 gap-2 px-4  ">
                  <div className="mt-1 px-2 ">
                    <select
                      id="durationtran"
                      name="durationtran"
                      value={durationtran}
                      onChange={(e) => DurationHandlerTran(e)}
                      className="block w-full px-2 py-1 text-xs font-normal text-black bg-sky-100 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                    >
                      <option value="0">Today</option>
                      <option value="1">Yesterday</option>
                      <option value="7">Last 7 Days</option>
                      <option value="10">Last 10 Days</option>
                      <option value="cMonth">Current Month</option>
                      <option value="pMonth">Previous Month</option>
                      <option value="custom">Custom</option>
                    </select>
                  </div>
                  <div className="col-span-3 border-b  border-gray-200 dark:border-gray-700 ">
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
                          className="flex items-center justify-center bg-blue-300 text-sm w-full px-0 py-1 mb-0 transition-all ease-in-out border-0 rounded-sm cursor-pointer text-slate-700 hover:bg-blue-500 hover:text-white "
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
                          className="flex items-center justify-center bg-blue-300 text-sm w-full px-0 py-1 mb-0 transition-all ease-in-out border-0 rounded-sm cursor-pointer text-slate-700 hover:bg-blue-500 hover:text-white "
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
                            <input
                              type="text"
                              value={inputValue}
                              onChange={(e) => setInputValue(e.target.value)}
                              placeholder="Enter value..."
                              className="w-full px-2 py-1 mb-0 border rounded-sm"
                            />
                          ) : (
                            <button
                              className="flex items-center justify-center bg-blue-300 text-sm w-full px-0 py-1 mb-0 transition-all ease-in-out border-0 rounded-sm cursor-pointer text-slate-700 hover:bg-blue-500 hover:text-white"
                              onClick={() => handleTabClick1("tab3")}
                            >
                              Select Transaction Type
                            </button>
                          )}
                          <button
                            type="button"
                            title="Search"
                            onClick={handleRefreshTab3Data}
                            className="text-sm bg-blue-500 mx-1 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded shadow-lg inner"
                          >
                            Search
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
                    <p className="block font-sans text-base antialiased font-light leading-relaxed text-inherit text-blue-gray-500">
                      <>
                        {ttrantype.map((item, index) => (
                          <div key={item.txnTypeKeyword + index}>
                            <div className="grid grid-cols-8  gap-4 px-4 mt-1">
                              <div className="col-span-2">
                                <input
                                  type="text"
                                  value={item.txnTypeKeyword}
                                  onChange={(e) => setAcctypeT(e.target.value)}
                                  disabled
                                  className="block w-full px-2  py-1 text-xs font-normal text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                />
                              </div>
                              <div className="">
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
                                  className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  <option value="0">Today</option>
                                  <option value="1">Yesterday</option>
                                  <option value="7">Last 7 Days</option>
                                  <option value="10">Last 10 Days</option>
                                  <option value="cMonth">Current Month</option>
                                  <option value="pMonth">Previous Month</option>
                                  <option value="custom">Custom</option>
                                </select>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.tranTypeCount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full py-1 px-2 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div>
                                <label
                                  htmlFor="Total Debit Transaction Amount"
                                  className="block w-full py-1 px-2 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  Total Debit Amount
                                </label>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.totalDebitTxnAmount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div>
                                <label
                                  htmlFor="Total Debit Transaction Amount"
                                  className="block w-full py-1 px-2 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  Total Credit Amount
                                </label>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.totalCreditTxnAmount || 0}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                            </div>
                          </div>
                        ))}
                      </>
                    </p>
                  </div>
                  <div
                    className={`block ${
                      activeTab === "tab2" ? "opacity-100" : "hidden"
                    }`}
                    id="tab2"
                  >
                    <p className="block font-sans text-base antialiased font-light leading-relaxed text-inherit text-blue-gray-500">
                      <>
                        {Ntrantype.map((item, index) => (
                          <div key={item.txnTypeKeyword}>
                            <div className="grid grid-cols-8  gap-4 px-4 mt-1">
                              <div className="col-span-2">
                                <input
                                  type="text"
                                  value={item.txnTypeKeyword}
                                  onChange={(e) => setAcctypeN(e.target.value)}
                                  disabled
                                  className="block w-full px-2 py-1 text-xs font-normal text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                />
                              </div>
                              <div className="">
                                <select
                                  id="durationt"
                                  name="duration"
                                  value={item.duration}
                                  onChange={(e) =>
                                    InnerDurationHandlerN(
                                      e,
                                      item.txnTypeKeyword
                                    )
                                  }
                                  className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  <option value="0">Today</option>
                                  <option value="1">Yesterday</option>
                                  <option value="7">Last 7 Days</option>
                                  <option value="10">Last 10 Days</option>
                                  <option value="cMonth">Current Month</option>
                                  <option value="pMonth">Previous Month</option>
                                  <option value="custom">Custom</option>
                                </select>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.tranTypeCount}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div>
                                <label
                                  htmlFor="Total Debit Transaction Amount"
                                  className="block w-full py-1 px-2 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  Total Debit Amount
                                </label>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.totalDebitTxnAmount}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div>
                                <label
                                  htmlFor="Total Debit Transaction Amount"
                                  className="block w-full py-1 px-2 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                                >
                                  Total Credit Amount
                                </label>
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.totalCreditTxnAmount}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                            </div>
                          </div>
                        ))}
                      </>
                    </p>
                  </div>
                  <div
                    className={`block ${
                      activeTab === "tab3" ? "opacity-100" : "hidden"
                    }`}
                    id="tab3"
                  >
                    <p className="block font-sans text-base antialiased font-light leading-relaxed text-inherit text-blue-gray-500">
                      <div className="grid grid-cols-7 gap-2 px-2 ">
                        <div className="col-span-2">
                          <input
                            type="text"
                            value={txnTypeKeyword || 0}
                            disabled
                            className="block w-full overflow-wrap-normal  px-2 py-1 text-xs font-normal text-black  bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                          />
                        </div>
                        <div className="">
                          <input
                            type="text"
                            disabled
                            value={tranTypeCount}
                            autoComplete="off"
                            placeholder="Count"
                            className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                          />
                        </div>
                        <div>
                          <label
                            htmlFor="Total Debit Transaction Amount"
                            className="block w-full py-1 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                          >
                            Total Debit Amount
                          </label>
                        </div>
                        <div className="">
                          <input
                            type="text"
                            disabled
                            value={totalDebitTxnAmount || 0}
                            autoComplete="off"
                            placeholder="Count"
                            className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                          />
                        </div>
                        <div>
                          <label
                            htmlFor="Total Debit Transaction Amount"
                            className="block w-full py-1 px-2 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                          >
                            Total Credit Amount
                          </label>
                        </div>
                        <div className="">
                          <input
                            type="text"
                            disabled
                            value={totalCreditTxnAmount || 0}
                            autoComplete="off"
                            placeholder="Count"
                            className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                          />
                        </div>
                      </div>
                    </p>
                  </div>
                </div>
              </>
            )}
          </div>

          {/* Tran IN/OUT */}
          <div className="overflow-x-auto shadow sm:rounded-md ">
            <div
              onClick={toggleShowIO}
              className=" flex items-center  space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
            >
              <p>Transfer IN/OUT</p>
              {showIO ? <span>&#9660;</span> : <span>&#9650;</span>}
            </div>

            {showIO && (
              <div className="overflow-auto md:col-span-2 lg:col-span-1  ">
                <form className="">
                  <div className=" px-2  sm:p-2 bg-white ">
                    <div className="grid gap-4 grid-cols-4 px-4 mb-1">
                      <div>
                        <select
                          id="durationio"
                          name="durationio"
                          value={durationio}
                          onChange={(e) => DurationHandlerio(e)}
                          className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                        >
                          <option value="0">Today</option>
                          <option value="1">Yesterday</option>
                          <option value="7">Last 7 Days</option>
                          <option value="10">Last 10 Days</option>
                          <option value="cMonth">Current Month</option>
                          <option value="pMonth">Previous Month</option>
                          <option value="custom">Custom</option>
                        </select>
                      </div>
                    </div>

                    <div className=" grid grid-cols-6">
                      <div className=" col-span-7">
                        {/* <div className="grid grid-cols-4 gap-4 px-4 mt-1">
                          <div className="">
                            <input
                              value="Transactions Type "
                              className="block w-full px-2 py-1 text-xs font-normal bg-gray-300 text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>

                          <div className="">
                            <input
                              value="Transactions Count"
                              className="block w-full px-2 py-1 text-xs font-normal bg-gray-300 text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>
                          <div className="">
                            <input
                              value="Transactions Amount"
                              className="block w-full px-2 py-1 text-xs font-normal bg-gray-300 text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>
                        </div> */}
                        <table className="w-full text-xs text-left text-clack dark:text-blue-100 ">
                          <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                            <th
                              scope="col"
                              className="py-2.5 px-7 whitespace-nowrap "
                            >
                              Transactions Type
                            </th>
                            <th
                              scope="col"
                              className="py-2.5    whitespace-nowrap "
                            >
                              Transactions Count
                            </th>
                            <th
                              scope="col"
                              className="py-2.5    whitespace-nowrap "
                            >
                              Transactions Amount
                            </th>
                          </thead>
                          <tbody></tbody>
                        </table>
                      </div>
                    </div>

                    <div className="grid grid-cols-4">
                      <div className=" col-span-7">
                        {Tdataio.map((item, index) => (
                          <div key={index}>
                            <div className="grid grid-cols-3 gap-2 px-4 mt-1">
                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.tranType || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1  text-xs font-bold text-red-700 text-center bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>

                              <div className="">
                                <input
                                  type="text"
                                  disabled
                                  value={item.txnCount || "0"}
                                  autoComplete="off"
                                  placeholder="Count"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                              <div className="">
                                <input
                                  type="text"
                                  value={item.txnAmount || "0"}
                                  disabled
                                  autoComplete="off"
                                  placeholder="Total Balance"
                                  className="block w-full px-2 py-1 text-end text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0 "
                                />
                              </div>
                            </div>
                          </div>
                        ))}
                      </div>
                    </div>
                  </div>
                </form>
              </div>
            )}
          </div>

          <div className="overflow-x-auto shadow sm:rounded-md ">
            <div
              onClick={toggleShow3}
              className=" flex items-center space-x-2 justify-center text-blue-700  mt-1 hover:text-white border border-sky-700 hover:bg-blue-800 focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2 mb-2 dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800"
            >
              <p>Control and Pool Account Balances</p>
              {show3 ? <span>&#9660;</span> : <span>&#9650;</span>}
            </div>

            {show3 && (
              <div className="overflow-auto   ">
                <form className="">
                  <div className=" px-2  sm:p-2 bg-white ">
                    <div className="grid gap-2 grid-cols-4 px-4 mt-2">
                      <div>
                        <label
                          htmlFor="ControlAccountBalance"
                          className="block w-full px-3 py-1 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                        >
                          Control Account Balance
                        </label>
                      </div>
                      <div>
                        <input
                          type="text"
                          id="ControlAccountBalance"
                          value={controlAccountBalance || "0"}
                          autoComplete="off"
                          disabled
                          placeholder="Control Account Balance"
                          className="block w-full px-3 py-1 text-xs font-normal text-black text-end bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div className="">
                        <label
                          htmlFor="PoolAccountBalance"
                          className="block w-full px-3 py-1 bg-white text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                        >
                          Pool Account Balance
                        </label>
                      </div>
                      <div>
                        <input
                          type="text"
                          id="PoolAccountBalance"
                          value={poolAccountBalance || "0"}
                          autoComplete="off"
                          disabled
                          placeholder="Pool Account Balance"
                          className="block w-full px-3 py-1 text-xs font-normal text-black text-end bg-white bg-clip-padding border border-solid border-gray-200 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                  </div>
                </form>
              </div>
            )}
          </div>
        </div>
      </div>
      {dateOpen && (
        <>
          <Transition appear show={Open} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModals}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
                                    >
                                      Start Date
                                    </label>
                                    <input
                                      type="date"
                                      id="startdate2"
                                      value={startdate}
                                      onChange={(e) =>
                                        setStartdate(e.target.value)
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
                                      id="enddate2"
                                      value={enddate}
                                      onChange={(e) =>
                                        setEnddata(e.target.value)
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
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={Accounttype}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModals}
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
        </>
      )}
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleClickSubmitT}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>

                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalT}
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleClickSubmitN}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalN}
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
        </>
      )}

      {innerdateOpen && (
        <>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
                                    >
                                      Start Date
                                    </label>
                                    <input
                                      type="date"
                                      id="startdate1"
                                      value={startdate1}
                                      onChange={(e) =>
                                        setStartdate1(e.target.value)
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
                                      id="enddate1"
                                      value={enddate1}
                                      onChange={(e) =>
                                        setEnddata1(e.target.value)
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleClickSubmit}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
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
        </>
      )}

      {dateOpen2 && (
        <>
          <Transition appear show={Open3} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModal3}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
                                    >
                                      Start Date
                                    </label>
                                    <input
                                      type="date"
                                      id="startdate2"
                                      value={startdate2}
                                      onChange={(e) =>
                                        setStartdate2(e.target.value)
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
                                      id="enddate2"
                                      value={enddate2}
                                      onChange={(e) =>
                                        setEnddate2(e.target.value)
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={TransactionData}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModal3}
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
        </>
      )}

      {dateOpenD && (
        <>
          <Transition appear show={OpenD} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModalD}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
                                    >
                                      Start Date
                                    </label>
                                    <input
                                      type="date"
                                      id="startdate2"
                                      value={startdateD}
                                      onChange={(e) =>
                                        setStartdateD(e.target.value)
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
                                      id="enddateD"
                                      value={enddateD}
                                      onChange={(e) =>
                                        setEnddateD(e.target.value)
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={TransactionDataD}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalD}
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleRequest}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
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

      {dateOpenio && (
        <>
          <Transition appear show={Openio} as={Fragment}>
            <Dialog as="div" className="relative z-10" onClose={closeModalio}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                      <Dialog.Title
                        as="h3"
                        className="text-sm font-normal leading-6 text-blue-900"
                      >
                        Select From Date and To Date
                      </Dialog.Title>
                      <div className="mt-2">
                        <div className="overflow-hidden shadow sm:rounded-md">
                          <div className="bg-slate-100 px-4 py-2 sm:p-2">
                            <div className="col-span-2 w-40  font-bold text-blue-700">
                              <form className=" space-y-4">
                                <div className="rounded-md space-y-2">
                                  <div>
                                    <label
                                      htmlFor="fromdate"
                                      className="block w-full  py-1  text-xs font-normal  text-black  "
                                    >
                                      Start Date
                                    </label>
                                    <input
                                      type="date"
                                      id="startdateio"
                                      value={startdateio}
                                      onChange={(e) =>
                                        setStartdateio(e.target.value)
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
                                      id="enddateio"
                                      value={enddateio}
                                      onChange={(e) =>
                                        setEnddateio(e.target.value)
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
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-2">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={Transferio}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-2 border border-blue-700 rounded  shadow-lg inner"
                        >
                          ok
                        </button>
                        <button
                          title="Cancel Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-2 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalio}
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
