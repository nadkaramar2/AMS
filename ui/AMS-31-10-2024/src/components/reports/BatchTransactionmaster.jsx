import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import { v4 as uuidv4 } from "uuid";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import moment from "moment";
import swal from "sweetalert";
var apiUtils = new ApiUtils();
export default function BatchTransactionmaster() {
  const [data, setData] = useState([]);
  const [error1, setError1] = useState("");
  const [searchQuery, setSearchQuery] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");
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
    if (searchQuery === "" || searchQuery === " ") {
      View();
    }
  }, [searchQuery]);

  const chartsreportSearch = async () => {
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
          ApiPathName.transactionBatchSummaryStatementSearch,
          plainRequest
        );

        if (response.data.code === "S0000") {
          setData(response.data.batchTxnMasterSearch);
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };
  useEffect(() => {
    View();
  }, [tcount, itemPage]);
  const View = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.viewBatchTransaction + `/${itemPage}/${tcount} `,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setData(response.data.viewTxnMaster);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // sorted tabled data
  const [sortOrder, setSortOrder] = useState("asc");
  const [sortColumn, setSortColumn] = useState("");
  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
      setSortColumn(column);
      setSortOrder("asc");
    }
  };
  const sortedData = data.slice(0).sort((a, b) => {
    const dateA = new Date(a.txnDate);
    const dateB = new Date(b.txnDate);
    const timeA = new Date("1970/01/01 " + a.txn_Time);
    const timeB = new Date("1970/01/01 " + b.txn_Time);
    if (dateA.getTime() === dateB.getTime()) {
      return sortOrder === "asc" ? timeA - timeB : timeB - timeA;
    } else {
      return sortOrder === "asc" ? dateA - dateB : dateB - dateA;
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
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Batch Transaction Master
              </p>
            </div>
          </div>
        </div>

        <div className="grid gap-2 grid-cols-12 ">
          <div className="col-span-3 flex mt-2 px-2 ">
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
              tcount={data[0]?.strTotalCount}
              reCallApi={chartsreportSearch}
            />
          </div>
        </div>

        <div className="overflow-x-auto relative shadow-md">
          <>
            <div className="table-wrp block max-h-[32rem]  max-w-[27rem]">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnDate")}
                  >
                    Txn Date{renderSortArrow("txnDate")}
                  </th>

                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnBatchId")}
                  >
                    Txn Batch Id {renderSortArrow("txnBatchId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnId")}
                  >
                    Txn Id{renderSortArrow("txnId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnType")}
                  >
                    Txn Type{renderSortArrow("txnType")}
                  </th>

                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnAmount")}
                  >
                    Txn Amount{renderSortArrow("txnAmount")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("isTxnBatchSettled")}
                  >
                    Txn Batch Settled{renderSortArrow("isTxnBatchSettled")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnBatchSettledTxnId")}
                  >
                    Txn Batch Settled Txn Id
                    {renderSortArrow("txnBatchSettledTxnId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("processorId")}
                  >
                    Processor Id{renderSortArrow("processorId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs "
                    onClick={() => handleSort("processorBatchId")}
                  >
                    Processor Batch Id{renderSortArrow("processorBatchId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap text-xs"
                    onClick={() => handleSort("isProcessorBatchSettled")}
                  >
                    Processor Batch Settled
                    {renderSortArrow("isProcessorBatchSettled")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-2  whitespace-nowrap  text-xs"
                    onClick={() => handleSort("processorBatchSettledTxnId")}
                  >
                    Processor Batch Settled Txn Id
                    {renderSortArrow("processorBatchSettledTxnId")}
                  </th>
                </thead>

                <tbody>
                  {sortedData.length > 0 ? (
                    <>
                      {sortedData.map(
                        ({
                          txnDate,
                          txnBatchId,
                          txnId,
                          txnType,
                          txnAmount,
                          isTxnBatchSettled,
                          txnBatchSettledTxnId,
                          processorId,
                          processorBatchId,
                          isProcessorBatchSettled,
                          processorBatchSettledTxnId,
                        }) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {/* {txnDate || "-"} */}
                              {moment(txnDate).format("DD-MM-YYYY HH:mm:ss") ||
                                "-"}
                            </td>

                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {txnBatchId || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {txnId || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {txnType || "-"}
                            </td>

                            <td className="px-2 py-1 whitespace-nowrap text-end text-xs">
                              {txnAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-center text-xs">
                              {isTxnBatchSettled || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {txnBatchSettledTxnId || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {processorId || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {processorBatchId || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-center text-xs">
                              {isProcessorBatchSettled || "-"}
                            </td>
                            <td className="px-2 py-1 whitespace-nowrap text-xs">
                              {processorBatchSettledTxnId || "-"}
                            </td>
                          </tr>
                        )
                      )}
                    </>
                  ) : (
                    <tr>
                      <td colSpan="12" className="px-2 py-1 text-center">
                        <span className="text-base font-medium text-gray-500">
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
      </div>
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
