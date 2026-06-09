import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { v4 as uuidv4 } from "uuid";
// import AutoPagintation from "../../UI/AutoPagintation";
import AutoPagintationReport from "./AutoPagintationReport";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function ViewAccountBalance() {
  const [fetchData, setFetchData] = useState([]);
  const storedToken = sessionStorage.getItem("token");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [searchQuery, setSearchQuery] = useState("");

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

  const reportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.acctbalanceSearch + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setFetchData(response.data.acctBalanceSearchList);
        // handleShowSuccess(response.data.message);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      ViewAccountCollectedDeatils();
    }
  }, [searchQuery]);
  useEffect(() => {
    ViewAccountCollectedDeatils();
  }, [tcount, itemPage]);
  const ViewAccountCollectedDeatils = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAccoutBalanceList + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setFetchData(response.data.accountCreationList);
        // handleShowSuccess(response.data.message);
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
  return (
    <AppLayout>
      <div className="">
        <div className="w-full shadow-md mt-2">
          <div className="px-1  bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Account Balance
              </p>
              <div className="gap-4 md:grid-cols-2  justify-between flex ">
                <div>
                  {" "}
                  <div className=" w-full px-4 text-xs font-semibold text-white  ">
                    Balance As On {date} {time}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={fetchData[0]?.strTotalCount}
          reCallApi={reportSearch}
        />

        {/* Table */}
        <div className="overflow-x-auto relative shadow-md">
          <div className="table-wrp block  max-w-[32rem] max-h-[32rem]">
            <table className="w-fulltext-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                <th
                  scope="col"
                  className="py-1 px-11 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strAccountType")}
                >
                  Account Type {renderSortArrow("strAccountType")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11 whitespace-nowrap text-xs"
                  onClick={() => handleSort("strAccountNumber")}
                >
                  Account Number {renderSortArrow("strAccountNumber")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11  whitespace-nowrap text-xs"
                  onClick={() => handleSort("strCustId")}
                >
                  Cust Id {renderSortArrow("strCustId")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11  whitespace-nowrap text-xs"
                  onClick={() => handleSort("strCid")}
                >
                  Cid {renderSortArrow("strCid")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11  whitespace-nowrap text-xs"
                  onClick={() => handleSort("strBid")}
                >
                  Bid {renderSortArrow("strBid")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11  whitespace-nowrap text-xs"
                  onClick={() => handleSort("strAccountHolderName")}
                >
                  Account Name {renderSortArrow("strAccountHolderName")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-11  whitespace-nowrap text-xs"
                  onClick={() => handleSort("strClosingBalance")}
                >
                  Account Balance {renderSortArrow("strClosingBalance")}
                </th>
              </thead>
              <tbody>
                {sortedData.map((data) => (
                  <tr
                    key={uuidv4()}
                    className=" border-b dark:border-neutral-500"
                  >
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strAccountType || "-"}
                    </td>
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strAccountNumber || "-"}
                    </td>
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strCustId || "-"}
                    </td>
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strCid || "-"}
                    </td>
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strBid || "-"}
                    </td>
                    <td className="px-11 py-1 whitespace-nowrap text-xs">
                      {data.strAccountHolderName || "-"}
                    </td>
                    <td className="px-11 py-1  text-end whitespace-nowrap text-xs">
                      {data.strClosingBalance || "-"}
                    </td>
                  </tr>
                ))}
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
