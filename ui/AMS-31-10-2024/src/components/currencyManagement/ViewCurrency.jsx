import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import { Link } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewCurrency() {
  const [alldata, setAlldata] = useState([]);
  const [searchKeyword, setSearchKeyword] = useState("");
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

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchKeyword,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getCurrencySearchList + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.currencySearchList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {}
  };
  useEffect(() => {
    viewcurrencytype();
  }, []);
  const viewcurrencytype = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getCurrencyList,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.currencyMasterList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const [sortColumn, setSortColumn] = useState("");
  const [sortOrder, setSortOrder] = useState("asc");
  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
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
        <div className="w-full shadow-md mt-2 bg-blue-800">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Currency
              </p>
            </div>
          </div>
        </div>

        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchKeyword}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={alldata[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />
        <div className="overflow-x-auto relative shadow-md ">
          <div className="table-wrp block max-h-[32rem] max-w-[32rem]">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                <th
                  scope="col"
                  className="py-1 px-6 whitespace-nowrap text-xs "
                  onClick={() => handleSort("country")}
                >
                  Country{renderSortArrow("country")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("currencyCode")}
                >
                  Currency Code{renderSortArrow("currencyCode")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("currencySymbol")}
                >
                  Currency Symbol{renderSortArrow("currencySymbol")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("currencyDescr")}
                >
                  Currency Description{renderSortArrow("currencyDescr")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs "
                  onClick={() => handleSort("baseCountry")}
                >
                  Base Country{renderSortArrow("baseCountry")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("status")}
                >
                  Status{renderSortArrow("status")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("glAccountType")}
                >
                  GL Account Type{renderSortArrow("glAccountType")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                  onClick={() => handleSort("glAccountNumber")}
                >
                  GL Account Number{renderSortArrow("glAccountNumber")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-6  whitespace-nowrap text-xs"
                >
                  EDIT
                </th>
              </thead>

              <tbody>
                <>
                  {sortedData.map(
                    ({
                      country,
                      currencyCode,
                      currencySymbol,
                      currencyDescr,
                      baseCountry,
                      status,
                      glAccountType,
                      glAccountNumber,
                    }) => (
                      <tr
                        key={uuidv4()}
                        className="border-b dark:border-neutral-500"
                      >
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          <div className="text-smclassName text-gray-900">
                            {country || "-"}
                          </div>
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {currencyCode || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {currencySymbol}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {currencyDescr || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {baseCountry || "-"}
                        </td>

                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {status || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {glAccountType || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          {glAccountNumber || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs">
                          <Link
                            to={`/editcurrency/${country}`}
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
      {/* </div> */}
    </AppLayout>
  );
}
