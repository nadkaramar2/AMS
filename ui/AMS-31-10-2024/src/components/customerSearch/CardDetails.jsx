import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import AutoPagintation from "../../UI/AutoPagintation";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function CardDetails() {
  const [alldata, setAlldata] = useState([]);
  let custid = sessionStorage.getItem("custid");
  let FirstName = sessionStorage.getItem("Firstname");
  let LastName = sessionStorage.getItem("LastName");
  const [searchQuery1, setSearchQuery1] = useState("");
  const [checkpoint1, setCheckpoint1] = useState(0);
  const [currentPage, setCurrentPage] = useState(1);
  const [pagePerData, setPagePerData] = useState(10);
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
    CardDetails();
  }, []);

  const CardDetails = async () => {
    try {
      const plainRequest = {
        strCustId: custid,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getLinkagCrdDetailsBsdOnCustId + `${currentPage}/${tcount}`,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.cardAccountLinkagelist);
        setCheckpoint1(1);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(
        "Sorry, the server is under mentaines. Please try again later"
      );
    }
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        {/* <div className="min-h-full first-line:flex items-center justify-center "> */}
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-8 sm:px-10 rounded-t-lg ">
            <div className=" flex  items-center justify-between ">
              <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                Customer Basic Information
              </p>
            </div>
          </div>
        </div>
        <div className=" md:col-span-2 lg:col-span-1  bg-white">
          <form className="">
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className=" px-4 py-2 sm:p-2 bg-white">
                <div className="grid gap-4 mb-2 md:grid-cols-3 px-8 ">
                  <div>
                    <label
                      htmlFor="GL Account Type"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Customer Id
                    </label>
                    <input
                      type="text"
                      id="GL Account Type"
                      defaultValue={custid}
                      disabled
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Customer id"
                    />
                  </div>
                  <div>
                    <label
                      htmlFor="GL Account Description"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Customer Name
                    </label>
                    <input
                      type="text"
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Customer name"
                      defaultValue={
                        FirstName && LastName ? FirstName + " " + LastName : ""
                      }
                    />
                  </div>
                </div>
              </div>
            </div>
          </form>
        </div>

        <div className="bg-white overflow-x-auto relative shadow-md  px-8 ">
          <div className="overflow-x-auto relative shadow-md  ">
            <h2 className="font-normal md:font-bold">Card Details</h2>
          </div>
        </div>
        {/* <div className="overflow-x-auto relative shadow-md sm:rounded-lg ">
          <div className="flex justify-end items-center sm:px-6 lg:px-8 bg-blue-200    py-2 mt-4 rounded-t-lg "> */}

        {/* </div>
        </div> */}

        <div className=" flex justify-end  rounded-md border border-transparent  px-2 mx-4 text-sm  font-medium text-white ">
          <div className=" flex justify-center  rounded-md border border-transparent  px-5 mx-4 text-sm  font-medium text-white ">
            <div className="pt-2 relative  mx-auto text-gray-600">
              <input
                title="Search Data"
                type="text"
                value={searchQuery1}
                onChange={(e) => setSearchQuery1(e.target.value)}
                className="block w-full px-2 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                placeholder="Search.."
                style={{
                  backgroundColor: checkpoint1 === 1 ? "white" : "lightgray",
                }}
                disabled={checkpoint1 !== 1}
              />
              <button
                type="submit"
                className="absolute right-0 top-0 mt-4 mr-2 "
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

        <AutoPagintation
          addPageperData={setItemPage}
          addCurrentPage={setTcount}
          pagePerData={itemPage}
          currentPage={tcount}
          tcount={alldata[0]?.strTotalCount}
          reCallApi={CardDetails}
        />

        <div className="overflow-x-auto relative shadow-md  ">
          <div className="table-wrp block max-h-[27rem]  ">
            <table className="w-full text-xs text-left text-black dark:text-blue-100 ">
              <thead className="text-xm border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
                <tr>
                  <th scope="col" className="py-1 px-6">
                    Card Number
                  </th>
                  <th scope="col" className="py-1 px-6">
                    Card Type
                  </th>
                  <th scope="col" className="py-1 px-6">
                    Card Description
                  </th>
                  <th scope="col" className="py-1 px-6">
                    Card Status
                  </th>
                </tr>
              </thead>
              <tbody>
                {alldata.length > 0 ? (
                  <>
                    {alldata
                      .filter(
                        (data) =>
                          data.strCardNumber

                            .toLowerCase()
                            .includes(searchQuery1.toLowerCase()) ||
                          data.strCardType
                            .toLowerCase()
                            .includes(searchQuery1.toLowerCase()) ||
                          data.strCardDescription
                            .toLowerCase()
                            .includes(searchQuery1.toLowerCase()) ||
                          data.strCardStatus
                            .toLowerCase()
                            .includes(searchQuery1.toLowerCase())
                      )
                      .map(
                        ({
                          strCardNumber,
                          strCardType,
                          strCardDescription,
                          strCardStatus,
                        }) => (
                          <tr
                            key={uuidv4()}
                            className="border-b dark:border-neutral-500"
                          >
                            <td className="px-6 py-1 whitespace-nowrap">
                              {strCardNumber || "-"}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap">
                              {strCardType || ""}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap">
                              {strCardDescription || ""}
                            </td>
                            <td className="px-6 py-1 whitespace-nowrap">
                              {strCardStatus || "-"}
                            </td>
                          </tr>
                        )
                      )}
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
      {/* </div> */}
    </AppLayout>
  );
}
