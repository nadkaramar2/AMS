import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import amsApi from "../../api/amsApi";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import swal from "sweetalert";
import moment from "moment";
var apiUtils = new ApiUtils();
export default function ViewTransactionMaster() {
  const [searchQuery, setSearchQuery] = useState("");
  const [alldata, setAlldata] = useState([]);

  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [error1, setError1] = useState("");
  const [startdate, setStartdate] = useState("");
  const [enddate, setEnddata] = useState("");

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

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      handleSubmit();
    }
  }, [searchQuery]);
  useEffect(() => {
    handleSubmit();
  }, [tcount, itemPage]);

  const handleSubmit = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.viewTransactionBatchId + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.viewTxnBatchIdMaster);
        // handleShowSuccess(response.data.message);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const Search = async () => {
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
        console.log("jj" + plainRequest.startdate);
        console.log("Search Query:", searchQuery);
        console.log("Start Date:", startdate);
        console.log("End Date:", enddate);
        const response = await apiUtils.getPost(
          ApiPathName.transactionBatchStatementSearch + `${itemPage}/${tcount}`,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.txnBatxhIdSearchlist);
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };

  // sorted tabled data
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
  // Sort the data based on the chosen column and order
  const sortedData = [...alldata].sort((a, b) => {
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
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Transaction BatchId Master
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
              tcount={alldata[0]?.strTotalCount}
              reCallApi={Search}
            />
          </div>
        </div>

        <div className="overflow-x-auto relative shadow-md ">
          <>
            {" "}
            <div className="table-wrp block max-h-[33rem]">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                  <th
                    scope="col"
                    className="py-1   px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("updateDate")}
                  >
                    Update Date {renderSortArrow("updateDate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("tranType")}
                  >
                    Tran Type {renderSortArrow("tranType")}
                  </th>
                  <th
                    scope="col"
                    className="  px-6 py-1 whitespace-nowrap text-xs"
                    onClick={() => handleSort("currentBatchId")}
                  >
                    Current Batch Id {renderSortArrow("currentBatchId")}
                  </th>
                </thead>
                <tbody>
                  {sortedData.length > 0 ? (
                    <>
                      {sortedData.map(
                        ({ tranType, currentBatchId, updateDate }) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="  px-6 py-1 whitespace-nowrap text-xs">
                              {/* {updateDate || "-"} */}
                              {updateDate === null
                                ? "-"
                                : moment(updateDate).format(
                                    "DD-MM-YYYY HH:mm:ss.SSS"
                                  )}
                            </td>
                            <td className="  px-6 py-1 whitespace-nowrap text-xs">
                              {tranType || "-"}
                            </td>
                            <td className="  px-6 py-1 whitespace-nowrap text-xs">
                              {currentBatchId || "-"}
                            </td>
                          </tr>
                        )
                      )}
                    </>
                  ) : (
                    <tr>
                      <td colSpan="12" className=" px-6 py-1 text-center">
                        <span className="text-sm font-normal text-gray-500 ">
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
