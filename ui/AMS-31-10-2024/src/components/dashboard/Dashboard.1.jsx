import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
export function Dashboard() {
  const links = [
    { href: "/account-settings", label: "Account settings" },
    { href: "/support", label: "Support" },
    { href: "/license", label: "License" },
    { href: "/sign-out", label: "Sign out" },
  ];
  const [totalaccount, setTotalaccount] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
  const [dateOpen, setDateOpen] = useState(false);
  const [duration, setDuration] = useState("");
  const [innerduration, setIneerDuration] = useState("");
  const [innerdateOpen, setIneerDateOpen] = useState(false);
  const [startdate1, setStartdate1] = useState("");
  const [enddate1, setEnddata1] = useState("");
  const [acctype, setAcctype] = useState("");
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
  const InnerDurationHandler = (e) => {
    setIneerDateOpen(false);
    const selectData = e.target.value;
    setIneerDuration(selectData);
    if (selectData === "0") {
      setStartdate1(date);
      setEnddata1(date);
    } else if (selectData === "1") {
      remainDays(1);
      setStartdate1(formatDate(yesterday));
      setEnddata1(formatDate(yesterday));
    } else if (selectData === "7") {
      remainDays(7);
      setStartdate1(formatDate(yesterday));
      setEnddata1(date);
    } else if (selectData === "10") {
      remainDays(10);
      setStartdate1(formatDate(yesterday));
      setEnddata1(date);
    } else if (selectData === "custom") {
      setIneerDateOpen(true);
    } else if (selectData === "cMonth") {
      remainDays(parseInt(daysInCurrentMonth) - 1);
      setStartdate1(formatDate(yesterday));

      setEnddata1(date);
    } else if (selectData === "pMonth") {
      setStartdate1(formatDate(startOfMonth(current)));
      setEnddata1(formatDate(endOfMonth(current)));
    }
  };
  // Duration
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

  const [tcount, setTcount] = useState("");
  const [allcount, setAllcount] = useState([]);
  useEffect(() => {
    Accounttype();
  }, []);

  const Accounttype = async () => {
    try {
      const response = await amsApi.post(
        `dashboard/getTotalAccounts`,

        {
          strStatus: totalaccount,
          newToDate: startdate,
          newToDate: enddate,
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );

      if (response.data.code === "S0000") {
        setTcount(response.data.count);
        setAllcount(response.data.allAccountsCount);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  // stage 2 accunt type
  const [acount, setACount] = useState("");
  const [data, setData] = useState({ dashboardAccountTypeResponseList: [] });

  useEffect(() => {
    AccounTypeCount();
  }, []);

  const AccounTypeCount = async () => {
    try {
      const response = await amsApi.post(
        `accountType/getAllAccounTypeCountAndClosingBalance`,

        {
          strAccountType: acctype,
          fromDate: startdate1,
          toDate: enddate1,
        },
        {
          headers: {
            "Content-Type": "application/json",
          },
        }
      );

      if (response.data.code === "S0000") {
        setData(response.data);
        setACount(response.data.count);

        setAllcount(response.data.allAccountsCount);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  // const handleRefresh = () => {
  //   window.location.reload();
  // };
  const [show, setShow] = useState(false);

  // function to toggle the boolean value
  function toggleShow() {
    setShow(!show);
  }

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full ">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-4 sm:px-8 bg-blue-200 ">
            <div className=" flex  items-center justify-end">
              {/* <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
              Dash Board View
              <button
                type="button"
                class="text-white bg-gradient-to-r from-blue-400 via-cyan-800 to-teal-600 hover:bg-gradient-to-br focus:ring-4 focus:outline-none focus:ring-cyan-300  font-medium rounded-lg text-sm px-5 py-1 text-center me-1 mb-1 mt-1"
                onClick={handleRefresh}
              >
                Refresh Page
              </button>
            </p> */}
            </div>
          </div>
          <div className=" md:col-span-2 lg:col-span-1  ">
            <form className="">
              <div className="overflow-hidden shadow sm:rounded-md ">
                <div className=" px-4  sm:p-2 bg-white ">
                  <div className="grid gap-4 lg:grid-cols-6 px-4">
                    <div className="">
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        {/* Total Accounts */}
                        Total Accounts
                      </label>
                      <select
                        type="text"
                        value={totalaccount}
                        onChange={(e) => setTotalaccount(e.target.value)}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">ALL</option>
                        <option value="Active">Active</option>
                        <option value="Dormant">Dormant</option>
                        <option value="PreClosure">PreClosure</option>
                        <option value="Closed">Closed</option>
                      </select>
                    </div>

                    <div>
                      <label
                        htmlFor="text"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Duration
                      </label>

                      <select
                        id="duration"
                        name="duration"
                        value={duration}
                        onChange={(e) => DurationHandler(e)}
                        className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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

                    {dateOpen && (
                      <>
                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            Start Date
                          </label>

                          <input
                            type="date"
                            id="account number "
                            value={startdate}
                            onChange={(e) => setStartdate(e.target.value)}
                            className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                        </div>

                        <div>
                          <label
                            htmlFor="GL Account Description"
                            className="block text-xs font-semibold text-gray-700 dark:text-white"
                          >
                            End Date
                          </label>

                          <input
                            type="date"
                            id="account number "
                            value={enddate}
                            onChange={(e) => setEnddata(e.target.value)}
                            className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                          />
                        </div>
                      </>
                    )}

                    <div className="">
                      <label
                        htmlFor="GL Account Description"
                        className="block text-xs font-semibold  text-gray-700 dark:text-white"
                      >
                        Total Accounts Count
                      </label>
                      <div>
                        <input
                          type="text"
                          id="account number "
                          defaultValue={tcount}
                          // value={t.strAccountHolderName}
                          // onClick={Holdername}
                          autoComplete="off"
                          placeholder="Count"
                          // className="w-20 border bg-white text-blue-600 border-black text-xs rounder-lg black py-0.5 px-2 dark:bg-gray-700"
                          className="block w-full px-3 py-1  text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        />
                      </div>
                    </div>

                    <div>
                      <button
                        title="Click Submit Button"
                        type="button"
                        onClick={Accounttype}
                        data-modal-toggle="defaultModal"
                        className="bg-blue-500 w-14 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm  mt-3.5 py-0.5  border border-blue-700 rounded"
                      >
                        search
                      </button>
                    </div>
                  </div>
                  <div className="grid gap-2 lg:grid-cols-4 px-2 mt-2">
                    <div className="flex space-x-1">
                      <label
                        htmlFor="TotalActiveAccounts"
                        className="w-auto block   text-xs px-2 font-semibold text-gray-700 dark:text-white"
                      >
                        Total Active Accounts
                      </label>

                      <input
                        type="text"
                        id="TotalActiveAccounts"
                        value={
                          allcount.find((t) => t.status === "Active")?.count ||
                          0
                        }
                        autoComplete="off"
                        placeholder="0"
                        className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>

                    <div className="flex">
                      <label
                        htmlFor="TotalDormantAccounts"
                        className="block w-auto text-xs px-2 font-semibold text-gray-700 dark:text-white"
                      >
                        Total Dormant Accounts
                      </label>
                      <input
                        type="text"
                        id="TotalDormantAccounts"
                        value={
                          allcount.find((t) => t.status === "Dormant")?.count ||
                          0
                        }
                        autoComplete="off"
                        placeholder="0"
                        className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>
                    <div className="flex">
                      <label
                        htmlFor="TotalClosedAccounts"
                        className="block w-auto text-xs px-2 font-semibold text-gray-700 dark:text-white"
                      >
                        Total Closed Accounts
                      </label>
                      <input
                        type="text"
                        id="ClosedAccounts"
                        // value={
                        //   allcount.find((t) => t.status === "PreClosure")
                        //     ?.count || 0
                        // }
                        autoComplete="off"
                        placeholder="0"
                        className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>

                    <div className="flex">
                      <label
                        htmlFor="TotalClosedAccounts"
                        className="block w-auto text-xs px-2 font-semibold text-gray-700 dark:text-white"
                      >
                        Total Pre-Closure Accounts
                      </label>
                      <input
                        type="text"
                        id="TotalClosedAccounts"
                        value={
                          allcount.find((t) => t.status === "PreClosure")
                            ?.count || 0
                        }
                        autoComplete="off"
                        placeholder="0"
                        className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                    </div>
                  </div>
                </div>
              </div>
            </form>
          </div>
          {/* Stage II */}
          {/* Account Types */}
          <div className="w-full flex items-center justify-center   py-1 px-2 text-base text-blue-600 shadow-md  bg-blue-100 mt-1">
            <div className="ui-active:bg-blue-500 ui-active:text-white ui-not-active:bg-white ui-not-active:text-black">
              <button onClick={toggleShow}> Account Types</button>
            </div>
            <div className=" md:col-span-2 lg:col-span-1  ">
              <form className="">
                <div className="overflow-hidden shadow sm:rounded-md ">
                  <div className=" px-4  sm:p-2 bg-white ">
                    <div className="grid gap-4 grid-cols-6 bg-indigo-200  border  border-b-blue-200  px-4">
                      <div className="flex space-x-2 mt-1 mb-1">
                        <select
                          type="text"
                          value={acctype}
                          onChange={(e) => setAcctype(e.target.value)}
                          className="block w-24 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        >
                          <option value="">ALL</option>
                          {data.dashboardAccountTypeResponseList.map((item) => (
                            <option
                              key={item.accountType}
                              value={item.accountType}
                            >
                              {item.accountType}
                            </option>
                          ))}
                        </select>
                      </div>
                      <div className="flex space-x-2 mt-1 mb-1">
                        <select
                          id="innerduration"
                          name="innerduration"
                          value={innerduration}
                          onChange={(e) => InnerDurationHandler(e)}
                          className="block w-28 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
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
                      {innerdateOpen && (
                        <>
                          <div className="flex space-x-2 mt-1 mb-1">
                            <label
                              htmlFor="GL Account Description"
                              className="block w-auto text-xs font-semibold text-gray-700 dark:text-white"
                            >
                              Start Date
                            </label>

                            <input
                              type="date"
                              id="startdate1"
                              value={startdate1}
                              onChange={(e) => setStartdate1(e.target.value)}
                              className="block w-28 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>

                          <div className="flex space-x-2 mt-1 mb-1">
                            <label
                              htmlFor="GL Account Description"
                              className="blockw-auto text-xs font-semibold text-gray-700 dark:text-white"
                            >
                              End Date
                            </label>

                            <input
                              type="date"
                              id="enddate1 "
                              value={enddate1}
                              onChange={(e) => setEnddata1(e.target.value)}
                              className="block w-28 px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                            />
                          </div>
                        </>
                      )}
                      <div className=" flex space-x-2 mt-1 mb-1">
                        <div>
                          <input
                            type="text"
                            id="account number "
                            defaultValue={acount}
                            autoComplete="off"
                            placeholder="Count"
                            className="block w-14 px-3 py-1  text-xs font-normal text-blue-700 bg-white bg-clip-padding   rounded transition ease-in-out m-0 "
                          />
                        </div>
                      </div>
                      <div>
                        <button
                          title="Click Submit Button"
                          type="button"
                          onClick={Accounttype}
                          data-modal-toggle="defaultModal"
                          className="bg-blue-500 w-14 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm   py-0.5 my-1   border border-blue-700 rounded"
                        >
                          search
                        </button>
                      </div>
                    </div>

                    <div className="overflow-auto shadow sm:rounded-md table-wrp block max-h-[18rem] ">
                      {data.dashboardAccountTypeResponseList.map((item) => (
                        <div key={item.accountType}>
                          <div className="grid grid-cols-4 gap-4 px-4 mt-1">
                            <div className="flex space-x-2">
                              <div>
                                <label
                                  htmlFor="GL Account Description"
                                  className="block text-xs w-auto font-semibold text-gray-700 dark:text-white"
                                >
                                  Account Type
                                </label>
                              </div>
                              <div>
                                <input
                                  type="text"
                                  autoComplete="off"
                                  placeholder="Count"
                                  value={item.accountType}
                                  className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                />
                              </div>
                            </div>

                            <div className="flex space-x-2">
                              <div>
                                <label
                                  htmlFor="GL Account Description"
                                  className="block w-auto  text-xs font-semibold text-gray-700 dark:text-white"
                                >
                                  Total Account Count
                                </label>
                              </div>
                              <div>
                                <input
                                  type="text"
                                  id={`accountCount_${item.accountType}`}
                                  autoComplete="off"
                                  placeholder="Count"
                                  value={item.accountTypeData.totalAccountCount}
                                  className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                />
                              </div>
                            </div>

                            <div className="flex space-x-2">
                              <div>
                                <label
                                  htmlFor="GL Account Description"
                                  className="block w-auto text-xs font-semibold text-gray-700 dark:text-white"
                                >
                                  Total Account Balance
                                </label>
                              </div>
                              <div>
                                <input
                                  type="text"
                                  id={`totalBalance_${item.accountType}`}
                                  autoComplete="off"
                                  placeholder="Total Balance"
                                  value={
                                    item.accountTypeData.totalClosingBalance
                                  }
                                  className="block w-24 px-3 py-1 text-xs font-normal text-blue-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                />
                              </div>
                            </div>
                          </div>
                        </div>
                      ))}
                    </div>
                  </div>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </AppLayout>
  );
}
