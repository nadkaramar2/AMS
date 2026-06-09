import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import { Link } from "react-router-dom";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewTransactionType() {
  const [alldata, setAlldata] = useState([]);
  //  const [startdate, setStartdate] = useState("");
  // const [enddate, setEnddata] = useState("");
  //   const [error1, setError1] = useState("");
  const [searchQuery, setSearchQuery] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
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
      viewTransaction();
    }
  }, [searchQuery]);

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
        // fromDate: startdate,
        // toDate: enddate,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionTypeSearch,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.txnTypeModelSearchlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    viewTransaction();
  }, [tcount, itemPage]);

  const viewTransaction = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getTransactionTypeModelData + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.transactionTypeModel);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const [sortColumn, setSortColumn] = useState(""); // State to track the sorted column
  const [sortOrder, setSortOrder] = useState("asc"); // State to track sorting order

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
      return aValue.localeCompare(bValue);
    } else {
      const aValue = a[sortColumn] || "";
      const bValue = b[sortColumn] || "";
      return bValue.localeCompare(aValue);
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
          <div className="px-1 sm:px-1 bg-blue-800 ">
            <div className=" flex  items-center justify-between">
              <p className="text-base  sm:text-xm text-white :text-2xl  leading-normal">
                View Transaction Type
              </p>
            </div>
          </div>
        </div>

        {alldata.length > 0 && (
          <>
            <AutoPagintationReport
              addPageperData={setItemPage}
              addCurrentPage={setTcount}
              searchData={setSearchQuery}
              pagePerData={itemPage}
              currentPage={tcount}
              tcount={alldata[0]?.strTotalCount}
              reCallApi={chartsreportSearch}
            />

            <div className="overflow-x-auto relative shadow-md">
              <div className="table-wrp block max-h-[32rem] max-w-[27rem]  ">
                <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                  <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                    <th
                      scope="col"
                      className="py-1 px-4 whitespace-nowrap text-xs"
                    >
                      Action
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-6 whitespace-nowrap text-xs"
                      onClick={() => handleSort("strTxnTypeId")}
                    >
                      Txn Type Id {renderSortArrow("strTxnTypeId")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-6 whitespace-nowrap text-xs"
                      onClick={() => handleSort("strTxnTypeDescrp")}
                    >
                      Txn Type Description {renderSortArrow("strTxnTypeDescrp")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-6 whitespace-nowrap text-xs"
                      onClick={() => handleSort("strTxnTypeKeyWord")}
                    >
                      Txn Type Keyword {renderSortArrow("strTxnTypeKeyWord")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-4 whitespace-nowrap text-xs"
                      onClick={() => handleSort("strProcessingCode")}
                    >
                      Processing Code {renderSortArrow("strProcessingCode")}
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-4 whitespace-nowrap text-xs"
                      onClick={() => handleSort("strGLAccountType")}
                    >
                      GL Account Type {renderSortArrow("strGLAccountType")}
                    </th>
                  </thead>
                  <tbody>
                    {sortedData.length > 0 ? (
                      <>
                        {sortedData.map(
                          ({
                            strTxnTypeId,
                            strTxnTypeDescrp,
                            strTxnTypeKeyWord,
                            strProcessingCode,
                            strGLAccountType,
                          }) => (
                            <tr
                              key={uuidv4()}
                              className="border-b dark:border-neutral-500"
                            >
                              <td className="px-4 py-1 whitespace-nowrap text-xs">
                                {/* <Link
                                title="Clcik Here To Link"
                                to={`/edittrantype/${strTxnTypeKeyWord}`} */}
                                <Link
                                  to={`/edittrantype`}
                                  state={{
                                    mt: strTxnTypeKeyWord,
                                  }}
                                >
                                  <svg
                                    xmlns="http://www.w3.org/2000/svg"
                                    fill="none"
                                    viewBox="0 0 24 24"
                                    strokeWidth={1.5}
                                    stroke="blue"
                                    className="w-4 h-4"
                                  >
                                    <path
                                      strokeLinecap="round"
                                      strokeLinejoin="round"
                                      d="M16.862 4.487l1.687-1.688a1.875 1.875 0 112.652 2.652L10.582 16.07a4.5 4.5 0 01-1.897 1.13L6 18l.8-2.685a4.5 4.5 0 011.13-1.897l8.932-8.931zm0 0L19.5 7.125M18 14v4.75A2.25 2.25 0 0115.75 21H5.25A2.25 2.25 0 013 18.75V8.25A2.25 2.25 0 015.25 6H10"
                                    />
                                  </svg>
                                </Link>
                              </td>
                              <td className="px-6 py-1 whitespace-nowrap text-xs">
                                {strTxnTypeId || "-"}
                              </td>
                              <td className="px-6 py-1 whitespace-nowrap text-xs">
                                {strTxnTypeDescrp || "-"}
                              </td>
                              <td className="px-6 py-1 whitespace-nowrap text-xs">
                                {strTxnTypeKeyWord || "-"}
                              </td>
                              <td className="px-4 py-1 whitespace-nowrap text-xs">
                                {strProcessingCode || "-"}
                              </td>
                              <td className="px-4 py-1 whitespace-nowrap text-xs">
                                {strGLAccountType || "-"}
                              </td>
                            </tr>
                          )
                        )}
                      </>
                    ) : (
                      <tr>
                        <td colSpan="12" className="px-4 py-1 text-center">
                          <span className="text-lg font-normal text-gray-500">
                            No data available.
                          </span>
                        </td>
                      </tr>
                    )}
                  </tbody>
                </table>
              </div>
            </div>
          </>
        )}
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
