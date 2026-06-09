import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import amsApi from "../../api/amsApi";
import { MagnifyingGlassIcon } from "@heroicons/react/24/outline";
import { XMarkIcon } from "@heroicons/react/24/solid";
import CustomAlert from "../../layout/CustomAlert";
import { Dialog, Transition } from "@headlessui/react";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function ViewTierAccountLimit() {
  const [accounttype, setAccountType] = useState("");
  const [accountno, setAccountno] = useState("");
  const [alldata, setAlldata] = useState([]);
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [checked, setChecked] = useState(true);
  const [isLoadig, setisLoadig] = useState(false);
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [ttierDetails, setTierDetails] = useState([]);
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
    if (accountno.length > 9) {
      Holdername();
    }
  }, [accountno]);
  // Get Account Holder Name
  const Holdername = async () => {
    try {
      const plainRequest = {
        strAccountNumber: accountno,
        strAccountType: accounttype,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAccountBalancAndName,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.accountInfoList);
      } else {
        handleShowError("Account Number " + response.data.message);
      }
    } catch (error) {
      handleShowError("Account Number " + error.response.data.message);
    }
  };
  const AccountHolderName = alldata.map((t) => [t.strAccountHolderName])[0];
  const [list, setList] = useState([]);
  const AccountNo = list.map((t) => t.strAccountNumber)[0];
  useEffect(() => {
    handleSubmit();
    setError("");
  }, []);
  const handleSubmit = async () => {
    if (accountno === "") {
      setError(true);
    } else {
      setisLoadig(true);
      try {
        const plainRequest = {
          strAccountNumber: accountno,
        };
        const response = await apiUtils.getPost(
          ApiPathName.viewAccount,
          plainRequest
        );
        if (response.data.code === "S0000") {
          setList(response.data.viewCustomerAccount);
          const parsedTierDetails = JSON.parse(
            response.data.viewCustomerAccount[0].tierDetails
          );
          setTierDetails(parsedTierDetails);
          setChecked(false);
          setisLoadig(false);
        } else {
          handleShowError(response.data.message);
          setChecked(true);
          setList([]);
          setisLoadig(false);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
        setChecked(true);
        setList([]);
        setisLoadig(false);
      }
    }
  };
  // View Tier
  const [alldata3, setAlldata3] = useState([]);
  let [isOpen, setIsOpen] = useState(false);
  function closeModal() {
    setIsOpen(false);
  }
  function openModal() {
    setIsOpen(true);
  }
  const Viewlimit = async (accountNumber) => {
    openModal();
    try {
      const plainRequest = {
        strAccountNo: accountNumber,
      };
      const response = await apiUtils.getPost(
        ApiPathName.viewTierlimit,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata3(response.data.viewLimitTierAccountMaster);
        openModal();
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  const handleClick = () => {
    setAccountno("");
  };
  return (
    <AppLayout>
      <div className="max-w-7xl mx-auto h-full">
        <div className="w-full shadow-md mt-2">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                View Account
              </p>
            </div>
          </div>
        </div>
        <div className=" md:col-span-2 lg:col-span-1">
          <form className="">
            <div className="overflow-hidden shadow sm:rounded-md ">
              <div className=" px-4  sm:p-1 bg-gray-200 ">
                <div className="grid gap-2 lg:grid-cols-3 ">
                  <div>
                    <label
                      htmlFor="number"
                      className="block text-xs font-semibold text-gray-700 dark:text-white"
                    >
                      Account Number
                    </label>
                    <input
                      type="text"
                      id="text"
                      autoComplete="off"
                      value={accountno}
                      onChange={(e) => {
                        const value = e.target.value;
                        setAccountno(value);
                        const regex = /^[0-9]*$/;
                        if (!regex.test(value)) {
                          setErrorMessage(" Only Allow Numeric Digits");
                        } else {
                          setErrorMessage("");
                        }
                        setError("");
                      }}
                      onBlur={() => {
                        if (accountno.length === 0) {
                          setError("Please Enter Account Number!");
                          setErrorMessage("");
                        }
                      }}
                      className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                      placeholder="Enter Account Number"
                    />
                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && accountno.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Enter Account Number!
                      </p>
                    ) : null}
                  </div>
                  {alldata.map((t) => (
                    <div>
                      <label
                        htmlFor="GL Account Description"
                        className="block text-xs font-semibold text-gray-700 dark:text-white"
                      >
                        Account Holder Name
                      </label>
                      <div>
                        <input
                          type="text"
                          id="account number "
                          value={t.strAccountHolderName}
                          onClick={Holdername}
                          autoComplete="off"
                          placeholder="Account Holder Name"
                          className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
                        />
                      </div>
                    </div>
                  ))}
                  <div className="mt-2.5">
                    <button
                      title="Click Search Button"
                      type="button"
                      onClick={handleSubmit}
                      data-modal-toggle="defaultModal"
                      className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-md px-2 py-1 border border-blue-700 rounded  shadow-lg inner"
                    >
                      <MagnifyingGlassIcon className="h-5 w-5" />
                    </button>
                    <button
                      title="Clear Data"
                      type="button"
                      onClick={handleClick}
                      className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 px-2 py-1 mx-2 my-1 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
                    >
                      <XMarkIcon className="h-5  w-5" />
                    </button>
                  </div>
                </div>
              </div>
            </div>
          </form>
        </div>
        <div className="max-w-7xl mx-auto h-full overflow-auto max-h-full lg:max-h-[38rem]">
          <form className="">
            <div className="overflow-hidden shadow ">
              <div className=" px-4 sm:p-1 bg-white  ">
                {list.map((data) => (
                  <div>
                    <div className="grid gap-2 mb-1 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Cust Id
                        </label>
                        <input
                          type="text"
                          id="strCustId"
                          defaultValue={data.strCustId}
                          disabled
                          autoComplete="off"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Account Type
                        </label>
                        <input
                          type="text"
                          id="strAccountType"
                          defaultValue={data.strAccountType}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Account Number
                        </label>
                        <input
                          type="text"
                          id="strAccountNo"
                          defaultValue={data.strAccountNo}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Account Creation Date
                        </label>
                        <input
                          type="text"
                          id="strAccountCreationDate"
                          defaultValue={data.strAccountCreationDate}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          CID
                        </label>
                        <input
                          type="text"
                          id="strCid"
                          defaultValue={data.strCid}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          BID
                        </label>
                        <input
                          type="text"
                          id="strBid"
                          defaultValue={data.strBid}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>

                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Status
                        </label>
                        <input
                          type="text"
                          id="strTier1Status"
                          defaultValue={
                            data.strTier1Status[0] === "A"
                              ? "Active"
                              : data.strTier1Status[0] === "I"
                              ? "Inactive"
                              : ""
                          }
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                    <div>
                      <h2 className="font-normal md:font-semibold">
                        Personal Information
                      </h2>
                    </div>
                    <div className="grid gap-2 mb-1 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Account Holder Name
                        </label>
                        <input
                          type="text"
                          id="strAccountHolderName"
                          defaultValue={data.strAccountHolderName}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Mobile Number
                        </label>
                        <input
                          type="text"
                          id="strMobileNo"
                          defaultValue={data.strMobileNo}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Birth Date
                        </label>
                        <input
                          type="text"
                          id="birthDate"
                          defaultValue={data.birthDate}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Gender
                        </label>
                        <input
                          type="text"
                          id="strGender"
                          defaultValue={data.strGender}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Email Id
                        </label>
                        <input
                          type="text"
                          defaultValue={data.strEmailID}
                          id="strEmailID"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                    <div>
                      {""}
                      <h2 className="font-normal md:font-semibold ">
                        Address Information
                      </h2>
                    </div>
                    <div className="grid gap-2 mb-1 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Address
                        </label>
                        <input
                          type="text"
                          id="address"
                          defaultValue={data.address}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Country
                        </label>
                        <input
                          type="text"
                          defaultValue={data.strCountry}
                          id="strCountry"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          State
                        </label>
                        <input
                          type="text"
                          defaultValue={data.strState}
                          id="strState"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          City
                        </label>
                        <input
                          type="text"
                          defaultValue={data.strCity}
                          id="strCity"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                    <div>
                      <h2 className="font-normal md:font-semibold"> Tier </h2>
                    </div>
                    <div className="grid gap-2 mb-2 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Active Tier
                        </label>
                        <input
                          type="text"
                          id="strActiveTier"
                          defaultValue={data.strActiveTier}
                          disabled
                          autoComplete="off"
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Active Tier Enable Date
                        </label>
                        <input
                          type="text"
                          id="tier_date"
                          defaultValue={data.tier_date}
                          disabled
                          autoComplete="off"
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      {data.strActiveTier !== "tier1" && (
                        <p class="px-8 mt-2 py-1" onClick={() => Viewlimit}>
                          <span class="px-4 mt-4 text-blue-600 text-md  cursor-pointer">
                            <button
                              title="Click Submit Button"
                              type="button"
                              onClick={Viewlimit}
                              data-modal-toggle="defaultModal"
                              className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1.5 px-5  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                            >
                              View Previous Tier
                            </button>
                          </span>
                        </p>
                      )}
                    </div>
                    <div>
                      <h2 className="font-normal md:font-semibold"> Limit </h2>
                    </div>
                    <div className="grid gap-2 mb-2 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Daily Assigned Comulative Limit
                        </label>
                        <input
                          type="text"
                          defaultValue={data.dailyAssignCummulativelimit}
                          id="dailyAssignCummulativelimit"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Available Daily Cummulative Limit
                        </label>
                        <input
                          type="text"
                          defaultValue={data.availabledailyCummulativelimit}
                          id="availabledailyCummulativelimit"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Assigned Comulative Balance
                        </label>
                        <input
                          type="text"
                          defaultValue={data.assignCummulativeBalance}
                          id="assignCummulativeBalance"
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                    <div>
                      <h2 className="font-normal md:font-semibold">
                        {" "}
                        Balance{" "}
                      </h2>
                    </div>
                    <div className="grid gap-2 mb-2 md:grid-cols-3">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Closing Balance
                        </label>
                        <input
                          type="text"
                          id="strClosingBalance"
                          defaultValue={data.strClosingBalance}
                          autoComplete="off"
                          disabled
                          className="block w-full px-3 py-1  text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    </div>
                  </div>
                ))}
              </div>
            </div>
          </form>
        </div>
      </div>
      <Transition appear show={isOpen} as={Fragment}>
        <Dialog as="div" className="relative z-10" onClose={() => {}}>
          <Transition.Child
            as={Fragment}
            enter="ease-out duration-300"
            enterFrom="opacity-0"
            enterTo="opacity-100"
            leave="ease-in duration-200"
            leaveFrom="opacity-100"
            leaveTo="opacity-0"
          >
            <div className="fixed inset-0 bg-black bg-opacity-25" />
          </Transition.Child>
          <div className="fixed inset-0 overflow-y-auto">
            <div className="flex min-h-full items-center justify-center p-4 text-center">
              <Transition.Child
                as={Fragment}
                enter="ease-out duration-300"
                enterFrom="opacity-0 scale-95"
                enterTo="opacity-100 scale-100"
                leave="ease-in duration-200"
                leaveFrom="opacity-100 scale-100"
                leaveTo="opacity-0 scale-95"
              >
                <Dialog.Panel className="w-full max-w-md transform overflow-hidden rounded-2xl bg-white p-6 text-left align-middle shadow-xl transition-all border-solid border-2 border-indigo-400">
                  <Dialog.Title
                    as="h3"
                    className="text-lg font-medium leading-6 text-gray-900 text-center py-1"
                  >
                    Previous Tier
                  </Dialog.Title>
                  <div class="grid grid-cols-2 grid-rows-2 gap-1">
                    {ttierDetails.map((tier, index) => (
                      <>
                        {/* <div key={index}> */}
                        <div class="border p-1 text-xs"> Previous Tier :</div>
                        <div class="border p-1 text-xs text-blue-600">
                          {tier.tier_type}
                        </div>
                        <div class="border p-1 text-xs"> Enabled Date :</div>
                        <div class="border p-1 text-xs text-blue-600">
                          {tier.created_date}
                        </div>
                        <div class="border p-1 text-xs">
                          Assigned Daily limit :
                        </div>
                        <div class="border p-1 text-blue-600  text-xs">
                          {tier.AssignedDailyLimit}
                        </div>
                        <div class="border p-1 text-xs">
                          Assigned Cumulative Balance :
                        </div>
                        <div class="border p-1 text-xs text-blue-600">
                          {tier.AssignedCumulativeBalance}
                          <div />
                        </div>
                        {/* </div> */}
                      </>
                    ))}
                  </div>

                  <div className=" px-4 sm:px-4 sm:flex sm:flex-row-reverse py-2">
                    <button
                      type="button"
                      className="mt-1 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-1.5 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-xs"
                      onClick={closeModal}
                    >
                      Close
                    </button>
                  </div>
                </Dialog.Panel>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>
      {showAlert && (
        <CustomAlert
          title={alertTitle}
          message={alertMessage}
          type={alertType}
          onClose={handleCloseAlert}
        />
      )}
    </AppLayout>
    // <AppLayout>
    //   <div className="max-w-full mx-auto h-full">
    //     <div className="w-full shadow-md mt-2  ">
    //       <div className="px-4 sm:px-1 bg-blue-200 ">
    //         <div className=" flex  items-center justify-between">
    //           <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal px-7 ">
    //             View Account
    //           </p>
    //           {/* </p> */}
    //           {isLoadig && (
    //             <div className="flex items-center justify-center my-10">
    //               <ReactLoading
    //                 type="balls"
    //                 color="#0143E2"
    //                 height={"10%"}
    //                 width={"8%"}
    //               />
    //             </div>
    //           )}

    //           <div className="flex justify-end rounded-md border border-transparent px-1  text-sm font-medium text-white ">
    //             {/* <div class=" relative mx-auto text-gray-600">
    //               <span
    //                 type="submit"
    //                 className="absolute left-0 top-0 mt-1 px-1 "
    //               >
    //                 <svg
    //                   xmlns="http://www.w3.org/2000/svg"
    //                   fill="none"
    //                   viewBox="0 0 24 24"
    //                   strokeWidth={1.5}
    //                   stroke="currentColor"
    //                   className="w-62h-2"
    //                 >
    //                   <path
    //                     strokeLinecap="round"
    //                     strokeLinejoin="round"
    //                     d="M21 21l-5.197-5.197m0 0A7.5 7.5 0 105.196 5.196a7.5 7.5 0 0010.607 10.607z"
    //                   />
    //                 </svg>
    //               </span>
    //               <input
    //                 title="Search Data"
    //                 type="search"
    //                 id="search"
    //                 value={searchQuery}
    //                 onChange={(e) => setSearchQuery(e.target.value)}
    //                 className="block w-full pl-8 pr-1 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
    //                 placeholder="Search.."
    //                 autoComplete="off"
    //                 style={
    //                   {
    //                     // backgroundColor: checkpoint === 1 ? "white" : "lightgray",
    //                   }
    //                 }
    //                 // disabled={checkpoint !== 1}
    //               />
    //             </div> */}
    //             <button className="inline-flex sm:ml-3 mt-1 sm:mt-0 items-start justify-start px-2 focus:outline-none rounded text-xs font-medium">
    //               <Switch
    //                 checked={checked}
    //                 onChange={(event) => setChecked(event.target.checked)}
    //                 inputProps={{ "aria-label": "Switch A" }}
    //                 slotProps={{
    //                   track: {
    //                     children: (
    //                       <React.Fragment>
    //                         <Typography
    //                           component="span"
    //                           level="inherit"
    //                           sx={{ ml: "10px" }}
    //                         >
    //                           On
    //                         </Typography>
    //                         <Typography
    //                           component="span"
    //                           level="inherit"
    //                           sx={{ mr: "8px" }}
    //                         >
    //                           Off
    //                         </Typography>
    //                       </React.Fragment>
    //                     ),
    //                   },
    //                 }}
    //                 sx={{
    //                   "--Switch-thumbSize": "27px",
    //                   "--Switch-trackWidth": "64px",
    //                   "--Switch-trackHeight": "31px",
    //                 }}
    //               />
    //             </button>
    //           </div>
    //         </div>
    //       </div>
    //     </div>

    //     {checked && (
    //       <div className=" md:col-span-2 lg:col-span-1">
    //         <form className="">
    //           <div className="overflow-hidden shadow sm:rounded-md ">
    //             <div className=" px-4  sm:p-1 bg-white ">
    //               <div className="grid gap-2 lg:grid-cols-4 px-5">
    //                 <div>
    //                   <label
    //                     htmlFor="number"
    //                     className="block text-xs font-semibold text-gray-700 dark:text-white"
    //                   >
    //                     Account Number{""}
    //                     <span className="text-red-600 px-2">*</span>
    //                   </label>

    //                   <input
    //                     type="text"
    //                     id="text"
    //                     autoComplete="off"
    //                     value={accountno}
    //                     // onChange={(e) => setAccountno(e.target.value)}

    //                     onChange={(e) => {
    //                       const value = e.target.value;

    //                       setAccountno(value);

    //                       const regex = /^[0-9]*$/;
    //                       if (!regex.test(value)) {
    //                         setErrorMessage(
    //                           " Only allow numeric digits"

    //                           // "Please enter only numeric values"
    //                         );
    //                       } else {
    //                         setErrorMessage("");
    //                       }

    //                       setError("");
    //                     }}
    //                     onBlur={() => {
    //                       if (accountno.length === 0) {
    //                         setError("Please enter Account Number!");

    //                         setErrorMessage("");
    //                       }
    //                     }}
    //                     className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
    //                     placeholder="Enter Account Number"
    //                   />
    //                   {errorMessage ? (
    //                     <p className="text-red-500 text-xs font-medium">
    //                       {errorMessage}
    //                     </p>
    //                   ) : error && accountno.length <= 0 ? (
    //                     <p className="text-red-500 text-xs font-medium">
    //                       Please Enter Account Number!
    //                     </p>
    //                   ) : null}
    //                 </div>

    //                 {alldata.map((t) => (
    //                   <div>
    //                     <label
    //                       htmlFor="GL Account Description"
    //                       className="block text-xs font-semibold text-gray-700 dark:text-white"
    //                     >
    //                       Account Holder Name{""}
    //                       <span className="text-red-600 px-2">*</span>
    //                     </label>

    //                     <div>
    //                       <input
    //                         type="text"
    //                         id="account number "
    //                         value={t.strAccountHolderName}
    //                         onClick={Holdername}
    //                         autoComplete="off"
    //                         placeholder="Account Holder Name"
    //                         className="block w-full px-3 py-1 text-xs font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0 "
    //                       />
    //                     </div>
    //                   </div>
    //                 ))}

    //                 <div className="">
    //                   <button
    //                     title="Click Search Button"
    //                     type="button"
    //                     onClick={handleSubmit}
    //                     data-modal-toggle="defaultModal"
    //                     className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800   focus:ring-offset-2 text-white font-md py-2 px-5 border border-blue-700 rounded  shadow-lg inner"
    //                   >
    //                     <MagnifyingGlassIcon className="h-3 w-2" />
    //                   </button>

    //                   <button
    //                     title="Clear Data"
    //                     type="button"
    //                     onClick={handleClick}
    //                     className="inline-flex justify-center bg-rose-500 hover:bg-rose-700 focus:ring-2 focus:ring-rose-800 focus:ring-offset-2 py-2 px-5 mx-2 my-3 font-md  text-white  border  shadow-lg inner border-rose-700 rounded"
    //                   >
    //                     <XMarkIcon className="h-3 w-2" />
    //                   </button>
    //                 </div>
    //               </div>
    //             </div>
    //           </div>
    //         </form>
    //       </div>
    //     )}
    //     <AutoPagintation
    //       addPageperData={setItemPage}
    //       addCurrentPage={setTcount}
    //       pagePerData={itemPage}
    //       currentPage={tcount}
    //       tcount={list[0]?.strTotalCount}
    //       reCallApi={handleSubmit}
    //     />
    //     {/* table */}
    //     <div className="bg-white overflow-x-auto relative shadow-md ">
    //       <div className="table-wrp block max-h-[27rem] max-w-[60rem] ">
    //         <table className="w-full text-xs text-left text-black dark:text-blue-100">
    //           <thead className="text-xs border-b sticky top-0 text-gray-400 uppercase bg-gray-100 dark:text-white">
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCustId")}
    //             >
    //               {""}
    //               Account Creation Date
    //               {renderSortArrow("strCustId")}
    //             </th>

    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCustId")}
    //             >
    //               {""}
    //               Cust Id
    //               {renderSortArrow("strCustId")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strActiveTier")}
    //             >
    //               Active Tier
    //               {renderSortArrow("strActiveTier")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("dailyAssignCummulativelimit")}
    //               // onClick={() => handleSort("strTranType")}
    //             >
    //               Daily Assigned Cumulative Limit
    //               {renderSortArrow("dailyAssignCummulativelimit")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("availabledailyCummulativelimit")}
    //             >
    //               Available Daily Cumulative Limit{" "}
    //               {renderSortArrow("availabledailyCummulativelimit")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("assignCummulativeBalance")}
    //             >
    //               Assigned Cumulative Balance{" "}
    //               {renderSortArrow("assignCummulativeBalance")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strAccountType")}
    //             >
    //               Account Type {renderSortArrow("strAccountType")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strAccountNo")}
    //             >
    //               Account No {renderSortArrow("strAccountNo")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strClosingBalance")}
    //             >
    //               Closing Balance {renderSortArrow("strClosingBalance")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strAccountHolderName")}
    //             >
    //               Account Holder Name {renderSortArrow("strAccountHolderName")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strMobileNo")}
    //             >
    //               Mobile No
    //               {renderSortArrow("strMobileNo")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("birthDate")}
    //             >
    //               Date of Birth{renderSortArrow("birthDate")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strGender")}
    //             >
    //               Gender{renderSortArrow("strGender")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strEmailID")}
    //             >
    //               Email ID{renderSortArrow("strEmailID")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCountry")}
    //             >
    //               Country {renderSortArrow("strCountry")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strState")}
    //             >
    //               State {renderSortArrow("strState")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCity")}
    //             >
    //               City {renderSortArrow("strCity")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("address")}
    //             >
    //               Address {renderSortArrow("address")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCid")}
    //             >
    //               CID {renderSortArrow("strCid")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strCid")}
    //             >
    //               BID{renderSortArrow("strCid")}
    //             </th>
    //             <th
    //               scope="col"
    //               className="py-2.5 px-1 whitespace-nowrap"
    //               onClick={() => handleSort("strTier1Status")}
    //             >
    //               Status{renderSortArrow("strTier1Status")}
    //             </th>
    //           </thead>

    //           <tbody>
    //             {sortedData.length > 0 ? (
    //               <>
    //                 {sortedData

    //                   .filter(
    //                     (data) =>
    //                       data.strCustId

    //                         .toLowerCase()

    //                         .includes(searchQuery.toLowerCase()) ||
    //                       data.strMobileNo

    //                         .toLowerCase()

    //                         .includes(searchQuery.toLowerCase()) ||
    //                       data.dailyAssignCummulativelimit

    //                         .toLowerCase()

    //                         .includes(searchQuery.toLowerCase()) ||
    //                       data.availabledailyCummulativelimit

    //                         .toLowerCase()

    //                         .includes(searchQuery.toLowerCase())
    //                   )

    //                   .map((data) => (
    //                     <tr
    //                       key={uuidv4()}
    //                       className="border-b dark:border-neutral-500"
    //                     >
    //                       <td className="whitespace-nowrap px-1 py-2.5">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strAccountCreationDate || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="whitespace-nowrap px-1 py-2.5">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strCustId || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="whitespace-nowrap px-1 py-2.5">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strActiveTier || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap text-end">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.dailyAssignCummulativelimit || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 text-end whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.availabledailyCummulativelimit || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 text-end whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.assignCummulativeBalance || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strAccountType || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strAccountNo || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap text-end">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strClosingBalance || "-"}
    //                         </span>
    //                       </td>

    //                       <td className="px-1 py-2.5 whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strAccountHolderName || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="whitespace-nowrap px-1 py-2.5">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strMobileNo || "-"}
    //                         </span>
    //                       </td>

    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.birthDate || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strGender || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5 whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strEmailID || "-"}
    //                         </span>
    //                       </td>

    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strCountry || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strState || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strCity || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.address || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strCid || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strBid || "-"}
    //                         </span>
    //                       </td>
    //                       <td className="px-1 py-2.5  whitespace-nowrap text-center">
    //                         <span className="text-xs font-medium text-gray-900">
    //                           {data.strTier1Status || "-"}
    //                         </span>
    //                       </td>
    //                     </tr>
    //                   ))}
    //               </>
    //             ) : (
    //               <tr>
    //                 <td colSpan="6" className="px-1 py-1.5 text-center">
    //                   <span className="text-xs font-normal text-gray-500">
    //                     No data available.
    //                   </span>
    //                 </td>
    //               </tr>
    //             )}
    //           </tbody>
    //         </table>
    //       </div>
    //     </div>
    //   </div>

    //   {showAlert && (
    //     <CustomAlert
    //       title={alertTitle}
    //       message={alertMessage}
    //       type={alertType}
    //       onClose={handleCloseAlert}
    //     />
    //   )}
    // </AppLayout>
  );
}
