// export default ViewChannel
import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintation from "../../UI/AutoPagintation";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function ViewMcc() {
  const [alldata, setAlldata] = useState([]);

  const [checkpoint, setCheckpoint] = useState(0);
  const [searchQuery, setSearchQuery] = useState("");

  const [itemPage, setItemPage] = useState(10);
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
    viewMcc();
  }, []);

  const viewMcc = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getAllMccCode,
        plainRequest
      );
      setAlldata(response.data);
      setCheckpoint(1);
      if (response.data.code === "S0000") {
        setAlldata(response.data);
        setCheckpoint(1);
      } else {
        // handleShowError(response.data.message);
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
      <div className="w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Mcc
              </p>
            </div>
          </div>
        </div>

        <AutoPagintation
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={sortedData[0]?.strTotalCount}
          reCallApi={viewMcc}
        />
        <div className="overflow-x-auto relative shadow-md ">
          <>
            <div className="table-wrp block max-h-[30rem] ">
              <table className="w-full text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                  <th
                    scope="col"
                    className="py-1 px-6 whitespace-nowrap text-xs"
                    onClick={() => handleSort("strMccCode")}
                  >
                    MCC Code {renderSortArrow("strMccCode")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-6  whitespace-nowrap text-xs"
                    onClick={() => handleSort("strMccCodeDesc")}
                  >
                    MCC Description {renderSortArrow("strMccCodeDesc")}
                  </th>
                </thead>
                <tbody>
                  <>
                    {sortedData
                      .filter((data) =>
                        Object.values(data).some((value) =>
                          value
                            .toString()
                            .toLowerCase()
                            .includes(searchQuery.toLowerCase())
                        )
                      )
                      .map(({ strMccCode, strMccCodeDesc }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            {strMccCode || "-"}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap text-xs">
                            {strMccCodeDesc || "-"}
                          </td>
                        </tr>
                      ))}
                  </>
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
      {/* </div> */}
    </AppLayout>
  );
}
