import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";

import { v4 as uuidv4 } from "uuid";
import CustomAlert from "../../layout/CustomAlert";
import AutoPagintationReport from "./AutoPagintationReport";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function VatCollected() {
  const [fetchData, setFetchData] = useState([]);
  const storedToken = sessionStorage.getItem("token");
  const [searchQuery, setSearchQuery] = useState("");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [itemPage, setItemPage] = useState(20);
  const [tcount, setTcount] = useState(1);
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

  const Search = async () => {
    try {
      const plainRequest = {
        keyword: searchQuery,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getVatCollectedSearch + `${itemPage}/${tcount}`,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setFetchData(response.data.feeTypeMasterSearchlist);
        // showSuccess(response.data.message);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    if (searchQuery === "" || searchQuery === " ") {
      VatCollectedDeatils();
    }
  }, [searchQuery]);

  useEffect(() => {
    VatCollectedDeatils();
  }, [tcount, itemPage]);

  const VatCollectedDeatils = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getVatCollected + `${itemPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setFetchData(response.data.vatCollectedList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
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
      <div className="max-w-full mx-auto h-full scale-96">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal px-2">
                Vat Collected
              </p>
              <div className="gap-4 md:grid-cols-2  justify-between flex ">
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

        <AutoPagintationReport
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          searchData={setSearchQuery}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={fetchData[0]?.strTotalCount}
          reCallApi={Search}
        />

        <div className="overflow-x-auto relative shadow-md ">
          <>
            {" "}
            <div className="table-wrp block max-h-[34rem] max-w-[30rem] ">
              <table className="w-full text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
                  <th
                    scope="col"
                    className="py-1 px-16 whitespace-nowrap text-xs"
                    onClick={() => handleSort("vatType")}
                  >
                    Vat Type {renderSortArrow("vatType")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs"
                    onClick={() => handleSort("vatDescription")}
                  >
                    Description {renderSortArrow("vatDescription")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-24 whitespace-nowrap text-xs"
                    onClick={() => handleSort("glAccountNo")}
                  >
                    GL Account No {renderSortArrow("glAccountNo")}
                  </th>
                  <th
                    scope="col"
                    className="py-1 px-28 whitespace-nowrap text-xs"
                    onClick={() => handleSort("glAccountBalance")}
                  >
                    Account Balance {renderSortArrow("glAccountBalance")}
                  </th>
                </thead>
                <tbody>
                  {sortedData.map((data) => (
                    <tr
                      key={uuidv4()}
                      className="border-b dark:border-neutral-500"
                    >
                      <td className="px-16 py-1 whitespace-nowrap text-xs">
                        {data.vatType || "-"}
                      </td>
                      <td className="px-24 py-1 whitespace-nowrap text-xs">
                        {data.vatDescription || "-"}
                      </td>
                      <td className="px-24 py-1 whitespace-nowrap text-xs">
                        {data.glAccountNo || "-"}
                      </td>
                      <td className="px-28 py-1 whitespace-nowrap text-xs text-end">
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

// import React, { useState, useEffect } from "react";
// import AppLayout from "../../layout/AppLayout";

// import { v4 as uuidv4 } from "uuid";
// import CustomAlert from "../../layout/CustomAlert";
// import AutoPagintationReport from "./AutoPagintationReport";
// import { ApiPathName } from "../../api/ApiPathName";
// import { ApiUtils } from "../../utils/ApiUtils";

// var apiUtils = new ApiUtils();
// export default function VatCollected() {
//   const [fetchData, setFetchData] = useState([]);
//   const storedToken = sessionStorage.getItem("token");
//   const [searchQuery, setSearchQuery] = useState("");
//   const [showAlert, setShowAlert] = useState(false);
//   const [alertTitle, setAlertTitle] = useState("");
//   const [alertMessage, setAlertMessage] = useState("");
//   const [alertType, setAlertType] = useState("");
//   const [itemPage, setItemPage] = useState(20);
//   const [tcount, setTcount] = useState(1);
//   const handleShowSuccess = (resMessage) => {
//     setAlertTitle("Alert");
//     setAlertMessage(resMessage);
//     setAlertType("blue");
//     setShowAlert(true);
//   };
//   const handleShowError = (resMessage) => {
//     setAlertTitle("Error");
//     setAlertMessage(resMessage);
//     setAlertType("red");
//     setShowAlert(true);
//   };
//   const handleCloseAlert = () => {
//     setShowAlert(false);
//   };

//   // DATE AND TIME
//   var currentdate = new Date();
//   var time =
//     currentdate.getHours() +
//     ":" +
//     currentdate.getMinutes() +
//     ":" +
//     currentdate.getSeconds();

//   var date =
//     currentdate.getDate() +
//     "/" +
//     (currentdate.getMonth() + 1) +
//     "/" +
//     currentdate.getFullYear();

//   const Search = async () => {
//     try {
//       const plainRequest = {
//         keyword: searchQuery,
//       };
//       const response = await apiUtils.getPost(
//         ApiPathName.getVatCollectedSearch + `${itemPage}/${tcount}`,
//         plainRequest
//       );
//       if (response.data.code === "S0000") {
//         setFetchData(response.data.feeTypeMasterSearchlist);
//         // showSuccess(response.data.message);
//       } else {
//         handleShowError(response.data.message);
//       }
//     } catch (error) {
//       // handleShowError(error.response.data.message);
//     }
//   };

//   useEffect(() => {
//     VatCollectedDeatils();
//   }, [tcount, itemPage]);

//   const VatCollectedDeatils = async () => {
//     try {
//       const plainRequest = {};
//       const response = await apiUtils.getPost(
//         ApiPathName.getVatCollected + `${itemPage}/${tcount}`,
//         plainRequest
//       );

//       if (response.data.code === "S0000") {
//         setFetchData(response.data.vatCollectedList);
//       } else {
//         handleShowError(response.data.message);
//       }
//     } catch (error) {
//       handleShowError(error.response.data.message);
//     }
//   };
//   const [sortColumn, setSortColumn] = useState(""); // State to track the sorted column
//   const [sortOrder, setSortOrder] = useState("asc"); // State to track sorting order
//   const handleSort = (column) => {
//     if (column === sortColumn) {
//       // If clicking on the same column, toggle the sorting order
//       setSortOrder(sortOrder === "asc" ? "desc" : "asc");
//     } else {
//       // If clicking on a different column, set the new column and default to ascending order
//       setSortColumn(column);
//       setSortOrder("asc");
//     }
//   };

//   const renderSortArrow = (column) => {
//     const arrowStyle = {
//       cursor: "pointer",
//       transition: "transform 0.2s",
//     };

//     return (
//       <span className="cursor-pointer   text-md hover:bg-blue-500  hover:text-white px-1 mx-1">
//         {sortColumn === column ? (sortOrder === "asc" ? "▲" : "▼") : "⇅"}
//       </span>
//     );
//   };

//   const sortedData = [...fetchData].sort((a, b) => {
//     if (sortOrder === "asc") {
//       const aValue = a[sortColumn] || "";
//       const bValue = b[sortColumn] || "";
//       return aValue.localeCompare(bValue);
//     } else {
//       const aValue = a[sortColumn] || "";
//       const bValue = b[sortColumn] || "";
//       return bValue.localeCompare(aValue);
//     }
//   });
//   return (
//     <AppLayout>
//       <div className="max-w-full mx-auto h-full scale-96">
//         <div className="w-full shadow-md mt-2 bg-blue-200">
//           <div className="px-1 sm:px-1 bg-blue-800">
//             <div className=" flex  items-center justify-between">
//               <p className="flex justify-start  text-white text-md  font-semibold leading-normal px-2">
//                 Vat Collected
//               </p>
//               <div className="gap-4 md:grid-cols-2  justify-between flex ">
//                 <div>
//                   {" "}
//                   <div className=" w-full px-1 mt-1 text-xs font-semibold text-white ">
//                     Balance as on {date} {time}
//                   </div>
//                 </div>
//               </div>
//             </div>
//           </div>
//         </div>

//         <AutoPagintationReport
//           addPageperData={setItemPage}
//           addCurrentPage={setTcount}
//           searchData={setSearchQuery}
//           pagePerData={itemPage}
//           currentPage={tcount}
//           tcount={fetchData[0]?.strTotalCount}
//           reCallApi={Search}
//         />

//         <div className="overflow-x-auto relative shadow-md ">
//           <>
//             {" "}
//             <div className="table-wrp block max-h-[34rem] max-w-[30rem] ">
//               <table className="w-full text-xs  text-left text-black dark:text-blue-100">
//                 <thead className="w-full text-white border-b sticky top-0 bg-blue-500 ">
//                   <th
//                     scope="col"
//                     className="py-2 px-16 whitespace-nowrap"
//                     onClick={() => handleSort("vatType")}
//                   >
//                     Vat Type {renderSortArrow("vatType")}
//                   </th>
//                   <th
//                     scope="col"
//                     className="py-.5 px-24 whitespace-nowrap"
//                     onClick={() => handleSort("vatDescription")}
//                   >
//                     Description {renderSortArrow("vatDescription")}
//                   </th>
//                   <th
//                     scope="col"
//                     className="py-2 px-24 whitespace-nowrap"
//                     onClick={() => handleSort("glAccountNo")}
//                   >
//                     GL Account No {renderSortArrow("glAccountNo")}
//                   </th>
//                   <th
//                     scope="col"
//                     className="py-2 px-28 whitespace-nowrap"
//                     onClick={() => handleSort("glAccountBalance")}
//                   >
//                     Account Balance {renderSortArrow("glAccountBalance")}
//                   </th>
//                 </thead>
//                 <tbody>
//                   {sortedData
//                     .filter(
//                       (data) =>
//                         data.vatType
//                           .toLowerCase()
//                           .includes(searchQuery.toLowerCase()) ||
//                         data.vatDescription
//                           .toLowerCase()
//                           .includes(searchQuery.toLowerCase()) ||
//                         data.glAccountNo
//                           .toLowerCase()
//                           .includes(searchQuery.toLowerCase()) ||
//                         data.glAccountBalance
//                           .toLowerCase()
//                           .includes(searchQuery.toLowerCase())
//                     )
//                     .map((data) => (
//                       <tr
//                         key={uuidv4()}
//                         className=" border-b dark:border-neutral-500"
//                       >
//                         <td className="px-16 py-2 whitespace-nowrap">
//                           {data.vatType || "-"}
//                         </td>
//                         <td className="px-24 py-2 whitespace-nowrap">
//                           {data.vatDescription || "-"}
//                         </td>
//                         <td className="px-24 py-2 whitespace-nowrap">
//                           {data.glAccountNo || "-"}
//                         </td>
//                         <td className="px-28 py-2 whitespace-nowrap text-end">
//                           {data.glAccountBalance || "-"}
//                         </td>
//                       </tr>
//                     ))}
//                 </tbody>
//               </table>
//             </div>
//           </>
//         </div>
//       </div>
//       {/* Your existing code here */}
//       {showAlert && (
//         <CustomAlert
//           title={alertTitle}
//           message={alertMessage}
//           type={alertType}
//           onClose={handleCloseAlert}
//         />
//       )}
//     </AppLayout>
//   );
// }
