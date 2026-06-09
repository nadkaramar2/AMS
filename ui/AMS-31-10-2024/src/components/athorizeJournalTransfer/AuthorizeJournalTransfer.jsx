import React, { useEffect, useState } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import { NavLink } from "react-router-dom";

import CustomAlert from "../../layout/CustomAlert";

import moment from "moment";

import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function AuthorizeJournalTransfer() {
  const [alldata, setAlldata] = useState([]);
  const [searchKeyword, setSearchKeyword] = useState("");
  const [checkpoint1, setCheckpoint1] = useState(0);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(10);
  const [tcount, setTcount] = useState(0);

  // Function to handle changes in the search input field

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
    handleSubmit();
  }, []);

  const handleSubmit = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAccountauthoriselst,
        plainRequest
      );
      if ((response.data.code = "S0000")) {
        setAlldata(response.data.journalTransferList);
        setCheckpoint1(1);
        // setTcount(response.data[0].tcount);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
    }
  };

  // sorted table data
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

  const sortedData =
    alldata && alldata.length > 0
      ? alldata.slice(0).sort((a, b) => {
          const dateA = new Date(a.txn_Date);
          const dateB = new Date(b.txn_Date);
          const timeA = new Date("1970/01/01 " + a.txn_Time);
          const timeB = new Date("1970/01/01 " + b.txn_Time);
          if (dateA.getTime() === dateB.getTime()) {
            return sortOrder === "asc" ? timeA - timeB : timeB - timeA;
          } else {
            return sortOrder === "asc" ? dateA - dateB : dateB - dateA;
          }
        })
      : [];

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
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Authorize Journal Transfer
              </p>
            </div>
          </div>
        </div>

        <div className="bg-white overflow-x-auto relative  ">
          <div className="table-wrp block lg:max-h-[33rem] md:max-h-[33rem]">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                <tr>
                  <th
                    scope="col"
                    className="py-1 px-6  whitespace-nowrap"
                    onClick={() => handleSort("strTxnId")}
                  >
                    Txn Id {renderSortArrow("strTxnId")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6  whitespace-nowrap"
                    onClick={() => handleSort("strTxnDate")}
                  >
                    Txn Date {renderSortArrow("strTxnDate")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6  whitespace-nowrap"
                    onClick={() => handleSort("strTxnTime")}
                  >
                    Txn Time {renderSortArrow("strTxnTime")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6   whitespace-nowrap"
                    onClick={() => handleSort("strAmoutToTransfer")}
                  >
                    Amount {renderSortArrow("strAmoutToTransfer")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6  whitespace-nowrap"
                    onClick={() => handleSort("strMakerId")}
                  >
                    Maker User Id {renderSortArrow("strMakerId")}
                  </th>
                </tr>
              </thead>
              <tbody>
                {sortedData.length > 0 ? (
                  <>
                    {sortedData.map(
                      ({
                        strTxnId,
                        strTxnDate,
                        strTxnTime,
                        strAmoutToTransfer,
                        strMakerId,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-6 py-1 whitespace-nowrap">
                            <NavLink
                              to={`/approve-journal-transfer/${strTxnId}`}
                              className="border-blue-300  underline  text-blue-700  focus:ring-blue-400"
                            >
                              {strTxnId || "-"}
                            </NavLink>
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {/* {strTxnDate || "-"} */}
                            {moment(strTxnDate).format("DD-MM-YYYY") || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {strTxnTime || "-"}
                            {/* {moment(strTxnTime).format(" HH:mm:ss") || "-"} */}
                          </td>
                          <td className="px-6 py-1 text-center whitespace-nowrap">
                            {strAmoutToTransfer || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {strMakerId || "-"}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="6" className="px-6 py-1 text-center">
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
