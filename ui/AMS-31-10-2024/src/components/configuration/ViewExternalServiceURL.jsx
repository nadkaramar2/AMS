import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import { Link } from "react-router-dom";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import moment from "moment";
var apiUtils = new ApiUtils();
export default function ViewExternalServiceURL() {
  const [alldata, setAlldata] = useState([]);

  //   Pagination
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

  const [searchQuery, setSearchQuery] = useState("");
  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getExtServiceUrlSearch + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.externalServiceUrl);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      viewExternalURL();
    }
  }, [searchQuery]);
  useEffect(() => {
    viewExternalURL();
  }, [tcount, itemPage]);
  const viewExternalURL = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getExtServiceUrl + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.externalServiceUrl);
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
              <p className="text-base  sm:text-xm text-white :text-2xl  leading-normal ">
                View External Service URI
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
          tcount={alldata[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />

        <div className="overflow-x-auto relative shadow-md">
          <>
            <div className="table-wrp block max-h-[32rem] max-w-[27rem]  ">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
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
                    onClick={() => handleSort("serviceName")}
                  >
                    Service Name {renderSortArrow("serviceName")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("serviceUrl")}
                  >
                    Service URL{renderSortArrow("serviceUrl")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("serviceDescr")}
                  >
                    Service Description{renderSortArrow("serviceDescr")}
                  </th>

                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("updatedDate")}
                  >
                    Updated Date{renderSortArrow("updatedDate")}
                  </th>

                  <th scope="col" className="py-1 px-4 whitespace-nowrap">
                    Action
                  </th>
                </thead>
                <tbody>
                  {sortedData.length > 0 ? (
                    <>
                      {sortedData.map(
                        ({
                          id,
                          serviceName,
                          serviceUrl,
                          serviceDescr,
                          createdDate,
                          updatedDate,
                        }) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500 text-xs"
                          >
                            <td className="px-4 py-1 whitespace-nowrap text-xs">
                              {/* {createdDate || "-"} */}
                              {moment(createdDate).format(
                                "DD-MM-YYYY HH:mm:ss"
                              ) || "-"}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap text-xs">
                              {serviceName || "-"}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap text-xs">
                              {serviceUrl || "-"}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap text-xs">
                              {serviceDescr || "-"}
                            </td>

                            <td className="px-6 py-1 whitespace-nowrap text-xs">
                              {/* {updatedDate || "-"} */}
                              {moment(updatedDate).format(
                                "DD-MM-YYYY HH:mm:ss"
                              ) || "-"}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap text-xs">
                              <Link
                                to={`/editExternalServiceURL/${id}`}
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
                      <td colSpan="12" className="px-1 py-1 text-center">
                        <span className="text-lg font-normal text-gray-500">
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
