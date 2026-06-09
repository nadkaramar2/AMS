import React, { useState } from "react";
import AppLayout from "../../layout/AppLayout";
import { v4 as uuidv4 } from "uuid";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import CustomAlert from "../../layout/CustomAlert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function Customer_Search() {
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
  const [checked, setChecked] = useState(true);
  const [alldata, setAlldata] = useState([]);
  const [custid, setCustid] = useState("");
  sessionStorage.setItem("custid", custid);
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (custid === "" || custid.length === 0) {
      setError(true);
    } else {
      try {
        const plainRequest = {
          strCustId: custid,
        };
        const response = await apiUtils.getPost(
          ApiPathName.getCustmerInfo,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setAlldata(response.data.customerIdCreation);

          let firstname = response.data.customerIdCreation.strFirstName;
          sessionStorage.setItem("Firstname", firstname);

          let strLastName = response.data.customerIdCreation.strLastName;
          sessionStorage.setItem("LastName", strLastName);
          // showSuccess(response.data.message);
          setChecked(false);
        } else {
          handleShowError(response.data.message);
          setAlldata([]);
          setChecked(true);
        }
      } catch (error) {
        handleShowError(
          "Sorry, the server is under mentaines. Please try again later"
        );
        setAlldata([]);
        setChecked(true);
      }
    }
  };

  const handleClick = () => {
    setCustid("");
    setAlldata([]);
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full ">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className=" rounded-t-lg  ">
            <div className="px-1 sm:px-1 bg-blue-800">
              <div className=" flex  items-center justify-between">
                <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                  Search Customer
                </p>
              </div>
            </div>
          </div>
        </div>
        <div className=" md:col-span-2 lg:col-span-1 bg-white">
          <form className="">
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className=" px-7  sm:p-1 bg-white">
                <div className="grid gap-4 md:grid-cols-4 px-6">
                  <div>
                    <label
                      htmlFor="GL Account Type"
                      className="block  text-xs font-semibold text-gray-700 dark:text-white"
                    >
                      Customer id <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="custid"
                      value={custid}
                      // onChange={(e) => setCustid(e.target.value)}
                      onChange={(e) => {
                        const value = e.target.value;
                        setCustid(value);

                        const regex = /^[0-9]*$/;
                        if (!regex.test(value)) {
                          setErrorMessage(
                            " Only allow numeric digits"
                            // "Please enter only numeric values"
                          );
                        } else {
                          setErrorMessage("");
                        }
                        setError("");
                      }}
                      onBlur={() => {
                        if (custid.length === 0) {
                          setError("Please enter Customer id!");
                          setErrorMessage("");
                        }
                      }}
                      className="block w-full px-1 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Cust Id"
                      autoComplete="off"
                    />
                    {errorMessage ? (
                      <p className="text-red-500 text-sm font-medium">
                        {errorMessage}
                      </p>
                    ) : error && custid.length <= 0 ? (
                      <p className="text-red-500 text-sm font-medium">
                        Please enter Customer id!
                      </p>
                    ) : null}
                    {/* {error && custid.length <= 0 ? (
                        <p className="text-red-500   text-sm font-medium">
                          Please enter Customer id
                        </p>
                      ) : (
                        ""
                      )} */}
                  </div>
                  <div className="my-4">
                    <button
                      title="Click Search Button"
                      type="submit"
                      onClick={handleSubmit}
                      data-modal-toggle="defaultModal"
                      className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white font-bold py-2 px-7 border border-blue-700 rounded"
                    >
                      <MagnifyingGlassIcon className="h-3 w-3" />
                    </button>
                    <button
                      title="Clear Data"
                      type="button"
                      onClick={handleClick}
                      className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 py-2 px-7 mx-2  font-bold  text-white  border border-rose-700 rounded"
                    >
                      <XMarkIcon className="h-3 w-3" />
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </form>
        </div>
      </div>

      <div className="overflow-x-auto relative shadow-md ">
        <>
          <div className="table-wrp block max-h-[33rem] max-w-[30rem]">
            <table className="w-full text-xs  text-left text-black dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                <th
                  scope="col"
                  className="py-1 px-7  whitespace-nowrap text-xs"
                >
                  First Name
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Middle Name
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Last Name
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Gender
                </th>

                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Date of Birth
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Email ID
                </th>

                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Address1
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Address2
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Address3
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowraptext-xs ">
                  Country
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  State
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  City
                </th>
                <th scope="col" className="py-1 px-7 whitespace-nowrap text-xs">
                  Mobile No
                </th>
                <th
                  scope="col"
                  className="py-1 px-7 whitespace-nowrap text-xs "
                >
                  Postal Code
                </th>
              </thead>
              <tbody>
                {alldata.length === 0 ? (
                  <tr>
                    <td colSpan="12" className="px-7 py-1 text-center">
                      <span className="text-sm font-normal text-gray-500">
                        No data available.
                      </span>
                    </td>
                  </tr>
                ) : (
                  <tr
                    key={uuidv4()}
                    className="border-b dark:border-neutral-500"
                  >
                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.strFirstName || "-"}
                    </td>
                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.strMiddleName || "-"}
                    </td>
                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.strLastName || "-"}
                    </td>
                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.strGender || "-"}
                    </td>

                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.birthDate || "-"}
                    </td>
                    <td className="whitespace-nowrap px-7 py-1 text-xs ">
                      {alldata.strEmailID || "-"}
                    </td>

                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strAddress1 || "-"}
                    </td>
                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.address2 || "-"}
                    </td>
                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.address3 || "-"}
                    </td>

                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strCountry || "-"}
                    </td>
                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strState || "-"}
                    </td>
                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strCity || "-"}
                    </td>

                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strMobileNo || "-"}
                    </td>
                    <td className="px-7 py-1 whitespace-nowrap text-xs ">
                      {alldata.strPinCode || "-"}
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </>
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
