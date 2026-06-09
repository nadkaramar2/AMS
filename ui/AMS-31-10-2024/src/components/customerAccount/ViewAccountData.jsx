import React from "react";
const MerchantPViewModel = ({ data, onClose }) => {
  return (
    <>
      <div className="px-2 sm:px-6 py-1 rounded-t-md bg-blue-500 ">
        <p className="text-base sm:text-md md:text-md text-white lg:text-md font-semibold leading-normal text-center">
          View Account
        </p>
      </div>
      <div className="flex items-center rounded-md">
        <div className="flex-1 max-w-8xl mx-auto ">
          <ul className="grid grid-cols-4 gap-2 ">
            <li className="bg-gray-200 text-black font-normal shadow rounded-md text-center p-1 text-xs">
              <p className="">Account Creation Date </p>
              <p className=" bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strAccountCreationDate || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className="">Cust ID</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strCustId || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Active Tier </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strActiveTier || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Daily Assigned Cumulative Limit </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.dailyAssignCummulativelimit || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Available Daily Cumulative Limit </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.availabledailyCummulativelimit || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Assigned Cumulative Balance </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.assignCummulativeBalance || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Account Type </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strAccountType || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Account No </p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strAccountNo || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Closing Balance</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strClosingBalance || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Account Holder Name</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strAccountHolderName || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Mobile No</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strMobileNo || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Date of Birth</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.birthDate || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Gender</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strGender || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Email ID</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strEmailID || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Country</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strCountry || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> State</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold relative text-xs">
                {data.strState || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className="">City</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strCity || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className=""> Address</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.address || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className="">CID</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strCid || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-md text-center p-1 text-xs">
              <p className="">BID</p>
              <p className="  bg-blue-200 text-black  shadow rounded-md font-semibold text-xs">
                {data.strBid || "---"}
              </p>
            </li>
            <li className="bg-gray-200 text-black font-semiboild shadow rounded-sm text-center p-1 text-xs">
              <p className=""> Status</p>
              <p className="  bg-blue-200 text-black  shadow rounded-sm font-semibold text-xs">
                {data.strTier1Status || "---"}
              </p>
            </li>
          </ul>
        </div>
      </div>
      <div className=" flex justify-center items-center">
        <button
          type="button"
          className="inline-flex justify-center px-4 py-1 text-sm  text-white shadow font-bold bg-red-400 border border-transparent rounded-md"
          onClick={onClose}
        >
          Close
        </button>
      </div>
    </>
  );
};

export default MerchantPViewModel;

// import React, { useState, useEffect } from "react";
// import AppLayout from "../../layout/AppLayout";
// import amsApi from "../../api/amsApi";
// import CustomAlert from "../../layout/CustomAlert";
// import AutoPagintation from "../../UI/AutoPagintation";
// export default function ViewAccountData() {
//   const [itemPage, setItemPage] = useState(10);
//   const [tcount, setTcount] = useState(1);
//   const [isLoadig, setisLoadig] = useState(false);
//   const [showAlert, setShowAlert] = useState(false);
//   const [alertTitle, setAlertTitle] = useState("");
//   const [alertMessage, setAlertMessage] = useState("");
//   const [alertType, setAlertType] = useState("");
//   const [List3, setsetList3] = useState([]);
//   const [accountno, setaccountno] = useState("");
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
//   useEffect(() => {
//     handleSubmit();
//   }, []);
//   const handleSubmit = async () => {
//     try {
//       const response = await amsApi.post(
//         `customerId/viewAccount`,
//         {
//           strAccountNumber: accountno,
//         },
//         {
//           headers: {
//             "Content-Type": "application/json",
//           },
//         }
//       );
//       if (response.data.code === "S0000") {
//         setsetList3(response.data.viewCustomerAccount);

//         // showSuccess(response.data.message);
//       } else {
//         handleShowError(response.data.message);

//         setisLoadig(false);
//       }
//     } catch (error) {
//       handleShowError(error.response.data.message);

//       setisLoadig(false);
//     }
//   };
//   return (
//     <AppLayout>
//       <div className="max-w-full mx-auto h-full">
//         <div className="w-full shadow-md mt-2  ">
//           <div className="px-4 sm:px-1 bg-blue-200 ">
//             <div className=" flex  items-center justify-between">
//               <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal px-7 ">
//                 View Account
//               </p>
//               {/* </p> */}
//             </div>
//           </div>
//         </div>

//         <AutoPagintation
//           addPageperData={setItemPage}
//           addCurrentPage={setTcount}
//           pagePerData={itemPage}
//           currentPage={tcount}
//           //   tcount={list[0]?.strTotalCount}
//           reCallApi={handleSubmit}
//         />
//       </div>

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
