import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import { Dialog, Transition } from "@headlessui/react";
import { useNavigate } from "react-router-dom";
// import TranEco from "../assets/img/montra.png";
import icon1 from "../../assets/dashboard_icons/green1.png";
import icon2 from "../../assets/dashboard_icons/Green_Dot.png";
import icon3 from "../../assets/dashboard_icons/yellow-png.webp";
import icon4 from "../../assets/dashboard_icons/red1.png";
import icon5 from "../../assets/dashboard_icons/rarrow1.png";
import icon6 from "../../assets/dashboard_icons/greenarrow.png";
import icon7 from "../../assets/dashboard_icons/Aupdown.webp";
// import icon8 from "../assets/dashboard_icons/images_red.jpg";
import icon8 from "../../assets/dashboard_icons/images_red.png";
import icon9 from "../../assets/dashboard_icons/arrow-right.png";
import { Link } from "react-router-dom";
import { Doughnut } from "react-chartjs-2";
import Chart from "chart.js/auto";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
const Newdashboard = () => {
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

  let [Open, setOpen] = useState(false);
  function closeModal() {
    setOpen(false);
    setStartdate("");
    setEnddata("");
  }

  function openModal() {
    setOpen(true);
  }

  const Hanleaccounttype = () => {
    AccounttypeWithDate(startdate, enddate, "custom");
    fetchData(startdate, enddate, "custom");

    closeModal();
  };
  const DurationHandler = (e) => {
    setDateOpen(false);
    const selectData = e.target.value;
    setDuration(selectData);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "") {
      AccounttypeWithDate("", "", selectData);
      fetchData("", "", selectData);
    } else if (selectData === "0") {
      setStartdate(date);
      setEnddata(date);
      AccounttypeWithDate(date, date);
      fetchData(date, date);
    } else if (selectData === "1") {
      AccounttypeWithDate(getPreviousDate(date, 1), getPreviousDate(date, 1));
      fetchData(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 6);
      AccounttypeWithDate(formatDate(fromDate), formatDate(toDate), selectData);
      fetchData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      const toDate = new Date();
      const fromDate = new Date(toDate);
      fromDate.setDate(toDate.getDate() - 9);
      AccounttypeWithDate(formatDate(fromDate), formatDate(toDate), selectData);
      fetchData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpen(true);
      openModal();
    } else if (selectData === "cMonth") {
      const firstDayOfMonth = new Date(
        currentDate.getFullYear(),
        currentDate.getMonth(),
        1
      );
      AccounttypeWithDate(formatDate(firstDayOfMonth), formattedCurrentDate);
      fetchData(formatDate(firstDayOfMonth), formattedCurrentDate);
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
      fetchData(
        formatDate(firstDayOfPreviousMonth),
        formatDate(lastDayOfPreviousMonth)
      );
    }
  };

  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [dateOpen, setDateOpen] = useState(false);
  const [duration, setDuration] = useState("");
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
      } else {
        setAllcount([0]);
        // showError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // convert Date formate like DD/MM/YY

  const formatDate1 = (dateString) => {
    if (!dateString) return "-";

    const date = new Date(Date.parse(dateString));
    const day = date.getDate().toString().padStart(2, "0");
    const month = (date.getMonth() + 1).toString().padStart(2, "0");
    const year = date.getFullYear().toString();

    return `${day}-${month}-${year}`;
  };

  const [datea, setDatea] = useState("");
  const [dateb, setDateb] = useState("");

  //   const formatDate1 = (dateString) => {
  //   if (!dateString) return '-';

  //   const date = new Date(dateString);
  //   const day = date.getDate().toString().padStart(2, '0');
  //   const month = (date.getMonth() + 1).toString().padStart(2, '0');
  //   const year = date.getFullYear().toString().slice(2);

  //   return `${day}-${month}-${year}`;
  // };

  const AccounttypeWithDate = async (startedDate, endDate) => {
    // setTcount("");
    // setAllcount([]); const formatDate = (dateString) => {
    setDatea(startedDate);
    setDateb(endDate);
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

        closeModal();
      } else if (
        response.data.code === "E0000" &&
        response.data.count === "0"
      ) {
        setTcount("0");
        setAllcount([0]);
      } else {
        // Handle other error cases
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const [chartData, setChartData] = useState({ labels: [], datasets: [] });

  const getColor1 = (index) => {
    const colors = ["#90d085", "#caccca", "#f7d7df", "#8c8b8b"];
    return colors[index % colors.length];
  };

  useEffect(() => {
    fetchData1();
  }, []);

  const fetchData1 = async () => {
    const response = await apiUtils.getGet(
      "https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTotalAccounts"
      // "http://103.11.153.212:8185/AmsAPI/dashboard/graph/getTotalAccounts"
      // "https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTotalAccounts"
    );
    console.log("graph");
    console.log(response);

    const dataArr = Array.isArray(response?.data) ? response.data : [];
    const labels = dataArr.map((item) => item.status);
    const counts = dataArr.map((item) => parseInt(item.count));

    setChartData({
      labels: labels,
      datasets: [
        {
          label: "",
          data: counts,
          backgroundColor: ["#90d085", "#caccca", "#f7d7df", "#8c8b8b"],
        },
      ],
    });

    // fetch("https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTotalAccounts")
    //   // fetch("https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTotalAccounts")
    //   .then((response) => response.json())
    //   .then((data) => {
    //     console.log("grap");
    //     console.log(data);

    //     const labels = data.map((item) => item.status);
    //     const counts = data.map((item) => parseInt(item.count));

    //     setChartData({
    //       labels: labels,
    //       datasets: [
    //         {
    //           label: "",
    //           data: counts,
    //           backgroundColor: ["#90d085", "#caccca", "#f7d7df", "#8c8b8b"],
    //         },
    //       ],
    //     });
    //   })
    //   .catch((error) => console.error("Error fetching data:", error));
  };

  const fetchData = async (startedDate, endDate) => {
    const response = await apiUtils.getGet(
      `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTotalAccounts?fromDate=${startedDate}&toDate=${endDate}`
      // `http://103.11.153.212:8185/AmsAPI/graph/getTotalAccounts?fromDate=${startedDate}&toDate=${endDate}`
      // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTotalAccounts?fromDate=${startedDate}&toDate=${endDate}`
    );
    console.log("graph");
    console.log(response);

    const labels = response.data.map((item) => item.status);
    const counts = response.data.map((item) => parseInt(item.count));
    console.log("mbjjhjhjh", count);

    setChartData({
      labels: labels,
      datasets: [
        {
          label: "",
          data: counts,
          backgroundColor: ["#90d085", "#caccca", "#f7d7df", "#8c8b8b"],
        },
      ],
    });

    // fetch(
    //   `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTotalAccounts?fromDate=${startedDate}&toDate=${endDate}`
    //   // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTotalAccounts?fromDate=${startedDate}&toDate=${endDate}`
    // )
    //   .then((response) => response.json())
    //   .then((data) => {
    //     const labels = data.map((item) => item.status);
    //     const counts = data.map((item) => parseInt(item.count));

    //     setChartData({
    //       labels: labels,
    //       datasets: [
    //         {
    //           label: "",
    //           data: counts,
    //           backgroundColor: ["#90d085", "#caccca", "#f7d7df", "#8c8b8b"],
    //         },
    //       ],
    //     });
    //   })
    //   .catch((error) => console.error("Error fetching data:", error));
  };

  // Transfer In/Out
  const [startdateio, setStartdateio] = useState("");
  const [enddateio, setEnddateio] = useState("");
  const [durationio, setDurationio] = useState("");
  const [dateOpenio, setDateOpenio] = useState(false);

  const DurationHandlerio = (e) => {
    setDateOpenio(false);
    const selectData = e.target.value;
    setDurationio(selectData);
    if (selectData === "0") {
      setStartdateio(date);
      setEnddateio(date);
      TransferInOut(date, date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateio(formatDate(yesterday));
      setEnddateio(formatDate(yesterday));
      TransferInOut(formatDate(yesterday), formatDate(yesterday), selectData);
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateio(formatDate(yesterday));
      setEnddateio(date);
      TransferInOut(formatDate(yesterday), date, selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdateio(formatDate(yesterday));
      setEnddateio(date);
      TransferInOut(formatDate(yesterday), date, selectData);
    } else if (selectData === "custom") {
      setDateOpenio(true);
      openModalio();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateio(formatDate(yesterday));
      setEnddateio(date);
      TransferInOut(formatDate(yesterday), date, selectData);
    } else if (selectData === "pMonth") {
      setStartdateio(formatDate(startOfMonth(current)));
      setEnddateio(formatDate(endOfMonth(current)));
      TransferInOut(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };

  const [Tdataio, setTdataio] = useState([]);

  let [Openio, setOpenio] = useState(false);

  function closeModalio() {
    setOpenio(false);
  }

  function openModalio() {
    setOpenio(true);
  }

  const Transferio = () => {
    TransferInOut(startdateio, enddateio, "custom");
    closeModalio();
  };

  const [dateion, setDateIo] = useState("");
  const [dateion1, setDateIo1] = useState("");
  const TransferInOut = async (startdateio, enddateio) => {
    setDateIo(startdateio);
    setDateIo1(enddateio);
    try {
      const plainRequest = {
        fromDate: startdateio,
        toDate: enddateio,
      };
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

  const [traninout, setTraninout] = useState([]);

  const In = traninout.map((t) => [t.txnCount]);

  const Transferinout = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    setDateIo(fromDate);
    setDateIo1(toDate);
    try {
      const plainRequest = {
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransferInAndOut,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdataio(response.data.dataList);
        setTraninout(response.data.dataList);
        //   setTdataio(response.data.dataList[0]);
        //   setTdataio(response.data.dataList[1]);
        //  <div className="">{Tdataio + "/" +tdataio1 || "0"}</div>
      } else {
        // setTdataio([0]);
        // setTcounts("0");
      }
    } catch (error) {}
  };

  // Account types
  const [dataEdit, setDataEdit] = useState({});

  const count = dataEdit.count;

  useEffect(() => {
    AccounTypeCountFirst();
  }, []);

  const AccounTypeCountFirst = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    try {
      const plainRequest = {
        strAccountType: "",
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllAccounTypeCountAndClosingBalance,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setDataEdit(response.data);
        // setDataEdit(response.data.dashboardAccountTypeResponseList);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  // IN /OUt
  let [Openin, setOpenin] = useState(false);
  function closeModalin() {
    setOpenin(false);
  }
  function openModalin() {
    setOpenin(true);
  }

  //

  const [tdataf, setTdataf] = useState({});
  const totalTxnCountf = tdataf.totalSuccessTxnCount;
  const totalSuccessTxnEntries = tdataf.totalSuccessTxnEntries;

  useEffect(() => {
    getTransactionDataf();
  }, []);

  const getTransactionDataf = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);

    try {
      const plainRequest = {
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionData2,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdataf(response.data);
      } else {
        setTdataf([0]);
      }
    } catch (error) {}
  };

  // Total Succefull Transaction
  let [Opens, setOpens] = useState(false);
  function closeModals() {
    setOpens(false);

    // setStartdatep("");
    // setEnddatep("");
  }
  function openModals() {
    getTransactionData1();
    setOpens(true);
  }

  let [Open3, setOpen3] = useState(false);
  function closeModal3() {
    setOpen3(false);
    //  setDuration2("")
  }

  function openModal3() {
    setOpen3(true);
    getTransactionData1();
  }

  const [tdata, setTdata] = useState({});

  useEffect(() => {
    getTransactionData1();
  }, []);
  const [date1, setDate1] = useState("");
  const [date2, setDate2] = useState("");

  const formatDate2 = (dateString) => {
    if (!dateString) return "-";

    const date = new Date(Date.parse(dateString));
    const day = date.getDate().toString().padStart(2, "0");
    const month = (date.getMonth() + 1).toString().padStart(2, "0");
    const year = date.getFullYear().toString().slice(2);

    return `${day}/${month}/${year}`;
  };

  //  const formatDate2 = (dateString) => {
  //   if (!dateString) return '-';

  //   const date = new Date(dateString);
  //   const day = date.getDate().toString().padStart(2, '0');
  //   const month = (date.getMonth() + 1).toString().padStart(2, '0');
  //   const year = date.getFullYear().toString().slice(2);

  //   return `${day}/${month}/${year}`;
  // };

  const getTransactionData1 = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    setDate1(fromDate);
    setDate2(toDate);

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

  const [startdate2, setStartdate2] = useState("");
  const [enddate2, setEnddate2] = useState("");
  const [duration2, setDuration2] = useState("");
  const [dateOpen2, setDateOpen2] = useState(false);

  // const [tdata, setTdata] = useState({});
  // const totalTxnCount = tdata.totalSuccessTxnCount;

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
      remainDays(1);
      setStartdate2(formatDate(yesterday));
      setEnddate2(formatDate(yesterday));
      getTransactionData(
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
      // getTransactionData(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      remainDays(6);
      setStartdate2(formatDate(yesterday));
      setEnddate2(date);
      getTransactionData(formatDate(yesterday), date, selectData);

      // getTransactionData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdate2(formatDate(yesterday));
      setEnddate2(date);
      getTransactionData(formatDate(yesterday), date, selectData);
      // getTransactionData(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpen2(true);
      openModal3();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdate2(formatDate(yesterday));
      setEnddate2(date);
      getTransactionData(formatDate(yesterday), date, selectData);
      // getTransactionData(getPreviousDate(date, current.getDate()), date);
    } else if (selectData === "pMonth") {
      setStartdate2(formatDate(startOfMonth(current)));
      setEnddate2(formatDate(endOfMonth(current)));
      getTransactionData(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      // getTransactionData(
      //   formattedPreviousMonthStartDate,
      //   formattedLastDayOfPreviousMonth
      // );
    }
  };

  const TransactionData = () => {
    getTransactionData(startdate2, enddate2, "custom");
    closeModal3();
  };
  const getTransactionData = async (startdate2, enddate2) => {
    setDate1(startdate2);
    setDate2(enddate2);
    try {
      const plainRequest = { fromDate: startdate2, toDate: enddate2 };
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

  // pop upmoduel

  let [Openp, setOpenp] = useState(false);
  function closeModalp() {
    setOpenp(false);
    setStartdatep("");
    setEnddatep("");
  }
  function openModalp() {
    setOpenp(true);
    //  getTransactionDatap();
  }
  const [tdatap, setTdatap] = useState({});
  //  const totalTxnCount1p = tdata1p.totalSuccessTxnCount;
  const [datap, setDatap] = useState("");
  const [datap1, setDatap1] = useState("");
  useEffect(() => {
    getTransactionData1p();
  }, []);

  const getTransactionData1p = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    setDatap(fromDate);
    setDatap1(toDate);
    try {
      const plainRequest = {
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionData,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdatap(response.data);
      } else {
        setTdatap([0]);
      }
    } catch (error) {}
  };
  const [startdatep, setStartdatep] = useState("");
  const [enddatep, setEnddatep] = useState("");
  const [durationp, setDurationp] = useState("");
  const [dateOpenp, setDateOpenp] = useState(false);

  // const [tdata, setTdata] = useState({});
  // const totalTxnCount = tdata.totalSuccessTxnCount;

  const totalDebitTxnCountp = tdatap.totalDebitTxnCount;

  const toalDebitTxnAmountp = tdatap.totalDebitTxnAmount;
  const totalCreditTxnCountp = tdatap.totalCreditTxnCount;
  const toalCreditTxnAmountp = tdatap.totalCreditTxnAmount;

  const DurationHandlerp = (e) => {
    setDateOpenp(false);
    const selectData = e.target.value;
    setDurationp(selectData);
    if (selectData === "0") {
      setStartdatep(date);
      setEnddatep(date);
      getTransactionDatap(date, date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdatep(formatDate(yesterday));
      setEnddatep(formatDate(yesterday));
      getTransactionDatap(
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
      // getTransactionDatap(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      remainDays(6);
      setStartdatep(formatDate(yesterday));
      setEnddatep(date);
      getTransactionDatap(formatDate(yesterday), date, selectData);
      // getTransactionDatap(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdatep(formatDate(yesterday));
      setEnddatep(date);
      getTransactionDatap(formatDate(yesterday), date, selectData);
      // getTransactionDatap(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpenp(true);
      openModalp();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdatep(formatDate(yesterday));
      setEnddatep(date);
      getTransactionDatap(formatDate(yesterday), date, selectData);
      // getTransactionDatap(getPreviousDate(date, current.getDate()), date);
    } else if (selectData === "pMonth") {
      setStartdatep(formatDate(startOfMonth(current)));
      setEnddatep(formatDate(endOfMonth(current)));
      getTransactionDatap(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      // getTransactionDatap(
      //   formattedPreviousMonthStartDate,
      //   formattedLastDayOfPreviousMonth
      // );
    }
  };

  const TransactionDatap = () => {
    getTransactionDatap(startdatep, enddatep, "custom");
    closeModalp();
  };
  const getTransactionDatap = async (startdatep, enddatep) => {
    setDatap(startdatep);
    setDatap1(enddatep);

    try {
      const plainRequest = {
        fromDate: startdatep,
        toDate: enddatep,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionData,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTdatap(response.data);
      } else {
        setTdatap([0]);
      }
    } catch (error) {}
  };

  // deline
  let [Opend, setOpend] = useState(false);
  function closeModald() {
    setOpend(false);
    // setDurationD("");
    // setTdataD("");
  }
  function openModald() {
    getTransactionDataD1();
    setOpend(true);
  }
  // cust
  let [Opencus, setOpencus] = useState(false);
  function closeModalcus() {
    setOpencus(false);
    // setDurationD("");
    // setTdataD("");
  }
  function openModalcust() {
    setOpencus(true);
    getTransactionDataD1();
  }
  const [Tcount, setTcounts] = useState("");
  const [dated, setDateD] = useState("");
  const [dated1, setDateD1] = useState("");
  useEffect(() => {
    getTransactionDataD1();
  }, []);

  const getTransactionDataD1 = async () => {
    // setTdataD([]);
    // setTcounts("");
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    setDateD(fromDate);
    setDateD1(toDate);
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

  const [startdateD, setStartdateD] = useState("");
  const [enddateD, setEnddateD] = useState("");
  const [durationD, setDurationD] = useState("");
  const [dateOpenD, setDateOpenD] = useState(false);

  const DurationHandlerD = (e) => {
    setDateOpenD(false);
    const selectData = e.target.value;
    setDurationD(selectData);
    // const currentDate = new Date();
    // const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "0") {
      setStartdateD(date);
      setEnddateD(date);
      getTransactionDataD(date, date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateD(formatDate(yesterday));
      setEnddateD(formatDate(yesterday));
      getTransactionDataD(
        formatDate(yesterday),
        formatDate(yesterday),
        selectData
      );
      // getTransactionDataD(getPreviousDate(date, 1), getPreviousDate(date, 1));
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateD(formatDate(yesterday));
      setEnddateD(date);
      getTransactionDataD(formatDate(yesterday), date, selectData);
      // getTransactionDataD(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdateD(formatDate(yesterday));
      setEnddateD(date);
      getTransactionDataD(formatDate(yesterday), date, selectData);
      // getTransactionDataD(formatDate(fromDate), formatDate(toDate), selectData);
    } else if (selectData === "custom") {
      setDateOpenD(true);
      openModalcust();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdateD(formatDate(yesterday));
      setEnddateD(date);
      getTransactionDataD(formatDate(yesterday), date, selectData);
      // getTransactionDataD(formatDate(firstDayOfMonth), formattedCurrentDate);
    } else if (selectData === "pMonth") {
      setStartdateD(formatDate(startOfMonth(current)));
      setEnddateD(formatDate(endOfMonth(current)));
      getTransactionDataD(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      // getTransactionDataD(
      //   formatDate(firstDayOfPreviousMonth),
      //   formatDate(lastDayOfPreviousMonth)
      // );
    }
  };

  const [TdataD, setTdataD] = useState([]);
  //  const num1 = parseInt(Ntrantype);
  //  const num2 = parseInt(Ttrantype);
  //  const result = num1 + num2;

  const TransactionDataD = () => {
    getTransactionDataD(startdateD, enddateD);
    closeModalcus();
  };
  const getTransactionDataD = async (startdateD, enddateD) => {
    setDateD(startdateD);
    setDateD1(enddateD);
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

  // Transacting tansaction type and non Tran types
  const [Ttrantype, setTTrantype] = useState("");

  useEffect(() => {
    const startdatetran = new Date().toISOString().split("T")[0];
    const enddatetran = new Date().toISOString().split("T")[0];
    Ttrantype1(startdatetran, enddatetran);
  }, []);

  const Ttrantype1 = async (startdatetran, enddatetran) => {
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
        setTTrantype(response.data.count);
      } else {
        setTTrantype([0]);
      }
    } catch (error) {
      // handleShowError(
      //   "Data not found "
      // );
    }
  };

  const [Ntrantype, setNTrantype] = useState("");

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
      console.log(plainRequest);
      const response = await apiUtils.getPost(
        ApiPathName.getNonTransactingTransactionTypes,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setNTrantype(response.data.count);
      } else {
        setNTrantype([0]);
      }
    } catch (error) {
      // handleShowError(
      //   "Data not found "
      // );
    }
  };

  //pool account balance
  const [pcdata, setPcData] = useState({});

  const controlAccountBalance = pcdata.controlAccountBalance;
  const poolAccountBalance = pcdata.poolAccountBalance;
  const balanceRatio = controlAccountBalance / poolAccountBalance;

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
      // handleShowError(
      //   "Sorry, the server is under maintenance. Please try again later"
      // );
    }
  };

  const [reload, setReload] = useState(false);
  const [open1, setOpen1] = useState(true);
  sessionStorage.setItem("OpenModel1", open1);
  function refreshPage() {
    setOpen1(!open1);
    setReload(!reload);

    const selectedDuration = document.getElementById("duration").value;
    const durationSelectElement = document.getElementById("duration");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
    // fetchData1();

    const selectedDuration1 = document.getElementById("duration2").value;
    const durationSelectElement1 = document.getElementById("duration2");
    const durationSelectEvent1 = new Event("change", { bubbles: true });
    durationSelectElement1.value = selectedDuration1;
    durationSelectElement1.dispatchEvent(durationSelectEvent1);

    AccounTypeCountFirst();
    getTransactionDataD1();

    const startdatetran = new Date().toISOString().split("T")[0];
    const enddatetran = new Date().toISOString().split("T")[0];
    Ttrantype1(startdatetran, enddatetran);

    const startdatetran1 = new Date().toISOString().split("T")[0];
    const enddatetran1 = new Date().toISOString().split("T")[0];
    Ntrantype1(startdatetran1, enddatetran1);
  }
  // Total succsefull tran
  const [open2, setOpen2] = useState(true);
  sessionStorage.setItem("OpenModel2", open2);
  const refreshPage1 = () => {
    setOpen2(!open2);
    const selectedDuration = document.getElementById("duration2").value;
    const durationSelectElement = document.getElementById("duration2");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
  };
  const [opend3, setOpend3] = useState(true);
  sessionStorage.setItem("OpenModel3", opend3);
  const refreshPage3 = () => {
    setOpend3(!opend3);

    const selectedDuration = document.getElementById("durationp").value;
    const durationSelectElement = document.getElementById("durationp");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
  };

  const [opend, setOpendd] = useState(true);
  sessionStorage.setItem("OpenModeld", opend);
  const refreshPageD = () => {
    setOpendd(!opend);
    console.log("caling decline");
    const selectedDuration = document.getElementById("durationD").value;
    const durationSelectElement = document.getElementById("durationD");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
  };

  const [openio, setOpendio] = useState(true);
  sessionStorage.setItem("OpenModelio", openio);
  const refreshPageio = () => {
    setOpendio(!openio);

    const selectedDuration = document.getElementById("durationio").value;
    const durationSelectElement = document.getElementById("durationio");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
  };

  // Tally status

  let [Opentally, setOpenTaly] = useState(false);
  function closeModaltally() {
    // setDurationts("")
    setOpenTaly(false);
  }
  function openModaltally() {
    setOpenTaly(true);
  }

  let [Opents, setOpents] = useState(false);
  function closeModalts() {
    setOpents(false);
    // setDurationD("");
    // setTdataD("");
  }
  function openModalts() {
    tallystatus();
    TallyGraph1();
    setOpents(true);
  }
  const [datetally, setDatetally] = useState("");
  const [datetally1, setDatetally1] = useState("");

  const [startdatets, setStartdatets] = useState("");
  const [enddatets, setEnddatats] = useState("");
  const [dateOpents, setDateOpents] = useState(false);
  const [durationts, setDurationts] = useState("");
  const [tcountts, setTcountts] = useState({});

  const talliedCount = tcountts.talliedCount;
  const untalliedCount = tcountts.untalliedCount;
  const untalliedACount = tcountts.untalliedACount;
  const untalliedTCount = tcountts.untalliedTCount;
  const successCount = tcountts.successCount;
  const declinedCount = tcountts.declinedCount;
  const transactionCount = tcountts.transactionCount;

  useEffect(() => {
    tallystatus();
  }, []);

  const tallystatus = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    setDatetally(fromDate);
    setDatetally1(toDate);
    try {
      const plainRequest = {
        fromDate: fromDate,
        toDate: toDate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionTallyStaus,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcountts(response.data.dashboardTallyResponse);
      } else {
        setTcountts(0);
        // showError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const handleTally = () => {
    Tallystatus1(startdatets, enddatets, "custom");
    TallyGraph(startdatets, enddatets);
    closeModaltally();
  };
  const Tallystatus1 = async (startdatets, enddatets) => {
    setDatetally(startdatets);
    setDatetally1(enddatets);
    try {
      const plainRequest = {
        fromDate: startdatets,
        toDate: enddatets,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionTallyStaus,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTcountts(response.data.dashboardTallyResponse);
      } else {
        setTcountts(0);
      }
    } catch (error) {}
  };

  const [tallyopen, setTallyOpen] = useState(true);
  sessionStorage.setItem("OpenModeltally", tallyopen);
  const refreshPagetally = () => {
    setTallyOpen(!tallyopen);

    const selectedDuration = document.getElementById("durationts").value;
    const durationSelectElement = document.getElementById("durationts");
    const durationSelectEvent = new Event("change", { bubbles: true });
    durationSelectElement.value = selectedDuration;
    durationSelectElement.dispatchEvent(durationSelectEvent);
  };

  // Graph for tally status
  const getColor = (index) => {
    const colors = [
      "#818cf8",
      "#4ade80",
      "#fbbf24",
      "#fb7185",
      "#f78bdc",
      "#f79374",
    ];
    return colors[index % colors.length];
  };

  const DurationHandlerts = (e) => {
    setDateOpents(false);
    const selectData = e.target.value;
    setDurationts(selectData);
    // const currentDate = new Date();
    // const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "0") {
      setStartdatets(date);
      setEnddatats(date);
      Tallystatus1(date, date);
      TallyGraph(date, date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdatets(formatDate(yesterday));
      setEnddatats(formatDate(yesterday));
      Tallystatus1(formatDate(yesterday), formatDate(yesterday), selectData);
      TallyGraph(formatDate(yesterday), formatDate(yesterday), selectData);
    } else if (selectData === "7") {
      remainDays(6);
      setStartdatets(formatDate(yesterday));
      setEnddatats(date);
      Tallystatus1(formatDate(yesterday), date, selectData);
      TallyGraph(formatDate(yesterday), date, selectData);
    } else if (selectData === "10") {
      remainDays(9);
      setStartdatets(formatDate(yesterday));
      setEnddatats(date);
      Tallystatus1(formatDate(yesterday), date, selectData);
      TallyGraph(formatDate(yesterday), date, selectData);
    } else if (selectData === "custom") {
      setDateOpents(true);
      openModaltally();
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdatets(formatDate(yesterday));
      setEnddatats(date);
      Tallystatus1(formatDate(yesterday), date, selectData);
      TallyGraph(formatDate(yesterday), date, selectData);
    } else if (selectData === "pMonth") {
      setStartdatets(formatDate(startOfMonth(current)));
      setEnddatats(formatDate(endOfMonth(current)));
      Tallystatus1(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
      TallyGraph(
        formattedPreviousMonthStartDate,
        formattedLastDayOfPreviousMonth,
        selectData
      );
    }
  };
  const [chartData1, setChartData1] = useState({ labels: [], datasets: [] });
  const options = {
    plugins: {
      legend: {
        display: false, // Hide the legend (labels)
      },
    },
  };
  useEffect(() => {
    TallyGraph1();
  }, []);

  const TallyGraph1 = async () => {
    const currentDate = new Date();
    const fromDate = currentDate.toISOString().slice(0, 10);
    const toDate = currentDate.toISOString().slice(0, 10);
    const response = await apiUtils.getGet(
      `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${fromDate}&toDate=${toDate}`
      // `http://103.11.153.212:8185/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${fromDate}&toDate=${toDate}`
      // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${fromDate}&toDate=${toDate}`
    );
    console.log("graph");
    console.log(response);

    const dataArr = Array.isArray(response?.data) ? response.data : [];
    const filteredData = dataArr.slice(1);
    console.log("graphTallyGraph1 ");
    const labels = filteredData.map((item) => item.status);
    const counts = filteredData.map((item) => parseInt(item.count));

    setChartData1({
      labels: labels,
      datasets: [
        {
          label: "",
          data: counts,
          backgroundColor: [
            "#818cf8",
            "#4ade80",
            "#fbbf24",
            "#fb7185",
            "#f78bdc",
            "#f79374",
          ],
          borderColor: [
            "#818cf8",
            "#4ade80",
            "#fbbf24",
            "#fb7185",
            "#f78bdc",
            "#f79374",
          ],
          borderWidth: 1,
        },
      ],
    });
    // fetch(
    //   `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${fromDate}&toDate=${toDate}`
    //   // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${fromDate}&toDate=${toDate}`
    // )
    //   .then((response) => response.json())
    //   .then((data) => {
    //     // const labels = data.map((item) => item.status);
    //     // const counts = data.map((item) => parseInt(item.count));

    //     const filteredData = data.slice(1);

    //     const labels = filteredData.map((item) => item.status);
    //     const counts = filteredData.map((item) => parseInt(item.count));

    //     setChartData1({
    //       labels: labels,
    //       datasets: [
    //         {
    //           label: "",
    //           data: counts,
    //           backgroundColor: [
    //             "#818cf8",
    //             "#4ade80",
    //             "#fbbf24",
    //             "#fb7185",
    //             "#f78bdc",
    //             "#f79374",
    //           ],
    //           borderColor: [
    //             "#818cf8",
    //             "#4ade80",
    //             "#fbbf24",
    //             "#fb7185",
    //             "#f78bdc",
    //             "#f79374",
    //           ],
    //           borderWidth: 1,
    //         },
    //       ],
    //     });
    //   })
    //   .catch((error) => console.error("Error fetching data:", error));
  };

  const TallyGraph = async (startdatets, enddatets) => {
    const response = await apiUtils.getGet(
      `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${startdatets}&toDate=${enddatets}`
      // `http://103.11.153.212:8185/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${startdatets}&toDate=${enddatets}`
      // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${startdatets}&toDate=${enddatets}`
    );
    console.log("graph");
    console.log(response);
    console.log("graph TallyGraph ");
    const labels = response.data.map((item) => item.status);
    const counts = response.data.map((item) => parseInt(item.count));

    setChartData1({
      labels: labels,
      datasets: [
        {
          label: "",
          data: counts,
          backgroundColor: [
            "#818cf8",
            "#4ade80",
            "#fbbf24",
            "#fb7185",
            "#f78bdc",
            "#f79374",
          ],
          borderColor: [
            "#818cf8",
            "#4ade80",
            "#fbbf24",
            "#fb7185",
            "#f78bdc",
            "#f79374",
          ],
          borderWidth: 1,
        },
      ],
    });
    // fetch(
    //   `https://ams-dev.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${startdatets}&toDate=${enddatets}`
    //   // `https://ams-qa.montra.org/AmsAPI/dashboard/graph/getTransactionTallyStaus?fromDate=${startdatets}&toDate=${enddatets}`
    // )
    //   .then((response) => response.json())
    //   .then((data) => {
    //     // const labels = data.map((item) => item.status);
    //     // const counts = data.map((item) => parseInt(item.count));
    //     const filteredData = data.slice(1);

    //     const labels = filteredData.map((item) => item.status);
    //     const counts = filteredData.map((item) => parseInt(item.count));

    //     setChartData1({
    //       labels: labels,
    //       datasets: [
    //         {
    //           label: "",
    //           data: counts,
    //           backgroundColor: [
    //             "#818cf8",
    //             "#4ade80",
    //             "#fbbf24",
    //             "#fb7185",
    //             "#f78bdc",
    //             "#f79374",
    //           ],
    //           borderColor: [
    //             "#818cf8",
    //             "#4ade80",
    //             "#fbbf24",
    //             "#fb7185",
    //             "#f78bdc",
    //             "#f79374",
    //           ],
    //           borderWidth: 1,
    //         },
    //       ],
    //     });
    //   })
    //   .catch((error) => console.error("Error fetching data:", error));
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-screen  overflow-auto">
        <div className="w-full shadow-md  mb-2">
          <div className="space-x-6   text-gray-200 border border-sky-700 bg-[#4D5684] focus:ring-4 focus:outline-none focus:ring-blue-300 font-medium  text-sm px-5 py-1 text-center me-2  dark:border-blue-500 dark:text-blue-500 dark:hover:text-white dark:hover:bg-blue-500 dark:focus:ring-blue-800">
            <div className="grid grid-cols-10 gap-2 mt-1">
              <div className="flex justify-start col-span-9   space-x-4">
                <div className="flex space-x-4 text-lg ">Dashboard</div>
              </div>
            </div>
          </div>
          <div className=" bg-gray-100 mt-0.5">
            <div className="flex justify-between bg-gray-100">
              <p className="flex ml-5 font-normal text-black tex-md ">
                {" "}
                Accounts Report
              </p>
              <div className="flex justify-end ml-2">
                <div className="flex space-x-10">
                  <div className="flex px-2 text-sm">
                    <span className="px-1 font-normal">From Date:</span>
                    {datea ? `${datea.split("-").reverse().join("-")}` : "-"}
                  </div>
                  <div className="px-2 text-sm">
                    <span className="px-1 font-normal ">To Date:</span>
                    {dateb ? `${dateb.split("-").reverse().join("-")}` : "-"}
                  </div>
                  <div className="block mb-1">
                    <select
                      id="duration"
                      name="duration"
                      value={duration}
                      onChange={(e) => DurationHandler(e)}
                      className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                    >
                      <option value="">--- As on Date ---</option>
                      <option value="0">Today</option>
                      <option value="1">Yesterday</option>
                      <option value="7">Last 7 Days</option>
                      <option value="10">Last 10 Days</option>
                      <option value="cMonth">Current Month</option>
                      <option value="pMonth">Previous Month</option>
                      <option value="custom">Custom</option>
                    </select>
                  </div>
                  <button onClick={refreshPage} className="flex mr-20 mb-1.5">
                    {" "}
                    <img
                      alt="img loading.."
                      src={icon8}
                      className={`cursor-pointer duration-500 h-6 w-6 ${
                        open1 && "rotate-[360deg]"
                      }`}
                    />
                  </button>
                </div>
              </div>
            </div>
            <div className="grid gap-2 grid-cols-5 px-1">
              <div className=" w-full mb-2 py-4 flex flex-col items-center justify-center px-1 text-xs font-normal  text-white bg-[#4D5684] showdow shadow-inner rounded border">
                <h3 className="">Total Accounts</h3>
                <p className="font-bold flex  ">
                  {tcount || 0}{" "}
                  <img className="w-6 h-5 " src={icon1} alt="logo" />
                </p>
              </div>
              {allcount.map((item) => (
                <>
                  <div className=" w-full flex py-4 flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#D0EACC] showdow shadow-inner rounded border">
                    <h3 className="">Total Active Accounts</h3>
                    <p className="font-bold flex ">
                      {item.Active || 0}{" "}
                      <img className="w-2 h-2 mx-1" src={icon2} alt="logo" />
                    </p>
                  </div>
                  <div className=" w-full mb-2 py-4 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black bg-[#F1F0E3] showdow shadow-inner rounded border">
                    <h3 className=""> Total Dormant Accounts</h3>
                    <p className="font-bold flex ">
                      {item.Dormant || 0}{" "}
                      <img className="w-2 h-2  mx-1" src={icon3} alt="logo" />
                    </p>
                  </div>

                  <div className=" w-full flex py-4 flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FFE7E7] showdowshadow-inner rounded border">
                    <h3 className=""> Total Closed Accounts</h3>
                    <p className="font-bold flex ">
                      {item.Closed || 0}{" "}
                      <img className="w-6 h-5 " src={icon4} alt="logo" />
                    </p>
                  </div>
                  <div className=" w-full flex py-4 flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#EFEFEF] showdow shadow-inner rounded border">
                    <h3 className="">Total Pre-Closure Accounts</h3>
                    <p className="font-bold flex ">
                      {item.PreClosure || 0}{" "}
                      <img className="w-6 h-5 " src={icon4} alt="logo" />
                    </p>
                  </div>
                </>
              ))}
            </div>
          </div>
        </div>

        {/* fram 2 */}

        <div className="overflow-x-auto shadow rounded-md  ">
          {/* <form className=" "> */}
          <div className="grid w-full md:grid-cols-3 gap-1 mt-1 ">
            <div className="grid gap-1 grid-cols-1 px-1 col-span-2  ">
              <div className=" shadow rounded-md bg-white ">
                <div class=" border-gray-200 dark:bg-gray-900 border rounded-t-md bg-gray-200 focus:ring-4 font-normal text-sm">
                  <div class="max-w-screen-xl flex flex-wrap items-center justify-between mx-auto p-1">
                    <div class="flex items-center space-x-2 rtl:space-x-reverse">
                      <span class="self-center text-sm font-semibold whitespace-nowrap dark:text-white">
                        Total Successful Transactions
                      </span>
                      <select
                        id="duration2"
                        name="duration2"
                        value={duration2}
                        onChange={(e) => DurationHandler2(e)}
                        className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="0">--- Today ---</option>
                        <option value="1">Yesterday</option>
                        <option value="7">Last 7 Days</option>
                        <option value="10">Last 10 Days</option>
                        <option value="cMonth">Current Month</option>
                        <option value="pMonth">Previous Month</option>
                        <option value="custom">Custom</option>
                      </select>
                    </div>
                    <div class="flex items-center md:order-2 space-x-3 md:space-x-0 rtl:space-x-reverse">
                      <button onClick={refreshPage1}>
                        <img
                          alt="img loading.."
                          src={icon8}
                          className={`cursor-pointer duration-500 h-6 w-7 ${
                            open2 && "rotate-[360deg]"
                          }`}
                        />
                      </button>
                    </div>
                    <div class="items-center justify-between hidden w-full md:flex md:w-auto ">
                      <div class="flex flex-col font-medium p-4 md:p-0 mt-1 rounded-sm   md:space-x-2 rtl:space-x-reverse md:flex-row md:mt-0 md:border-0 dark:bg-gray-800 md:dark:bg-gray-900 dark:border-gray-700">
                        <div className="px-2 text-xs">
                          <span className="px-1 font-normal">From Date:</span>
                          {date1
                            ? `${date1.split("-").reverse().join("-")}`
                            : "-"}
                        </div>

                        <div className="px-2 text-xs">
                          <span className="px-1 font-normal">To Date:</span>
                          {date2
                            ? `${date2.split("-").reverse().join("-")}`
                            : "-"}
                        </div>
                      </div>
                    </div>
                  </div>
                </div>

                <div className="grid gap-2 grid-cols-2 px-1  mb-1">
                  <div className="space-y-2 mt-2">
                    <div className="flex justify-center text-sm">
                      Total Transaction Debit /Credit Count
                    </div>

                    <div className="grid gap-2 grid-cols-1 px-1 ">
                      <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                        <h3 className="">Debit / Credit </h3>
                        <p className="font-bold flex mt-1 px-2">
                          {totalDebitTxnCount || "0"} /{" "}
                          {totalCreditTxnCount || "0"}
                          <img
                            className="w-4 h-3 mx-2 mt-1 "
                            src={icon7}
                            alt="logo"
                          />{" "}
                        </p>
                      </div>
                    </div>
                  </div>

                  <div className="space-y-2 mt-2">
                    <p className="flex justify-center text-sm">
                      Total Transaction Debit /Credit Amount
                    </p>
                    <div className="grid gap-2 grid-cols-1 px-1 ">
                      <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                        <h3 className=""> Debit / Credit</h3>
                        <p className="font-bold flex mt-1">
                          {toalDebitTxnAmount || "0"} /{" "}
                          {toalCreditTxnAmount || 0}
                          <img
                            className="w-4 h-3 mx-2 mt-1 "
                            src={icon7}
                            alt="logo"
                          />{" "}
                        </p>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
              <div className="grid w-full md:grid-cols-1 gap-2 ">
                <div className="w-full shadow-md  mb-2">
                  <div className="  flex justify-center space-x-6 rounded-t-md  text-black border  bg-[#9BCD93] focus:ring-4 focus:outline-none font-normal text-sm px-4 py-1 text-center me-2 mb-2  dark:text-blue-500 dark:hover:text-white ">
                    <div className="flex space-x-2 ">
                      Choose your perference
                    </div>
                  </div>
                  <div className="grid gap-2 grid-rows-2 ">
                    <div className="grid gap-2 grid-cols-12 px-1 mt-4">
                      <Link
                        to={`/accounttype`}
                        className=" py-4 w-full col-span-3  mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9]  rounded border border-b-4 dark:bg-gray-800"
                      >
                        <h3 className=""> Total Accounts Type</h3>
                        <p className="font-bold flex mt-1">
                          {count || "0"}
                          {/* <img className="w-6 h-5 " src={icon6} alt="logo" /> */}
                        </p>
                      </Link>

                      <button
                        type="button"
                        onClick={openModals}
                        className=" transition col-span-3 delay-150 duration-300 ease-in-out py-4 w-full mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9]    rounded border  border-b-4 dark:bg-gray-800"
                      >
                        <h3 className=""> Total Successful Transactions</h3>
                        <span className="">Count / Entries</span>
                        <p className="font-bold flex mt-1">
                          {/* {totalTxnCountf || "0"} */}
                          {tdata.totalSuccessTxnCount || "0"}/{" "}
                          {tdata.totalSuccessTxnEntries || "0"}{" "}
                          {/* <img className="w-6 h-5 " src={icon4} alt="logo" /> */}
                        </p>
                      </button>
                      <button
                        type="button"
                        onClick={openModald}
                        className="py-4 w-full col-span-3 mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9]  border  rounded  border-b-4 dark:bg-gray-800"
                      >
                        <h3 className="">Total Declined Transaction</h3>
                        <p className="font-bold flex mt-1">
                          {Tcount || 0}{" "}
                          <img className="w-6 h-5 " src={icon5} alt="logo" />
                        </p>
                      </button>

                      <button
                        title="Tally status"
                        type="button"
                        onClick={openModalts}
                        className="py-4 w-full col-span-3 mb-2 flex flex-col items-center justify-center  text-xs font-normal  text-black  bg-[#FCFFF9]  border  rounded  border-b-4 dark:bg-gray-800"
                      >
                        <h3 className="">System Tally Status</h3>
                        <p className="font-bold flex mt-1">
                          {/* {Tcount || 0}{" "} */}
                          <img className="w-6 h-5 " src={icon9} alt="logo" />
                        </p>
                      </button>
                    </div>
                    <div className="grid gap-2 grid-cols-3 px-1 ">
                      <Link
                        to={`/transactiontypes`}
                        className="py-4 w-full mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9]    rounded border  border-b-4 dark:bg-gray-800"
                      >
                        <h3 className="">Total Transaction Types</h3>
                        <span className="">
                          Transacting / NonTransacting TranType
                        </span>
                        <p className="font-bold flex mt-1">
                          {Ttrantype || "0"} / {Ntrantype || "0"}{" "}
                          {/* <img className="w-6 h-5 " src={icon4} alt="logo" /> */}
                        </p>
                      </Link>

                      <button
                        type="button"
                        onClick={openModalin}
                        className="py-4 w-full mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9] border rounded  border-b-4 dark:bg-gray-800"
                      >
                        <h3 className="">Total Transfer IN/OUT </h3>
                        <p className="font-bold flex mt-1  ">
                          <div>
                            {In[0]} / {In[1] || 0}
                          </div>
                          {/* {Tdataio.map((item) => ( */}
                          {/* <div className="">{ || "0"}</div> */}
                          {/* ))} */}
                          <img
                            className="w-4 h-3 mx-2 "
                            src={icon7}
                            alt="logo"
                          />{" "}
                        </p>{" "}
                      </button>
                      <div className="py-4 w-full mb-2 flex flex-col items-center justify-center px-1 text-xs font-normal  text-black  bg-[#FCFFF9] border rounded  border-b-4 dark:bg-gray-800">
                        <h3 className="">Contorl/Pool Account Balances</h3>
                        <p className="font-bold flex mt-1">
                          {controlAccountBalance || "0"} /{" "}
                          {poolAccountBalance || "0"}
                          {/* <img className="w-6 h-5 " src={icon4} alt="logo" /> */}
                        </p>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            </div>

            {/* Graph */}

            <div className="grid md:grid-cols-1">
              <div className="flex justify-between content-end space-x-36">
                <p className="text-sm font-semibold text-gray-700 flex items-start">
                  <span className="flex-none">Account Report</span>
                  {/* Empty span for spacing */}
                </p>
                <span className="flex-grow">
                  {" "}
                  {chartData.labels.map((label, index) => (
                    <div key={index} className="flex text-xs w-40">
                      <span
                        className="w-4 h-3 mr-1 rounded-xs"
                        style={{ backgroundColor: getColor1(index) }}
                      ></span>
                      <span className="mr-1 px-2 w-24">{label}</span>
                      <span className="ml-1 px-2 w-16">
                        {chartData.datasets[0].data[index]}
                      </span>
                    </div>
                  ))}
                </span>
              </div>
              <div className="px-4  h-full max-h-sm  w-full max-w-sm relative">
                <Doughnut data={chartData} options={options} />
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Dialogs  */}
      {/* Total IN /OUT */}
      <Transition appear show={Openin} as={Fragment}>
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
                <Dialog.Panel className="w-full max-w-screen-md transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    // className="text-sm font-normal leading-6 text-blue-900"
                  >
                    {/* <div className="  space-x-4 rounded-t-md   text-black border  bg-gray-200 focus:ring-4 font-medium text-sm px-4 py-1 text-center ">
                      <div className="grid gap-2 grid-cols-9 px-1">
                        <div className="flex justify-center col-span-8  space-x-4">
                          <div className="flex space-x-2">
                            Total Transfer IN / OUT
                          </div>
                          <div className="">
                            <select
                              id="durationio"
                              name="durationio"
                              value={durationio}
                              onChange={(e) => DurationHandlerio(e)}
                              className="block w-full px-1 py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            >
                              <option value="0">--- Today ---</option>
                              <option value="1">Yesterday</option>
                              <option value="7">Last 7 Days</option>
                              <option value="10">Last 10 Days</option>
                              <option value="cMonth">Current Month</option>
                              <option value="pMonth">Previous Month</option>
                              <option value="custom">Custom</option>
                            </select>
                          </div>
                        </div>

                        <div className="flex justify-end space-x-2">
                          <button
                            onClick={refreshPageio}
                            className="flex justify-end items-end"
                          >
                            {" "}
                           
                            <img
                              alt="img loading.."
                              src={icon8}
                              className={`cursor-pointer duration-500 h-6 w-7 ${
                                openio && "rotate-[360deg]"
                              }`}
                            />
                          </button>
                        </div>
                      </div>
                    </div> */}

                    <div class=" border-gray-200 dark:bg-gray-900 border rounded-t-md bg-gray-200 focus:ring-4 font-normal text-sm">
                      <div class="max-w-screen-xl flex flex-wrap items-center justify-between mx-auto p-2">
                        <div class="flex items-center space-x-2 rtl:space-x-reverse">
                          <span class="self-center text-sm font-semibold whitespace-nowrap dark:text-white">
                            {" "}
                            Total Transfer IN / OUT
                          </span>
                          <select
                            id="durationio"
                            name="durationio"
                            value={durationio}
                            onChange={(e) => DurationHandlerio(e)}
                            className="block w-full px-1 py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          >
                            <option value="0">--- Today ---</option>
                            <option value="1">Yesterday</option>
                            <option value="7">Last 7 Days</option>
                            <option value="10">Last 10 Days</option>
                            <option value="cMonth">Current Month</option>
                            <option value="pMonth">Previous Month</option>
                            <option value="custom">Custom</option>
                          </select>
                        </div>
                        <div class="flex items-center md:order-2 space-x-3 md:space-x-0 rtl:space-x-reverse">
                          <button
                            onClick={refreshPageio}
                            className="flex justify-end items-end"
                          >
                            {" "}
                            <img
                              alt="img loading.."
                              src={icon8}
                              className={`cursor-pointer duration-500 h-6 w-7 ${
                                openio && "rotate-[360deg]"
                              }`}
                            />
                          </button>
                        </div>

                        <div class="items-center justify-between hidden w-full md:flex md:w-auto ">
                          <div class="flex flex-col font-medium p-4 md:p-0 mt-1 rounded-sm   md:space-x-2 rtl:space-x-reverse md:flex-row md:mt-0 md:border-0 dark:bg-gray-800 md:dark:bg-gray-900 dark:border-gray-700">
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">From Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {/* {dateion || "-"} */}
                                {formatDate1(dateion)}
                              </p>
                            </div>
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">To Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {/* {dateion1 || "-"} */}
                                {formatDate1(dateion1)}
                              </p>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </Dialog.Title>

                  <div className="grid gap-2 grid-cols-2 px-1  mb-2">
                    <div className="space-y-2 mt-4">
                      <div className="flex justify-center text-sm">
                        Transfer Count TIN / TOT
                      </div>

                      <div className="grid gap-2 grid-cols-2 px-1 ">
                        {Tdataio.map((item, index) => (
                          <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                            <h3 className=""> {item.tranType || "0"}</h3>
                            <p className="font-bold flex mt-1">
                              {item.txnCount || "0"}
                            </p>
                          </div>
                        ))}
                        {/* <div className=" w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9] bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0">
                          <h3 className="">TOT</h3>
                          <p className="font-bold flex mt-1">
                            {item.PreClosure || 0}{" "}
                            <img className="w-6 h-5 " src={icon4} alt="logo" />
                          </p>
                        </div>{" "} */}
                      </div>
                    </div>

                    <div className="space-y-2 mt-4">
                      <p className="flex justify-center text-sm">
                        Transfer Amount TIN / TOT
                      </p>
                      <div className="grid gap-2 grid-cols-2 px-1 ">
                        {Tdataio.map((item, index) => (
                          <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                            <h3 className=""> {item.tranType || "0"}</h3>
                            <p className="font-bold flex mt-1">
                              {item.txnAmount || "0"}
                              {/* <img className="w-6 h-5 " src={icon4} alt="logo" /> */}
                            </p>
                          </div>
                        ))}
                        {/* <div className=" w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9] bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0">
                            <h3 className="">TOT</h3>
                            <p className="font-bold flex mt-1">
                              {item.PreClosure || 0}{" "}
                              <img
                                className="w-6 h-5 "
                                src={icon4}
                                alt="logo"
                              />
                            </p>
                          </div>{" "} */}
                      </div>
                    </div>
                  </div>

                  <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                    <button
                      title="Close Here"
                      type="button"
                      className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                      onClick={closeModalin}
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

      {/* total succeful Transaction */}
      <Transition appear show={Opens} as={Fragment}>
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

          <div className="fixed inset-0  h-full">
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
                <Dialog.Panel className="w-full max-w-screen-md transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title as="h3">
                    <div class=" border-gray-200 dark:bg-gray-900 border rounded-t-md bg-gray-200 focus:ring-4 font-normal text-sm">
                      <div class="max-w-screen-xl flex flex-wrap items-center justify-between mx-auto p-2">
                        <div class="flex items-center space-x-2 rtl:space-x-reverse">
                          <span class="self-center text-sm font-semibold whitespace-nowrap dark:text-white">
                            Total Successful Transactions
                          </span>
                          <select
                            id="durationp"
                            name="durationp"
                            value={durationp}
                            onChange={(e) => DurationHandlerp(e)}
                            className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            <option value="0">--- Today ---</option>
                            <option value="1">Yesterday</option>
                            <option value="7">Last 7 Days</option>
                            <option value="10">Last 10 Days</option>
                            <option value="cMonth">Current Month</option>
                            <option value="pMonth">Previous Month</option>
                            <option value="custom">Custom</option>
                          </select>
                        </div>
                        <div class="flex items-center md:order-2 space-x-3 md:space-x-0 rtl:space-x-reverse">
                          <button
                            onClick={refreshPage3}
                            className="flex justify-end items-end"
                          >
                            {" "}
                            <img
                              alt="img loading.."
                              src={icon8}
                              className={`cursor-pointer duration-500 h-6 w-7 ${
                                opend3 && "rotate-[360deg]"
                              }`}
                            />
                          </button>
                        </div>

                        <div class="items-center justify-between hidden w-full md:flex md:w-auto ">
                          <div class="flex flex-col font-medium p-4 md:p-0 mt-1 rounded-sm   md:space-x-2 rtl:space-x-reverse md:flex-row md:mt-0 md:border-0 dark:bg-gray-800 md:dark:bg-gray-900 dark:border-gray-700">
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">From Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {/* {datap || "-"} */}
                                {formatDate1(datap)}
                              </p>
                            </div>
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">To Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {/* {datap1 || "-"} */}
                                {formatDate1(datap1)}
                              </p>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                    {/* <div className="  space-x-4 rounded-t-md   text-black border  bg-gray-200 focus:ring-4 font-medium text-sm px-4 py-1 text-center ">
                      <div className="grid gap-2 grid-cols-9 px-1">
                        <div className="flex justify-center col-span-8 space-x-4">
                          <div className="flex space-x-2">
                            Total Successful Transactions
                          </div>
                          <div className="">
                            <select
                              id="durationp"
                              name="durationp"
                              value={durationp}
                              onChange={(e) => DurationHandlerp(e)}
                              className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="0">--- Today ---</option>
                              <option value="1">Yesterday</option>
                              <option value="7">Last 7 Days</option>
                              <option value="10">Last 10 Days</option>
                              <option value="cMonth">Current Month</option>
                              <option value="pMonth">Previous Month</option>
                              <option value="custom">Custom</option>
                            </select>
                          </div>
                        </div>
                        <div className="flex justify-end space-x-2">
                          <button
                            onClick={refreshPage3}
                            className="flex justify-end items-end"
                          >
                            {" "}
                            <img
                              alt="img loading.."
                              src={icon8}
                              className={`cursor-pointer duration-500 h-6 w-7 ${
                                opend3 && "rotate-[360deg]"
                              }`}
                            />
                         
                          </button>
                        </div>
                      </div>
                    </div> */}
                  </Dialog.Title>

                  <div className="grid gap-2 grid-cols-2 px-1  mb-2">
                    <div className="space-y-2 mt-4">
                      <div className="flex justify-center text-sm">
                        Total Transaction Debit /Credit Count
                      </div>

                      <div className="grid gap-2 grid-cols-1 px-1 ">
                        <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                          <h3 className="">Debit / Credit </h3>
                          <p className="font-bold flex mt-1 mx-2">
                            {totalDebitTxnCountp || "0"} /
                            {totalCreditTxnCountp || "0"}{" "}
                            <img
                              className="w-4 h-3 mx-2 mt-1 "
                              src={icon7}
                              alt="logo"
                            />{" "}
                          </p>
                        </div>
                      </div>
                    </div>

                    <div className="space-y-2 mt-4">
                      <p className="flex justify-center text-sm">
                        Total Transaction Debit /Credit Amount
                      </p>
                      <div className="grid gap-2 grid-cols-1 px-1 ">
                        <div className="py-3 w-full flex flex-col mb-2 items-center justify-center px-1 text-xs font-normal  text-black bg-[#FCFFF9]  border rounded  border-b-4 dark:bg-gray-800">
                          <h3 className=""> Debit / Credit</h3>
                          <p className="font-bold flex mt-1">
                            {toalDebitTxnAmountp || "0"} /
                            {toalCreditTxnAmountp || 0}{" "}
                            <img
                              className="w-4 h-3 mx-2 mt-1 "
                              src={icon7}
                              alt="logo"
                            />{" "}
                          </p>
                        </div>
                      </div>
                    </div>
                  </div>

                  <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                    <button
                      title="Close Here"
                      type="button"
                      className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                      onClick={closeModals}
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

      {/* Account report */}

      {dateOpen && (
        <>
          <Transition appear show={Open} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdate2"
                                    value={startdate}
                                    onChange={(e) =>
                                      setStartdate(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                                    onChange={(e) => setEnddata(e.target.value)}
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>

                            {""}
                          </div>
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={Hanleaccounttype}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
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
        </>
      )}

      {/* Total Decline Txn type */}
      <Transition appear show={Opend} as={Fragment}>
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
                <Dialog.Panel className=" w-full max-w-screen-md  transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    // className="text-sm font-normal leading-6 text-blue-900"
                  >
                    <div class=" border-gray-200 dark:bg-gray-900 border rounded-t-md bg-gray-200 focus:ring-4 font-normal text-sm">
                      <div class="max-w-screen-xl flex flex-wrap items-center justify-between mx-auto p-2">
                        <div class="flex items-center space-x-2 rtl:space-x-reverse">
                          <span class="self-center text-sm font-semibold whitespace-nowrap dark:text-white">
                            Declined Transaction
                          </span>
                          <select
                            id="durationD"
                            name="durationD"
                            value={durationD}
                            onChange={(e) => DurationHandlerD(e)}
                            className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          >
                            <option value="0">--- Today ---</option>
                            <option value="1">Yesterday</option>
                            <option value="7">Last 7 Days</option>
                            <option value="10">Last 10 Days</option>
                            <option value="cMonth">Current Month</option>
                            <option value="pMonth">Previous Month</option>
                            <option value="custom">Custom</option>
                          </select>
                        </div>
                        <div class="flex items-center md:order-2 space-x-3 md:space-x-0 rtl:space-x-reverse">
                          <button
                            onClick={refreshPageD}
                            className="flex justify-end items-end"
                          >
                            {" "}
                            <img
                              alt="img loading.."
                              src={icon8}
                              className={`cursor-pointer duration-500 h-6 w-7 ${
                                opend && "rotate-[360deg]"
                              }`}
                            />
                          </button>
                        </div>

                        <div class="items-center justify-between hidden w-full md:flex md:w-auto ">
                          <div class="flex flex-col font-medium p-4 md:p-0 mt-1 rounded-sm   md:space-x-2 rtl:space-x-reverse md:flex-row md:mt-0 md:border-0 dark:bg-gray-800 md:dark:bg-gray-900 dark:border-gray-700">
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">From Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {formatDate1(dated)}
                              </p>
                            </div>
                            <div className="flex px-2 space-x-2">
                              <p class="block text-black    ">To Date:</p>
                              <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                                {formatDate1(dated1)}
                              </p>
                            </div>
                          </div>
                        </div>
                      </div>
                    </div>
                  </Dialog.Title>

                  <div className="overflow-x-auto  relative shadow-md ">
                    <div className="table-wrap block max-h-[30rem] ">
                      <table className="w-full text-xs text-clack text-center font-normal ">
                        <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                          <th
                            scope="col"
                            className="py-2 px-1  whitespace-nowrap "
                          >
                            <div>Response code</div>
                          </th>

                          <th
                            scope="col"
                            className="py-2 px-1 text-center whitespace-nowrap"
                          >
                            <div>Response Description </div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-1  whitespace-nowrap "
                          >
                            <div>Transaction Count</div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-1  whitespace-nowrap "
                          >
                            <div>Declined Txn Amount</div>
                          </th>
                        </thead>
                        <tbody>
                          <>
                            {TdataD.map((item, index) => (
                              <tr
                                key={index}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="px-1 py-2 whitespace-nowrap">
                                  {/* <input
                                    id="responseCode"
                                    name="responseCode"
                                    value={item.responseCode || "0"}
                                    disabled
                                    className="bg-white text-center"
                                    //   className="block w-full px-1 py-1 text-xs font-normal text-black bg-gray-200 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                  /> */}
                                  <div className="bg-white text-center">
                                    {item.responseCode || "0"}
                                  </div>
                                </td>
                                <td className="px-1 py-2 text-center whitespace-nowrap">
                                  <div className="bg-white text-center">
                                    {item.responseCodeDescr || "-"}
                                  </div>
                                </td>
                                <td className="px-1 py-2 whitespace-nowrap text-right">
                                  <div className=" bg-white">
                                    {item.txnCount || "0"}
                                  </div>
                                </td>
                                <td className="px-1 py-2  whitespace-nowrap text-right ">
                                  <div className=" bg-white">
                                    {item.declinedTxnAmount || "0"}
                                  </div>
                                </td>
                              </tr>
                            ))}
                          </>
                        </tbody>
                      </table>
                    </div>
                  </div>

                  <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                    <button
                      title="Close Here"
                      type="button"
                      className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                      onClick={closeModald}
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

      {/* duration  cust*/}
      {dateOpenD && (
        <>
          <Transition appear show={Opencus} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdate2"
                                    value={startdateD}
                                    onChange={(e) =>
                                      setStartdateD(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={TransactionDataD}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalcus}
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

      {dateOpenio && (
        <>
          <Transition appear show={Openio} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdateio"
                                    value={startdateio}
                                    onChange={(e) =>
                                      setStartdateio(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>
                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={Transferio}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalio}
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

      {/* Total succed txn type */}
      {dateOpen2 && (
        <>
          <Transition appear show={Open3} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-sm bg-gray-100 p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdate2"
                                    value={startdate2}
                                    onChange={(e) =>
                                      setStartdate2(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="username"
                                  />
                                </div>

                                <div>
                                  <label
                                    htmlFor="todate"
                                    className="block w-full  py-1  text-xs font-normal  text-black   "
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
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={TransactionData}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModal3}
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

      {/* popup module */}
      {dateOpenp && (
        <>
          <Transition appear show={Openp} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-sm bg-gray-100 p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdate2"
                                    value={startdatep}
                                    onChange={(e) =>
                                      setStartdatep(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="username"
                                  />
                                </div>

                                <div>
                                  <label
                                    htmlFor="todate"
                                    className="block w-full  py-1  text-xs font-normal  text-black   "
                                  >
                                    End Date
                                  </label>
                                  <input
                                    type="date"
                                    id="enddate2"
                                    value={enddatep}
                                    onChange={(e) =>
                                      setEnddatep(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>
                          </div>
                          {""}
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={TransactionDatap}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModalp}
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

      {/* Tally status */}

      <Transition appear show={Opents} as={Fragment}>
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

          <div className="fixed inset-0   h-full">
            <div className="flex items-enter justify-center p-6 text-center mt-8 mb-4">
              <Transition.Child
                as={Fragment}
                enter="ease-out duration-300"
                enterFrom="opacity-0 scale-95"
                enterTo="opacity-100 scale-100"
                leave="ease-in duration-200"
                leaveFrom="opacity-100 scale-100"
                leaveTo="opacity-0 scale-95"
              >
                <Dialog.Panel className="w-8/12 max-w-full transform overflow-hidden rounded-md bg-white p-2 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    className=" grid gap-2 grid-cols-9 py-1 bg-gray-200 text-sm font-normal leading-6 "
                  >
                    <div className="flex justify-center col-span-8  px-2 text-lg font-bold  text-green-700">
                      <p>System Tally Status</p>
                    </div>
                    <div className="flex justify-center   ">
                      <button
                        type="button"
                        onClick={closeModalts}
                        class="text-red-400 bg-transparent hover:bg-red-200 hover:text-gray-900 rounded-lg text-sm w-8 h-8 ms-auto inline-flex justify-center items-center dark:hover:bg-gray-600 dark:hover:text-white"
                        data-modal-hide="default-modal"
                      >
                        <svg
                          class="w-3 h-3"
                          aria-hidden="true"
                          xmlns="http://www.w3.org/2000/svg"
                          fill="none"
                          viewBox="0 0 14 14"
                        >
                          <path
                            stroke="currentColor"
                            stroke-linecap="round"
                            stroke-linejoin="round"
                            stroke-width="2"
                            d="m1 1 6 6m0 0 6 6M7 7l6-6M7 7l-6 6"
                          />
                        </svg>
                        <span class="sr-only">Close modal</span>
                      </button>
                    </div>
                  </Dialog.Title>

                  <div class=" border-gray-200 dark:bg-gray-900 border rounded-t-md bg-white mt-1 focus:ring-4 font-normal text-sm">
                    <div class="max-w-screen-xl flex flex-wrap items-center justify-between mx-auto p-2">
                      <div class="flex items-center space-x-2 rtl:space-x-reverse">
                        <span class="self-center text-sm font-semibold whitespace-nowrap dark:text-white">
                          Total Transactions :{" "}
                          <span className="text-blue-700 px-2">
                            {transactionCount}
                          </span>
                        </span>
                        <select
                          id="durationts"
                          name="durationts"
                          value={durationts}
                          onChange={(e) => DurationHandlerts(e)}
                          className="block w-full py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        >
                          <option value="0">--- Today ---</option>
                          <option value="1">Yesterday</option>
                          <option value="7">Last 7 Days</option>
                          <option value="10">Last 10 Days</option>
                          <option value="cMonth">Current Month</option>
                          <option value="pMonth">Previous Month</option>
                          <option value="custom">Custom</option>
                        </select>
                      </div>
                      <div class="flex items-center md:order-2 space-x-3 md:space-x-0 rtl:space-x-reverse">
                        <button
                          onClick={refreshPagetally}
                          className="flex justify-end items-end"
                        >
                          {" "}
                          <img
                            alt="img loading.."
                            src={icon8}
                            className={`cursor-pointer duration-500 h-6 w-7 ${
                              tallyopen && "rotate-[360deg]"
                            }`}
                          />
                        </button>
                      </div>
                      <div class="items-center justify-between hidden w-full md:flex md:w-auto ">
                        <div class="flex flex-col font-medium p-4 md:p-0 mt-1 rounded-sm   md:space-x-2 rtl:space-x-reverse md:flex-row md:mt-0 md:border-0 dark:bg-gray-800 md:dark:bg-gray-900 dark:border-gray-700">
                          <div className="flex px-2 space-x-2">
                            <p class="block text-black    ">From Date:</p>
                            <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                              {/* {datetally || "-"} */}
                              {formatDate1(datetally)}
                            </p>
                          </div>
                          <div className="flex px-2 space-x-2">
                            <p class="block text-black    ">To Date:</p>
                            <p class=" block   border-sm rounded px-2   py-0.5 text-xs font-normal text-black bg-white bg-clip-padding border  border-gray-500  transition ease-in-out m-0">
                              {/* {datetally1 || "-"} */}
                              {formatDate1(datetally1)}
                            </p>
                          </div>
                        </div>
                      </div>
                    </div>
                  </div>

                  <div className="overflow-x-auto  relative shadow-md ">
                    <div className="table-wrap block max-h-[30rem] ">
                      <table className="w-full text-xs text-clack text-center font-normal ">
                        <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap "
                          >
                            <div>Tallied</div>
                          </th>

                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap"
                          >
                            <div>UnTallied</div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap "
                          >
                            <div>UnTalliedA</div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap "
                          >
                            <div>UnTalliedT</div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap "
                          >
                            <div>Success Count</div>
                          </th>
                          <th
                            scope="col"
                            className="py-2 px-2  whitespace-nowrap "
                          >
                            <div>Decline Count</div>
                          </th>
                        </thead>
                        <tbody>
                          <>
                            <tr className="border-b dark:border-neutral-500">
                              <td className="px-2 py-2 whitespace-nowrap">
                                <div className="bg-white text-center  ">
                                  {talliedCount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2  whitespace-nowrap">
                                <div className="bg-white text-center  ">
                                  {untalliedCount || ""}
                                </div>
                              </td>

                              <td className="px-2 py-2 whitespace-nowrap ">
                                <div className="bg-white  text-center   ">
                                  {untalliedACount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2  whitespace-nowrap ">
                                <div className="bg-white  text-center">
                                  {untalliedTCount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2  whitespace-nowrap ">
                                <div className="bg-white text-center">
                                  {successCount || "0"}
                                </div>
                              </td>
                              <td className="px-2 py-2  whitespace-nowrap">
                                <div className="bg-white text-center  ">
                                  {declinedCount || "0"}
                                </div>
                              </td>
                            </tr>
                            {/* ))} */}
                          </>
                        </tbody>
                      </table>
                    </div>
                  </div>

                  <div className="w-full shadow-md bg-white border mb-2 flex justify-center items-center">
                    <div className="px-4 mt-2 h-96 w-96 relative">
                      <Doughnut data={chartData1} options={options} />
                    </div>

                    <div className="relative h-full flex flex-col justify-start items-start ml-20">
                      <table className="min-w-full divide-y divide-gray-200">
                        <tbody className=" bg-slate-100 divide-y divide-gray-200">
                          {/* {chartData1.labels.slice(1).map((label, index) => (
    <tr key={index} className="hover:bg-gray-100" >
      <td className="px-2 py-1 whitespace-nowrap">
        <span className="w-4 h-2 rounded-sm inline-block" style={{ backgroundColor: getColor(index + 1) }}></span>
      </td>
      <td className="px-2 py-1 whitespace-nowrap">{label}</td>
      <td className="px-2 py-1 text-right whitespace-nowrap">{chartData1.datasets[0].data[index + 1]}</td>
    </tr>
  ))} */}
                          {chartData1.labels.map((label, index) => (
                            <tr key={index} className="">
                              <td className="px-2 py-1 whitespace-nowrap">
                                <span
                                  className="w-4 h-2 rounded-md inline-block"
                                  style={{ backgroundColor: getColor(index) }}
                                ></span>
                              </td>
                              <td className="px-2 py-1 whitespace-nowrap">
                                {label}
                              </td>
                              <td className="px-2 py-1 text-right whitespace-nowrap">
                                {chartData1.datasets[0].data[index]}
                              </td>
                            </tr>
                          ))}
                        </tbody>
                      </table>
                    </div>
                  </div>
                </Dialog.Panel>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>

      {/* for custom  */}
      {dateOpents && (
        <>
          <Transition appear show={Opentally} as={Fragment}>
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
                    <Dialog.Panel className="w-full max-w-sm transform overflow-hidden rounded-2xl bg-white p-2 text-left align-middle shadow-xl transition-all">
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
                                    id="startdatets"
                                    value={startdatets}
                                    onChange={(e) =>
                                      setStartdatets(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                                    id="enddatets"
                                    value={enddatets}
                                    onChange={(e) =>
                                      setEnddatats(e.target.value)
                                    }
                                    autoComplete="off"
                                    className="block w-full px-1 py-1 text-xs font-normal text-black  bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                                    placeholder="Password"
                                  />
                                </div>
                              </div>
                            </form>

                            {""}
                          </div>
                        </div>
                      </div>

                      <div className="mt-2 flex space-x-2 justify-end items-end sm:px-1">
                        <button
                          type="button"
                          title="Click Submit Button"
                          onClick={handleTally}
                          className="text-sm bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-normal py-0.5 px-1 border border-blue-700 rounded  shadow-lg inner"
                        >
                          Submit
                        </button>
                        <button
                          title="Close Here"
                          type="button"
                          className="text-sm bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800   focus:ring-offset-2 text-white font-md py-0.5 px-1 border border-red-700 rounded  shadow-lg inner"
                          onClick={closeModaltally}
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
};

export default Newdashboard;
