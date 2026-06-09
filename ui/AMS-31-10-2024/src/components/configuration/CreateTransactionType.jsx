import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function CreateTxntype() {
  const [typeid, setTxnid] = useState("");
  const [typekey, setTypekey] = useState("");
  const [typedescription, setTypeDescription] = useState("");
  const [processingcode, setProcessingcode] = useState("");
  const [strGLAccountType, setstrGLAccountType] = useState("");
  const [alldata2, setalldata2] = useState([]);
  const [allbankdata, setallbankdata] = useState([]);
  const [mscAllType, setmscAllType] = useState([]);
  const [convenienceTypedata, setconvenienceTypeData] = useState("");
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  const [errorMessage1, setErrorMessage1] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [isZeroAmountAllow, setisZeroAmountAllow] = useState("N");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [procesorApplicable, setProcesorApplicable] = useState("Y");
  const [
    stage3WalletDebitGlAccountNumber,
    setstage3WalletDebitGlAccountNumber,
  ] = useState("");
  const [stage2BankDebitGlAccountNumber, setstage2BankDebitGlAccountNumber] =
    useState("");
  const [
    stage2BankCredittGlAccountNumber,
    setstage2BankCredittGlAccountNumber,
  ] = useState("");
  const [
    stage2WalletDebitGlAccountNumber,
    setstage2WalletDebitGlAccountNumber,
  ] = useState();
  const [
    stage2WalletCreditGlAccountNumber,
    setstage2WalletCreditGlAccountNumber,
  ] = useState();
  const [isStage2Txn, setisStage2Txn] = useState("N");
  const [isStage3Txn, setisStage3Txn] = useState("N");
  const [isTxnBatchRequired, setisTxnBatchRequired] = useState("N");
  // const [isControlTransferIn, setisControlTransferIn] = useState("");
  const [isStage2ControlTransferIn, setisStage2ControlTransferIn] =
    useState("");
  const [isStage3ControlTransferIn, setisStage3ControlTransferIn] =
    useState("");
  const [stage3BankDebitGlAccountNumber, setstage3BankDebitGlAccountNumber] =
    useState("");
  const [stage3BankCreditGlAccountNumber, setstage3BankCreditGlAccountNumber] =
    useState("");
  const [
    stage3WalletCreditGlAccountNumber,
    setstage3WalletCreditGlAccountNumber,
  ] = useState("");
  const [isStage2TxnPostingAtBank, setisStage2TxnPostingAtBank] = useState("N");
  const [isStage3TxnPostingAtBank, setisStage3TxnPostingAtBank] = useState("N");
  const [isStage2TxnPostingAms, setisStage2TxnPostingAms] = useState("N");
  const [isStage3TxnPostingAms, setisStage3TxnPostingAms] = useState("N");
  const [isProcessBatchRequired, setisProcessBatchRequired] = useState("N");
  const [isMscApplicable, setisMscApplicable] = useState("N");
  const [mscData, setmscData] = useState(null);
  const [is_merchant_txn_allowed, setIs_merchant_txn_allowed] = useState("N");
  const [isHoldAmountApplicable, setIsHoldAmountApplicable] = useState("N");
  const [stage2DebitAccNo, setstage2DebitAccNo] = useState("");
  const [stage2CreditAccNo, setstage2CreditAccNo] = useState("");
  const [stage3DebitAccNo, setstage3DebitAccNo] = useState("");
  const [stage3CreditAccNo, setstage3CreditAccNo] = useState("");
  const [isStage2GlDebitAcc, setisStage2GlDebitAcc] = useState("");
  const [isStage2GlCreditAcc, setisStage2GlCreditAcc] = useState("");
  const [isStage3GlDebitAcc, setisStage3GlDebitAcc] = useState("");
  const [isStage3GlCreditAcc, setisStage3GlCreditAcc] = useState("");
  const [interestPercent, setinterestPercent] = useState("");
  const [stage2HoldRelease, setstage2HoldRelease] = useState("N");
  const [stage3HoldRelease, setstage3HoldRelease] = useState("N");
  const [interestPayableApplicable, setinterestPayableApplicable] =
    useState("N");
  const [stage2ProcessorFeesApplicable, setstage2ProcessorFeesApplicable] =
    useState("N");
  const [
    stage2InterestPayablePostingApplicable,
    setstage2InterestPayablePostingApplicable,
  ] = useState("N");
  const [stage3ProcessorFeesApplicable, setstage3ProcessorFeesApplicable] =
    useState("N");
  const [
    stage3InterestPayablePostingApplicable,
    setstage3InterestPayablePostingApplicable,
  ] = useState("N");
  const [conveniencefeeType, setconveniencefeeType] = React.useState(null);
  const [isConvenienceApplicable, setisConvenienceApplicable] = useState("N");
  const [alldataFeeType, setalldataFeeType] = useState([]);
  const [levyFeeType, setlevyFeeType] = React.useState(null);
  const [isLevyFeeApplicable, setisLevyFeeApplicable] = useState("N");
  const [allowCommonMontraId, setallowCommonMontraId] = useState("N");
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
    bankAccountCreationlist();
  }, []);

  const bankAccountCreationlist = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getBankGlType,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setallbankdata(response.data.bankGLlist);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  const [alldata2dr, setAlldata2dr] = useState([]);
  const [alldata2cr, setAlldata2cr] = useState([]);
  const [callName, setCallName] = useState(false);
  const [alldata3dr, setAlldata3dr] = useState([]);
  const [alldata3cr, setAlldata3cr] = useState([]);

  useEffect(() => {
    if (callName === true) {
      Holdername(stage2DebitAccNo, "2dr");
    }
    if (stage2CreditAccNo.length > 9 && callName === true) {
      Holdername(stage2CreditAccNo, "2cr");
    }

    if (stage3DebitAccNo.length > 9 && callName === true) {
      Holdername(stage3DebitAccNo, "3dr");
    }
    if (stage3CreditAccNo.length > 9 && callName === true) {
      Holdername(stage3CreditAccNo, "3cr");
    }
  }, [
    stage2DebitAccNo,
    stage2CreditAccNo,
    stage3DebitAccNo,
    stage3CreditAccNo,
  ]);

  // Get Account Holder Name
  const Holdername = async (requestParam, setParam) => {
    try {
      const plainRequest = {
        strAccountNumber: requestParam,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getAccountBalancAndName,
        plainRequest
      );
      if (response.data.code === "S0000" && setParam === "2cr") {
        setAlldata2cr(response.data.accountInfoList);
      } else if (response.data.code === "S0000" && setParam === "2dr") {
        setAlldata2dr(response.data.accountInfoList);
      } else if (response.data.code === "S0000" && setParam === "3dr") {
        setAlldata3dr(response.data.accountInfoList);
      } else if (response.data.code === "S0000" && setParam === "3cr") {
        setAlldata3cr(response.data.accountInfoList);
      } else if (response.data.code === "E0000") {
        // handleShowError(response.data.message);
        setAlldata2cr([]);
        setAlldata2dr([]);
        setAlldata3cr([]);
        setAlldata3dr([]);
      } else {
        // handleShowSuccess(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    levyFeeTypeData();
  }, []);

  const levyFeeTypeData = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getLevyFeeTypeList,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setalldataFeeType(response.data.levyFeeTypeList);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  useEffect(() => {
    mscTypeData();
  }, []);
  const mscTypeData = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getMscTypeMaster,
        plainRequest
      );

      if (response.data.code === "S0000") {
        // setmscAllType(response.data.mscType);
        setmscAllType(
          response.data.mscType.map((item) => ({ mscTypeData: item }))
        );
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    ConvenienceTypeData();
  }, []);
  const ConvenienceTypeData = async () => {
    try {
      const plainRequest = {};
      const response = await apiUtils.getPost(
        ApiPathName.getConvenienceFeesTypeList,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setconvenienceTypeData(response.data.convenienceFeeTypeList);
      } else {
        // handleShowError(response.data.message);
      }
    } catch (error) {
      // handleShowError(error.response.data.message);
    }
  };
  useEffect(() => {
    gLAccountCreationlist();
  }, []);

  const gLAccountCreationlist = async () => {
    try {
      const plainRequest = {
        strThirdPartyAllow: "Y",
      };
      const response = await apiUtils.getPost(
        ApiPathName.getGlAccTypeAccNumberList,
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

  useEffect(() => {
    if (
      typeid === "" ||
      typeid.length === 0 ||
      typekey === "" ||
      typekey.length === 0 ||
      typedescription === "" ||
      typedescription.length === 0 ||
      processingcode === "" ||
      processingcode.length === 0 ||
      interestPercent === "" ||
      interestPercent.length === 0
    ) {
      setError(true);
    }
  }, [typeid, typekey, typedescription, processingcode]);
  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      typeid === "" ||
      typeid.length === 0 ||
      typekey === "" ||
      typekey.length === 0 ||
      typedescription === "" ||
      typedescription.length === 0 ||
      processingcode === "" ||
      processingcode.length === 0 ||
      interestPercent === "" ||
      interestPercent.length === 0
    ) {
      setError(true);
    } else if (
      isStage2ControlTransferIn === "Y" &&
      (stage2WalletDebitGlAccountNumber === "" ||
        stage2WalletCreditGlAccountNumber === "")
    ) {
      setError(true);
    } else if (
      isStage3ControlTransferIn === "Y" &&
      (stage3WalletDebitGlAccountNumber === "" ||
        stage3WalletCreditGlAccountNumber === "")
    ) {
      setError(true);
    } else if (
      isHoldAmountApplicable === "Y" &&
      stage2HoldRelease === "Y" &&
      stage3HoldRelease === "Y"
    ) {
      {
        /* alert(
        "Release Amount from Stage II and Stage III not Yes at the same Time"
      ); */
      }
    } else if (
      stage2ProcessorFeesApplicable === "Y" &&
      stage3ProcessorFeesApplicable === "Y"
    ) {
      {
        /* alert(
        "Processor Fees from Stage II and Stage III Not Yes at the same Time"
      ); */
      }
    } else {
      try {
        const plainRequest = {
          strParticipantId: participantID,
          strTxnTypeId: typeid,
          strTxnTypeDescrp: typedescription,
          strTxnTypeKeyWord: typekey,
          strProcessingCode: processingcode,
          isTxnBatchRequired: isTxnBatchRequired,
          // isControlTransferIn: isControlTransferIn,
          isStage2ControlTransferIn: isStage2ControlTransferIn,
          isStage3ControlTransferIn: isStage3ControlTransferIn,
          isProcessBatchRequired: isProcessBatchRequired,
          isZeroAmountAllow: isZeroAmountAllow,
          strGLAccountType:
            isZeroAmountAllow === "N"
              ? strGLAccountType.strGLAccountType +
                "-" +
                strGLAccountType.strGLAccountNumber
              : "",
          isStage2Txn: isTxnBatchRequired,
          isStage2TxnPostingAtBank: isStage2TxnPostingAtBank,
          stage2BankDebitGlAccountNumber:
            isStage2TxnPostingAtBank === "Y" && isTxnBatchRequired === "Y"
              ? stage2BankDebitGlAccountNumber
              : "",
          stage2BankCredittGlAccountNumber:
            isStage2TxnPostingAtBank === "Y" && isTxnBatchRequired === "Y"
              ? stage2BankCredittGlAccountNumber
              : "",
          isStage2TxnPostingAms: isStage2TxnPostingAms,

          stage2WalletDebitGlAccountNumber:
            isStage2TxnPostingAms === "Y" && isTxnBatchRequired === "Y"
              ? stage2WalletDebitGlAccountNumber.strGLAccountType +
                "-" +
                stage2WalletDebitGlAccountNumber.strGLAccountNumber
              : "",

          stage2WalletCreditGlAccountNumber:
            isStage2TxnPostingAms === "Y" && isTxnBatchRequired === "Y"
              ? stage2WalletCreditGlAccountNumber.strGLAccountType +
                "-" +
                stage2WalletCreditGlAccountNumber.strGLAccountNumber
              : "",
          isStage3TxnPostingAms:
            isStage3TxnPostingAms === "Y" ? isStage3TxnPostingAms : "N",
          stage3WalletDebitGlAccountNumber:
            isStage3TxnPostingAms === "Y" && procesorApplicable === "N"
              ? stage3WalletDebitGlAccountNumber.strGLAccountType +
                "-" +
                stage3WalletDebitGlAccountNumber.strGLAccountNumber
              : "",
          stage3WalletCreditGlAccountNumber:
            isStage3TxnPostingAms === "Y" && procesorApplicable === "N"
              ? stage3WalletCreditGlAccountNumber.strGLAccountType +
                "-" +
                stage3WalletCreditGlAccountNumber.strGLAccountNumber
              : "",

          isStage3Txn: isProcessBatchRequired,
          isStage3TxnPostingAtBank: isStage3TxnPostingAtBank,
          stage3BankDebitGlAccountNumber:
            isStage3TxnPostingAtBank === "Y" && procesorApplicable === "N"
              ? stage3BankDebitGlAccountNumber
              : "",
          stage3BankCreditGlAccountNumber:
            isStage3TxnPostingAtBank === "Y" && procesorApplicable === "N"
              ? stage3BankCreditGlAccountNumber
              : "",

          isMscApplicable: isMscApplicable,
          mscType: isMscApplicable === "Y" ? mscData.mscTypeData : "",
          processorApplicable: procesorApplicable,
          isMerchantTxnAllowed: is_merchant_txn_allowed,
          isHoldAmountApplicable: isHoldAmountApplicable,
          isInterestPayableApplicable: interestPayableApplicable,
          stage2HoldRelease: stage2HoldRelease,
          interestPercentage: interestPercent,
          stage2ProcessorFeesApplicable: stage2ProcessorFeesApplicable,
          stage2InterestPayablePostingApplicable:
            stage2InterestPayablePostingApplicable,
          stage3ProcessorFeesApplicable: stage3ProcessorFeesApplicable,
          stage3InterestPayablePostingApplicable:
            stage3InterestPayablePostingApplicable,
          stage3HoldRelease: stage3HoldRelease,
          isStage2GlCreditAcc: isStage2GlCreditAcc,

          stage2CreditAccNo:
            stage2CreditAccNo !== ""
              ? stage2CreditAccNo.strGLAccountType +
                " -" +
                stage2CreditAccNo.strGLAccountNumber
              : "",
          isStage2GlDebitAcc: isStage2GlDebitAcc,

          stage2DebitAccNo:
            stage2DebitAccNo !== ""
              ? stage2DebitAccNo.strGLAccountType +
                " -" +
                stage2DebitAccNo.strGLAccountNumber
              : "",
          isStage3GlDebitAcc: isStage3GlDebitAcc,
          isStage3GlCreditAcc: isStage3GlCreditAcc,

          stage3DebitAccNo:
            stage3DebitAccNo !== ""
              ? stage3DebitAccNo.strGLAccountType +
                " -" +
                stage3DebitAccNo.strGLAccountNumber
              : "",

          stage3CreditAccNo:
            stage3CreditAccNo !== ""
              ? stage3CreditAccNo.strGLAccountType +
                "-" +
                stage3CreditAccNo.strGLAccountNumber
              : "",
          conveniencefeeType:
            isConvenienceApplicable == "Y"
              ? conveniencefeeType.convenienceFeeType
              : "",

          isConvenienceApplicable: isConvenienceApplicable,
          isLevyFeeApplicable: isLevyFeeApplicable,

          levyFeeType:
            isLevyFeeApplicable == "Y" ? levyFeeType.levyFeeType : "",
          allowCommonMontraId: allowCommonMontraId,
        };
        const response = await apiUtils.getPost(
          ApiPathName.saveTxnTypeCreationdata,
          plainRequest
        );

        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          handleClick();
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };

  const handleClick = () => {
    setProcessingcode("");
    setTypeDescription("");
    setisZeroAmountAllow("");
    setTypekey("");
    setstrGLAccountType();
    setTxnid("");
    setError("");
    setstrGLAccountType("");
    setisTxnBatchRequired("");
    setisMscApplicable("");
    setmscData("");
    setisProcessBatchRequired("");
    setisStage2Txn("");
    setisStage3Txn("");
    setisStage2TxnPostingAtBank("");
    setstage2BankDebitGlAccountNumber("");
    setstage2BankCredittGlAccountNumber("");
    setstage2WalletDebitGlAccountNumber("");
    setstage2WalletCreditGlAccountNumber("");
    setisStage3TxnPostingAtBank("");
    setstage3BankDebitGlAccountNumber("");
    setstage3BankCreditGlAccountNumber("");
    setstage3WalletDebitGlAccountNumber("");
    setstage3WalletCreditGlAccountNumber("");
  };

  const StageHandler = (e) => {
    setisStage2TxnPostingAms(e.target.value);
    setisStage2ControlTransferIn("");
    setstage2CreditAccNo("");
    setstage2DebitAccNo("");
    setisStage2GlCreditAcc("");
    setisStage2GlDebitAcc("");
    // isStage2GlDebitAcc("");
    setAlldata2cr([]);
    setAlldata2dr([]);

    //setisStage2ControlTransferIn(e.target.value);
  };
  const StageHandler2 = (e) => {
    setisStage3TxnPostingAms(e.target.value);

    setisStage3ControlTransferIn("");
    setisStage3GlCreditAcc("");
    setisStage3GlDebitAcc("");
  };

  const StageHandler3 = (e) => {
    setisTxnBatchRequired(e.target.value);
    setisStage2Txn(e.target.value);
  };

  const StageHandler4 = (e) => {
    setisProcessBatchRequired(e.target.value);
    setisStage2Txn(e.target.value);
  };

  const handleOptionChange = (e, statusData) => {
    setisStage2GlDebitAcc(e.target.value);
    setCallName(statusData);
    setstage2DebitAccNo("");
  };

  const handleOptionChange6 = (e, statusData) => {
    setisStage3GlDebitAcc(e.target.value);
    setAlldata3dr([]);
    setCallName(statusData);
    setstage3DebitAccNo("");
  };

  const handleOptionChange7 = (e, statusData7) => {
    setisStage3GlCreditAcc(e.target.value);
    setCallName(statusData7);

    setstage3CreditAccNo("");
  };

  const handleOptionChange8 = (e, statusData8) => {
    setisStage2GlCreditAcc(e.target.value);
    setstage2CreditAccNo("");
    setCallName(statusData8);
  };

  const staging2Handler = (valueData2) => {
    setisStage2ControlTransferIn(valueData2);
    setisStage2GlDebitAcc("");
    setstage2DebitAccNo("");
    setstage2CreditAccNo("");
  };

  const staging3Handler = (valueData) => {
    setisStage3ControlTransferIn(valueData);
    setisStage3GlDebitAcc("");
    setstage3DebitAccNo("");
    setstage3CreditAccNo("");
  };

  const customStyles = {
    control: (base) => ({
      ...base,
      height: 29,
      minHeight: 25,
    }),
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <p className="w-full shadow-md mt-2 bg-blue-800 text-center text-white ">
          Transaction Type Configuration
        </p>
        <form className="" onSubmit={handleSubmit}>
          <div className="md:col-span-2 lg:col-span-1 bg-white sm:rounded-md overflow-auto max-h-[29rem]">
            <div className="w-full shadow-md mt-1 bg-indigo-200">
              <div className="px-4 sm:px-10 rounded-t-lg ">
                <div className=" flex  items-center justify-between">
                  <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                    Basic
                  </p>
                </div>
              </div>
            </div>
            <div className="overflow shadow sm:rounded-md bg-white">
              <div className=" px-4 py-2 sm:p-1 bg-white">
                <div className="grid gap-3 mb-2 px-3 md:grid-cols-4">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Transaction Type Id{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <input
                      type="text"
                      id="Transaction Type Id"
                      value={typeid}
                      // onChange={(e) => setTxnid(e.target.value)}
                      onChange={(e) => {
                        const value = e.target.value;
                        setTxnid(value);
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
                        if (typeid.length === 0) {
                          setError("Please enter Transaction Type Id!");
                          setErrorMessage1("");
                        }
                      }}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Id"
                      autoComplete="off"
                    />
                    {error && typeid === null ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Transaction Type Id!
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
                      Transaction Type Keyword
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="type key"
                      value={typekey}
                      onChange={(e) => setTypekey(e.target.value.toUpperCase())}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Keyword"
                      autoComplete="off"
                    />
                    {error && typekey.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please enter Transaction Type Keyword!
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
                      Transaction Type Description{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="typedescription"
                      value={typedescription}
                      onChange={(e) => setTypeDescription(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Description"
                      autoComplete="off"
                    />
                    {error && typedescription.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please enter Transaction Description!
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
                      Processing Code{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="processingcode"
                      value={processingcode}
                      maxLength={6}
                      minLength={6}
                      // onChange={(e) => setProcessingcode(e.target.value)}
                      onChange={(e) => {
                        const value = e.target.value;
                        setProcessingcode(value);

                        const regex = /^[0-9]*$/;
                        if (!regex.test(value)) {
                          setErrorMessage(" Only allow numeric digits");
                        } else {
                          setErrorMessage("");
                        }
                        setError("");
                      }}
                      onBlur={() => {
                        if (processingcode.length === 0) {
                          setError("Please enter Processing Code!");
                          setErrorMessage("");
                        }
                      }}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Processing Code"
                      autoComplete="off"
                    />

                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && processingcode.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please enter Processing Code!
                      </p>
                    ) : null}
                  </div>
                </div>
              </div>
            </div>

            <div className="w-full shadow-md mt-2 bg-indigo-200">
              <div className="px-4 sm:px-10 rounded-t-lg ">
                <div className=" flex  items-center justify-between">
                  <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                    Additional
                  </p>
                </div>
              </div>
            </div>

            <div className=" shadow sm:rounded-md bg-white">
              <div className=" px-4 py-2 sm:p-2 bg-white  ">
                <div className="grid gap-2 mb-2 px-3  md:grid-cols-3 ">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Zero Amount Allowed{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="isZeroAmountAllow"
                      id="isZeroAmountAllow"
                      value={isZeroAmountAllow}
                      onChange={(e) => setisZeroAmountAllow(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="N">No</option>
                      <option value="Y">Yes</option>
                    </select>
                  </div>
                  {isZeroAmountAllow === "N" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        GL Account Type{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                        styles={customStyles}
                        defaultValue={strGLAccountType}
                        onChange={setstrGLAccountType}
                        options={alldata2}
                        getOptionLabel={(alldata2) =>
                          `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                        }
                        getOptionValue={(options) =>
                          `${options.strGLAccountType}-${options.strGLAccountNumber}`
                        }
                      />
                      {error && strGLAccountType.length <= 0 ? (
                        <p className="text-red-500   text-xs font-medium">
                          Please Select GL Account Type!
                        </p>
                      ) : (
                        ""
                      )}
                    </div>
                  )}
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Merchant Txn Allowed{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="is_merchant_txn_allowed"
                      id="is_merchant_txn_allowed"
                      value={is_merchant_txn_allowed}
                      onChange={(e) =>
                        setIs_merchant_txn_allowed(e.target.value)
                      }
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="N">No</option>
                      <option value="Y">Yes</option>
                    </select>
                  </div>
                  {is_merchant_txn_allowed === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Hold Amount Applicable{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      <select
                        name="isHoldAmountApplicable"
                        id="isHoldAmountApplicable"
                        value={isHoldAmountApplicable}
                        onChange={(e) =>
                          setIsHoldAmountApplicable(e.target.value)
                        }
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="N">No</option>
                        <option value="Y">Yes</option>
                      </select>
                    </div>
                  )}

                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Interest Payable Applicable{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      name="interestPayableApplicable"
                      id="interestPayableApplicable"
                      value={interestPayableApplicable}
                      onChange={(e) =>
                        setinterestPayableApplicable(e.target.value)
                      }
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="N">No</option>
                      <option value="Y">Yes</option>
                    </select>
                  </div>

                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Interest Percentage{" "}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="interestPercent"
                      value={interestPercent + "%"}
                      onChange={(e) => {
                        const inputValue = e.target.value.replace("%", "");
                        if (
                          inputValue === "" ||
                          (parseFloat(inputValue) >= 0 &&
                            parseFloat(inputValue) <= 100)
                        ) {
                          setinterestPercent(inputValue);
                        }
                      }}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Percentage"
                      autoComplete="off"
                    />
                    {error && interestPercent.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Percentage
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
                      Txn Batch Required
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <select
                      id="isTxnBatchRequired"
                      name="isTxnBatchRequired"
                      value={isTxnBatchRequired}
                      onChange={(e) => StageHandler3(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Select Txn batch Required"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Stage2 Txn
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      id="isStage2Txn"
                      name="isStage2Txn"
                      // value={isStage2Txn}
                      value={isTxnBatchRequired === "Y" ? "Yes" : "No"}
                      // onChange={(e) => setisStage2Txn(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Stage2 Txn"
                    />
                    {/* <select
                      id="isStage2Txn"
                      name="isStage2Txn"
                      // value={isStage2Txn}
                      value={isTxnBatchRequired}
                      // onChange={(e) => setisStage2Txn(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Stage2 Txn"
                    >
                      <option value=""> Select</option>
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select> */}
                    {/* {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && isStage2Txn.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please Select Stage2 Txn
                      </p>
                    ) : null} */}
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Process Batch Required
                      {/* <span className="text-red-600 px-2">*</span> */}
                    </label>

                    <select
                      id="isProcessBatchRequired"
                      name="isProcessBatchRequired"
                      value={isProcessBatchRequired}
                      // onChange={(e) =>
                      //   setisProcessBatchRequired(e.target.value)
                      // }
                      onChange={(e) => StageHandler4(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select Yes Or No"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Stage3 Txn
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      id="isStage3Txn"
                      name="isStage3Txn"
                      // value={isStage2Txn}
                      value={isProcessBatchRequired === "Y" ? "Yes" : "No"}
                      //onChange={(e) => setisStage3Txn(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Stage2 Txn"
                    />
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      MSC Type Applicable
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <select
                      id="isMscApplicable"
                      name="isMscApplicable"
                      value={isMscApplicable}
                      onChange={(e) => setisMscApplicable(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select MSC Type"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                    {/* {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && isMscApplicable.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please enter MSC Type
                      </p>
                    ) : null} */}
                  </div>
                  {isMscApplicable === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        MSC Type <span className="text-red-600 px-2">*</span>
                      </label>
                      {/* <select
                        name="mscData"
                        id="mscData"
                        value={mscData}
                        onChange={(e) => setmscData(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
                        {mscAllType.map((items, index) => (
                          <option
                            key={index}
                            className="capatlize text-md] max-w-[20rem]"
                          >
                            {items}
                          </option>
                        ))}
                      </select> */}
                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={mscData}
                        onChange={setmscData}
                        options={mscAllType}
                        getOptionLabel={(mscAllType) =>
                          `${mscAllType.mscTypeData}`
                        }
                        getOptionValue={(options) => `${options.mscTypeData}`}
                      />
                    </div>
                  )}
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Convenience Fee Applicable
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <select
                      id="isConvenienceApplicable"
                      name="isConvenienceApplicable"
                      value={isConvenienceApplicable}
                      onChange={(e) =>
                        setisConvenienceApplicable(e.target.value)
                      }
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select Convenience Fee Applicable"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                  {isConvenienceApplicable === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Convenience Fee Type{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={conveniencefeeType}
                        onChange={setconveniencefeeType}
                        options={convenienceTypedata}
                        getOptionLabel={(convenienceTypedata) =>
                          `${convenienceTypedata.convenienceFeeType}`
                        }
                        getOptionValue={(options) =>
                          `${options.convenienceFeeType}`
                        }
                      />
                    </div>
                  )}

                  {isProcessBatchRequired === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Processor Applicable
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <select
                        id="procesorApplicable"
                        name="procesorApplicable"
                        value={procesorApplicable}
                        onChange={(e) => setProcesorApplicable(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        placeholder=" select MSC Type"
                      >
                        <option value="Y">Yes</option>
                        <option value="N"> No </option>
                      </select>
                    </div>
                  )}

                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Levy Fee Applicable
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <select
                      id="isLevyFeeApplicable"
                      name="isLevyFeeApplicable"
                      value={isLevyFeeApplicable}
                      onChange={(e) => setisLevyFeeApplicable(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select Levy Fee Applicable"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                  {isLevyFeeApplicable === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Levy Fee Type{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={levyFeeType}
                        onChange={setlevyFeeType}
                        options={alldataFeeType}
                        getOptionLabel={(alldataFeeType) =>
                          `${alldataFeeType.levyFeeType}`
                        }
                        getOptionValue={(options) => `${options.levyFeeType}`}
                      />
                    </div>
                  )}

                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Allow Common Montra Id
                      <span className="text-blue-600 px-2 text-xs">
                        (Applicable for Load Money){" "}
                      </span>
                    </label>
                    <select
                      id="allowCommonMontraId"
                      name="allowCommonMontraId"
                      value={allowCommonMontraId}
                      onChange={(e) => setallowCommonMontraId(e.target.value)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Select Txn batch Required"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                </div>
              </div>
            </div>
            {isTxnBatchRequired === "Y" && (
              <>
                <div className="w-full shadow-md mt-2 bg-indigo-200">
                  <div className="px-4 sm:px-10 rounded-t-lg ">
                    <div className=" flex  items-center justify-between">
                      <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                        Stage II
                      </p>
                    </div>
                  </div>
                </div>

                <div className=" shadow sm:rounded-md bg-white">
                  <div className=" px-4 py-2 sm:p-2 bg-white  ">
                    <div className="grid gap-2 mb-2 px-3  md:grid-cols-3 ">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Txn Posting At Bank
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          id="isStage2TxnPostingAtBank"
                          name="isStage2TxnPostingAtBank"
                          value={isStage2TxnPostingAtBank}
                          onChange={(e) =>
                            setisStage2TxnPostingAtBank(e.target.value)
                          }
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        >
                          <option value="N"> No </option>
                          <option value="Y"> Yes </option>
                        </select>
                      </div>
                      {isStage2TxnPostingAtBank === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Bank Debit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage2BankDebitGlAccountNumber"
                              id="stage2BankDebitGlAccountNumber"
                              value={stage2BankDebitGlAccountNumber}
                              onChange={(e) =>
                                setstage2BankDebitGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {allbankdata.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.accountType}
                                </option>
                              ))}
                            </select>
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage2BankDebitGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Bank Debit GL Account Number
                              </p>
                            ) : null}
                          </div>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Bank Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage2BankCredittGlAccountNumber"
                              id="stage2BankCredittGlAccountNumber"
                              value={stage2BankCredittGlAccountNumber}
                              onChange={(e) =>
                                setstage2BankCredittGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {allbankdata.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.accountType}
                                </option>
                              ))}
                            </select>
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage2BankCredittGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Bank Credit GL Account No
                              </p>
                            ) : null}
                          </div>
                        </>
                      )}
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Txn Posting At Ams
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          id="isStage2TxnPostingAms"
                          name="isStage2TxnPostingAms"
                          value={isStage2TxnPostingAms}
                          onChange={(e) => StageHandler(e)}
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          placeholder=""
                        >
                          <option value="N"> No </option>
                          <option value="Y"> Yes </option>
                        </select>
                      </div>

                      {isStage2TxnPostingAms === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Control Transfer In
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              id="isStage2ControlTransferIn"
                              name="isStage2ControlTransferIn"
                              value={isStage2ControlTransferIn}
                              onChange={(e) => staging2Handler(e.target.value)}
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder=" select Control Txn In"
                            >
                              <option value=""> Select</option>
                              <option value="N"> No </option>
                              <option value="Y"> Yes </option>
                            </select>
                          </div>
                        </>
                      )}
                      {isStage2ControlTransferIn === "N" && (
                        <>
                          <div className="grid items-center  md:grid-cols-4  ">
                            <div className="flex items-center ps-3">
                              <input
                                type="radio"
                                name="toppinga"
                                value="Y"
                                checked={isStage2GlDebitAcc === "Y"}
                                onChange={(e) => handleOptionChange(e, false)}
                                //checked={value1 === true}
                                //onChange={setValue1(false)}
                                className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
                              />
                              <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
                                GL For Debit
                              </label>
                            </div>

                            <input
                              type="radio"
                              name="toppingb"
                              value="N"
                              checked={isStage2GlDebitAcc === "N"}
                              onChange={(e) => handleOptionChange(e, true)}
                              class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
                            />
                            <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
                              Non GL For Debit
                            </label>
                          </div>
                        </>
                      )}
                      {isStage2GlDebitAcc === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Debit Account Type
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            {/* <select
                              name="stage2DebitAccNo"
                              id="stage2DebitAccNo"
                              value={stage2DebitAccNo}
                              onChange={(e) =>
                                setstage2DebitAccNo(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage2DebitAccNo}
                              onChange={setstage2DebitAccNo}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error && stage2DebitAccNo === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : (
                              ""
                            )}
                            {/* {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && stage2DebitAccNo.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : null} */}
                          </div>
                        </>
                      )}
                      {isStage2GlDebitAcc === "N" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Debit Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <input
                              type="number"
                              id="stage2DebitAccNo"
                              defaultValue={stage2DebitAccNo}
                              onBlur={(e) => {
                                const value = e.target.value;

                                setstage2DebitAccNo(value);
                              }}
                              className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder="Enter Debit Account No"
                              autoComplete="off"
                            />
                          </div>
                          {alldata2dr.map((t) => (
                            <div>
                              <label
                                htmlFor="text"
                                className="block text-xs font-semibold text-gray-700"
                              >
                                Debit Account Name
                              </label>
                              <input
                                type="text"
                                id="accountNo "
                                value={
                                  stage2DebitAccNo === ""
                                    ? ""
                                    : t.strAccountHolderName
                                }
                                onClick={Holdername}
                                disabled
                                className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                placeholder="Enter Debit Account Name"
                                autoComplete="off"
                              />
                            </div>
                          ))}
                        </>
                      )}

                      {(isStage2ControlTransferIn === "N" ||
                        isStage2ControlTransferIn === "Y") && (
                        <>
                          <div className="grid items-center  md:grid-cols-4  ">
                            <div className="flex items-center ps-3">
                              <input
                                type="radio"
                                name="toppingc"
                                value="Y"
                                checked={isStage2GlCreditAcc === "Y"}
                                onChange={(e) => handleOptionChange8(e, false)}
                                //checked={value1 === true}
                                //onChange={setValue1(false)}
                                className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
                              />
                              <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
                                GL For Credit
                              </label>
                            </div>

                            <input
                              type="radio"
                              name="toppingd"
                              value="N"
                              checked={isStage2GlCreditAcc === "N"}
                              onChange={(e) => handleOptionChange8(e, true)}
                              class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
                            />
                            <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
                              Non GL For Credit
                            </label>
                          </div>
                        </>
                      )}

                      {isStage2GlCreditAcc === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Credit Account Type
                              <span className="text-red-600 px-2">*</span>
                            </label>

                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage2CreditAccNo}
                              onChange={setstage2CreditAccNo}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error && stage2CreditAccNo === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Credit Account Type
                              </p>
                            ) : (
                              ""
                            )}
                            {/* <select
                              name="stage2CreditAccNo"
                              id="stage2CreditAccNo"
                              value={stage2CreditAccNo}
                              onChange={(e) =>
                                setstage2CreditAccNo(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                          </div>
                        </>
                      )}
                      {isStage2GlCreditAcc === "N" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Credit Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <input
                              type="text"
                              id="stage2CreditAccNo"
                              defaultValue={stage2CreditAccNo}
                              onBlur={(e) => {
                                const value = e.target.value;
                                setstage2CreditAccNo(value);
                              }}
                              className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder="Enter Credit Account No"
                              autoComplete="off"
                            />
                          </div>
                          {alldata2cr.map((t) => (
                            <div>
                              <label
                                htmlFor="text"
                                className="block text-xs font-semibold text-gray-700"
                              >
                                Credit Account Name
                              </label>
                              <input
                                type="text"
                                id="account number1 "
                                value={t.strAccountHolderName}
                                onClick={Holdername}
                                disabled
                                className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                placeholder="Enter Credit Account Name"
                                autoComplete="off"
                              />
                            </div>
                          ))}
                        </>
                      )}

                      {isStage2ControlTransferIn === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Wallet Debit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            {/* <select
                              name="stage2WalletDebitGlAccountNumber"
                              id="stage2WalletDebitGlAccountNumber"
                              value={stage2WalletDebitGlAccountNumber}
                              onChange={(e) =>
                                setstage2WalletDebitGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage2WalletDebitGlAccountNumber}
                              onChange={setstage2WalletDebitGlAccountNumber}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error &&
                            stage2WalletDebitGlAccountNumber === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Wallet Debit GL Account No
                              </p>
                            ) : (
                              ""
                            )}
                            {/* {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage2WalletDebitGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Debit GL Account No
                              </p>
                            ) : null} */}
                          </div>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Wallet Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            {/* <select
                              name="stage2WalletCreditGlAccountNumber"
                              id="stage2WalletCreditGlAccountNumber"
                              value={stage2WalletCreditGlAccountNumber}
                              onChange={(e) =>
                                setstage2WalletCreditGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}

                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage2WalletCreditGlAccountNumber}
                              onChange={setstage2WalletCreditGlAccountNumber}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />

                            {error &&
                            stage2WalletCreditGlAccountNumber === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Wallet Credit GL Account No
                              </p>
                            ) : (
                              ""
                            )}
                            {/* {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage2WalletCreditGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Credit GL Account No
                              </p>
                            ) : null} */}
                          </div>
                        </>
                      )}
                      {isHoldAmountApplicable === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Release Amount{" "}
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage2HoldRelease"
                              id="stage2HoldRelease"
                              value={stage2HoldRelease}
                              onChange={(e) =>
                                setstage2HoldRelease(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="N">No</option>
                              <option value="Y">Yes</option>
                            </select>
                          </div>
                        </>
                      )}

                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Processor Fee Applicable{" "}
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          name="stage2ProcessorFeesApplicable"
                          id="stage2ProcessorFeesApplicable"
                          value={stage2ProcessorFeesApplicable}
                          onChange={(e) =>
                            setstage2ProcessorFeesApplicable(e.target.value)
                          }
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        >
                          <option value="N">No</option>
                          <option value="Y">Yes</option>
                        </select>
                      </div>
                      {interestPayableApplicable === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Interest Payable Posting Applicable{" "}
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage2InterestPayablePostingApplicable"
                              id="stage2InterestPayablePostingApplicable"
                              value={stage2InterestPayablePostingApplicable}
                              onChange={(e) =>
                                setstage2InterestPayablePostingApplicable(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="N">No</option>
                              <option value="Y">Yes</option>
                            </select>
                          </div>
                        </>
                      )}
                    </div>
                  </div>
                </div>
              </>
            )}
            {isProcessBatchRequired === "Y" && procesorApplicable === "N" && (
              <>
                <div className="w-full shadow-md mt-2 bg-indigo-200">
                  <div className="px-4 sm:px-10 rounded-t-lg ">
                    <div className=" flex  items-center justify-between">
                      <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                        Stage III
                      </p>
                    </div>
                  </div>
                </div>

                <div className=" shadow sm:rounded-md bg-white">
                  <div className=" px-4 py-2 sm:p-2 bg-white ">
                    <div className="grid gap-3 mb-2 px-3 mt-1 md:grid-cols-3 ">
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Txn Posting At Bank
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          id="isStage3TxnPostingAtBank"
                          name="isStage3TxnPostingAtBank"
                          value={isStage3TxnPostingAtBank}
                          onChange={(e) =>
                            setisStage3TxnPostingAtBank(e.target.value)
                          }
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          placeholder="Enter Account Generation Automate"
                        >
                          <option value="N"> No </option>
                          <option value="Y"> Yes </option>
                        </select>
                      </div>
                      {isStage3TxnPostingAtBank === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Bank Debit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>

                            <select
                              name="stage3BankDebitGlAccountNumber"
                              id="stage3BankDebitGlAccountNumber"
                              value={stage3BankDebitGlAccountNumber}
                              onChange={(e) =>
                                setstage3BankDebitGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {allbankdata.map((data) => (
                                <option className="capatlize text-sm] max-w-[20rem]">
                                  {data.accountType}
                                </option>
                              ))}
                            </select>

                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage3BankDebitGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Bank Debit GL Account No
                              </p>
                            ) : null}
                          </div>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Bank Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>

                            <select
                              name="stage3BankCreditGlAccountNumber"
                              id="stage3BankCreditGlAccountNumber"
                              value={stage3BankCreditGlAccountNumber}
                              onChange={(e) =>
                                setstage3BankCreditGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {allbankdata.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.accountType}
                                </option>
                              ))}
                            </select>
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error &&
                              stage3BankCreditGlAccountNumber.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Bank Credit GL account No
                              </p>
                            ) : null}
                          </div>
                        </>
                      )}
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Txn Posting At Ams
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          id="isStage3TxnPostingAms"
                          name="isStage3TxnPostingAms"
                          value={isStage3TxnPostingAms}
                          onChange={(e) => StageHandler2(e)}
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                          placeholder="Enter Account Generation Automate"
                        >
                          <option value="N"> No </option>
                          <option value="Y"> Yes </option>
                        </select>
                        {errorMessage ? (
                          <p className="text-red-500 text-xs font-medium">
                            {errorMessage}
                          </p>
                        ) : error && isStage3TxnPostingAms.length <= 0 ? (
                          <p className="text-red-500 text-xs font-medium">
                            Please Select
                          </p>
                        ) : null}
                      </div>

                      {isStage3TxnPostingAms === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Control Transfer In
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              id="isStage3ControlTransferIn"
                              name="isStage3ControlTransferIn"
                              value={isStage3ControlTransferIn}
                              // onChange={(e) =>
                              //   setisStage3ControlTransferIn(e.target.value)
                              // }
                              onChange={(e) => staging3Handler(e.target.value)}
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder=" select Control Txn In"
                            >
                              <option value=""> Select</option>
                              <option value="N"> No </option>
                              <option value="Y"> Yes </option>
                            </select>
                          </div>
                        </>
                      )}

                      {isStage3ControlTransferIn === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Wallet Debit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>

                            {/* <select
                              name="stage3WalletDebitGlAccountNumber"
                              id="stage3WalletDebitGlAccountNumber"
                              value={stage3WalletDebitGlAccountNumber}
                              onChange={(e) =>
                                setstage3WalletDebitGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-sm] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}

                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage3WalletDebitGlAccountNumber}
                              onChange={setstage3WalletDebitGlAccountNumber}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error &&
                            stage3WalletDebitGlAccountNumber === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Wallet Debit GL Account No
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
                              Wallet Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>

                            {/* <select
                              name="stage3WalletCreditGlAccountNumber"
                              id="stage3WalletCreditGlAccountNumber"
                              value={stage3WalletCreditGlAccountNumber}
                              onChange={(e) =>
                                setstage3WalletCreditGlAccountNumber(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-sm] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage3WalletCreditGlAccountNumber}
                              onChange={setstage3WalletCreditGlAccountNumber}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error &&
                            stage3WalletCreditGlAccountNumber === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Wallet Credit GL account No
                              </p>
                            ) : (
                              ""
                            )}
                          </div>
                        </>
                      )}

                      {isStage3ControlTransferIn === "N" && (
                        <>
                          <div className="grid items-center  md:grid-cols-4  ">
                            <div className="flex items-center ps-3">
                              <input
                                type="radio"
                                name="toppinge"
                                value="Y"
                                checked={isStage3GlDebitAcc === "Y"}
                                onChange={(e) => handleOptionChange6(e, false)}
                                //checked={value1 === true}
                                //onChange={setValue1(false)}
                                className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
                              />
                              <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
                                GL For Debit
                              </label>
                            </div>
                            <input
                              type="radio"
                              name="toppingf"
                              value="N"
                              checked={isStage3GlDebitAcc === "N"}
                              onChange={(e) => handleOptionChange6(e, true)}
                              class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
                            />
                            <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
                              Non GL For Debit
                            </label>
                          </div>
                        </>
                      )}

                      {isStage3GlDebitAcc === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Debit Account Type
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            {/* <select
                              name="stage3DebitAccNo"
                              id="stage3DebitAccNo"
                              value={stage3DebitAccNo}
                              onChange={(e) =>
                                setstage3DebitAccNo(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}

                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage3DebitAccNo}
                              onChange={setstage3DebitAccNo}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error && stage3DebitAccNo === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : (
                              ""
                            )}
                            {/* {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && stage3DebitAccNo.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : null} */}
                          </div>
                        </>
                      )}
                      {isStage3GlDebitAcc === "N" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Debit Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <input
                              type="number"
                              id="stage3DebitAccNo"
                              defaultValue={stage3DebitAccNo}
                              onBlur={(e) => {
                                const value = e.target.value;

                                setstage3DebitAccNo(value);
                              }}
                              className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder="Enter Debit Account No"
                              autoComplete="off"
                            />
                          </div>
                          {alldata3dr.map((t) => (
                            <div>
                              <label
                                htmlFor="text"
                                className="block text-xs font-semibold text-gray-700"
                              >
                                Debit Account Name
                              </label>
                              <input
                                type="text"
                                id="accountnumber2 "
                                value={
                                  stage3DebitAccNo === ""
                                    ? ""
                                    : t.strAccountHolderName
                                }
                                onClick={Holdername}
                                disabled
                                className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                placeholder="Enter Debit Account Name"
                                autoComplete="off"
                              />
                            </div>
                          ))}
                        </>
                      )}

                      {(isStage3ControlTransferIn === "N" ||
                        isStage3ControlTransferIn === "Y") && (
                        <>
                          <div className="grid items-center  md:grid-cols-4  ">
                            <div className="flex items-center ps-3">
                              <input
                                type="radio"
                                name="toppingh"
                                value="Y"
                                checked={isStage3GlCreditAcc === "Y"}
                                onChange={(e) => handleOptionChange7(e, false)}
                                //checked={value1 === true}
                                //onChange={setValue1(false)}
                                className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
                              />
                              <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
                                GL For Credit
                              </label>
                            </div>

                            <input
                              type="radio"
                              name="toppingj"
                              value="N"
                              checked={isStage3GlCreditAcc === "N"}
                              onChange={(e) => handleOptionChange7(e, true)}
                              class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
                            />
                            <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
                              Non GL For Credit
                            </label>
                          </div>
                        </>
                      )}

                      {isStage3GlCreditAcc === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Credit Account Type
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            {/* <select
                              name="stage3CreditAccNo"
                              id="stage3CreditAccNo"
                              value={stage3CreditAccNo}
                              onChange={(e) =>
                                setstage3CreditAccNo(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="">Select</option>
                              {alldata2.map((data) => (
                                <option className="capatlize text-md] max-w-[20rem]">
                                  {data.strGLAccountType} -{""}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out   sm:text-xs"
                              styles={customStyles}
                              defaultValue={stage3CreditAccNo}
                              onChange={setstage3CreditAccNo}
                              options={alldata2}
                              getOptionLabel={(alldata2) =>
                                `${alldata2.strGLAccountType}-${alldata2.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {error && stage3CreditAccNo === null ? (
                              <p className="text-red-500   text-xs font-medium">
                                Please Select Credit Account Type
                              </p>
                            ) : (
                              ""
                            )}
                            {/* {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && stage3CreditAccNo.length <= 0 ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Credit Account Type
                              </p>
                            ) : null} */}
                          </div>
                        </>
                      )}
                      {isStage3GlCreditAcc === "N" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Credit Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <input
                              type="number5"
                              id="stage3CreditAccNo"
                              defaultValue={stage3CreditAccNo}
                              onBlur={(e) => {
                                const value = e.target.value;
                                setstage3CreditAccNo(value);
                              }}
                              className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                              placeholder="Enter Credit Account No"
                              autoComplete="off"
                            />
                          </div>
                          {alldata3cr.map((t) => (
                            <div>
                              <label
                                htmlFor="text"
                                className="block text-xs font-semibold text-gray-700"
                              >
                                Credit Account Name
                              </label>
                              <input
                                type="text"
                                id="nane9"
                                value={t.strAccountHolderName}
                                onClick={Holdername}
                                disabled
                                className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                                placeholder="Enter Credit Account Name"
                                autoComplete="off"
                              />
                            </div>
                          ))}
                        </>
                      )}

                      {isHoldAmountApplicable === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Release Amount
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage3HoldRelease"
                              id="stage3HoldRelease"
                              value={stage3HoldRelease}
                              onChange={(e) =>
                                setstage3HoldRelease(e.target.value)
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="N">No</option>
                              <option value="Y">Yes</option>
                            </select>
                          </div>
                        </>
                      )}
                      <div>
                        <label
                          htmlFor="text"
                          className="block text-xs font-semibold text-gray-700"
                        >
                          Processor Fee Applicable
                          <span className="text-red-600 px-2">*</span>
                        </label>
                        <select
                          name="stage3ProcessorFeesApplicable"
                          id="stage3ProcessorFeesApplicable"
                          value={stage3ProcessorFeesApplicable}
                          onChange={(e) =>
                            setstage3ProcessorFeesApplicable(e.target.value)
                          }
                          className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                        >
                          <option value="N">No</option>
                          <option value="Y">Yes</option>
                        </select>
                      </div>
                      {interestPayableApplicable === "Y" && (
                        <>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Interest Payable Posting Applicable
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <select
                              name="stage3InterestPayablePostingApplicable"
                              id="stage3InterestPayablePostingApplicable"
                              value={stage3InterestPayablePostingApplicable}
                              onChange={(e) =>
                                setstage3InterestPayablePostingApplicable(
                                  e.target.value
                                )
                              }
                              className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                            >
                              <option value="N">No</option>
                              <option value="Y">Yes</option>
                            </select>
                          </div>
                        </>
                      )}
                    </div>
                  </div>
                </div>
              </>
            )}
          </div>

          <div className="bg-gray-100 px-4 py-1 text-right sm:px-6 ">
            <button
              title="Click Submit Button"
              type="submit"
              data-modal-toggle="defaultModal"
              className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm   py-1 px-2 border border-blue-700 rounded"
            >
              Submit
            </button>
            <button
              title="Clear Data"
              type="button"
              onClick={handleClick}
              className="bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-red-700 rounded"
            >
              Clear
            </button>
          </div>
        </form>
      </div>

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

// import React, { useState, useEffect } from "react";
// import AppLayout from "../../layout/AppLayout";
// import amsApi from "../../api/amsApi";
// import Select from "react-select";
// import CustomAlert from "../../layout/CustomAlert";
// export default function CreateTxntype() {
//   const [typeid, setTxnid] = useState("");
//   const [typekey, setTypekey] = useState("");
//   const [typedescription, setTypeDescription] = useState("");
//   const [processingcode, setProcessingcode] = useState("");
//   const [strGLAccountType, setstrGLAccountType] = useState("");
//   const [alldata2, setalldata2] = useState([]);
//   const [allbankdata, setallbankdata] = useState([]);
//   const [mscAllType, setmscAllType] = useState([]);
//   const [convenienceTypedata, setconvenienceTypeData] = useState([]);
//   const [error, setError] = useState("");
//   const [errorMessage, setErrorMessage] = useState("");
//   const [errorMessage1, setErrorMessage1] = useState("");
//   let participantID = sessionStorage.getItem("Participantid");
//   const [isZeroAmountAllow, setisZeroAmountAllow] = useState("N");
//   const [showAlert, setShowAlert] = useState(false);
//   const [alertTitle, setAlertTitle] = useState("");
//   const [alertMessage, setAlertMessage] = useState("");
//   const [alertType, setAlertType] = useState("");
//   const [procesorApplicable, setProcesorApplicable] = useState("Y");

//   // suggested dropdown
//   const [levyfeeTypeData, setlevyfeeTypeData] = React.useState(null);
//   const [convenienceType, setconvenienceType] = React.useState(null);
//   const [selectedOption1, setSelectedOption1] = React.useState(null);

//   console.log(convenienceType);
//   const customStyles = {
//     control: (base) => ({
//       ...base,
//       height: 30,
//       minHeight: 25,
//     }),
//   };

//   const [
//     stage3WalletDebitGlAccountNumber,
//     setstage3WalletDebitGlAccountNumber,
//   ] = useState("");
//   const [stage2BankDebitGlAccountNumber, setstage2BankDebitGlAccountNumber] =
//     useState("");
//   const [
//     stage2BankCredittGlAccountNumber,
//     setstage2BankCredittGlAccountNumber,
//   ] = useState("");
//   const [
//     stage2WalletDebitGlAccountNumber,
//     setstage2WalletDebitGlAccountNumber,
//   ] = useState("");
//   const [
//     stage2WalletCreditGlAccountNumber,
//     setstage2WalletCreditGlAccountNumber,
//   ] = useState("");
//   const [isStage2Txn, setisStage2Txn] = useState("N");
//   const [isStage3Txn, setisStage3Txn] = useState("N");
//   const [isTxnBatchRequired, setisTxnBatchRequired] = useState("N");
//   const [isControlTransferIn, setisControlTransferIn] = useState("");
//   const [isStage2ControlTransferIn, setisStage2ControlTransferIn] =
//     useState("");
//   const [isStage3ControlTransferIn, setisStage3ControlTransferIn] =
//     useState("");
//   const [stage3BankDebitGlAccountNumber, setstage3BankDebitGlAccountNumber] =
//     useState("");
//   const [stage3BankCreditGlAccountNumber, setstage3BankCreditGlAccountNumber] =
//     useState("");
//   const [
//     stage3WalletCreditGlAccountNumber,
//     setstage3WalletCreditGlAccountNumber,
//   ] = useState("");
//   const [isStage2TxnPostingAtBank, setisStage2TxnPostingAtBank] = useState("N");
//   const [isStage3TxnPostingAtBank, setisStage3TxnPostingAtBank] = useState("N");
//   const [isStage2TxnPostingAms, setisStage2TxnPostingAms] = useState("N");
//   const [isStage3TxnPostingAms, setisStage3TxnPostingAms] = useState("N");
//   const [isProcessBatchRequired, setisProcessBatchRequired] = useState("N");
//   const [isMscApplicable, setisMscApplicable] = useState("N");
//   const [mscData, setmscData] = useState("");
//   const [isMerchantTxnAllowed, setisMerchantTxnAllowed] = useState("N");
//   const [isHoldAmountApplicable, setIsHoldAmountApplicable] = useState("N");
//   const [stage2DebitAccNo, setstage2DebitAccNo] = useState("");
//   const [stage2CreditAccNo, setstage2CreditAccNo] = useState("");
//   const [stage3DebitAccNo, setstage3DebitAccNo] = useState("");
//   const [stage3CreditAccNo, setstage3CreditAccNo] = useState("");
//   const [isStage2GlDebitAcc, setisStage2GlDebitAcc] = useState("");
//   const [isStage2GlCreditAcc, setisStage2GlCreditAcc] = useState("");
//   const [isStage3GlDebitAcc, setisStage3GlDebitAcc] = useState("");
//   const [isStage3GlCreditAcc, setisStage3GlCreditAcc] = useState("");
//   const [interestPercent, setinterestPercent] = useState("");
//   const [stage2HoldRelease, setstage2HoldRelease] = useState("N");
//   const [stage3HoldRelease, setstage3HoldRelease] = useState("N");
//   const [interestPayableApplicable, setinterestPayableApplicable] =
//     useState("N");
//   const [stage2ProcessorFeesApplicable, setstage2ProcessorFeesApplicable] =
//     useState("N");
//   const [
//     stage2InterestPayablePostingApplicable,
//     setstage2InterestPayablePostingApplicable,
//   ] = useState("N");
//   const [stage3ProcessorFeesApplicable, setstage3ProcessorFeesApplicable] =
//     useState("N");
//   const [
//     stage3InterestPayablePostingApplicable,
//     setstage3InterestPayablePostingApplicable,
//   ] = useState("N");
//   const [isConvenienceApplicable, setisConvenienceApplicable] = useState("N");

//   const [isLevyFeeApplicable, setisLevyFeeApplicable] = useState("N");
//   const [alldataFeeType, setalldataFeeType] = useState("");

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
//     bankAccountCreationlist();
//   }, []);

//   const bankAccountCreationlist = async () => {
//     try {
//       const response = await amsApi.post(
//         `bankgltypemaster/getBankGlType`,

//         {}
//       );

//       if (response.data.code === "S0000") {
//         setallbankdata(response.data.bankGLlist);
//       } else {
//         handleShowError(response.data.message);
//       }
//     } catch (error) {
//       handleShowError(error.response.data.message);
//     }
//   };
//   const [alldata2dr, setAlldata2dr] = useState([]);
//   const [alldata2cr, setAlldata2cr] = useState([]);
//   const [callName, setCallName] = useState(false);
//   const [alldata3dr, setAlldata3dr] = useState([]);
//   const [alldata3cr, setAlldata3cr] = useState([]);

//   useEffect(() => {
//     if (callName === true) {
//       Holdername(stage2DebitAccNo, "2dr");
//     }
//     if (stage2CreditAccNo.length > 9 && callName === true) {
//       Holdername(stage2CreditAccNo, "2cr");
//     }

//     if (stage3DebitAccNo.length > 9 && callName === true) {
//       Holdername(stage3DebitAccNo, "3dr");
//     }
//     if (stage3CreditAccNo.length > 9 && callName === true) {
//       Holdername(stage3CreditAccNo, "3cr");
//     }
//   }, [
//     stage2DebitAccNo,
//     stage2CreditAccNo,
//     stage3DebitAccNo,
//     stage3CreditAccNo,
//   ]);

//   // Get Account Holder Name

//   const Holdername = async (requestParam, setParam) => {
//     try {
//       const response = await amsApi.post(`account/getAccountBalancAndName`, {
//         strAccountNumber: requestParam,
//       });

//       if (response.data.code === "S0000" && setParam === "2cr") {
//         setAlldata2cr(response.data.accountInfoList);
//       } else if (response.data.code === "S0000" && setParam === "2dr") {
//         setAlldata2dr(response.data.accountInfoList);
//       } else if (response.data.code === "S0000" && setParam === "3dr") {
//         console.log("3dr");
//         setAlldata3dr(response.data.accountInfoList);
//       } else if (response.data.code === "S0000" && setParam === "3cr") {
//         console.log("3cr");
//         setAlldata3cr(response.data.accountInfoList);
//       } else if (response.data.code === "E0000") {
//         setAlldata2cr([]);
//         setAlldata2dr([]);
//         setAlldata3cr([]);
//         setAlldata3dr([]);
//       } else {
//         // handleShowSuccess(response.data.message);
//       }
//     } catch (error) {
//       // handleShowError(error.response.data.message);
//     }
//   };

//   useEffect(() => {
//     mscTypeData();
//   }, []);
//   const mscTypeData = async () => {
//     try {
//       const response = await amsApi.post(
//         `mscTypeMaster/getMscTypeMaster`,

//         {}
//       );

//       if (response.data.code === "S0000") {
//         setmscAllType(
//           response.data.mscType.map((item) => ({ mscTypeData: item }))
//         );
//       } else {
//         // handleShowError(response.data.message);
//       }
//     } catch (error) {
//       // handleShowError(error.response.data.message);
//     }
//   };

//   // Levy fee Type

//   useEffect(() => {
//     levyFeeTypeData();
//   }, []);

//   const levyFeeTypeData = async () => {
//     try {
//       const response = await amsApi.post(
//         `LevyFeeTypeMaster/getLevyFeeTypeList`,
//         {}
//       );

//       if (response.data.code === "S0000") {
//         setalldataFeeType(response.data.levyFeeTypeList);
//       } else {
//         handleShowError(response.data.message);
//       }
//     } catch (error) {
//       handleShowError(error.response.data.message);
//     }
//   };

//   useEffect(() => {
//     ConvenienceTypeData();
//   }, []);
//   const ConvenienceTypeData = async () => {
//     try {
//       const response = await amsApi.post(
//         `ConvenienceFeeTypeMaster/getConvenienceFeesTypeList`,

//         {}
//       );

//       if (response.data.code === "S0000") {
//         setconvenienceTypeData(response.data.convenienceFeeTypeList);
//       } else {
//         // handleShowError(response.data.message);
//       }
//     } catch (error) {
//       // handleShowError(error.response.data.message);
//     }
//   };

//   useEffect(() => {
//     gLAccountCreationlist();
//   }, []);

//   const gLAccountCreationlist = async () => {
//     try {
//       const response = await amsApi.post(
//         `gl-account-type-creation/getGlAccTypeAccNumberList`,

//         {
//           strThirdPartyAllow: "Y",
//         }
//       );

//       if (response.data.code === "S0000") {
//         setalldata2(response.data.gLAccountCreationlist);
//       } else {
//         handleShowError(response.data.message);
//       }
//     } catch (error) {
//       handleShowError(error.response.data.message);
//     }
//   };

//   useEffect(() => {
//     if (
//       typeid === "" ||
//       typeid.length === 0 ||
//       typekey === "" ||
//       typekey.length === 0 ||
//       typedescription === "" ||
//       typedescription.length === 0 ||
//       processingcode === "" ||
//       processingcode.length === 0 ||
//       interestPercent === "" ||
//       interestPercent.length === 0
//     ) {
//       setError(true);
//     }
//   }, [typeid, typekey, typedescription, processingcode]);
//   const handleSubmit = async (event) => {
//     event.preventDefault();
//     if (
//       typeid === "" ||
//       typeid.length === 0 ||
//       typekey === "" ||
//       typekey.length === 0 ||
//       typedescription === "" ||
//       typedescription.length === 0 ||
//       processingcode === "" ||
//       processingcode.length === 0 ||
//       interestPercent === "" ||
//       interestPercent.length === 0
//     ) {
//       setError(true);
//     } else if (isMscApplicable === "N" && selectedOption1 !== null) {
//       setError(true);
//     } else if (
//       isStage2ControlTransferIn === "Y" &&
//       (stage2WalletDebitGlAccountNumber === "" ||
//         stage2WalletCreditGlAccountNumber === "")
//     ) {
//       //Convenience Type
//       setError(true);
//     } else if (isConvenienceApplicable === "Y" && convenienceType === null) {
//       setError(true);
//     } else if (
//       isStage3ControlTransferIn === "Y" &&
//       (stage3WalletDebitGlAccountNumber === "" ||
//         stage3WalletCreditGlAccountNumber === "")
//     ) {
//       setError(true);
//     } else if (
//       (isHoldAmountApplicable === "Y" &&
//         stage2HoldRelease === "N" &&
//         stage3HoldRelease === "N") ||
//       (stage2HoldRelease === "Y" && stage3HoldRelease === "Y")
//     ) {
//       alert("Release Amount for Stage II and Stage III cannot be same");
//     } else if (
//       stage2ProcessorFeesApplicable === stage3ProcessorFeesApplicable
//     ) {
//       alert("Processor Fees for Stage II and Stage III cannot be same");
//     } else {
//       try {
//         const response = await amsApi.post(
//           `transaction_type_master/saveTxnTypeCreationdata`,
//           {
//             strParticipantId: participantID,
//             strTxnTypeId: typeid,
//             strTxnTypeDescrp: typedescription,
//             strTxnTypeKeyWord: typekey,
//             strProcessingCode: processingcode,
//             isTxnBatchRequired: isTxnBatchRequired,
//             isControlTransferIn: isControlTransferIn,
//             isStage2ControlTransferIn: isStage2ControlTransferIn,
//             isStage3ControlTransferIn: isStage3ControlTransferIn,
//             isProcessBatchRequired: isProcessBatchRequired,
//             isZeroAmountAllow: isZeroAmountAllow,
//             strGLAccountType: isZeroAmountAllow === "N" ? strGLAccountType : "",
//             isStage2Txn: isTxnBatchRequired,
//             isStage2TxnPostingAtBank: isStage2TxnPostingAtBank,
//             stage2BankDebitGlAccountNumber:
//               isStage2TxnPostingAtBank === "Y" && isTxnBatchRequired === "Y"
//                 ? stage2BankDebitGlAccountNumber
//                 : "",
//             stage2BankCredittGlAccountNumber:
//               isStage2TxnPostingAtBank === "Y" && isTxnBatchRequired === "Y"
//                 ? stage2BankCredittGlAccountNumber
//                 : "",
//             isStage2TxnPostingAms: isStage2TxnPostingAms,
//             stage2WalletDebitGlAccountNumber:
//               isStage2TxnPostingAms === "Y" && isTxnBatchRequired === "Y"
//                 ? stage2WalletDebitGlAccountNumber
//                 : "",
//             stage2WalletCreditGlAccountNumber:
//               isStage2TxnPostingAms === "Y" && isTxnBatchRequired === "Y"
//                 ? stage2WalletCreditGlAccountNumber
//                 : "",
//             isStage3TxnPostingAms:
//               isStage3TxnPostingAms === "Y" ? isStage3TxnPostingAms : "N",
//             stage3WalletDebitGlAccountNumber:
//               isStage3TxnPostingAms === "Y" && procesorApplicable === "N"
//                 ? stage3WalletDebitGlAccountNumber
//                 : "",
//             stage3WalletCreditGlAccountNumber:
//               isStage3TxnPostingAms === "Y" && procesorApplicable === "N"
//                 ? stage3WalletCreditGlAccountNumber
//                 : "",
//             isStage3Txn: isProcessBatchRequired,
//             isStage3TxnPostingAtBank: isStage3TxnPostingAtBank,
//             stage3BankDebitGlAccountNumber:
//               isStage3TxnPostingAtBank === "Y" && procesorApplicable === "N"
//                 ? stage3BankDebitGlAccountNumber
//                 : "",
//             stage3BankCreditGlAccountNumber:
//               isStage3TxnPostingAtBank === "Y" && procesorApplicable === "N"
//                 ? stage3BankCreditGlAccountNumber
//                 : "",

//             isMscApplicable: isMscApplicable,
//             // mscType: mscData,
//             mscType:
//               selectedOption1 === null ? "" : selectedOption1.mscTypeData,
//             processorApplicable: procesorApplicable,
//             isMerchantTxnAllowed: isMerchantTxnAllowed,
//             isHoldAmountApplicable: isHoldAmountApplicable,
//             isInterestPayableApplicable: interestPayableApplicable,
//             stage2HoldRelease: stage2HoldRelease,
//             interestPercentage: interestPercent,
//             stage2ProcessorFeesApplicable: stage2ProcessorFeesApplicable,
//             stage2InterestPayablePostingApplicable:
//               stage2InterestPayablePostingApplicable,
//             stage3ProcessorFeesApplicable: stage3ProcessorFeesApplicable,
//             stage3InterestPayablePostingApplicable:
//               stage3InterestPayablePostingApplicable,
//             stage3HoldRelease: stage3HoldRelease,
//             isStage2GlCreditAcc: isStage2GlCreditAcc,
//             stage2CreditAccNo: stage2CreditAccNo,
//             isStage2GlDebitAcc: isStage2GlDebitAcc,
//             stage2DebitAccNo: stage2DebitAccNo,
//             isStage3GlDebitAcc: isStage3GlDebitAcc,
//             isStage3GlCreditAcc: isStage3GlCreditAcc,
//             stage3DebitAccNo: stage3DebitAccNo,
//             stage3CreditAccNo: stage3CreditAccNo,
//             convenienceType:
//               isConvenienceApplicable === "Y"
//                 ? convenienceType.convenienceFeeType
//                 : "",
//             isConvenienceApplicable: isConvenienceApplicable,
//             isLevyFeeApplicable: isLevyFeeApplicable,
//             levyFeeType:
//               isLevyFeeApplicable === "Y" ? levyfeeTypeData.levyFeeType : "",
//           }
//         );
//         if (response.data.code === "S0000") {
//           handleShowSuccess(response.data.message);
//           setError("");
//           handleClick();
//         } else {
//           handleShowError(response.data.message);
//         }
//       } catch (error) {
//         handleShowError(error.response.data.message);
//       }
//     }
//   };

//   const handleClick = () => {
//     setProcessingcode("");
//     setTypeDescription("");
//     setisZeroAmountAllow("");
//     setTypekey("");
//     setstrGLAccountType();
//     setTxnid("");
//     setError("");
//     setstrGLAccountType("");
//     setisTxnBatchRequired("");
//     setisMscApplicable("");
//     setmscData("");
//     setisProcessBatchRequired("");
//     setisStage2Txn("");
//     setisStage3Txn("");
//     setisStage2TxnPostingAtBank("");
//     setstage2BankDebitGlAccountNumber("");
//     setstage2BankCredittGlAccountNumber("");
//     setstage2WalletDebitGlAccountNumber("");
//     setstage2WalletCreditGlAccountNumber("");
//     setisStage3TxnPostingAtBank("");
//     setstage3BankDebitGlAccountNumber("");
//     setstage3BankCreditGlAccountNumber("");
//     setstage3WalletDebitGlAccountNumber("");
//     setstage3WalletCreditGlAccountNumber("");
//     setinterestPercent("");
//     setisConvenienceApplicable("");
//     setisLevyFeeApplicable("");
//   };

//   const StageHandler = (e) => {
//     setisStage2TxnPostingAms(e.target.value);
//     setisStage2ControlTransferIn("");
//     setstage2CreditAccNo("");
//     setstage2DebitAccNo("");
//     setisStage2GlCreditAcc("");
//     setisStage2GlDebitAcc("");
//     isStage2GlDebitAcc("");
//     setAlldata2cr([]);
//     setAlldata2dr([]);

//     //setisStage2ControlTransferIn(e.target.value);
//   };
//   const StageHandler2 = (e) => {
//     setisStage3TxnPostingAms(e.target.value);

//     setisStage3ControlTransferIn("");
//     setisStage3GlCreditAcc("");
//     setisStage3GlDebitAcc("");
//   };

//   const StageHandler3 = (e) => {
//     setisTxnBatchRequired(e.target.value);
//     setisStage2Txn(e.target.value);
//   };

//   const StageHandler4 = (e) => {
//     setisProcessBatchRequired(e.target.value);
//     setisStage2Txn(e.target.value);
//   };

//   const handleOptionChange = (e, statusData) => {
//     setisStage2GlDebitAcc(e.target.value);
//     setCallName(statusData);
//     setstage2DebitAccNo("");
//   };

//   const handleOptionChange6 = (e, statusData) => {
//     setisStage3GlDebitAcc(e.target.value);
//     setAlldata3dr([]);
//     setCallName(statusData);
//     setstage3DebitAccNo("");
//   };

//   const handleOptionChange7 = (e, statusData7) => {
//     setisStage3GlCreditAcc(e.target.value);
//     setCallName(statusData7);

//     setstage3CreditAccNo("");
//   };

//   const handleOptionChange8 = (e, statusData8) => {
//     setisStage2GlCreditAcc(e.target.value);
//     setstage2CreditAccNo("");
//     setCallName(statusData8);
//   };

//   const staging2Handler = (valueData2) => {
//     setisStage2ControlTransferIn(valueData2);
//     setisStage2GlDebitAcc("");
//     setstage2DebitAccNo("");
//     setstage2CreditAccNo("");
//   };

//   const staging3Handler = (valueData) => {
//     setisStage3ControlTransferIn(valueData);
//     setisStage3GlDebitAcc("");
//     setstage3DebitAccNo("");
//     setstage3CreditAccNo("");
//   };

//   const merchantTxnAllowedHandler = (e) => {
//     setisMerchantTxnAllowed(e.target.value);
//     if (e.target.value === "N") {
//       setIsHoldAmountApplicable(e.target.value);
//     }
//   };

//   const mscAllowedHandler = (e) => {
//     setisMscApplicable(e.target.value);
//     if (e.target.value === "N") {
//       setSelectedOption1(null);
//     }
//   };

//   return (
//     <AppLayout>
//       <div className="max-w-full mx-auto h-full">
//         <p className="w-full shadow-md mt-2 bg-blue-200 text-center ">
//           Transaction Type Configuration
//         </p>
//         <form className="" onSubmit={handleSubmit}>
//           <div className="md:col-span-2 lg:col-span-1 bg-white sm:rounded-md  max-h-[27rem] overflow-y-auto ">
//             <div className="w-full shadow-md mt-2 bg-indigo-200 ">
//               <div className="px-4 sm:px-10 rounded-t-lg ">
//                 <div className=" flex  items-center justify-between">
//                   <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
//                     Basic
//                   </p>
//                 </div>
//               </div>
//             </div>
//             <div className="overflow-hidden shadow sm:rounded-md bg-white">
//               <div className=" px-4 py-2 sm:p-2 bg-white">
//                 <div className="grid gap-3 mb-2 px-3 md:grid-cols-4">
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Transaction Type Id{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>

//                     <input
//                       type="text"
//                       id="Transaction Type Id"
//                       value={typeid}
//                       // onChange={(e) => setTxnid(e.target.value)}
//                       onChange={(e) => {
//                         const value = e.target.value;
//                         setTxnid(value);
//                         const regex = /^[0-9]*$/;
//                         if (!regex.test(value)) {
//                           setErrorMessage1(
//                             " Only allow numeric digits"
//                             // "Please enter only numeric values"
//                           );
//                         } else {
//                           setErrorMessage1("");
//                         }
//                         setError("");
//                       }}
//                       onBlur={() => {
//                         if (typeid.length === 0) {
//                           setError("Please enter Transaction Type Id!");
//                           setErrorMessage1("");
//                         }
//                       }}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Transaction Type Id"
//                       autoComplete="off"
//                     />
//                     {error && typeid.length <= 0 ? (
//                       <p className="text-red-500   text-xs font-medium">
//                         Please enter Transaction Type Id!
//                       </p>
//                     ) : (
//                       ""
//                     )}
//                   </div>

//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Transaction Type Keyword
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       type="text"
//                       id="type key"
//                       value={typekey}
//                       onChange={(e) => setTypekey(e.target.value.toUpperCase())}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Transaction Type Keyword"
//                       autoComplete="off"
//                     />
//                     {error && typekey.length <= 0 ? (
//                       <p className="text-red-500   text-xs font-medium">
//                         Please enter Transaction Type Keyword!
//                       </p>
//                     ) : (
//                       ""
//                     )}
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Transaction Type Description{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       type="text"
//                       id="typedescription"
//                       value={typedescription}
//                       onChange={(e) => setTypeDescription(e.target.value)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Transaction Type Description"
//                       autoComplete="off"
//                     />
//                     {error && typedescription.length <= 0 ? (
//                       <p className="text-red-500   text-xs font-medium">
//                         Please enter Transaction Description!
//                       </p>
//                     ) : (
//                       ""
//                     )}
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Processing Code{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       type="text"
//                       id="processingcode"
//                       value={processingcode}
//                       maxLength={6}
//                       minLength={6}
//                       // onChange={(e) => setProcessingcode(e.target.value)}
//                       onChange={(e) => {
//                         const value = e.target.value;
//                         setProcessingcode(value);

//                         const regex = /^[0-9]*$/;
//                         if (!regex.test(value)) {
//                           setErrorMessage(" Only allow numeric digits");
//                         } else {
//                           setErrorMessage("");
//                         }
//                         setError("");
//                       }}
//                       onBlur={() => {
//                         if (processingcode.length === 0) {
//                           setError("Please enter Processing Code!");
//                           setErrorMessage("");
//                         }
//                       }}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Processing Code"
//                       autoComplete="off"
//                     />
//                     {error && processingcode.length <= 0 ? (
//                       <p className="text-red-500   text-xs font-medium">
//                         Please enter Processing Code!
//                       </p>
//                     ) : (
//                       ""
//                     )}
//                   </div>
//                 </div>
//               </div>
//             </div>

//             <div className="w-full shadow-md mt-2 bg-indigo-200">
//               <div className="px-4 sm:px-10 rounded-t-lg ">
//                 <div className=" flex  items-center justify-between">
//                   <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
//                     Additional
//                   </p>
//                 </div>
//               </div>
//             </div>
//             <div className=" shadow sm:rounded-md bg-white">
//               <div className=" px-4 py-2 sm:p-2 bg-white  ">
//                 <div className="grid gap-2 mb-2 px-3  md:grid-cols-3 ">
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Zero Amount Allowed{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       name="isZeroAmountAllow"
//                       id="isZeroAmountAllow"
//                       value={isZeroAmountAllow}
//                       onChange={(e) => setisZeroAmountAllow(e.target.value)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                     >
//                       <option value="N">No</option>
//                       <option value="Y">Yes</option>
//                     </select>
//                   </div>
//                   {isZeroAmountAllow === "N" && (
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         GL Account Type
//                         <span className="text-red-600 px-2">*</span>
//                       </label>
//                       <select
//                         name="strGLAccountType"
//                         id="strGLAccountType"
//                         value={strGLAccountType}
//                         onChange={(e) => setstrGLAccountType(e.target.value)}
//                         className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       >
//                         <option value="">Select</option>
//                         {alldata2.map((data) => (
//                           <option className="capatlize text-md] max-w-[20rem]">
//                             {data.strGLAccountType} -{""}
//                             {data.strGLAccountNumber || "-"}
//                           </option>
//                         ))}
//                       </select>
//                       {error && strGLAccountType.length <= 0 ? (
//                         <p className="text-red-500   text-xs font-medium">
//                           Please Select GL Account Type!
//                         </p>
//                       ) : (
//                         ""
//                       )}
//                     </div>
//                   )}
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Merchant Txn Allowed{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       name="isMerchantTxnAllowed"
//                       id="isMerchantTxnAllowed"
//                       value={isMerchantTxnAllowed}
//                       // onChange={(e) =>
//                       //   setIs_merchant_txn_allowed(e.target.value)
//                       // }
//                       onChange={(e) => merchantTxnAllowedHandler(e)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                     >
//                       <option value="N">No</option>
//                       <option value="Y">Yes</option>
//                     </select>
//                   </div>
//                   {isMerchantTxnAllowed === "Y" && (
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         Hold Amount Applicable{" "}
//                         <span className="text-red-600 px-2">*</span>
//                       </label>
//                       <select
//                         name="isHoldAmountApplicable"
//                         id="isHoldAmountApplicable"
//                         value={isHoldAmountApplicable}
//                         onChange={(e) =>
//                           setIsHoldAmountApplicable(e.target.value)
//                         }
//                         className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       >
//                         <option value="N">No</option>
//                         <option value="Y">Yes</option>
//                       </select>
//                     </div>
//                   )}

//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Interest Payable Applicable{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       name="interestPayableApplicable"
//                       id="interestPayableApplicable"
//                       value={interestPayableApplicable}
//                       onChange={(e) =>
//                         setinterestPayableApplicable(e.target.value)
//                       }
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                     >
//                       <option value="N">No</option>
//                       <option value="Y">Yes</option>
//                     </select>
//                   </div>

//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Interest Percentage{" "}
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       type="text"
//                       id="interestPercent"
//                       value={interestPercent + "%"}
//                       onChange={(e) => {
//                         const inputValue = e.target.value.replace("%", "");
//                         if (
//                           inputValue === "" ||
//                           (parseFloat(inputValue) >= 0 &&
//                             parseFloat(inputValue) <= 100)
//                         ) {
//                           setinterestPercent(inputValue);
//                         }
//                       }}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Percentage"
//                       autoComplete="off"
//                     />
//                     {error && interestPercent.length <= 0 ? (
//                       <p className="text-red-500   text-xs font-medium">
//                         Please Enter Percentage
//                       </p>
//                     ) : (
//                       ""
//                     )}
//                   </div>

//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Txn Batch Required
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       id="isTxnBatchRequired"
//                       name="isTxnBatchRequired"
//                       value={isTxnBatchRequired}
//                       onChange={(e) => StageHandler3(e)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Select Txn batch Required"
//                     >
//                       <option value="N"> No </option>
//                       <option value="Y"> Yes </option>
//                     </select>
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Stage2 Txn
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       id="isStage2Txn"
//                       name="isStage2Txn"
//                       // value={isStage2Txn}
//                       value={isTxnBatchRequired === "Y" ? "Yes" : "No"}
//                       // onChange={(e) => setisStage2Txn(e.target.value)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Stage2 Txn"
//                     />
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Process Batch Required
//                       <span className="text-red-600 px-2">*</span>
//                     </label>

//                     <select
//                       id="isProcessBatchRequired"
//                       name="isProcessBatchRequired"
//                       value={isProcessBatchRequired}
//                       // onChange={(e) =>
//                       //   setisProcessBatchRequired(e.target.value)
//                       // }
//                       onChange={(e) => StageHandler4(e)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder=" select Yes Or No"
//                     >
//                       <option value="N"> No </option>
//                       <option value="Y"> Yes </option>
//                     </select>
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Stage3 Txn
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <input
//                       id="isStage3Txn"
//                       name="isStage3Txn"
//                       // value={isStage2Txn}
//                       value={isProcessBatchRequired === "Y" ? "Yes" : "No"}
//                       //onChange={(e) => setisStage3Txn(e.target.value)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder="Enter Stage2 Txn"
//                     />
//                   </div>
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       MSC Type Applicable
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       id="isMscApplicable"
//                       name="isMscApplicable"
//                       value={isMscApplicable}
//                       onChange={(e) => mscAllowedHandler(e)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder=" select MSC Type"
//                     >
//                       <option value="N"> No </option>
//                       <option value="Y"> Yes </option>
//                     </select>
//                   </div>
//                   {isMscApplicable === "Y" && (
//                     <div>
//                       <label className=" text-xs font-semibold text-gray-700">
//                         MSC Type <span className="text-red-600 px-2">*</span>
//                       </label>
//                       <Select
//                         className=" w-full border  border-gray-500 rounded transition ease-in-out sm:text-xs"
//                         styles={customStyles}
//                         defaultValue={selectedOption1}
//                         onChange={setSelectedOption1}
//                         options={mscAllType}
//                         getOptionLabel={(mscAllType) =>
//                           `${mscAllType.mscTypeData}`
//                         }
//                         getOptionValue={(options) => `${options.mscTypeData}`}
//                       />

//                       {errorMessage ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           {errorMessage}
//                         </p>
//                       ) : error && selectedOption1 === null ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           Please Select MSC Type
//                         </p>
//                       ) : null}
//                     </div>
//                   )}
//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Convenience Fee Applicable
//                       <span className="text-red-600 px-2">*</span>
//                     </label>
//                     <select
//                       id="isConvenienceApplicable"
//                       name="isConvenienceApplicable"
//                       value={isConvenienceApplicable}
//                       onChange={(e) =>
//                         setisConvenienceApplicable(e.target.value)
//                       }
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder=" select Convenience Fee Applicable"
//                     >
//                       <option value="N"> No </option>
//                       <option value="Y"> Yes </option>
//                     </select>
//                   </div>
//                   {isConvenienceApplicable === "Y" && (
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         Convenience Type{" "}
//                         <span className="text-red-600 px-2">*</span>
//                       </label>
//                       <Select
//                         className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
//                         styles={customStyles}
//                         defaultValue={convenienceType}
//                         onChange={setconvenienceType}
//                         options={convenienceTypedata}
//                         getOptionLabel={(convenienceTypedata) =>
//                           `${convenienceTypedata.convenienceFeeType}`
//                         }
//                         getOptionValue={(options) =>
//                           `${options.convenienceFeeType}`
//                         }
//                       />
//                       {errorMessage ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           {errorMessage}
//                         </p>
//                       ) : error && convenienceType === null ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           Please Select Convenience Type
//                         </p>
//                       ) : null}
//                     </div>
//                   )}

//                   <div>
//                     <label
//                       htmlFor="text"
//                       className="block text-xs font-semibold text-gray-700"
//                     >
//                       Levy Fee Applicable
//                       <span className="text-red-600 px-2">*</span>
//                     </label>

//                     <select
//                       id="isLevyFeeApplicable"
//                       name="isLevyFeeApplicable"
//                       value={isLevyFeeApplicable}
//                       onChange={(e) => setisLevyFeeApplicable(e.target.value)}
//                       className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                       placeholder=" select Convenience Fee Applicable"
//                     >
//                       <option value="N"> No </option>
//                       <option value="Y"> Yes </option>
//                     </select>
//                   </div>

//                   {isLevyFeeApplicable === "Y" && (
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         Levy Fee Type{""}
//                         <span className="text-red-600 px-2">*</span>
//                       </label>

//                       <Select
//                         className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
//                         styles={customStyles}
//                         defaultValue={levyfeeTypeData}
//                         onChange={setlevyfeeTypeData}
//                         options={alldataFeeType}
//                         getOptionLabel={(alldataFeeType) =>
//                           `${alldataFeeType.levyFeeType}`
//                         }
//                         getOptionValue={(options) => `${options.levyFeeType}`}
//                       />

//                       {errorMessage ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           {errorMessage}
//                         </p>
//                       ) : error && levyfeeTypeData === null ? (
//                         <p className="text-red-500 text-xs font-medium">
//                           Please Select Levy Fee Type
//                         </p>
//                       ) : null}
//                     </div>
//                   )}

//                   {isProcessBatchRequired === "Y" && (
//                     <div>
//                       <label
//                         htmlFor="text"
//                         className="block text-xs font-semibold text-gray-700"
//                       >
//                         Processor Applicable
//                         <span className="text-red-600 px-2">*</span>
//                       </label>

//                       <select
//                         id="procesorApplicable"
//                         name="procesorApplicable"
//                         value={procesorApplicable}
//                         onChange={(e) => setProcesorApplicable(e.target.value)}
//                         className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                         placeholder=" select MSC Type"
//                       >
//                         <option value="Y">Yes</option>
//                         <option value="N"> No </option>
//                       </select>
//                     </div>
//                   )}
//                 </div>
//               </div>
//             </div>
//             {isTxnBatchRequired === "Y" && (
//               <>
//                 <div className="w-full shadow-md mt-2 bg-indigo-200">
//                   <div className="px-4 sm:px-10 rounded-t-lg ">
//                     <div className=" flex  items-center justify-between">
//                       <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
//                         Stage II
//                       </p>
//                     </div>
//                   </div>
//                 </div>

//                 <div className=" shadow sm:rounded-md bg-white">
//                   <div className=" px-4 py-2 sm:p-2 bg-white  ">
//                     <div className="grid gap-2 mb-2 px-3  md:grid-cols-3 ">
//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Txn Posting At Bank
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           id="isStage2TxnPostingAtBank"
//                           name="isStage2TxnPostingAtBank"
//                           value={isStage2TxnPostingAtBank}
//                           onChange={(e) =>
//                             setisStage2TxnPostingAtBank(e.target.value)
//                           }
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                         >
//                           <option value="N"> No </option>
//                           <option value="Y"> Yes </option>
//                         </select>
//                       </div>
//                       {isStage2TxnPostingAtBank === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Bank Debit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2BankDebitGlAccountNumber"
//                               id="stage2BankDebitGlAccountNumber"
//                               value={stage2BankDebitGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage2BankDebitGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {allbankdata.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.accountType}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage2BankDebitGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Bank Debit GL Account Number
//                               </p>
//                             ) : null}
//                           </div>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Bank Credit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2BankCredittGlAccountNumber"
//                               id="stage2BankCredittGlAccountNumber"
//                               value={stage2BankCredittGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage2BankCredittGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {allbankdata.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.accountType}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage2BankCredittGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Bank Credit GL Account No
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Txn Posting At Ams
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           id="isStage2TxnPostingAms"
//                           name="isStage2TxnPostingAms"
//                           value={isStage2TxnPostingAms}
//                           onChange={(e) => StageHandler(e)}
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                           placeholder=""
//                         >
//                           <option value="N"> No </option>
//                           <option value="Y"> Yes </option>
//                         </select>
//                       </div>

//                       {isStage2TxnPostingAms === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Control Transfer In
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               id="isStage2ControlTransferIn"
//                               name="isStage2ControlTransferIn"
//                               value={isStage2ControlTransferIn}
//                               onChange={(e) => staging2Handler(e.target.value)}
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder=" select Control Txn In"
//                             >
//                               <option value=""> Select</option>
//                               <option value="N"> No </option>
//                               <option value="Y"> Yes </option>
//                             </select>
//                           </div>
//                         </>
//                       )}
//                       {isStage2ControlTransferIn === "N" && (
//                         <>
//                           <div className="grid items-center  md:grid-cols-4  ">
//                             <div className="flex items-center ps-3">
//                               <input
//                                 type="radio"
//                                 name="toppinga"
//                                 value="Y"
//                                 checked={isStage2GlDebitAcc === "Y"}
//                                 onChange={(e) => handleOptionChange(e, false)}
//                                 //checked={value1 === true}
//                                 //onChange={setValue1(false)}
//                                 className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
//                               />
//                               <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
//                                 GL For Debit
//                               </label>
//                             </div>

//                             <input
//                               type="radio"
//                               name="toppingb"
//                               value="N"
//                               checked={isStage2GlDebitAcc === "N"}
//                               onChange={(e) => handleOptionChange(e, true)}
//                               class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
//                             />
//                             <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
//                               Non GL For Debit
//                             </label>
//                           </div>
//                         </>
//                       )}
//                       {isStage2GlDebitAcc === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Debit Account Type
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2DebitAccNo"
//                               id="stage2DebitAccNo"
//                               value={stage2DebitAccNo}
//                               onChange={(e) =>
//                                 setstage2DebitAccNo(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error && stage2DebitAccNo.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Debit Account Type
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       {isStage2GlDebitAcc === "N" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Debit Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <input
//                               type="number"
//                               id="stage2DebitAccNo"
//                               defaultValue={stage2DebitAccNo}
//                               onBlur={(e) => {
//                                 const value = e.target.value;

//                                 setstage2DebitAccNo(value);
//                               }}
//                               className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder="Enter Debit Account No"
//                               autoComplete="off"
//                             />
//                           </div>
//                           {alldata2dr.map((t) => (
//                             <div>
//                               <label
//                                 htmlFor="text"
//                                 className="block text-xs font-semibold text-gray-700"
//                               >
//                                 Debit Account Name
//                               </label>
//                               <input
//                                 type="text"
//                                 id="accountNo "
//                                 value={
//                                   stage2DebitAccNo === ""
//                                     ? ""
//                                     : t.strAccountHolderName
//                                 }
//                                 onClick={Holdername}
//                                 disabled
//                                 className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                                 placeholder="Enter Debit Account Name"
//                                 autoComplete="off"
//                               />
//                             </div>
//                           ))}
//                         </>
//                       )}

//                       {(isStage2ControlTransferIn === "N" ||
//                         isStage2ControlTransferIn === "Y") && (
//                         <>
//                           <div className="grid items-center  md:grid-cols-4  ">
//                             <div className="flex items-center ps-3">
//                               <input
//                                 type="radio"
//                                 name="toppingc"
//                                 value="Y"
//                                 checked={isStage2GlCreditAcc === "Y"}
//                                 onChange={(e) => handleOptionChange8(e, false)}
//                                 //checked={value1 === true}
//                                 //onChange={setValue1(false)}
//                                 className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
//                               />
//                               <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
//                                 GL For Credit
//                               </label>
//                             </div>

//                             <input
//                               type="radio"
//                               name="toppingd"
//                               value="N"
//                               checked={isStage2GlCreditAcc === "N"}
//                               onChange={(e) => handleOptionChange8(e, true)}
//                               class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
//                             />
//                             <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
//                               Non GL For Credit
//                             </label>
//                           </div>
//                         </>
//                       )}

//                       {isStage2GlCreditAcc === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Credit Account Type
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2CreditAccNo"
//                               id="stage2CreditAccNo"
//                               value={stage2CreditAccNo}
//                               onChange={(e) =>
//                                 setstage2CreditAccNo(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error && stage2CreditAccNo.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Credit Account Type
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       {isStage2GlCreditAcc === "N" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Credit Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <input
//                               type="text"
//                               id="stage2CreditAccNo"
//                               defaultValue={stage2CreditAccNo}
//                               onBlur={(e) => {
//                                 const value = e.target.value;
//                                 setstage2CreditAccNo(value);
//                               }}
//                               className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder="Enter Credit Account No"
//                               autoComplete="off"
//                             />
//                           </div>
//                           {alldata2cr.map((t) => (
//                             <div>
//                               <label
//                                 htmlFor="text"
//                                 className="block text-xs font-semibold text-gray-700"
//                               >
//                                 Credit Account Name
//                               </label>
//                               <input
//                                 type="text"
//                                 id="account number1 "
//                                 value={t.strAccountHolderName}
//                                 onClick={Holdername}
//                                 disabled
//                                 className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                                 placeholder="Enter Credit Account Name"
//                                 autoComplete="off"
//                               />
//                             </div>
//                           ))}
//                         </>
//                       )}

//                       {isStage2ControlTransferIn === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Wallet Debit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2WalletDebitGlAccountNumber"
//                               id="stage2WalletDebitGlAccountNumber"
//                               value={stage2WalletDebitGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage2WalletDebitGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage2WalletDebitGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Wallet Debit GL Account No
//                               </p>
//                             ) : null}
//                           </div>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Wallet Credit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2WalletCreditGlAccountNumber"
//                               id="stage2WalletCreditGlAccountNumber"
//                               value={stage2WalletCreditGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage2WalletCreditGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage2WalletCreditGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Wallet Credit GL Account No
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       {isHoldAmountApplicable === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Release Amount{" "}
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2HoldRelease"
//                               id="stage2HoldRelease"
//                               value={stage2HoldRelease}
//                               onChange={(e) =>
//                                 setstage2HoldRelease(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="N">No</option>
//                               <option value="Y">Yes</option>
//                             </select>
//                           </div>
//                         </>
//                       )}

//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Processor Fee Applicable{" "}
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           name="stage2ProcessorFeesApplicable"
//                           id="stage2ProcessorFeesApplicable"
//                           value={stage2ProcessorFeesApplicable}
//                           onChange={(e) =>
//                             setstage2ProcessorFeesApplicable(e.target.value)
//                           }
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                         >
//                           <option value="N">No</option>
//                           <option value="Y">Yes</option>
//                         </select>
//                       </div>
//                       {interestPayableApplicable === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Interest Payable Posting Applicable{" "}
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage2InterestPayablePostingApplicable"
//                               id="stage2InterestPayablePostingApplicable"
//                               value={stage2InterestPayablePostingApplicable}
//                               onChange={(e) =>
//                                 setstage2InterestPayablePostingApplicable(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="N">No</option>
//                               <option value="Y">Yes</option>
//                             </select>
//                           </div>
//                         </>
//                       )}
//                     </div>
//                   </div>
//                 </div>
//               </>
//             )}
//             {isProcessBatchRequired === "Y" && procesorApplicable === "N" && (
//               <>
//                 <div className="w-full shadow-md mt-2 bg-indigo-200">
//                   <div className="px-4 sm:px-10 rounded-t-lg ">
//                     <div className=" flex  items-center justify-between">
//                       <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
//                         Stage III
//                       </p>
//                     </div>
//                   </div>
//                 </div>

//                 <div className="overflow-hidden shadow sm:rounded-md bg-white">
//                   <div className=" px-4 py-2 sm:p-2 bg-white ">
//                     <div className="grid gap-3 mb-2 px-3 mt-1 md:grid-cols-3 ">
//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Txn Posting At Bank
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           id="isStage3TxnPostingAtBank"
//                           name="isStage3TxnPostingAtBank"
//                           value={isStage3TxnPostingAtBank}
//                           onChange={(e) =>
//                             setisStage3TxnPostingAtBank(e.target.value)
//                           }
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                           placeholder="Enter Account Generation Automate"
//                         >
//                           <option value="N"> No </option>
//                           <option value="Y"> Yes </option>
//                         </select>
//                       </div>
//                       {isStage3TxnPostingAtBank === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Bank Debit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>

//                             <select
//                               name="stage3BankDebitGlAccountNumber"
//                               id="stage3BankDebitGlAccountNumber"
//                               value={stage3BankDebitGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage3BankDebitGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {allbankdata.map((data) => (
//                                 <option className="capatlize text-sm] max-w-[20rem]">
//                                   {data.accountType}
//                                 </option>
//                               ))}
//                             </select>

//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage3BankDebitGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Bank Debit GL Account No
//                               </p>
//                             ) : null}
//                           </div>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Bank Credit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>

//                             <select
//                               name="stage3BankCreditGlAccountNumber"
//                               id="stage3BankCreditGlAccountNumber"
//                               value={stage3BankCreditGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage3BankCreditGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {allbankdata.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.accountType}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage3BankCreditGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Bank Credit GL account No
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Txn Posting At Ams
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           id="isStage3TxnPostingAms"
//                           name="isStage3TxnPostingAms"
//                           value={isStage3TxnPostingAms}
//                           onChange={(e) => StageHandler2(e)}
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                           placeholder="Enter Account Generation Automate"
//                         >
//                           <option value="N"> No </option>
//                           <option value="Y"> Yes </option>
//                         </select>
//                         {errorMessage ? (
//                           <p className="text-red-500 text-xs font-medium">
//                             {errorMessage}
//                           </p>
//                         ) : error && isStage3TxnPostingAms.length <= 0 ? (
//                           <p className="text-red-500 text-xs font-medium">
//                             Please Select
//                           </p>
//                         ) : null}
//                       </div>

//                       {isStage3TxnPostingAms === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Control Transfer In
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               id="isStage3ControlTransferIn"
//                               name="isStage3ControlTransferIn"
//                               value={isStage3ControlTransferIn}
//                               // onChange={(e) =>
//                               //   setisStage3ControlTransferIn(e.target.value)
//                               // }
//                               onChange={(e) => staging3Handler(e.target.value)}
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder=" select Control Txn In"
//                             >
//                               <option value=""> Select</option>
//                               <option value="N"> No </option>
//                               <option value="Y"> Yes </option>
//                             </select>
//                           </div>
//                         </>
//                       )}

//                       {isStage3ControlTransferIn === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Wallet Debit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>

//                             <select
//                               name="stage3WalletDebitGlAccountNumber"
//                               id="stage3WalletDebitGlAccountNumber"
//                               value={stage3WalletDebitGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage3WalletDebitGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-sm] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage3WalletDebitGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Wallet Debit GL Account No
//                               </p>
//                             ) : null}
//                           </div>

//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Wallet Credit GL Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>

//                             <select
//                               name="stage3WalletCreditGlAccountNumber"
//                               id="stage3WalletCreditGlAccountNumber"
//                               value={stage3WalletCreditGlAccountNumber}
//                               onChange={(e) =>
//                                 setstage3WalletCreditGlAccountNumber(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-sm] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error &&
//                               stage3WalletCreditGlAccountNumber.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Wallet Credit GL account No
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}

//                       {isStage3ControlTransferIn === "N" && (
//                         <>
//                           <div className="grid items-center  md:grid-cols-4  ">
//                             <div className="flex items-center ps-3">
//                               <input
//                                 type="radio"
//                                 name="toppinge"
//                                 value="Y"
//                                 checked={isStage3GlDebitAcc === "Y"}
//                                 onChange={(e) => handleOptionChange6(e, false)}
//                                 //checked={value1 === true}
//                                 //onChange={setValue1(false)}
//                                 className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
//                               />
//                               <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
//                                 GL For Debit
//                               </label>
//                             </div>
//                             <input
//                               type="radio"
//                               name="toppingf"
//                               value="N"
//                               checked={isStage3GlDebitAcc === "N"}
//                               onChange={(e) => handleOptionChange6(e, true)}
//                               class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
//                             />
//                             <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
//                               Non GL For Debit
//                             </label>
//                           </div>
//                         </>
//                       )}

//                       {isStage3GlDebitAcc === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Debit Account Type
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage3DebitAccNo"
//                               id="stage3DebitAccNo"
//                               value={stage3DebitAccNo}
//                               onChange={(e) =>
//                                 setstage3DebitAccNo(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error && stage3DebitAccNo.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Debit Account Type
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       {isStage3GlDebitAcc === "N" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Debit Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <input
//                               type="number"
//                               id="stage3DebitAccNo"
//                               defaultValue={stage3DebitAccNo}
//                               onBlur={(e) => {
//                                 const value = e.target.value;

//                                 setstage3DebitAccNo(value);
//                               }}
//                               className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder="Enter Debit Account No"
//                               autoComplete="off"
//                             />
//                           </div>
//                           {alldata3dr.map((t) => (
//                             <div>
//                               <label
//                                 htmlFor="text"
//                                 className="block text-xs font-semibold text-gray-700"
//                               >
//                                 Debit Account Name
//                               </label>
//                               <input
//                                 type="text"
//                                 id="accountnumber2 "
//                                 value={
//                                   stage3DebitAccNo === ""
//                                     ? ""
//                                     : t.strAccountHolderName
//                                 }
//                                 onClick={Holdername}
//                                 disabled
//                                 className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                                 placeholder="Enter Debit Account Name"
//                                 autoComplete="off"
//                               />
//                             </div>
//                           ))}
//                         </>
//                       )}

//                       {(isStage3ControlTransferIn === "N" ||
//                         isStage3ControlTransferIn === "Y") && (
//                         <>
//                           <div className="grid items-center  md:grid-cols-4  ">
//                             <div className="flex items-center ps-3">
//                               <input
//                                 type="radio"
//                                 name="toppingh"
//                                 value="Y"
//                                 checked={isStage3GlCreditAcc === "Y"}
//                                 onChange={(e) => handleOptionChange7(e, false)}
//                                 //checked={value1 === true}
//                                 //onChange={setValue1(false)}
//                                 className="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500"
//                               />
//                               <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
//                                 GL For Credit
//                               </label>
//                             </div>

//                             <input
//                               type="radio"
//                               name="toppingj"
//                               value="N"
//                               checked={isStage3GlCreditAcc === "N"}
//                               onChange={(e) => handleOptionChange7(e, true)}
//                               class="w-4 h-4 text-blue-600 bg-gray-100 border-gray-300 focus:ring-blue-500 dark:focus:ring-blue-600 dark:ring-offset-gray-700 dark:focus:ring-offset-gray-700 focus:ring-2 dark:bg-gray-600 dark:border-gray-500 ml-10"
//                             />
//                             <label class="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ">
//                               Non GL For Credit
//                             </label>
//                           </div>
//                         </>
//                       )}

//                       {isStage3GlCreditAcc === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Credit Account Type
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage3CreditAccNo"
//                               id="stage3CreditAccNo"
//                               value={stage3CreditAccNo}
//                               onChange={(e) =>
//                                 setstage3CreditAccNo(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="">Select</option>
//                               {alldata2.map((data) => (
//                                 <option className="capatlize text-md] max-w-[20rem]">
//                                   {data.strGLAccountType} -{""}
//                                   {data.strGLAccountNumber || "-"}
//                                 </option>
//                               ))}
//                             </select>
//                             {errorMessage ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 {errorMessage}
//                               </p>
//                             ) : error && stage3CreditAccNo.length <= 0 ? (
//                               <p className="text-red-500 text-xs font-medium">
//                                 Please Select Credit Account Type
//                               </p>
//                             ) : null}
//                           </div>
//                         </>
//                       )}
//                       {isStage3GlCreditAcc === "N" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Credit Account No
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <input
//                               type="number5"
//                               id="stage3CreditAccNo"
//                               defaultValue={stage3CreditAccNo}
//                               onBlur={(e) => {
//                                 const value = e.target.value;
//                                 setstage3CreditAccNo(value);
//                               }}
//                               className="block [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                               placeholder="Enter Credit Account No"
//                               autoComplete="off"
//                             />
//                           </div>
//                           {alldata3cr.map((t) => (
//                             <div>
//                               <label
//                                 htmlFor="text"
//                                 className="block text-xs font-semibold text-gray-700"
//                               >
//                                 Credit Account Name
//                               </label>
//                               <input
//                                 type="text"
//                                 id="nane9"
//                                 value={t.strAccountHolderName}
//                                 onClick={Holdername}
//                                 disabled
//                                 className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                                 placeholder="Enter Credit Account Name"
//                                 autoComplete="off"
//                               />
//                             </div>
//                           ))}
//                         </>
//                       )}

//                       {isHoldAmountApplicable === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Release Amount
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage3HoldRelease"
//                               id="stage3HoldRelease"
//                               value={stage3HoldRelease}
//                               onChange={(e) =>
//                                 setstage3HoldRelease(e.target.value)
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="N">No</option>
//                               <option value="Y">Yes</option>
//                             </select>
//                           </div>
//                         </>
//                       )}
//                       <div>
//                         <label
//                           htmlFor="text"
//                           className="block text-xs font-semibold text-gray-700"
//                         >
//                           Processor Fee Applicable
//                           <span className="text-red-600 px-2">*</span>
//                         </label>
//                         <select
//                           name="stage3ProcessorFeesApplicable"
//                           id="stage3ProcessorFeesApplicable"
//                           value={stage3ProcessorFeesApplicable}
//                           onChange={(e) =>
//                             setstage3ProcessorFeesApplicable(e.target.value)
//                           }
//                           className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                         >
//                           <option value="N">No</option>
//                           <option value="Y">Yes</option>
//                         </select>
//                       </div>
//                       {interestPayableApplicable === "Y" && (
//                         <>
//                           <div>
//                             <label
//                               htmlFor="text"
//                               className="block text-xs font-semibold text-gray-700"
//                             >
//                               Interest Payable Posting Applicable
//                               <span className="text-red-600 px-2">*</span>
//                             </label>
//                             <select
//                               name="stage3InterestPayablePostingApplicable"
//                               id="stage3InterestPayablePostingApplicable"
//                               value={stage3InterestPayablePostingApplicable}
//                               onChange={(e) =>
//                                 setstage3InterestPayablePostingApplicable(
//                                   e.target.value
//                                 )
//                               }
//                               className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
//                             >
//                               <option value="N">No</option>
//                               <option value="Y">Yes</option>
//                             </select>
//                           </div>
//                         </>
//                       )}
//                     </div>
//                   </div>
//                 </div>
//               </>
//             )}
//           </div>
//           <div className="bg-gray-100 px-4 py-1 text-right sm:px-6 relative">
//             <button
//               type="submit"
//               data-modal-toggle="defaultModal"
//               className="bg-blue-500 hover:bg-blue-700 focus:ring-2 focus:ring-blue-800 focus:ring-offset-2 text-white text-sm   py-1 px-2 border border-blue-700 rounded"
//             >
//               Submit
//             </button>
//             <button
//               type="button"
//               onClick={handleClick}
//               className="bg-red-500 hover:bg-red-700 focus:ring-2 focus:ring-red-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-red-700 rounded"
//             >
//               Clear
//             </button>
//           </div>
//         </form>
//       </div>

//       {showAlert && (
//         <CustomAlert
//           title={alertTitle}
//           message={alertMessage}
//           type={alertType}
//           onClose={handleCloseAlert}
//         />
//       )}
//       {/* </div> */}
//     </AppLayout>
//   );
// }
