import React, { useState, useEffect } from "react";
import AppLayout from "../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import { NavLink } from "react-router-dom";
import CustomAlert from "../layout/CustomAlert";
import { ApiPathName } from "../api/ApiPathName";
import { ApiUtils } from "../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function AuthorizeDormancy() {
  const [data, setData] = useState([]);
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
    CheckerUserList();
  }, []);

  const CheckerUserList = async () => {
    try {
      const response = await apiUtils.getGet(
        ApiPathName.getPendingCheckerUserList
      );
      console.log("dorm");
      console.log(response);
      if (response.data.code === "S0000") {
        // showSuccess(response.data.message);
        setData(response.data.dormantToActiveMasters);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data);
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
    const dateA = new Date(a.requestDate);
    const dateB = new Date(b.requestDate);
    const timeA = new Date("1970/01/01 " + a.requestTime);
    const timeB = new Date("1970/01/01 " + b.requestTime);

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
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Authorize Dormancy
              </p>
            </div>
          </div>
        </div>

        <div className="bg-white overflow-x-auto relative shadow-md  ">
          <div className="table-wrp block max-h-[27rem] ">
            {/* <div ref={conponentPDF} style={{ width: "100%" }}> */}
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("requestDate")}
                >
                  Date of Request {renderSortArrow("requestDate")}
                </th>

                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("requestTime")}
                >
                  Time of Request {renderSortArrow("requestTime")}
                </th>

                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("accountNumber")}
                >
                  Account number {renderSortArrow("accountNumber")}
                </th>

                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("accountType")}
                >
                  Account Type {renderSortArrow("accountType")}
                </th>

                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("dormantMarkedDate")}
                >
                  Dormant Marked Date {renderSortArrow("dormantMarkedDate")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("requestRaisedBy")}
                >
                  Request Raised by {renderSortArrow("requestRaisedBy")}
                </th>
                <th
                  scope="col"
                  className="py-1 px-3 whitespace-nowrap text-xs"
                  onClick={() => handleSort("reasonForActive")}
                >
                  Reason for Active {renderSortArrow("reasonForActive")}
                </th>
              </thead>

              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map((value) => (
                      <tr
                        key={uuidv4()}
                        className="border-b dark:border-neutral-500"
                      >
                        <td className="whitespace-nowrap px-9 py-1 text-xs">
                          {value.requestDate || "-"}
                        </td>

                        <td className="px-9 py-1 whitespace-nowrap text-xs">
                          {value.requestTime || "-"}
                        </td>

                        <td className="px-9 py-1 whitespace-nowrap text-xs">
                          {/* {value.accountNumber || "-"} */}
                          <NavLink
                            to={`/authorizeview/${value.accountNumber}`}
                            className="border-blue-300 shadow-md p-2  text-blue-700   rounded-full focus:ring-blue-400"
                          >
                            {value.accountNumber || "-"}
                          </NavLink>
                        </td>

                        <td className="px-9 py-1 text-center whitespace-nowrap text-xs">
                          {value.accountType || "-"}
                        </td>

                        <td className="px-9 py-1 text-center whitespace-nowrap text-xs">
                          {value.dormantMarkedDate || "-"}
                        </td>
                        <td className="px-9 py-1 text-center whitespace-nowrap text-xs">
                          {value.requestRaisedBy || "-"}
                        </td>
                        <td className="px-9 py-1 text-center whitespace-nowrap text-xs">
                          {value.reasonForActive || "-"}
                        </td>
                      </tr>
                    ))}
                  </>
                ) : (
                  <tr>
                    <td colSpan="6" className="px-9 py-1 text-center">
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
