// export default ViewChannel
import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintation from "../../UI/AutoPagintation";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function ViewChannel() {
  const [alldata, setAlldata] = useState([]);
  const [checkpoint, setCheckpoint] = useState(0);
  const [searchKeyword, setSearchKeyword] = useState("");
  //   Pagination

  const [itemPage, setItemPage] = useState(10);
  const [tcount, setTcount] = useState(1);

  // Function to handle changes in the search input field
  const handleSearch = (event) => {
    setSearchKeyword(event.target.value);
  };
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
    viewChannel();
  }, []);

  const viewChannel = async () => {
    try {
      const response = await apiUtils.getGet(ApiPathName.viewTypeCreation);
      if (response.data.code === "S0000") {
        setAlldata(response.data.cashbackTypeMasterList);
        // setTcount(response.data[0].tcount);
        setCheckpoint(1);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View CashBack Type
              </p>
              <div className="flex justify-center rounded-md border border-transparent px-2 mx-2 text-sm font-medium text-white ">
                <div className="ml-2 w-auto  relative  text-gray-600">
                  {" "}
                  <input
                    type="search"
                    id="search"
                    className="block w-full px-3 py-1  text-base font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    placeholder="Search.."
                    // value={searchKeyword}
                    // onChange={handleSearch}
                    // style={{
                    //   backgroundColor: checkpoint === 1 ? "white" : "lightgray",
                    // }}
                    // disabled={checkpoint !== 1}
                  />
                  <button
                    type="submit"
                    className="absolute right-0 top-0 mt-2 mr-2"
                  >
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      fill="none"
                      viewBox="0 0 24 24"
                      strokeWidth={1.5}
                      stroke="currentColor"
                      className="w-6 h-6"
                    >
                      <path
                        strokeLinecap="round"
                        strokeLinejoin="round"
                        d="M21 21l-5.197-5.197m0 0A7.5 7.5 0 105.196 5.196a7.5 7.5 0 0010.607 10.607z"
                      />
                    </svg>
                  </button>
                </div>
              </div>
            </div>
          </div>
        </div>

        <AutoPagintation
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={alldata[0]?.strTotalCount}
          reCallApi={viewChannel}
        />
        <div className="overflow-x-auto relative shadow-md sm:rounded-lg">
          <>
            <div className="table-wrp block max-h-[30rem]">
              <table className="w-full text-xs text-left text-clack dark:text-blue-100">
                <thead className="text-xs border-b sticky top-0 text-gray-400  bg-gray-100 dark:text-white">
                  <th
                    scope="col"
                    className="py-1 px-3 whitespace-nowrap text-xs"
                  >
                    CashBack Type
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                  >
                    CashBack Description
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                  >
                    GL Account Type
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                  >
                    Channel Code
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                  >
                    Created Date
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-3  whitespace-nowrap text-xs"
                  >
                    Created By
                  </th>
                </thead>
                <tbody>
                  <>
                    {alldata.map(
                      ({
                        cashbackType,
                        cashbackDescr,
                        glAccountType,
                        glAccountNumber,
                        createdDate,
                        createdBy,
                      }) => (
                        <tr
                          key={uuidv4()}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {cashbackType || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {cashbackDescr || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {glAccountType || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {glAccountNumber || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {createdDate || "-"}
                          </td>
                          <td className="px-3 py-1 whitespace-nowrap text-xs">
                            {createdBy || "-"}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                </tbody>
              </table>
            </div>
          </>
        </div>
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
      {/* </div> */}
    </AppLayout>
  );
}

// import React from 'react'

// const ViewCashBackType = () => {
//   return (
//     <div>ViewCashBackType</div>
//   )
// }

// export default ViewCashBackType
