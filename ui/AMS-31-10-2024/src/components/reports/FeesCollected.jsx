import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function FeesCollected() {
  const [searchQuery, setSearchQuery] = useState("");
  const [fetchData, setFetchData] = useState([]);
  const storedToken = sessionStorage.getItem("token");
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
  // DATE AND TIME
  var currentdate = new Date();
  var time =
    currentdate.getHours() +
    ":" +
    currentdate.getMinutes() +
    ":" +
    currentdate.getSeconds();

  var date =
    currentdate.getDate() +
    "/" +
    (currentdate.getMonth() + 1) +
    "/" +
    currentdate.getFullYear();

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getFeesCollectedSearch + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setFetchData(response.data.feeTypeMasterSearchlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      FeesCollectedDeatils();
    }
  }, [searchQuery]);

  useEffect(() => {
    FeesCollectedDeatils();
  }, [tcount, itemPage]);

  const FeesCollectedDeatils = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getFeesCollected + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setFetchData(response.data.feeCollectedList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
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
  const sortedData = [...fetchData].sort((a, b) => {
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
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal px-2">
                Fee Collected
              </p>

              <div className="gap-4 md:grid-cols-2  justify-between flex">
                <div>
                  {" "}
                  <div className=" w-full px-1 mt-1 text-xs font-semibold text-white ">
                    Balance as on {date} {time}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div className=" md:col-span-2 lg:col-span-1  ">
          <div className="overflow-hidden shadow  "></div>
        </div>

        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={setFetchData[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />
        {/* Table */}
        <div className="overflow-x-auto relative shadow-md ">
          <>
            <div className="table-wrp block max-h-[33rem] max-w-[33rem]">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs "
                    onClick={() => handleSort("feeType")}
                  >
                    Fee Type {renderSortArrow("feeType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs "
                    onClick={() => handleSort("feeDescription")}
                  >
                    Description {renderSortArrow("feeDescription")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs "
                    onClick={() => handleSort("glAccountNo")}
                  >
                    GL Account No {renderSortArrow("glAccountNo")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs "
                    onClick={() => handleSort("glAccountBalance")}
                  >
                    Account Balance {renderSortArrow("glAccountBalance")}
                  </th>
                </thead>
                <tbody>
                  {sortedData.map((data) => (
                    <tr className=" border-b dark:border-neutral-500">
                      <td className="px-24 py-1 whitespace-nowrap text-xs ">
                        {data.feeType || "-"}
                      </td>
                      <td className="px-24 py-1 whitespace-nowrap text-xs ">
                        {data.feeDescription || "-"}
                      </td>
                      <td className="px-24 py-1 whitespace-nowrap text-xs ">
                        {data.glAccountNo || "-"}
                      </td>
                      <td className="px-24 py-1 whitespace-nowrap text-xs text-right">
                        {data.glAccountBalance || "-"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </>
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
    </AppLayout>
  );
}
