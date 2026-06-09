import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import { v4 as uuidv4 } from "uuid";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import moment from "moment";

var apiUtils = new ApiUtils();
export default function BatchTransactionSummary() {
  const [data, setData] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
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

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.batchTxnMasterSearch + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setData(response.data.txnBatchSummarySearchlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    View();
  }, [tcount, itemPage]);

  const View = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.viewTransactionBatchSummary + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setData(response.data.viewTxnBatchSummaryMaster);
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
    const dateA = new Date(a.batchDate);
    const dateB = new Date(b.batchDate);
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
                View Batch Transaction Summary
              </p>
            </div>
          </div>
        </div>
        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={data[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />

        <div className="overflow-x-auto relative shadow-md  mt-2">
          <>
            <div className="table-wrp block max-h-[32rem] max-w-[26rem]">
              <table className="w-full  text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                  <th
                    scope="col"
                    className="py-1 px-5  whitespace-nowrap text-xs "
                    onClick={() => handleSort("batchDate")}
                  >
                    Batch Date {renderSortArrow("batchDate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs "
                    onClick={() => handleSort("createdDate")}
                  >
                    Created Date {renderSortArrow("createdDate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs "
                    onClick={() => handleSort("txnBatchId")}
                  >
                    Txn Batch Id {renderSortArrow("txnBatchId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap  text-xs"
                    onClick={() => handleSort("txnType")}
                  >
                    Txn Type {renderSortArrow("txnType")}
                  </th>

                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs "
                    onClick={() => handleSort("totalTxnCount")}
                  >
                    Total Txn Count {renderSortArrow("totalTxnCount")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap  text-xs"
                    onClick={() => handleSort("totalTxnAmount")}
                  >
                    Total Txn Amount {renderSortArrow("totalTxnAmount")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs "
                    onClick={() => handleSort("isTxnBatchSettled")}
                  >
                    Txn Batch Settled {renderSortArrow("isTxnBatchSettled")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                    onClick={() => handleSort("txnBatchSettledTxnId")}
                  >
                    Txn Batch Settled Txn Id{" "}
                    {renderSortArrow("txnBatchSettledTxnId")}
                  </th>
                </thead>

                <tbody>
                  {sortedData.length > 0 ? (
                    <>
                      {sortedData.map(
                        ({
                          totalTxnAmount,
                          isTxnBatchSettled,
                          txnBatchSettledTxnId,
                          createdDate,
                          totalTxnCount,
                          batchDate,
                          txnType,
                          txnBatchId,
                          nt,
                        }) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="px-5 py-1 whitespace-nowrap text-xs">
                              {/* {batchDate || "-"} */}
                              {moment(batchDate).format(
                                "DD-MM-YYYY HH:mm:ss"
                              ) || "-"}
                            </td>
                            <td className="px-3 py-1 whitespace-nowrap text-xs">
                              {/* {createdDate || "-"} */}
                              {moment(createdDate).format(
                                "DD-MM-YYYY HH:mm:ss"
                              ) || "-"}
                            </td>
                            <td className="px-3 py-1 whitespace-nowrap text-xs">
                              {txnBatchId || "-"}
                            </td>
                            <td className="px-3 py-1 whitespace-nowrap text-xs">
                              {txnType || "-"}
                            </td>

                            <td className="px-3 py-1  whitespace-nowrap text-center text-xs">
                              {totalTxnCount || "-"}
                            </td>
                            <td className="px-3 py-1 text-end  whitespace-nowrap text-xs">
                              {totalTxnAmount.toFixed(2) || "-"}
                            </td>
                            <td className="px-3 py-1 whitespace-nowrap text-center text-xs ">
                              {isTxnBatchSettled || "-"}
                            </td>
                            <td className="px-3 py-1 whitespace-nowrap text-xs">
                              {txnBatchSettledTxnId || "-"}
                            </td>
                          </tr>
                        )
                      )}
                    </>
                  ) : (
                    <tr>
                      <td colSpan="12" className="px-3 py-2 text-center">
                        <span className="text-base font-normal text-gray-500">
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
