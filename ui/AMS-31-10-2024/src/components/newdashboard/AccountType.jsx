import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { Dialog, Transition } from "@headlessui/react";
import { useNavigate } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import icon8 from "../../assets/dashboard_icons/images_red.png";
// import icon8 from "../../assets/dashboard_icons/images_red.jpg";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function TransactionTypes() {
  const navigate = useNavigate();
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
  const [datea1, setDatea1] = useState("");

  let [Opentran, setOpenTran] = useState(false);
  function closeModalTran() {
    setOpenTran(false);
    // setStartdateTran("");
    // setEnddateTran("");
  }

  function openModalTran() {
    setOpenTran(true);
  }

  const [startdatetran, setStartdateTran] = useState("");
  console.log("s" + startdatetran);
  const [enddatetran, setEnddateTran] = useState("");
  console.log("s2" + enddatetran);

  const [durationtran, setDurationtran] = useState(" ");

  const [dateOpentran, setDateOpenTran] = useState(false);

  const DurationHandlerTran = (e) => {
    setDateOpenTran(false);
    const selectData = e.target.value;
    setDurationtran(selectData);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "") {
      setStartdateTran("");
      setEnddateTran("");
    } else if (selectData === "0") {
      setStartdateTran(date);
      setEnddateTran(date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(formatDate(yesterday));
    } else if (selectData === "7") {
      remainDays(6);
      setStartdateTran(formatDate(yesterday));
      setEnddateTran(date);
    } else if (selectData === "10") {
      remainDays(9);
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
  const handleRequest = () => {
    // TtrantypeSecond();
    Ttrantype1();

    console.log("calling api ");
    setDatea(startdatetran);
    setDatea1(enddatetran);
    closeModalTran();
  };
  const handleTabClick = () => {
    // Ttrantype1(startdatetran, enddatetran);
    //  TtrantypeSecond( startdateT, enddateT)
    Ttrantype1(startdatetran, enddatetran);
    console.log("calling api 2");
    setDatea(startdatetran);
    setDatea1(enddatetran);
  };

  const [innerdurationT, setIneerDurationT] = useState("");
  // console.log("kj" + innerdurationT);
  const [innerdateOpenT, setIneerDateOpenT] = useState(false);

  const [startdateT, setStartdateT] = useState("");
  const [enddateT, setEnddataT] = useState("");
  const [accountTypeRefT, setAccountTypeReT] = useState("");

  const [acctypeT, setAcctypeT] = useState("");

  let [isOpenT, setIsOpenT] = useState(false);
  function closeModalT() {
    setIsOpenT(false);
  }
  function openModalT() {
    setIsOpenT(true);
  }
  const [Ttrantype, setTTrantype] = useState([]);

  // console.log(Ttrantype);

  useEffect(() => {
    // const startdatetran = new Date().toISOString().split("T")[0];
    // const enddatetran = new Date().toISOString().split("T")[0];
    // Ttrantype1(startdatetran, enddatetran);
    // setDatea(startdatetran);
    // setDatea1(enddatetran);
    Ttrantype1();
  }, []);

  const Ttrantype1 = async () => {
    try {
      const plainRequest = {
        strAccountType: "",
        fromDate: startdatetran,
        toDate: enddatetran,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllAccounTypeCountAndClosingBalance,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTTrantype(
          response.data.dashboardAccountTypeResponseList.map((item) => ({
            ...item,
            startDatet: startdatetran,
            endDatet: enddatetran,
            duration1: durationtran,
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
    TtrantypeSecond(accountTypeRefT, startdateT, enddateT, "custom");
    closeModalT();
  };

  const TtrantypeSecond = async (accType1, fromT, toT, selectData) => {
    setDatea(fromT);
    setDatea1(toT);
    try {
      const plainRequest = {
        txnTypeKeyword: accType1,
        fromDate: fromT,
        toDate: toT,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAllAccounTypeCountAndClosingBalance,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTTrantype(
          Ttrantype.map((item) =>
            item.accountType === accType1
              ? {
                  ...item,
                  accountType: accType1,
                  accountTypeData:
                    response.data.dashboardAccountTypeResponseList.map(
                      (itemData) => itemData.accountTypeData
                    )[0],
                  startDate: fromT,
                  endDate: toT,
                  duration1: selectData,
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
    setIneerDurationT(selectData);
    setAccountTypeReT(accT);
    const currentDate = new Date();
    const formattedCurrentDate = formatDate(currentDate);
    if (selectData === "") {
      setStartdateT("");
      setEnddataT("");
    } else if (selectData === "0") {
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
  const [open, setOpen] = useState(true);
  sessionStorage.setItem("OpenModelt", open);
  const refreshPage1 = () => {
    setOpen(!open);
    handleTabClick();
    // handleRequest();
  };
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
                <div className="">Account Types</div>
                <div className="flex ">
                  <div className="px-2 text-sm">
                    <span className="px-1 font-normal">From Date:</span>
                    {datea ? `${datea.split("-").reverse().join("-")}` : "-"}
                  </div>

                  <div className="px-2 text-sm">
                    <span className="px-1 font-normal">To Date:</span>
                    {datea1 ? `${datea1.split("-").reverse().join("-")}` : "-"}
                  </div>
                </div>

                <div className="flex justify-center">
                  <select
                    id="durationtran"
                    name="durationtran"
                    value={durationtran}
                    onChange={(e) => DurationHandlerTran(e)}
                    className="block w-full px-2 py-1 text-xs font-normal text-black bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                  >
                    <option value="">-- As on Date --</option>
                    <option value="0">Today </option>
                    <option value="1">Yesterday</option>
                    <option value="7">Last 7 Days</option>
                    <option value="10">Last 10 Days</option>
                    <option value="cMonth">Current Month</option>
                    <option value="pMonth">Previous Month</option>
                    <option value="custom">Custom</option>
                  </select>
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
              {/* <img className="w-7 h-6 " src={icon8} alt="logo" /> */}
            </div>
          </div>

          <div className="overflow-x-auto  relative shadow-md ">
            <div className="table-wrap block max-h-[30rem] ">
              <table className="w-full text-xs text-clack text-center font-normal ">
                <thead className="text-sm border-b-2 sticky top-0 text-slate-500 bg-gray-50  text-center  ">
                  <th scope="col" className="py-2 px-2  whitespace-nowrap ">
                    <div>Account Types</div>
                  </th>

                  <th scope="col" className="py-2.5 px-2  whitespace-nowrap">
                    <div>Duration </div>
                  </th>
                  <th scope="col" className="py-2.5 px-2 whitespace-nowrap ">
                    <div>Total Accounts Count</div>
                  </th>
                  <th scope="col" className="py-2.5 px-2  whitespace-nowrap ">
                    <div>Total Closing Balance</div>
                  </th>
                </thead>
                <tbody>
                  {Ttrantype.length > 0 ? (
                    <>
                      {Ttrantype.map((item, index) => (
                        <tr
                          key={item.accountType + index}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-3 py-2 whitespace-nowrap">
                            <input
                              type="text"
                              value={item.accountType}
                              onChange={(e) => setAcctypeT(e.target.value)}
                              disabled
                              className="bg-white text-center  "
                            />
                          </td>
                          <td className="px-2 py-2.5 text-center whitespace-nowrap">
                            <select
                              id="duration1"
                              // name="duration1"
                              value={item.duration1}
                              onChange={(e) =>
                                InnerDurationHandlerT(e, item.accountType)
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
                            <input
                              type="text"
                              disabled
                              id={`accountCount_${item.accountType}`}
                              value={item.accountTypeData.totalAccountCount}
                              autoComplete="off"
                              placeholder="Count"
                              className="bg-white text-end  "
                            />
                          </td>
                          <td className="px-2 py-2.5  whitespace-nowrap ">
                            <input
                              type="text"
                              disabled
                              id={`totalBalance_${item.accountType}`}
                              value={item.accountTypeData.totalClosingBalance.toFixed(
                                2
                              )}
                              autoComplete="off"
                              placeholder="Count"
                              className="text-end bg-white"
                            />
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
      </div>

      {/*  */}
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
                                    id="startdateT"
                                    value={startdateT}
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
                                    id="enddateT"
                                    value={enddateT}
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
                          Submit
                        </button>
                        <button
                          title="Close Here"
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
