import AppLayout from "../../layout/AppLayout";
import React, { useState, useEffect } from "react";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
import swal from "sweetalert";
import moment from "moment";
var apiUtils = new ApiUtils();
export default function ViewTillManager() {
  const [alldata, setAlldata] = useState([]);

  const [itemPage, setItemPage] = useState(20);
  const [searchQuery, setSearchQuery] = useState("");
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

  const Search = async () => {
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
          ApiPathName.tillManagerSearch,

          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.tillManagerList);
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
      handleSubmit();
    }
  }, [searchQuery]);
  useEffect(() => {
    handleSubmit();
  }, []);
  const handleSubmit = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getTillManagers,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.tillManagerMasterList);
        // handleShowSuccess(response.data.message);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };

  // sorted tabled data
  const [sortColumn, setSortColumn] = useState("");
  const [sortOrder, setSortOrder] = useState("asc"); // State to track sorting order

  const handleSort = (column) => {
    if (column === sortColumn) {
      setSortOrder(sortOrder === "asc" ? "desc" : "asc");
    } else {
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
  // parseFloat(num).toFixed(2);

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
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Till Manager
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
              reCallApi={Search}
            />
          </div>
        </div>
        {alldata.length > 0 && (
          <>
            <div className="overflow-x-auto relative shadow-md ">
              <>
                {" "}
                <div className="table-wrp block max-h-[32rem] max-w-[19rem] ">
                  <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                    <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() => handleSort("custId")}
                      >
                        Cust Id {renderSortArrow("custId")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1  whitespace-nowrap"
                        onClick={() => handleSort("cid")}
                      >
                        CID {renderSortArrow("cid")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("bid")}
                      >
                        BID {renderSortArrow("bid")}
                      </th>

                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("parentAccountType")}
                      >
                        Parent Account Type{" "}
                        {renderSortArrow("parentAccountType")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("parentAccountNumber")}
                      >
                        Parent Account Number{" "}
                        {renderSortArrow("parentAccountNumber")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("tillMangerAccountType")}
                      >
                        Till Manager Account Type{" "}
                        {renderSortArrow("tillMangerAccountType")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("tillMangerAccountNo")}
                      >
                        Till Manager Account No{" "}
                        {renderSortArrow("tillMangerAccountNo")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("closingBalance")}
                      >
                        Closing Balance {renderSortArrow("closingBalance")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strAccountHolderName")}
                      >
                        Account Holder Name{" "}
                        {renderSortArrow("strAccountHolderName")}
                      </th>
                      <th
                        scope="col"
                        className="py-1 px-1 whitespace-nowrap"
                        onClick={() =>
                          handleSort("strTillMangrAccCreationDate")
                        }
                      >
                        Till Manager Account Creation Date{" "}
                        {renderSortArrow("strTillMangrAccCreationDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("mccCode")}
                      >
                        MCC Code {renderSortArrow("mccCode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strTitle")}
                      >
                        Title {renderSortArrow("strTitle")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strFirstName")}
                      >
                        First Name {renderSortArrow("strFirstName")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strMiddleName")}
                      >
                        Middle Name {renderSortArrow("strMiddleName")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strLastName")}
                      >
                        LastName {renderSortArrow("strLastName")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strDob")}
                      >
                        Dob {renderSortArrow("strDob")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strGender")}
                      >
                        Gender{renderSortArrow("strGender")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strEmail")}
                      >
                        Email {renderSortArrow("strEmail")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strMobileNo")}
                      >
                        Mobile No {renderSortArrow("strMobileNo")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strAddress1")}
                      >
                        Address1 {renderSortArrow("strAddress1")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strAddress2")}
                      >
                        Address2 {renderSortArrow("strAddress2")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strAddress3")}
                      >
                        Address3 {renderSortArrow("strAddress3")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strPincode")}
                      >
                        Pin code {renderSortArrow("strPincode")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strCity")}
                      >
                        City {renderSortArrow("strCity")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strState")}
                      >
                        State {renderSortArrow("strState")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strCountry")}
                      >
                        Country {renderSortArrow("strCountry")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strPhoneNo")}
                      >
                        Phone No {renderSortArrow("strPhoneNo")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strTillMangerAccStatus")}
                      >
                        Till Manager Account Status
                        {renderSortArrow("strTillMangerAccStatus")}
                      </th>

                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strDateAccClosure")}
                      >
                        Date Account Closure{" "}
                        {renderSortArrow("strDateAccClosure")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strDormantMarkedDate")}
                      >
                        Dormant Marked Date{" "}
                        {renderSortArrow("strDormantMarkedDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strDormantReleasedDate")}
                      >
                        Dormant Released Date{" "}
                        {renderSortArrow("strDormantReleasedDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strCreatedDate")}
                      >
                        Created Date {renderSortArrow("strCreatedDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("strUpdateDate")}
                      >
                        Update Date {renderSortArrow("strUpdateDate")}
                      </th>
                      <th
                        scope="col"
                        className="py-1   px-1 whitespace-nowrap"
                        onClick={() => handleSort("personalInfo")}
                      >
                        Personal Info {renderSortArrow("personalInfo")}
                      </th>
                    </thead>
                    <tbody>
                      {sortedData.length > 0 ? (
                        <>
                          {sortedData.map(
                            ({
                              strTillMangrAccCreationDate,
                              custId,
                              cid,
                              bid,
                              parentAccountType,
                              parentAccountNumber,
                              tillMangerAccountType,
                              tillMangerAccountNo,
                              closingBalance,
                              strAccountHolderName,
                              mccCode,
                              strTitle,
                              strFirstName,
                              strMiddleName,
                              strLastName,
                              strDob,
                              strGender,
                              strEmail,
                              strMobileNo,
                              strAddress1,
                              strAddress2,
                              strAddress3,
                              strPincode,
                              strCity,
                              strState,
                              strCountry,
                              strPhoneNo,
                              strTillMangerAccStatus,
                              strDateAccClosure,
                              strDormantMarkedDate,
                              strDormantReleasedDate,
                              strCreatedDate,
                              strUpdateDate,
                              personalInfo,
                            }) => (
                              <tr
                                key={uuidv4()}
                                className="border-b dark:border-neutral-500"
                              >
                                <td className="  px-1 py-1 whitespace-nowrap">
                                  {custId || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap">
                                  {cid || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap">
                                  {bid || "-"}
                                </td>

                                <td className="  px-1  py-1  whitespace-nowrap ">
                                  {parentAccountType || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {parentAccountNumber || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {tillMangerAccountType || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {tillMangerAccountNo || "-"}
                                </td>
                                <td className="  px-1 py-1 text-end  whitespace-nowrap ">
                                  {closingBalance.toFixed(2) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strAccountHolderName || "-"}
                                </td>
                                <td className="  px-1 py-1 whitespace-nowrap">
                                  {/* {strTillMangrAccCreationDate || "-"} */}
                                  {moment(strTillMangrAccCreationDate).format(
                                    "DD-MM-YYYY"
                                  ) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {mccCode || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strTitle || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strFirstName || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {" "}
                                  {strMiddleName || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strLastName || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strDob || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strGender || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strEmail || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strMobileNo || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strAddress1 || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strAddress2 || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strAddress3 || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strPincode || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strCity || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strState || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strCountry || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strPhoneNo || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strTillMangerAccStatus || "-"}
                                </td>

                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {strDateAccClosure || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {/* {strDormantMarkedDate || "-"} */}
                                  {strDormantMarkedDate === null
                                    ? "-"
                                    : moment(strDormantMarkedDate).format(
                                        "DD-MM-YYYY "
                                      )}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {/* {strDormantReleasedDate || "-"} */}
                                  {strDormantReleasedDate === null
                                    ? "-"
                                    : moment(strDormantReleasedDate).format(
                                        "DD-MM-YYYY "
                                      )}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {/* {strCreatedDate || "-"} */}
                                  {moment(strCreatedDate).format(
                                    "DD-MM-YYYY"
                                  ) || "-"}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {/* {strUpdateDate || "-"} */}
                                  {strUpdateDate === null
                                    ? "-"
                                    : moment(strUpdateDate).format(
                                        "DD-MM-YYYY "
                                      )}
                                </td>
                                <td className="  px-1 py-1  whitespace-nowrap ">
                                  {personalInfo || "-"}
                                </td>
                              </tr>
                            )
                          )}
                        </>
                      ) : (
                        <tr>
                          <td colSpan="12" className=" px-2 py-1 text-center">
                            <span className="text-sm font-normal text-gray-500 ">
                              No data available.
                            </span>
                          </td>
                        </tr>
                      )}
                    </tbody>
                  </table>
                </div>
              </>
            </div>
          </>
        )}
      </div>
      {/* <MainPagination itemPageData={setItemPage} tCountData={setTcount} /> */}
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
