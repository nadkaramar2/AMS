import React, { useState, useEffect, Fragment } from "react";
import AppLayout from "../../layout/AppLayout";
import { Dialog, Transition } from "@headlessui/react";
import CustomAlert from "../../layout/CustomAlert";
import swal from "sweetalert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function CreateAccountType() {
  let participantID = sessionStorage.getItem("Participantid");
  const userId = sessionStorage.getItem("userName");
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
  const [typedata, setTypedata] = useState([]);
  let ntype = typedata.strNubanType;
  const [strAccountType, setstrAccountType] = useState("");
  const [strDescription, setstrDescription] = useState("");
  const [categoryList, setCategoryList] = useState("");
  const [alldatamap, setalldatamap] = useState([]);
  const [alldata1, setalldata1] = useState([]);
  const [alldata2, setalldata2] = useState([]);
  const [alldata, setalldata] = useState([]);
  const [taxType, settaxType] = useState("");
  const [strGLAccountType, setstrGLAccountType] = useState("");
  const [dormancyPeriodsInDays, setStrDormancyPeriodsInDays] = useState("");
  const [strStatus, setstrStatus] = useState("");
  const [strIsAllowWallet, setstrIsAllowWallet] = useState("");
  const [strIsAutomated, setstrIsAutomated] = useState("");
  const [strAccountTypeCode, setstrAccountTypeCode] = useState("");
  const [strDailyCumulativeTxnLimit1, setstrDailyCumulativeTxnLimit1] =
    useState("");
  const [strCumulativeBalanceLimit1, setstrCumulativeBalanceLimit1] =
    useState("");
  const [strDailyCumulativeTxnLimit2, setstrDailyCumulativeTxnLimit2] =
    useState("");
  const [strCumulativeBalanceLimit2, setstrCumulativeBalanceLimit2] =
    useState("");
  const [strDailyCumulativeTxnLimit3, setstrDailyCumulativeTxnLimit3] =
    useState("");
  const [strCumulativeBalanceLimit3, setstrCumulativeBalanceLimit3] =
    useState("");
  const [strTaxType, setstrTaxType] = useState("");
  const [strIGST, setstrIGST] = useState("");
  const [strVAT, setstrVAT] = useState("");
  const [strCGST, setstrCGST] = useState("");
  const [strSGST, setstrSGST] = useState("");
  const [catType, setCatType] = useState("");
  const [strAllowLoadCash, setstrAllowLoadCash] = useState("");
  const [strIsWithdrawAllowAtAgent, setstrIsWithdrawAllowAtAgent] =
    useState("");
  const [strIsDepositAllowAtAgent, setstrIsDepositAllowAtAgent] = useState("");
  const [strIsRevolvingCredit, setstrIsRevolvingCredit] = useState("");
  const [strIsCreditType, setstrIsCreditType] = useState("N");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [errorMessage1, setErrorMessage1] = useState("");
  const [errorMessage2, setErrorMessage2] = useState("");
  const [errorMessage3, setErrorMessage3] = useState("");
  const [errorMessage4, setErrorMessage4] = useState("");
  const [errorMessage5, setErrorMessage5] = useState("");
  const [errorMessage6, setErrorMessage6] = useState("");
  const [errorMessage7, setErrorMessage7] = useState("");
  const [errorMessage8, setErrorMessage8] = useState("");
  const [isPointAccount, setisPointAccount] = useState("");
  const [nType, setNType] = useState("");
  const [nType1, setNType1] = useState("");
  const NubanTypeHandler = (e) => {
    const nTypeData = e.target.value;
    if (nTypeData === "Y") {
      setNType(ntype);
      setNType1("Y");
    } else {
      setNType1("N");
      setNType("");
    }
  };
  const showComponentSGST = strTaxType === "SGST & CGST";
  const showComponentIGST = strTaxType === "IGST";
  const showComponentVAT = strTaxType === "VAT";
  // Account Type Category
  useEffect(() => {
    categoryListModelsList();
  }, []);
  const categoryListModelsList = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.categoryTypedata,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldatamap(response.data.category);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // Trasaction Type Configuration
  useEffect(() => {
    categoryListModelsListByTaxConfig();
  }, [taxType]);

  const categoryListModelsListByTaxConfig = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getTaxtypeConfig,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldata1(response.data.categoryListModelsListByTaxConfig);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // GL Account Creation List
  useEffect(() => {
    gLAccountCreationlist();
  }, []);

  const gLAccountCreationlist = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccTypeAccNumbr,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setalldata2(response.data.gLAccountCreationlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // NUBAN Type
  useEffect(() => {
    nubantype();
  }, []);

  const nubantype = async () => {
    try {
      const plainRequest = {
        strNubanType: "-",
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getNubanCode,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setTypedata(response.data.nubanCodeConfigObject);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  // SUBMIT
  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      strAccountType === " " ||
      strAccountType.length === 0 ||
      strDescription === " " ||
      strAccountTypeCode === " " ||
      strGLAccountType === " "
    ) {
      setError(true);
    } else if (
      categoryList !== "T" &&
      (strDailyCumulativeTxnLimit1 === "" ||
        strDailyCumulativeTxnLimit2 === "" ||
        strDailyCumulativeTxnLimit2 === "" ||
        strDailyCumulativeTxnLimit3 === "" ||
        strCumulativeBalanceLimit1 === "" ||
        strCumulativeBalanceLimit2 === "" ||
        strCumulativeBalanceLimit2 === "" ||
        strCumulativeBalanceLimit3 === "")
    ) {
      swal("Limit Column Can't be empty");
    } else if (
      categoryList !== "T" &&
      (parseInt(strDailyCumulativeTxnLimit1) >
        parseInt(strDailyCumulativeTxnLimit2) ||
        parseInt(strDailyCumulativeTxnLimit2) >
          parseInt(strDailyCumulativeTxnLimit3) ||
        parseInt(strCumulativeBalanceLimit1) >
          parseInt(strCumulativeBalanceLimit2) ||
        parseInt(strCumulativeBalanceLimit2) >
          parseInt(strCumulativeBalanceLimit3))
    ) {
      swal("Please field Valid Tier Limit");
    } else {
      try {
        const plainRequest = {
          strParticipantId: participantID,
          isPointAccount,
          strAccountType: strAccountType,
          strDescription,
          strNubanType: nType,
          strIsNubanconfigure: nType1,
          strAccNumStartDigit: strAccountTypeCode,
          strAccountTypeCode: strAccountTypeCode,
          strIsAutomated: strIsAutomated,
          strDormancyPeriodsInDays: dormancyPeriodsInDays,
          strStatus,
          strIsAllowWallet: strIsAllowWallet,
          strCategoryType: categoryList,
          strGLAccountType: strGLAccountType,
          strAllowLoadCash: strAllowLoadCash,
          strIsRevolvingCredit: strIsRevolvingCredit,
          strIsWithdrawAllowAtAgent: strIsWithdrawAllowAtAgent,
          strIsDepositAllowAtAgent: strIsDepositAllowAtAgent,
          strSingleTxnLimit: "",
          strDailyTxnLimit: "",
          strMonthlyTxnLimit: "",
          strYearlyTxnLimit: "",
          strDailyCumulativeTxnLimit1,
          strCumulativeBalanceLimit1,
          strCumulativeBalanceLimit2,
          strDailyCumulativeTxnLimit2,
          strCumulativeBalanceLimit3,
          strDailyCumulativeTxnLimit3,
          strTaxType,
          strIGST: strIGST + "%",
          strVAT: strVAT + "%",
          strCGST: strCGST + "%",
          strSGST: strSGST + "%",
          strIsCreditType: strIsCreditType,
          strAccountTypeCategory: catType,
          // strIsMultiCurrencySupport,
          strCreatedBy: userId,
        };
        const response1 = await apiUtils.getPost(
          ApiPathName.saveAccountTypeInformation,
          plainRequest
        );
        if (response1.data.code === "S0000") {
          setalldata(response1.data.message);
          handleShowSuccess(response1.data.message);
          setError("");
          handleClick();
        } else {
          handleShowError(response1.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.messageor);
      }
    }
  };

  // clear input
  const handleClick = () => {
    setstrAccountType("");
    setstrDescription("");
    setstrStatus("");
    setstrIsAllowWallet("");
    setstrIsAutomated("");
    setstrAccountTypeCode("");
    setstrDailyCumulativeTxnLimit1("");
    setstrCumulativeBalanceLimit1("");
    setstrDailyCumulativeTxnLimit2("");
    setstrCumulativeBalanceLimit2("");
    setstrCumulativeBalanceLimit3("");
    setstrDailyCumulativeTxnLimit3("");
    strGLAccountType("");
    settaxType("");
    setCategoryList("");
    setstrIsCreditType("");
  };

  const [multiCurrencyData, setMultiCurrencyData] = useState([]);
  // console.log(multiCurrencyData);

  // multi currency
  // const multiCurrency = async () => {
  //   try {
  //     const response = await amsApi.post(
  //       `currency-master/getCurrencyList`,
  //       {},
  //       {
  //         headers: {
  //           "Content-Type": "application/json",
  //         },
  //       }
  //     );
  //     if (response.data.code === "S0000") {
  //       setMultiCurrencyData(response.data.currencyMasterList);
  //     } else {
  //       showError(response.data.message);
  //     }
  //   } catch (error) {
  //     showError(error.response.data.message);
  //   }
  // };

  // Open Model Function
  let [isOpen, setIsOpen] = useState(false);
  function closeModal() {
    setIsOpen(false);
  }
  function openModal() {
    closeModal();
    setIsOpen(true);
  }

  // const MultiCurrencyHandler = (e) => {
  //   const optionData = e.target.value;
  //   setstrIsMultiCurrencySupport(optionData);
  //   if (optionData === "Y") {
  //     multiCurrency();
  //     openModal();
  //   }
  // };

  const [selectedRows, setSelectedRows] = useState([]);
  const [selectedCurrencyData, setSelectedCurrencyData] = useState({});
  const [priority, setPriority] = useState("");
  // console.log("hhh" + selectedCurrencyData);

  // ... Rest of your component code ...

  const handleCheckboxChange = (e, rowId) => {
    const isChecked = e.target.checked;

    if (isChecked) {
      setSelectedRows([...selectedRows, rowId]);
      setSelectedCurrencyData({
        ...selectedCurrencyData,
        [rowId]: priority,
      });
    } else {
      setSelectedRows(selectedRows.filter((id) => id !== rowId));
      const updatedCurrencyData = { ...selectedCurrencyData };
      delete updatedCurrencyData[rowId];
      setSelectedCurrencyData(updatedCurrencyData);
    }
  };

  // Convert selectedCurrencyData object into an array of objects
  const dataArray = Object.entries(selectedCurrencyData).map(
    ([currencyCode, priority]) => ({
      currencyCode,
      priority,
    })
  );

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full ">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Create Account Type
              </p>
            </div>
          </div>
        </div>
        <div className="md:col-span-2 lg:col-span-1 bg-white sm:rounded-md overflow-auto max-h-[38rem]">
          <div className="overflow-hidden shadow sm:rounded-md">
            <div className=" px-2 py-1 sm:p-2 bg-white  ">
              <div
                className={`${
                  nType1 === "Y"
                    ? "grid gap-6 mb-2 md:grid-cols-4  px-8"
                    : "grid gap-6 mb-2 md:grid-cols-3  px-8"
                }`}
              >
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Account Type<span className="text-red-600 px-2">*</span>
                  </label>
                  <input
                    type="text"
                    id="strAccountType"
                    name="strAccountType"
                    value={strAccountType}
                    onChange={(e) =>
                      setstrAccountType(e.target.value.toUpperCase())
                    }
                    placeholder="Enter Account Type"
                    autoComplete="off"
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  />
                  {error && strAccountType.length <= 0 ? (
                    <p className="text-red-500   text-xs font-medium">
                      Please Enter Account Type!
                    </p>
                  ) : (
                    ""
                  )}
                </div>
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Description<span className="text-red-600 px-2">*</span>
                  </label>
                  <input
                    type="text"
                    id="strDescription"
                    name="strDescription"
                    value={strDescription}
                    onChange={(e) => setstrDescription(e.target.value)}
                    autoComplete="off"
                    placeholder="Enter Description"
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  />
                  {error && strDescription.length <= 0 ? (
                    <p className="text-red-500   text-xs font-medium">
                      Please Enter Description!
                    </p>
                  ) : (
                    ""
                  )}
                </div>
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Is Nuban Account
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    id="nType1"
                    name="nType1"
                    value={nType1}
                    placeholder="Enter Account Generation Automate"
                    onChange={NubanTypeHandler}
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value=""> Select</option>
                    <option value="Y"> Yes </option>
                    <option value="N"> No </option>
                  </select>
                </div>
                {nType1 === "Y" && (
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Nuban Type<span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      defaultValue={ntype}
                      disabled
                      autoComplete="off"
                      placeholder="Enter Nuban Type"
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    />
                  </div>
                )}
              </div>
              <div className="grid gap-6 mb-2 md:grid-cols-3  px-8">
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Account Type Prefix Code
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <input
                    type="text"
                    id="strAccountTypeCode"
                    name="strAccountTypeCode"
                    maxLength={2}
                    minLength={2}
                    value={strAccountTypeCode}
                    // onChange={(e) => setstrAccountTypeCode(e.target.value)}
                    onChange={(e) => {
                      const value = e.target.value;
                      setstrAccountTypeCode(value);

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
                      if (strAccountTypeCode.length === 0) {
                        setError("Please Enter Account Type Prefix Code!");
                        setErrorMessage("");
                      }
                    }}
                    autoComplete="off"
                    placeholder="Enter Account Type Prefix Code"
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  />
                  {errorMessage ? (
                    <p className="text-red-500 text-xs font-medium">
                      {errorMessage}
                    </p>
                  ) : error && strAccountTypeCode.length <= 0 ? (
                    <p className="text-red-500 text-xs font-medium">
                      Please Enter Account Type Prefix Code!
                    </p>
                  ) : null}
                </div>
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Account Generation Automate
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    id="strIsAutomated"
                    name="strIsAutomated"
                    value={strIsAutomated}
                    placeholder="Enter Account Generation Automate"
                    onChange={(e) => setstrIsAutomated(e.target.value)}
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value=""> Select</option>
                    <option value="Y"> Yes </option>
                    <option value="N"> No </option>
                  </select>
                  {error && strIsAutomated.length <= 0 ? (
                    <p className="text-red-500   text-xs font-medium">
                      Please Select Account Generation Automate
                    </p>
                  ) : (
                    ""
                  )}
                </div>
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Dormant Period In Days
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <input
                    type="text"
                    id="strDormancyPeriodsInDays"
                    name="strDormancyPeriodsInDays"
                    value={dormancyPeriodsInDays}
                    // onChange={(e) =>
                    //   setStrDormancyPeriodsInDays(e.target.value)
                    // }
                    onChange={(e) => {
                      const value = e.target.value;
                      setStrDormancyPeriodsInDays(value);

                      const regex = /^[0-9]*$/;
                      if (!regex.test(value)) {
                        setErrorMessage1(
                          " Only allow numeric digits"
                          // "Please enter only numeric values"
                        );
                      } else {
                        setErrorMessage1("");
                      }
                      setError("");
                    }}
                    onBlur={() => {
                      if (dormancyPeriodsInDays.length === 0) {
                        setError(" Please Enter Dormant Period!");
                        setErrorMessage1("");
                      }
                    }}
                    autoComplete="off"
                    placeholder="Enter Dormant Period In Days"
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  />
                  {errorMessage1 ? (
                    <p className="text-red-500 text-xs font-medium">
                      {errorMessage1}
                    </p>
                  ) : error && dormancyPeriodsInDays.length <= 0 ? (
                    <p className="text-red-500 text-xs font-medium">
                      Please Enter Dormant Period!
                    </p>
                  ) : null}
                </div>
              </div>
              <div className="grid gap-6 mb-6 md:grid-cols-3  px-8">
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Account Status
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    id="strStatus"
                    name="strStatus"
                    value={strStatus}
                    onChange={(e) => setstrStatus(e.target.value)}
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value=""> Select</option>
                    <option value="Active">Active </option>
                    <option value="InActive">InActive </option>
                  </select>
                </div>
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Allow Multi-Wallet{" "}
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    id="strIsAllowWallet"
                    name="strIsAllowWallet"
                    value={strIsAllowWallet}
                    onChange={(e) => setstrIsAllowWallet(e.target.value)}
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value=""> Select </option>
                    <option value="Y">Yes</option>
                    <option value="N">No</option>
                  </select>
                </div>
                {/* <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Multi-Currency{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      id="strIsMultiCurrencySupport"
                      name="strIsMultiCurrencySupport"
                      value={strIsMultiCurrencySupport}
                      onChange={MultiCurrencyHandler}
                      className="block w-full px-3 py-1 text-base font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value=""> Select </option>
                      <option value="Y">Yes</option>
                      <option value="N">No</option>
                    </select>
                  </div> */}
                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Category List
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    name="categoryList"
                    id="categoryList"
                    value={categoryList}
                    onChange={(e) => {
                      for (let i = 0; i < alldatamap.length; i++) {
                        if (alldatamap[i].strType === e.target.value) {
                          setCatType(alldatamap[i].strCategoryType);
                          setstrIsCreditType(
                            alldatamap[i].strCategoryType === "C" ? "Y" : "N"
                          );
                        }
                      }
                      setCategoryList(e.target.value);
                    }}
                    placeholder="Enter Category List"
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value="">Select</option>
                    {alldatamap.map((data) => (
                      <option
                        className="capatlize text-sm"
                        value={data.strType}
                      >
                        {data.strType || "-"} - {data.strDescription || "-"}
                      </option>
                    ))}
                  </select>
                  {error && categoryList.length <= 0 ? (
                    <p className="text-red-500   text-xs font-medium">
                      Please Select Category Type!
                    </p>
                  ) : (
                    ""
                  )}
                </div>

                <div>
                  <label
                    htmlFor="text"
                    className="block text-xs font-semibold text-gray-700"
                  >
                    Is Point Account{" "}
                    <span className="text-red-600 px-2">*</span>
                  </label>
                  <select
                    name="isPointAccount"
                    id="isPointAccount"
                    value={isPointAccount}
                    onChange={(e) => setisPointAccount(e.target.value)}
                    className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                  >
                    <option value=""> Select </option>
                    <option value="Y">Yes</option>
                    <option value="N">No</option>
                  </select>
                </div>
                {isPointAccount === "N" && (
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      GL Account Type{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="strGLAccountType"
                      id="strGLAccountType"
                      value={strGLAccountType}
                      onChange={(e) => setstrGLAccountType(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      {alldata2.map((data) => (
                        <option className="capatlize text-sm">
                          {data.strGLAccountType}-{data.strGLAccountNumber}
                        </option>
                      ))}
                    </select>
                    {error && strGLAccountType.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Select GL Account Type!
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                )}
              </div>
              {categoryList !== "C" &&
                categoryList !== "T" &&
                categoryList !== "" && (
                  <div className="grid gap-6 mb-6 md:grid-cols-3  px-8">
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Allow Load Balance Count In a Month
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <input
                        type="number"
                        id="strAllowLoadCash"
                        name="strAllowLoadCash"
                        value={strAllowLoadCash}
                        // onChange={(e) => setstrAllowLoadCash(e.target.value)}
                        onChange={(e) => {
                          const value = e.target.value;
                          setstrAllowLoadCash(value);

                          const regex = /^[0-9]*$/;
                          if (!regex.test(value)) {
                            setErrorMessage2(
                              " Only allow numeric digits"
                              // "Please enter only numeric values"
                            );
                          } else {
                            setErrorMessage2("");
                          }
                          // setError("");
                        }}
                        autoComplete="off"
                        placeholder="Enter Allow Load Balance In a Month"
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      />
                      {errorMessage2 ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage2}
                        </p>
                      ) : null}
                    </div>

                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Withdraw Allow At Agent{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        id="strIsWithdrawAllowAtAgent"
                        name="strIsWithdrawAllowAtAgent"
                        value={strIsWithdrawAllowAtAgent}
                        onChange={(e) =>
                          setstrIsWithdrawAllowAtAgent(e.target.value)
                        }
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="N">NO</option>
                        <option value="Y">YES</option>
                      </select>
                    </div>

                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Deposit Allow At agent{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        id="strIsDepositAllowAtAgent"
                        name="strIsDepositAllowAtAgent"
                        value={strIsDepositAllowAtAgent}
                        onChange={(e) =>
                          setstrIsDepositAllowAtAgent(e.target.value)
                        }
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        <option value="N">NO</option>
                        <option value="Y">YES</option>
                      </select>
                    </div>
                  </div>
                )}
              {categoryList === "C" && (
                <div className="grid gap-3 mb-1 md:grid-cols-3  px-8">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Ctedit Card Config{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      id="strIsRevolvingCredit"
                      name="strIsRevolvingCredit"
                      value={strIsRevolvingCredit}
                      onChange={(e) => setstrIsRevolvingCredit(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value=""> Select Credit Card Config </option>
                      <option value="Y">Revolving For Credit</option>
                      <option value="N">Block For MCC</option>
                    </select>
                  </div>
                </div>
              )}

              {/* {isPointAccount === "N" && ( */}
              {categoryList !== "T" && (
                <>
                  <div>
                    <div>
                      <h2 className="font-normal md:font-semibold px-8">
                        Tier1 Limit Details
                      </h2>
                    </div>
                    <div className="grid gap-3 mb-1 md:grid-cols-2  px-8">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Daily Cumulative Transaction Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strDailyCumulativeTxnLimit1"
                          name="strDailyCumulativeTxnLimit1"
                          value={strDailyCumulativeTxnLimit1}
                          // onChange={(e) =>
                          //   setstrDailyCumulativeTxnLimit1(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrDailyCumulativeTxnLimit1(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage3(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage3("");
                            }
                          }}
                          autoComplete="off"
                          placeholder="Enter Daily Cumulative Transaction Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage3 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage3}
                          </p>
                        ) : null}
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Cumulative Balance Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strCumulativeBalanceLimit1"
                          name="strCumulativeBalanceLimit1"
                          value={strCumulativeBalanceLimit1}
                          // onChange={(e) =>
                          //   setstrCumulativeBalanceLimit1(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrCumulativeBalanceLimit1(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage4(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage4("");
                            }
                            // setError("");
                          }}
                          autoComplete="off"
                          placeholder="Enter Cumulative Balance Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage4 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage4}
                          </p>
                        ) : null}
                      </div>
                    </div>
                    <div>
                      {" "}
                      <h2 className="font-normal md:font-semibold px-8 ">
                        Tier2 Limit Details
                      </h2>
                    </div>
                    <div className="grid gap-3 mb-1 md:grid-cols-2  px-8">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Daily Cumulative Transaction Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strDailyCumulativeTxnLimit2"
                          name="strDailyCumulativeTxnLimit2"
                          value={strDailyCumulativeTxnLimit2}
                          // onChange={(e) =>
                          //   setstrDailyCumulativeTxnLimit2(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrDailyCumulativeTxnLimit2(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage5(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage5("");
                            }
                            // setError("");
                          }}
                          autoComplete="off"
                          placeholder="Enter Daily Cumulative Transaction Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage5 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage5}
                          </p>
                        ) : null}
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Cumulative Balance Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strCumulativeBalanceLimit2"
                          name="strCumulativeBalanceLimit2"
                          value={strCumulativeBalanceLimit2}
                          // onChange={(e) =>
                          //   setstrCumulativeBalanceLimit2(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrCumulativeBalanceLimit2(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage6(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage6("");
                            }
                            // setError("");
                          }}
                          autoComplete="off"
                          placeholder="Enter Cumulative Balance Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage6 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage6}
                          </p>
                        ) : null}
                      </div>
                    </div>
                    <div>
                      {" "}
                      <h2 className="font-normal md:font-semibold px-8 py-1">
                        Tier3 Limit Details
                      </h2>
                    </div>
                    <div className="grid gap-3 mb-1 md:grid-cols-2  px-8">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Daily CumulativeTransaction Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strDailyCumulativeTxnLimit3"
                          name="strDailyCumulativeTxnLimit3"
                          value={strDailyCumulativeTxnLimit3}
                          // onChange={(e) =>
                          //   setstrDailyCumulativeTxnLimit3(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrDailyCumulativeTxnLimit3(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage7(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage7("");
                            }
                            // setError("");
                          }}
                          autoComplete="off"
                          placeholder="Enter Daily CumulativeTransaction Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage7 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage7}
                          </p>
                        ) : null}
                      </div>
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Cumulative Balance Limit{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strCumulativeBalanceLimit3"
                          name="strCumulativeBalanceLimit3"
                          value={strCumulativeBalanceLimit3}
                          // onChange={(e) =>
                          //   setstrCumulativeBalanceLimit3(e.target.value)
                          // }
                          onChange={(e) => {
                            const value = e.target.value;
                            setstrCumulativeBalanceLimit3(value);

                            const regex = /^[0-9]*$/;
                            if (!regex.test(value)) {
                              setErrorMessage8(
                                " Only allow numeric digits"
                                // "Please enter only numeric values"
                              );
                            } else {
                              setErrorMessage8("");
                            }
                            // setError("");
                          }}
                          autoComplete="off"
                          placeholder="Enter Cumulative Balance Limit"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                        {errorMessage8 ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage8}
                          </p>
                        ) : null}
                      </div>
                    </div>
                  </div>

                  <div>
                    {" "}
                    <h2 className="font-normal md:font-semibold px-8 py-1 ">
                      Tax Type
                    </h2>
                  </div>
                  <div className="grid gap-3 mb-1 md:grid-cols-2  px-8">
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Tax Type <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        name="strTaxType"
                        id="strTaxType"
                        value={strTaxType}
                        onChange={(e) => setstrTaxType(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        {alldata1.map((data) => (
                          <option
                            className="capatlize text-sm"
                            value={data.strTaxType}
                          >
                            {data.strTaxType}
                          </option>
                        ))}
                      </select>
                      {error && strTaxType.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select Tax Type!
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                    {showComponentIGST && (
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          IGST <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strIGST"
                          name="strIGST"
                          value={strIGST + "%"}
                          onChange={(e) => {
                            const inputValue = e.target.value.replace("%", "");
                            if (
                              inputValue === "" ||
                              (parseFloat(inputValue) >= 0 &&
                                parseFloat(inputValue) <= 100)
                            ) {
                              setstrIGST(inputValue);
                            }
                          }}
                          placeholder="Enter IGST"
                          // autoComplete="off"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    )}
                    {showComponentVAT && (
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          VAT <span className="text-red-600 px-2">*</span>
                        </label>
                        <input
                          type="text"
                          id="strVAT"
                          name="strVAT"
                          value={strVAT + "%"}
                          onChange={(e) => {
                            const inputValue = e.target.value.replace("%", "");
                            if (
                              inputValue === "" ||
                              (parseFloat(inputValue) >= 0 &&
                                parseFloat(inputValue) <= 100)
                            ) {
                              setstrVAT(inputValue);
                            }
                          }}
                          autoComplete="off"
                          placeholder="Enter VAT"
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        />
                      </div>
                    )}
                  </div>
                </>
              )}

              {/* showComponentSGST */}
              {showComponentSGST && (
                <div className="grid gap-6 mb-3 md:grid-cols-2  px-8">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      CGST <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="strCGST"
                      name="strCGST"
                      value={strCGST + "%"}
                      onChange={(e) => {
                        const inputValue = e.target.value.replace("%", "");
                        if (
                          inputValue === "" ||
                          (parseFloat(inputValue) >= 0 &&
                            parseFloat(inputValue) <= 50)
                        ) {
                          setstrCGST(inputValue);
                        }
                      }}
                      autoComplete="off"
                      placeholder="Enter CGST"
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    />
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      SGST <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="strSGST"
                      name="strSGST"
                      value={strCGST + "%"}
                      // onChange={(e) => {
                      //   const inputValue = e.target.value.replace("%", "");
                      //   if (
                      //     inputValue === "" ||
                      //     (parseFloat(inputValue) >= 0 &&
                      //       parseFloat(inputValue) <= 50)
                      //   ) {
                      //     setstrSGST(inputValue);
                      //   }
                      // }}
                      // autoComplete="off"
                      placeholder="Enter SGST"
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    />
                  </div>
                </div>
              )}
            </div>

            <div className="bg-gray-100 px-4 py-3 text-right sm:px-6 ">
              <button
                type="button"
                data-modal-toggle="defaultModal"
                onClick={handleSubmit}
                className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1.5 px-3  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
              >
                Submit
              </button>
              <button
                type="button"
                onClick={handleClick}
                className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1.5 px-3 mx-4 text-xs font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
              >
                Clear
              </button>
            </div>
          </div>
          {/* </form> */}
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
      {/* Delete model */}
      <Transition appear show={isOpen} as={Fragment}>
        <Dialog as="div" className="relative z-10" onClose={closeModal}>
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
                <Dialog.Panel className="w-full max-w-md transform overflow-hidden rounded-2xl bg-blue-200 p-6 text-left align-middle shadow-xl transition-all">
                  <Dialog.Title
                    as="h3"
                    className="text-lg font-medium leading-6 text-blue-900  "
                  >
                    Currency
                  </Dialog.Title>

                  {/* <div className="mt-2">
                    <p className="text-xs text-gray-500">
                      Please 1st select priority 1st and so on?
                    </p>
                  </div> */}
                  <div className="flex justify-center ">
                    <label
                      htmlFor="partiName"
                      className="block text-base font-medium"
                    >
                      <span className="text-red-600 px-2"></span>
                    </label>
                    <label
                      htmlFor="partiName"
                      className="block text-base font-medium"
                    >
                      Currency Code
                      <span className="text-red-600 px-4"></span>
                    </label>
                    <label
                      htmlFor="partiName"
                      className="block text-base font-medium px-6"
                    >
                      Priority
                    </label>
                  </div>

                  {multiCurrencyData.map(({ currencyCode }) => (
                    <>
                      <div className="flex justify-center">
                        <div className="appearance-none  relative block w-16 px-3 py-2 border border-gray-300 placeholder-gray-500 text-gray-900  focus:outline-none focus:ring-blue-500 focus:border-blue-500 focus:z-10 sm:text-xs">
                          <input
                            type="checkbox"
                            className="checkbox checkbox-info  checkbox-md  "
                            onChange={(e) =>
                              handleCheckboxChange(e, currencyCode)
                            }
                            checked={selectedRows.includes(currencyCode)}
                          />
                        </div>
                        <input
                          id="currencyCode"
                          name="currencyCode"
                          type="text"
                          disabled
                          defaultValue={currencyCode}
                          autoComplete="off"
                          className="appearance-none bg-gray-100  relative block w-28 px-3 py-2 border border-gray-300 placeholder-gray-500 text-gray-900  focus:outline-none focus:ring-blue-500 focus:border-blue-500 focus:z-10 sm:text-xs"
                          placeholder="currency Code"
                        />
                        <input
                          id="priority"
                          name="priority"
                          type="text"
                          value={selectedCurrencyData[currencyCode] || ""}
                          onChange={(e) => {
                            setSelectedCurrencyData({
                              ...selectedCurrencyData,
                              [currencyCode]: e.target.value,
                            });
                          }}
                          autoComplete="off"
                          className="appearance-none relative block w-40 px-3 py-2 border border-gray-300 placeholder-gray-500 text-gray-900  focus:outline-none focus:ring-blue-500 focus:border-blue-500 focus:z-10 sm:text-xs"
                          placeholder="Enter priority"
                        />
                      </div>
                    </>
                  ))}
                  <div className="mt-4 flex justify-end">
                    <button
                      type="button"
                      className="inline-flex justify-center rounded-md border border-transparent bg-white px-4 py-2 text-xs font-medium text-blue-900 hover:bg-blue-600  hover:text-white focus:outline-none focus-visible:ring-2 focus-visible:ring-blue-500 focus-visible:ring-offset-2"
                      onClick={closeModal}
                    >
                      Ok
                    </button>
                  </div>

                  {/* <Select
                      isMulti
                      defaultValue={selectedOption}
                      onChange={setSelectedOption}
                      options={updatedData}
                      getOptionLabel={(multiCurrencyData) =>
                        `${multiCurrencyData.currencyCode}`
                      }
                      getOptionValue={(multiCurrencyData) =>
                        multiCurrencyData.currencyCode
                      }
                    /> */}
                  {/* </div> */}
                </Dialog.Panel>
              </Transition.Child>
            </div>
          </div>
        </Dialog>
      </Transition>
    </AppLayout>
  );
}
