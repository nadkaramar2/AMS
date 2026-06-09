import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function ViewGLaccount() {
  const [alldata, setAlldata] = useState([]);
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
      handleSubmit();
    }
  }, [searchQuery]);

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccountTypeSearch + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.viewGLAcctSearch);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
    }
  };

  useEffect(() => {
    handleSubmit();
  }, [tcount, itemPage]);
  const handleSubmit = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccountTypeData + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.glAccountviewModels);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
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
      <div className="mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View GL Account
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
        <div className="overflow-x-auto relative shadow-md ">
          <div
            //  className="table-wrp block max-h-[32rem] max-w-[19rem] "
            className={`${
              alldata.length === 0 ? "" : "max-w-[19rem]"
            } table-wrp block max-h-[32rem]`}
          >
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                <th
                  scope="col"
                  className="py-1 px-8 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strGLAccountType")}
                >
                  GL {renderSortArrow("strGLAccountType")}
                </th>
                <th
                  scope="col"
                  className="  px-8 py-1 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strGLAccountDescription")}
                >
                  GL Account Description{" "}
                  {renderSortArrow("strGLAccountDescription")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-8 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strAccountNumber")}
                >
                  Account Number {renderSortArrow("strAccountNumber")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-8   whitespace-nowrap text-xs"
                  onClick={() => handleSort("strOpeningBalance")}
                >
                  Opening Balance {renderSortArrow("strOpeningBalance")}
                </th>
                <th
                  scope="col"
                  className="py-1   px-8 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strClosingBalance")}
                >
                  Closing Balance {renderSortArrow("strClosingBalance")}
                </th>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map(
                      ({
                        strGLAccountType,
                        strGLAccountDescription,
                        strAccountNumber,
                        strOpeningBalance,
                        strClosingBalance,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="  px-8 py-1 whitespace-nowrap text-xs">
                            {strGLAccountType || "-"}
                          </td>
                          <td className="  px-8 py-1 whitespace-nowrap text-xs">
                            {strGLAccountDescription || "-"}
                          </td>
                          <td className="  px-8 py-1 whitespace-nowrap text-xs">
                            {strAccountNumber || "-"}
                          </td>
                          <td className="  px-8 py-1 text-right whitespace-nowrap text-xs">
                            {strOpeningBalance.toFixed(2) || "-"}
                          </td>
                          <td className="  px-8 py-1 text-right whitespace-nowrap  text-xs">
                            {strClosingBalance.toFixed(2) || "-"}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="12" className=" px-8 py-1 text-center">
                      <span className="text-sm font-normal text-gray-500 ">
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
