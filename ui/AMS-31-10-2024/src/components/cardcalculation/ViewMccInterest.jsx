import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "../reports/AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewMccInterest() {
  const [list, setList] = useState([]);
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

  const chartsreportSearch = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getMcWiseInterestViewSearch + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setList(response.data.mccWiseInterestModels);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    Selected();
  }, []);

  const Selected = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getMcWiseInterestView,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setList(response.data);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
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
  const sortedData = [...list].sort((a, b) => {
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
        <div className="w-full shadow-md mt-2  ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Mcc Wise Interest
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
          tcount={list[0]?.strTotalCount}
          reCallApi={chartsreportSearch}
        />
        <div className="max-w-full mx-auto h-full ">
          <div className="table-wrp block max-h-[32rem]">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                <tr>
                  <th
                    scope="col"
                    className="py-1 px-6 text-xs "
                    onClick={() => handleSort("strAccountType")}
                  >
                    Account Type {renderSortArrow("strAccountType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 text-xs "
                    onClick={() => handleSort("strMccCode")}
                  >
                    Mcc Code {renderSortArrow("strMccCode")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 text-xs "
                    onClick={() => handleSort("strInterestRate")}
                  >
                    Interest Rate {renderSortArrow("strInterestRate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 text-xs "
                    onClick={() => handleSort("strGracePeriod")}
                  >
                    Grace Period {renderSortArrow("strGracePeriod")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6 text-xs "
                    onClick={() => handleSort("strPaymentReceivedWithinDays")}
                  >
                    Payment Received Within{" "}
                    {renderSortArrow("strPaymentReceivedWithinDays")}
                  </th>
                </tr>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map((value) => (
                      <tr
                        key={uuidv4()}
                        className="border-b dark:border-neutral-500"
                      >
                        <td className="whitespace-nowrap px-6 py-1 text-xs ">
                          {value.strAccountType || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs ">
                          {value.strMccCode || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs ">
                          {value.strInterestRate || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs ">
                          {value.strGracePeriod || "-"}
                        </td>
                        <td className="px-6 py-1 whitespace-nowrap text-xs ">
                          {value.strPaymentReceivedWithinDays || "-"}
                        </td>
                      </tr>
                    ))}
                  </>
                ) : (
                  <tr>
                    <td colSpan="6" className="px-6 py-1 text-center">
                      <span className="text-sm font-normal text-gray-500">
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
