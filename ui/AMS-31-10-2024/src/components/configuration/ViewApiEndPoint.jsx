import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import { Link } from "react-router-dom";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import swal from "sweetalert";
import moment from "moment";
var apiUtils = new ApiUtils();
export default function ViewApiEndPoint() {
  const [alldata, setAlldata] = useState([]);
  const [searchQuery, setSearchQuery] = useState("");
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
          ApiPathName.viewApiEndPointsDataSearch + `${itemPage}/${tcount}`,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.apiEndPointLogConfigSearch);
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        // handleShowError(error.response.data.message);
      }
    }
  };

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      viewTransaction();
    }
  }, [searchQuery]);
  useEffect(() => {
    viewTransaction();
  }, [tcount, itemPage]);
  const viewTransaction = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getApiEndPointsData + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.apiEndPointLogConfigs);

        // setCheckpoint(1);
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
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Api End Point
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
              reCallApi={chartsreportSearch}
            />
          </div>
        </div>

        <div className="overflow-x-auto relative shadow-md mt-1 ">
          <div className="table-wrap block  max-h-[31rem] max-w-[60rem] ">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("apiEndpoint")}
                >
                  Api End Point {renderSortArrow("apiEndpoint")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs "
                  onClick={() => handleSort("apiEndpointModule")}
                >
                  Api End Point Module{renderSortArrow("apiEndpointModule")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("apiName")}
                >
                  Api Name{renderSortArrow("apiName")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("apiDescription")}
                >
                  Api Description {renderSortArrow("apiDescription")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("logEnabled")}
                >
                  Log Enabled {renderSortArrow("logEnabled")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("createdDate")}
                >
                  Created Date {renderSortArrow("createdDate")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs"
                  onClick={() => handleSort("updatedDate")}
                >
                  Updated Date {renderSortArrow("updatedDate")}
                </th>
                <th scope="col" className="py-1 px-1 whitespace-nowrap text-xs">
                  Action
                </th>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map(
                      ({
                        id,
                        apiEndpoint,
                        apiEndpointModule,
                        apiName,
                        apiDescription,
                        logEnabled,
                        createdDate,
                        updatedDate,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-6 py-1 whitespace-nowrap">
                            {apiEndpoint || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {apiEndpointModule || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {apiName || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {apiDescription || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-center">
                            {logEnabled || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap">
                            {/* {createdDate || "-"} */}

                            {createdDate === null
                              ? "-"
                              : moment(createdDate).format(
                                  "DD-MM-YYYY HH:mm:ss.SSS"
                                )}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {updatedDate === null
                              ? "-"
                              : moment(updatedDate).format(
                                  "DD-MM-YYYY HH:mm:ss.SSS"
                                )}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            <Link
                              to={`/editApiEndPoint/${id}`}
                              title="Click for Update "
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
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="12" className="px-1 py-2.5 text-center">
                      <span className="text-lg font-medium text-gray-500">
                        No data available.
                      </span>
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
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
