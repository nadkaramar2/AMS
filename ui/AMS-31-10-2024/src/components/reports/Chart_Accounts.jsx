import React, { useState, useEffect, useRef, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";

import { utils, write } from "xlsx";
import { useReactToPrint } from "react-to-print";
import { v4 as uuidv4 } from "uuid";
import { NavLink } from "react-router-dom";
import { Dialog, Transition } from "@headlessui/react";
import AutoPagintationReport from "./AutoPagintationReport";
import CustomAlert from "../../layout/CustomAlert";
import { ArrowDownCircleIcon } from "@heroicons/react/24/solid";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function Chart_Accounts() {
  const [alldata, setAlldata] = useState({});
  let balance = alldata.strAllGLBalance;
  const [searchQuery, setSearchQuery] = useState("");
  const [checked, setChecked] = useState(true);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  let participantID = sessionStorage.getItem("Participantid");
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
  useEffect(() => {
    Balance();
  }, {});
  const Balance = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.allGLAccountBalanc,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.glAccountCreation);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };
  // Table
  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      handleSubmit();
    }
  }, [searchQuery]);
  const [list, setList] = useState([]);
  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.chartAcctSearch + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setList(response.data.chartAccountList);
        setChecked(true);
      } else {
        handleShowError(response.data.message);
        setChecked(false);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    handleSubmit();
  }, [tcount, itemPage]);
  const handleSubmit = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGLAcountList + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setList(response.data.glAccountviewModels);
        setChecked(true);
      } else {
        handleShowError(response.data.message);
        setChecked(false);
      }
    } catch (error) {
      // handleShowError(
      //   "Sorry, the server is under mentaines. Please try again later"
      // );
      setChecked(false);
    }
  };
  // Download pdf and Excel
  const conponentPDF = useRef();
  const generatePDF = useReactToPrint({
    content: () => conponentPDF.current,
    documentTitle: "TableData",
  });
  const generateExcel = (list) => {
    const worksheet = utils.json_to_sheet(list);
    const workbook = { Sheets: { list: worksheet }, SheetNames: ["list"] };
    const excelBuffer = write(workbook, { bookType: "xlsx", type: "array" });
    const blob = new Blob([excelBuffer], {
      type: "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement("a");
    a.href = url;
    a.download = "chart_of_accounts.xlsx";
    a.click();
  };
  // Open Model Function
  let [isOpen, setIsOpen] = useState(false);
  function closeModal() {
    setIsOpen(false);
  }
  function openModal() {
    closeModal();
    setIsOpen(true);
  }
  const [list1, setList1] = useState("");
  useEffect(() => {
    poolaccount();
  }, []);
  const poolaccount = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getPoolAccountInfo,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setList1(response.data.bankAccountInfo);
        setChecked(true);
      } else {
        // handleShowError(response.data.message);
        setChecked(false);
      }
    } catch (error) {
      // handleShowError(
      //   "Sorry, the server is under mentaines. Please try again later"
      // );
      setChecked(false);
    }
  };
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
    return (
      <span className="cursor-pointer   text-md hover:bg-blue-500  hover:text-white px-1 mx-1">
        {sortColumn === column ? (sortOrder === "asc" ? "▲" : "▼") : "⇅"}
      </span>
    );
  };
  // Sort the data based on the chosen column and order
  const sortedData = [...list].sort((a, b) => {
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
        <div className="w-full shadow-md mt-2">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Chart of Accounts
              </p>

              <div>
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
          <div className=" md:col-span-2 lg:col-span-1 ">
            <form className="">
              <div className=" shadow ">
                <div className=" px-2  sm:p-1 bg-white">
                  <div className="grid gap-4 md:grid-cols-3 lg:grid-cols-4 px-6">
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Control Account Balance
                      </label>
                      <input
                        id="balance"
                        name="balance"
                        defaultValue={balance}
                        disabled
                        className="bg-gray-100 block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      />
                    </div>
                    <div>
                      <label
                        htmlFor="text"
                        className="block  text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Pool Account Balance
                        {/* <span className="text-red-600 px-2">*</span> */}
                      </label>
                      <input
                        id="clearedBalance"
                        name="clearedBalance"
                        defaultValue={list1.clearedBalance}
                        disabled
                        className="bg-gray-100 block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      />
                    </div>
                    <div className="mt-3">
                      <button
                        title="Click to Download Button"
                        onClick={() => openModal()}
                        className="inline-flex justify-center bg-green-500 hover:bg-green-700 focus:ring-2 focus:ring-green-800 focus:ring-offset-2 px-2 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-green-700 rounded"
                      >
                        <ArrowDownCircleIcon className="h-5 w-5" />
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
          tcount={list[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />
        <div className="overflow-x-auto relative shadow-md mt-1 ">
          <div
            ref={conponentPDF}
            style={{ width: "100%" }}
            className="table-wrap block  max-h-[30rem] max-w-[29rem]"
          >
            <table className="w-full  text-xs text-left text-clack dark:text-blue-100  ">
              <thead className="text-xm border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                {" "}
                <tr>
                  <th
                    scope="col"
                    className="py-1  px-6 whitespace-nowrap  text-xs"
                    onClick={() => handleSort("strAccountType")}
                  >
                    Type of Account {renderSortArrow("strAccountType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("strGLAccountType")}
                  >
                    GL Account Type {renderSortArrow("strGLAccountType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("strAccountNumber")}
                  >
                    GL Account Number {renderSortArrow("strAccountNumber")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("strGLAccountDescription")}
                  >
                    GL Account Description{" "}
                    {renderSortArrow("strGLAccountDescription")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 text-right whitespace-nowrap text-xs"
                    onClick={() => handleSort("strClosingBalance")}
                  >
                    Closing Balance {renderSortArrow("strClosingBalance")}
                  </th>
                </tr>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map(
                      ({
                        strGLAccountType,
                        strAccountNumber,
                        strGLAccountDescription,
                        strClosingBalance,
                        strAccountType,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            {strAccountType || "_"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            {strGLAccountType || "_"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            <NavLink
                              to={`/GlAccountsub/${strGLAccountType}/${strAccountNumber}`}
                              className="border-blue-300  underline  text-blue-700  focus:ring-blue-400"
                            >
                              {strAccountNumber || "-"}
                            </NavLink>
                            {""}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            {strGLAccountDescription}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-xs text-right">
                            {strClosingBalance.toFixed(2)}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="6" className="px-6 py-1   text-center">
                      <span className="text-lg font-medium text-gray-500">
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

      {/* Your existing code here */}

      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}

      {/* Delete model */}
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
                <Dialog.Panel className="w-full max-w-md transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    className="text-lg font-medium leading-6 text-gray-900"
                  >
                    Download
                  </Dialog.Title>
                  <div className="mt-2">
                    <p className="text-sm text-gray-500">
                      Are you sure you want to download file's ?
                    </p>
                  </div>
                  <div className=" px-3 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
                    <button
                      title="Click Here To Download Pdf"
                      type="button"
                      className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-3 py-3 bg-green-600 text-sm font-medium text-white hover:bg-green-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500 sm:ml-3 sm:w-auto sm:text-sm"
                      // onClick={generatePDF}
                      onClick={() => generatePDF(list)}
                    >
                      PDF
                    </button>
                    <button
                      title="Clcik Here To Download Excel "
                      type="button"
                      className="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-3 py-3 bg-orange-600 text-sm font-medium text-white hover:bg-orange-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500 sm:ml-3 sm:w-auto sm:text-sm"
                      onClick={() => generateExcel(list)}
                    >
                      Excel
                    </button>
                    <button
                      title="Cancel Here"
                      type="button"
                      className="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-3 py-3 bg-white text-sm font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm"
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
    </AppLayout>
  );
}
