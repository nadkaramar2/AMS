import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import { useNavigate, useLocation } from "react-router-dom";
import CustomAlert from "../../layout/CustomAlert";
import Select from "react-select";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";

var apiUtils = new ApiUtils();
export default function CreateTxntype() {
  const navigate = useNavigate();
  const location = useLocation();
  const data = location.state;
  const strTxnTypeKeyWord = data.mt;
  // suggested dropdown
  const [levyfeeTypeData, setlevyfeeTypeData] = useState(null);
  const [convenienceType, setconvenienceType] = useState(null);
  const [selectedOption1, setSelectedOption1] = useState(null);
  const [selectedWellet2Debit, setSelectedWellet2Debit] = useState(null);
  const [selectedWellet2Credit, setSelectedWellet2Credit] = useState(null);
  const [selected2CreditNo, setSelected2CreditNo] = useState(null);
  const [selected2DebitNo, setSelected2DebitNo] = useState(null);
  const [selected3CreditNo, setSelected3CreditNo] = useState(null);
  const [selected3DebitNo, setSelected3DebitNo] = useState(null);
  const [selectedWellet3Debit, setSelectedWellet3Debit] = useState(null);
  const [selectedWellet3Credit, setSelectedWellet3Credit] = useState(null);
  const [allowCommonMontraId, setallowCommonMontraId] = useState("N");

  const customStyles = {
    control: (base) => ({
      ...base,
      height: 28,
      minHeight: 25,
    }),
  };
  const [typeid, setTxnid] = useState("");
  const [typekey, setTypekey] = useState("");
  const [typedescription, setTypeDescription] = useState("");
  const [processingcode, setProcessingcode] = useState("");
  const [alldata2, setalldata2] = useState([]);
  const [allbankdata, setallbankdata] = useState([]);
  const [mscAllType, setmscAllType] = useState([]);
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  const [alertType, setAlertType] = useState("");
  const [procesorApplicable, setProcesorApplicable] = useState("Y");
  // const [isControlTransferIn, setisControlTransferIn] = useState("");
  const [isStage3ControlTransferIn, setisStage3ControlTransferIn] =
    useState("");

  useState("");
  const [isStage2ControlTransferIn, setisStage2ControlTransferIn] =
    useState("");
  const [isZeroAmountAllow, setisZeroAmountAllow] = useState("");
  const [strGLAccountType, setstrGLAccountType] = useState(null);
  const [isTxnBatchRequired, setisTxnBatchRequired] = useState("");
  const [isMscApplicable, setisMscApplicable] = useState("");
  const [isProcessBatchRequired, setisProcessBatchRequired] = useState("");
  const [isStage2Txn, setisStage2Txn] = useState("");
  const [isStage3Txn, setisStage3Txn] = useState("");
  const [isStage2TxnPostingAtBank, setisStage2TxnPostingAtBank] = useState("");
  const [isStage2TxnPostingAms, setisStage2TxnPostingAms] = useState("");
  const [isStage3TxnPostingAtBank, setisStage3TxnPostingAtBank] = useState("");
  const [isStage3TxnPostingAms, setisStage3TxnPostingAms] = useState("");
  const [stage3BankDebitGlAccountNumber, setstage3BankDebitGlAccountNumber] =
    useState("");
  const [stage3BankCreditGlAccountNumber, setstage3BankCreditGlAccountNumber] =
    useState("");
  const [stage2BankDebitGlAccountNumber, setstage2BankDebitGlAccountNumber] =
    useState("");
  const [
    stage2BankCredittGlAccountNumber,
    setstage2BankCredittGlAccountNumber,
  ] = useState("");
  const [
    stage3WalletDebitGlAccountNumber,
    setstage3WalletDebitGlAccountNumber,
  ] = useState("");
  const [
    stage3WalletCreditGlAccountNumber,
    setstage3WalletCreditGlAccountNumber,
  ] = useState("");

  const [isMerchantTxnAllowed, setisMerchantTxnAllowed] = useState("N");
  const [isHoldAmountApplicable, setIsHoldAmountApplicable] = useState("N");

  //start
  const [isInterestPayableApplicable, setisInterestPayableApplicable] =
    useState("N");

  const [stage2HoldRelease, setstage2HoldRelease] = useState("N");
  const [stage3HoldRelease, setstage3HoldRelease] = useState("N");
  const [interestPercentage, setinterestPercentage] = useState("");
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
  const [isStage2GlCreditAcc, setisStage2GlCreditAcc] = useState("");
  const [stage2CreditAccNo, setstage2CreditAccNo] = useState("");
  const [isStage2GlDebitAcc, setisStage2GlDebitAcc] = useState("");
  const [stage2DebitAccNo, setstage2DebitAccNo] = useState("");
  const [isStage3GlDebitAcc, setisStage3GlDebitAcc] = useState("");
  const [isStage3GlCreditAcc, setisStage3GlCreditAcc] = useState("");
  const [stage3DebitAccNo, setstage3DebitAccNo] = useState("");
  const [stage3CreditAccNo, setstage3CreditAccNo] = useState("");
  const [isConvenienceApplicable, setisConvenienceApplicable] = useState("N");
  const [convenienceTypedata, setconvenienceTypeData] = useState("");
  const [isLevyFeeApplicable, setisLevyFeeApplicable] = useState("N");
  const [alldataFeeType, setalldataFeeType] = useState([]);
  const [trantype, setTrantype] = useState({});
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
    if (stage2DebitAccNo !== "" && callName === true) {
      Holdername(stage2DebitAccNo, "2dr");
    }
    if (stage2CreditAccNo !== "" && callName === true) {
      Holdername(stage2CreditAccNo, "2cr");
    }
    if (stage3DebitAccNo !== "" && callName === true) {
      Holdername(stage3DebitAccNo, "3dr");
    }
    if (stage3CreditAccNo !== "" && callName === true) {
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
      }
      if (response.data.code === "S0000" && setParam === "3dr") {
        setAlldata3dr(response.data.accountInfoList);
      } else if (response.data.code === "S0000" && setParam === "3cr") {
        setAlldata3cr(response.data.accountInfoList);
      } else {
        // handleShowError("Account Number " + response.data.message);
      }
    } catch (error) {
      handleShowError("Account Number " + error.response.data.message);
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

  // Levy fee Type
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
    getTxnTypeData();
  }, []);

  const getTxnTypeData = async () => {
    try {
      const plainRequest = {
        strTxnTypeKeyWord: strTxnTypeKeyWord,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getTxnTypeData,
        plainRequest
      );

      if (response.data.code === "S0000") {
        setTxnid(response.data.transactionTypeModelData);
        setTxnid(response.data.transactionTypeModelData.strTxnTypeId);
        setTypekey(response.data.transactionTypeModelData);
        setTypekey(response.data.transactionTypeModelData.strTxnTypeKeyWord);
        setTypeDescription(
          response.data.transactionTypeModelData.strTxnTypeDescrp
        );
        setProcessingcode(
          response.data.transactionTypeModelData.strProcessingCode
        );
        // New Keys

        setProcesorApplicable(
          response.data.transactionTypeModelData.processorApplicable
        );

        setstage3InterestPayablePostingApplicable(
          response.data.transactionTypeModelData
            .stage3InterestPayablePostingApplicable
        );

        setstage2InterestPayablePostingApplicable(
          response.data.transactionTypeModelData
            .stage2InterestPayablePostingApplicable
        );

        setisInterestPayableApplicable(
          response.data.transactionTypeModelData.isInterestPayableApplicable
        );
        if (
          response.data.transactionTypeModelData.interestPercentage ===
          undefined
        ) {
          setinterestPercentage("");
        } else {
          setinterestPercentage(
            response.data.transactionTypeModelData.interestPercentage
          );
        }
        setstage2ProcessorFeesApplicable(
          response.data.transactionTypeModelData.stage2ProcessorFeesApplicable
        );
        setstage3ProcessorFeesApplicable(
          response.data.transactionTypeModelData.stage3ProcessorFeesApplicable
        );

        setinterestPercentage(
          response.data.transactionTypeModelData.interestPercentage
        );
        setIsHoldAmountApplicable(
          response.data.transactionTypeModelData.IsHoldAmountApplicable
        );
        setstage2HoldRelease(
          response.data.transactionTypeModelData.stage2HoldRelease
        );
        setstage3HoldRelease(
          response.data.transactionTypeModelData.stage3HoldRelease
        );

        // start
        if (
          response.data.transactionTypeModelData.levyFeeType === undefined ||
          response.data.transactionTypeModelData.levyFeeType === null
        ) {
          setlevyfeeTypeData(null);
        } else {
          setlevyfeeTypeData({
            levyFeeType: response.data.transactionTypeModelData.levyFeeType,
          });
        }

        setisLevyFeeApplicable(
          response.data.transactionTypeModelData.isLevyFeeApplicable
        );

        setallowCommonMontraId(
          response.data.transactionTypeModelData.allowCommonMontraId
        );

        // End
        //
        if (
          response.data.transactionTypeModelData.conveniencefeeType ===
          undefined
        ) {
          setconvenienceType(null);
        } else {
          setconvenienceType({
            convenienceFeeType:
              response.data.transactionTypeModelData.conveniencefeeType,
          });
        }
        setisConvenienceApplicable(
          response.data.transactionTypeModelData.isConvenienceApplicable
        );

        //
        setisMerchantTxnAllowed(
          response.data.transactionTypeModelData.isMerchantTxnAllowed
        );
        setIsHoldAmountApplicable(
          response.data.transactionTypeModelData.isHoldAmountApplicable
        );

        setisStage2ControlTransferIn(
          response.data.transactionTypeModelData.isStage2ControlTransferIn
        );
        setisStage3ControlTransferIn(
          response.data.transactionTypeModelData.isStage3ControlTransferIn
        );

        setisStage2GlDebitAcc(
          response.data.transactionTypeModelData.isStage2GlDebitAcc
        );
        setCallName(false);
        setstage2DebitAccNo(
          response.data.transactionTypeModelData.stage2DebitAccNo
        );
        setisStage2GlCreditAcc(
          response.data.transactionTypeModelData.isStage2GlCreditAcc
        );
        if (response.data.transactionTypeModelData.stage2CreditAccNo !== "") {
          setstage2CreditAccNo(
            response.data.transactionTypeModelData.stage2CreditAccNo
          );
          setCallName(true);
        }
        setisStage3GlDebitAcc(
          response.data.transactionTypeModelData.isStage3GlDebitAcc
        );
        setstage3DebitAccNo(
          response.data.transactionTypeModelData.stage3DebitAccNo
        );

        setisStage3GlCreditAcc(
          response.data.transactionTypeModelData.isStage3GlCreditAcc
        );

        setstage3CreditAccNo(
          response.data.transactionTypeModelData.stage3CreditAccNo
        );

        setstage3WalletDebitGlAccountNumber(
          response.data.transactionTypeModelData
            .stage3WalletDebitGlAccountNumber
        );
        setstage3WalletCreditGlAccountNumber(
          response.data.transactionTypeModelData
            .stage3WalletCreditGlAccountNumber
        );

        // End
        setTrantype(response.data.transactionTypeModelData);
        setisZeroAmountAllow(
          response.data.transactionTypeModelData.isZeroAmountAllow
        );
        if (response.data.transactionTypeModelData.isZeroAmountAllow === "N") {
          setstrGLAccountType({
            strGLAccountType:
              response.data.transactionTypeModelData.strGLAccountType,
            strGLAccountNumber:
              response.data.transactionTypeModelData.strGLAccountNo,
          });
        }

        setisTxnBatchRequired(
          response.data.transactionTypeModelData.isTxnBatchRequired
        );
        if (response.data.transactionTypeModelData.isMscApplicable === "Y") {
          setSelectedOption1({
            mscTypeData: response.data.transactionTypeModelData.mscType,
          });
        }

        setisMscApplicable(
          response.data.transactionTypeModelData.isMscApplicable
        );
        setisProcessBatchRequired(
          response.data.transactionTypeModelData.isProcessBatchRequired
        );
        setisStage2Txn(response.data.transactionTypeModelData.isStage2Txn);
        setisStage3Txn(response.data.transactionTypeModelData.isStage3Txn);
        setisStage2TxnPostingAtBank(
          response.data.transactionTypeModelData.isStage2TxnPostingAtBank
        );
        setisStage2TxnPostingAms(
          response.data.transactionTypeModelData.isStage2TxnPostingAms
        );
        setisStage3TxnPostingAtBank(
          response.data.transactionTypeModelData.isStage3TxnPostingAtBank
        );
        setisStage3TxnPostingAms(
          response.data.transactionTypeModelData.isStage3TxnPostingAms
        );

        //

        if (
          response.data.transactionTypeModelData.isStage2TxnPostingAtBank ===
          "N"
        ) {
          setstage2BankDebitGlAccountNumber("");
          setstage2BankCredittGlAccountNumber("");
        } else {
          setstage2BankDebitGlAccountNumber(
            response.data.transactionTypeModelData
              .stage2BankDebitGlAccountNumber
          );
          setstage2BankCredittGlAccountNumber(
            response.data.transactionTypeModelData
              .stage2BankCredittGlAccountNumber
          );
        }
        //start
        if (
          response.data.transactionTypeModelData.isStage2ControlTransferIn ===
          "N"
        ) {
          //setstage2WalletDebitGlAccountNumber("");
          setSelected2DebitNo({
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage2DebitAccNo.split(
                "-"
              )[1],
            strGLAccountType:
              response.data.transactionTypeModelData.stage2DebitAccNo.split(
                "-"
              )[0],
          });
        }
        if (
          response.data.transactionTypeModelData.stage2CreditAccNo !==
            undefined &&
          response.data.transactionTypeModelData.stage2CreditAccNo !== ""
        ) {
          setSelected2CreditNo({
            strGLAccountType:
              response.data.transactionTypeModelData.stage2CreditAccNo.split(
                "-"
              )[0],
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage2CreditAccNo.split(
                "-"
              )[1],
          });
        }

        // End
        // start
        if (
          response.data.transactionTypeModelData.isStage3ControlTransferIn ===
          "N"
        ) {
          // stage3WalletDebitGlAccountNumber("");
          // stage3WalletCreditGlAccountNumber("");
          setSelected3DebitNo({
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage3DebitAccNo.split(
                "-"
              )[1],
            strGLAccountType:
              response.data.transactionTypeModelData.stage3DebitAccNo.split(
                "-"
              )[0],
          });
        }

        if (
          response.data.transactionTypeModelData.stage3CreditAccNo !==
            undefined &&
          response.data.transactionTypeModelData.stage3CreditAccNo !== ""
        ) {
          setSelected3CreditNo({
            strGLAccountType:
              response.data.transactionTypeModelData.stage3CreditAccNo.split(
                "-"
              )[0],
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage3CreditAccNo.split(
                "-"
              )[1],
          });
        }

        // End

        if (
          response.data.transactionTypeModelData.isStage3ControlTransferIn ===
          "Y"
        ) {
          setSelectedWellet3Debit({
            strGLAccountType:
              response.data.transactionTypeModelData.stage3WalletDebitGlAccountNumber.split(
                "-"
              )[0],
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage3WalletDebitGlAccountNumber.split(
                "-"
              )[1],
          });
        }
        if (
          response.data.transactionTypeModelData
            .stage3WalletCreditGlAccountNumber !== undefined &&
          response.data.transactionTypeModelData
            .stage3WalletCreditGlAccountNumber !== ""
        ) {
          setSelectedWellet3Credit({
            strGLAccountType:
              response.data.transactionTypeModelData.stage3WalletCreditGlAccountNumber.split(
                "-"
              )[0],
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage3WalletCreditGlAccountNumber.split(
                "-"
              )[1],
          });
        }

        //

        if (
          response.data.transactionTypeModelData.isStage2ControlTransferIn ===
          "Y"
        ) {
          setSelectedWellet2Debit({
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage2WalletDebitGlAccountNumber.split(
                "-"
              )[1],
            strGLAccountType:
              response.data.transactionTypeModelData.stage2WalletDebitGlAccountNumber.split(
                "-"
              )[0],
          });
        }
        if (
          response.data.transactionTypeModelData
            .stage2WalletCreditGlAccountNumber !== undefined &&
          response.data.transactionTypeModelData
            .stage2WalletCreditGlAccountNumber !== ""
        ) {
          setSelectedWellet2Credit({
            strGLAccountType:
              response.data.transactionTypeModelData.stage2WalletCreditGlAccountNumber.split(
                "-"
              )[0],
            strGLAccountNumber:
              response.data.transactionTypeModelData.stage2WalletCreditGlAccountNumber.split(
                "-"
              )[1],
          });
        }
        if (
          response.data.transactionTypeModelData.isStage3TxnPostingAtBank ===
          "N"
        ) {
          setstage3BankCreditGlAccountNumber("");
          setstage3BankDebitGlAccountNumber("");
        } else {
          setstage3BankCreditGlAccountNumber(
            response.data.transactionTypeModelData
              .stage3BankCreditGlAccountNumber
          );
          setstage3BankDebitGlAccountNumber(
            response.data.transactionTypeModelData
              .stage3BankDebitGlAccountNumber
          );
        }
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      typeid === "" ||
      typeid.length === 0 ||
      interestPercentage === "" ||
      interestPercentage.length === 0
    ) {
      setError(true);
    } else if (
      isStage2ControlTransferIn === "Y" &&
      selectedWellet2Debit === null
    ) {
      setError(true);
    } else if (
      isStage3ControlTransferIn === "Y" &&
      selectedWellet3Debit === null
    ) {
      setError(true);
    } else if (
      isStage2TxnPostingAtBank === "Y" &&
      (stage2BankDebitGlAccountNumber === "" ||
        stage2BankCredittGlAccountNumber === "")
    ) {
      setError(true);
    } else if (isMscApplicable === "N" && selectedOption1 !== null) {
      setError(true);
    } else if (isConvenienceApplicable === "Y" && convenienceType === "") {
      setError(true);
    } else if (isLevyFeeApplicable === "Y" && levyfeeTypeData === "") {
      setError(true);
    } else if (isZeroAmountAllow === "N" && strGLAccountType === "") {
      setError(true);
    } else if (
      isStage3TxnPostingAtBank === "Y" &&
      (stage3BankDebitGlAccountNumber === "" ||
        stage3BankCreditGlAccountNumber === "")
    ) {
      setError(true);
    } else if (
      stage2HoldRelease === "Y" &&
      stage3HoldRelease === "Y" &&
      isHoldAmountApplicable === "Y"
    ) {
      setError(true);
      alert("Release Amount for Stage II and Stage III cannot be same");
    } else if (
      stage2ProcessorFeesApplicable === stage3ProcessorFeesApplicable &&
      isTxnBatchRequired === "Y" &&
      procesorApplicable === "N"
    ) {
      alert(
        "Processor Fees from Stage II and Stage III Not Yes And Not No at the same Time"
      );
    } else {
      try {
        const plainRequest = {
          strParticipantId: participantID,
          strTxnTypeKeyWord: strTxnTypeKeyWord,
          isZeroAmountAllow: isZeroAmountAllow,
          isTxnBatchRequired: isTxnBatchRequired,
          // isControlTransferIn: isControlTransferIn,
          isStage2ControlTransferIn: isStage2ControlTransferIn,
          isStage3ControlTransferIn: isStage3ControlTransferIn,
          isProcessBatchRequired: isProcessBatchRequired,
          strGLAccountType:
            isZeroAmountAllow === "N"
              ? strGLAccountType.strGLAccountType +
                "-" +
                strGLAccountType.strGLAccountNumber
              : "",
          isStage2Txn: isTxnBatchRequired,
          isStage2TxnPostingAtBank: isStage2TxnPostingAtBank,
          stage2BankDebitGlAccountNumber:
            isStage2TxnPostingAtBank === "Y"
              ? stage2BankDebitGlAccountNumber
              : "",
          stage2BankCredittGlAccountNumber:
            isStage2TxnPostingAtBank === "Y"
              ? stage2BankCredittGlAccountNumber
              : "",
          isStage2TxnPostingAms: isStage2TxnPostingAms,
          stage2WalletDebitGlAccountNumber:
            isStage2TxnPostingAms === "Y" && isStage2ControlTransferIn === "Y"
              ? selectedWellet2Debit.strGLAccountType +
                "-" +
                selectedWellet2Debit.strGLAccountNumber
              : "",
          stage2WalletCreditGlAccountNumber:
            isStage2TxnPostingAms === "Y" && isStage2ControlTransferIn === "Y"
              ? selectedWellet2Credit.strGLAccountType +
                "-" +
                selectedWellet2Credit.strGLAccountNumber
              : "",
          isStage3TxnPostingAms:
            isStage3TxnPostingAms === "Y" ? isStage3TxnPostingAms : "N",
          stage3WalletDebitGlAccountNumber:
            isStage3TxnPostingAms === "Y" && isStage3ControlTransferIn === "Y"
              ? selectedWellet3Debit.strGLAccountType +
                "-" +
                selectedWellet3Debit.strGLAccountNumber
              : "",
          stage3WalletCreditGlAccountNumber:
            isStage3TxnPostingAms === "Y" && isStage3ControlTransferIn === "Y"
              ? selectedWellet3Credit.strGLAccountType +
                "-" +
                selectedWellet3Credit.strGLAccountNumber
              : "",
          isStage3Txn: isProcessBatchRequired,
          isStage3TxnPostingAtBank: isStage3TxnPostingAtBank,
          stage3BankDebitGlAccountNumber:
            isStage3TxnPostingAtBank === "Y"
              ? stage3BankDebitGlAccountNumber
              : "",
          stage3BankCreditGlAccountNumber:
            isStage3TxnPostingAtBank === "Y"
              ? stage3BankCreditGlAccountNumber
              : "",
          isMscApplicable: isMscApplicable,
          mscType: selectedOption1 === null ? "" : selectedOption1.mscTypeData,
          processorApplicable: procesorApplicable,
          isMerchantTxnAllowed: isMerchantTxnAllowed,
          isHoldAmountApplicable: isHoldAmountApplicable,
          isInterestPayableApplicable: isInterestPayableApplicable,
          stage2HoldRelease: stage2HoldRelease,
          interestPercentage: interestPercentage,
          stage2ProcessorFeesApplicable: stage2ProcessorFeesApplicable,
          stage2InterestPayablePostingApplicable:
            stage2InterestPayablePostingApplicable,
          stage3ProcessorFeesApplicable: stage3ProcessorFeesApplicable,
          stage3InterestPayablePostingApplicable:
            stage3InterestPayablePostingApplicable,
          stage3HoldRelease: stage3HoldRelease,
          isStage2GlCreditAcc: isStage2GlCreditAcc,
          stage2CreditAccNo:
            isStage2GlCreditAcc === "Y" && selected2CreditNo !== null
              ? selected2CreditNo.strGLAccountType +
                "-" +
                selected2CreditNo.strGLAccountNumber
              : stage2CreditAccNo,
          isStage2GlDebitAcc: isStage2GlDebitAcc,
          stage2DebitAccNo:
            isStage2GlDebitAcc === "Y" && selected2DebitNo !== null
              ? selected2DebitNo.strGLAccountType +
                "-" +
                selected2DebitNo.strGLAccountNumber
              : stage2DebitAccNo,
          isStage3GlDebitAcc: isStage3GlDebitAcc,
          isStage3GlCreditAcc: isStage3GlCreditAcc,
          stage3DebitAccNo:
            isStage3GlDebitAcc === "Y" && selected3DebitNo !== null
              ? selected3DebitNo.strGLAccountType +
                "-" +
                selected3DebitNo.strGLAccountNumber
              : stage3DebitAccNo,
          stage3CreditAccNo:
            selected3CreditNo !== null && isStage3GlCreditAcc === "Y"
              ? selected3CreditNo.strGLAccountType +
                "-" +
                selected3CreditNo.strGLAccountNumber
              : stage3CreditAccNo,
          conveniencefeeType:
            isConvenienceApplicable === "Y"
              ? convenienceType.convenienceFeeType
              : "",
          isConvenienceApplicable: isConvenienceApplicable,
          isLevyFeeApplicable: isLevyFeeApplicable,
          levyFeeType:
            isLevyFeeApplicable === "Y" ? levyfeeTypeData.levyFeeType : "",
          allowCommonMontraId: allowCommonMontraId,
        };
        const response = await apiUtils.getPost(
          ApiPathName.updateTxnTypeCreationdata,
          plainRequest
        );

        if (response.data.code === "S0000") {
          handleShowSuccess(response.data.message);
          setError("");
          navigate("/view-transaction-type");
        } else {
          handleShowError(response.data.message);
        }
      } catch (error) {
        handleShowError(
          "Sorry, the Server is Under Maintenance. Please try again later"
        );
      }
    }
  };

  // };

  const StageHandler = (e) => {
    setisStage2TxnPostingAms(e.target.value);
    setisStage2ControlTransferIn("");
    setstage2CreditAccNo("");
    setstage2DebitAccNo("");
    setisStage2GlCreditAcc("");
    setisStage2GlDebitAcc("");
    isStage2GlDebitAcc("");
    setAlldata2cr([]);
    setAlldata2dr([]);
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
    if (e.target.value === "N") {
      setstage2ProcessorFeesApplicable(e.target.value);
      StageHandler(e);
    }
  };
  const StageHandler4 = (e) => {
    setisProcessBatchRequired(e.target.value);
    setisStage2Txn(e.target.value);
  };
  const handleOptionChange = (e, statusData) => {
    setisStage2GlDebitAcc(e.target.value);
    setAlldata2dr([]);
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
    //setstage2WalletDebitGlAccountNumber("");
    //setstage2WalletCreditGlAccountNumber("");
    setSelectedWellet2Debit(null);
    setSelectedWellet2Credit(null);
  };

  const staging3Handler = (valueData) => {
    setisStage3ControlTransferIn(valueData);
    setisStage3GlDebitAcc("");
    setstage3DebitAccNo("");
    setstage3CreditAccNo("");
    setSelectedWellet3Credit(null);
    setSelectedWellet3Debit(null);
    // setstage3WalletDebitGlAccountNumber("");
    // setstage3WalletCreditGlAccountNumber("");
  };

  const Stage2TxnAtAMSHandler = (e) => {
    setisStage2TxnPostingAtBank(e.target.value);
    if (e.target.value === "N") {
      setstage2BankCredittGlAccountNumber("");
      setstage2BankDebitGlAccountNumber("");
    }
  };
  const Stage3TxnAtAMSHandler = (e) => {
    setisStage3TxnPostingAtBank(e.target.value);
    if (e.target.value === "N") {
      setstage3BankCreditGlAccountNumber("");
      setstage3BankDebitGlAccountNumber("");
    }
  };
  const merchantTxnAllowedHandler = (e) => {
    setisMerchantTxnAllowed(e.target.value);
    if (e.target.value === "N") {
      setIsHoldAmountApplicable(e.target.value);
    }
  };
  const mscAllowedHandler = (e) => {
    setisMscApplicable(e.target.value);
    if (e.target.value === "N") {
      setSelectedOption1(null);
    }
  };

  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <p className="w-full shadow-md mt-2 bg-blue-800 text-center  text-white">
          Update Transaction Type Configuration
        </p>
        <form className="" onSubmit={handleSubmit}>
          <div className="md:col-span-2 lg:col-span-1 bg-white sm:rounded-md overflow-auto max-h-[30rem]">
            <div className="w-full shadow-md mt-1 bg-indigo-200">
              <div className="px-4 sm:px-10 rounded-t-lg ">
                <div className=" flex  items-center justify-between">
                  <p className="text-base  sm:text-xm text-black :text-2xl  leading-normal ">
                    Basic
                  </p>
                </div>
              </div>
            </div>
            <div className=" shadow sm:rounded-md bg-white">
              <div className=" px-4 py-1  bg-white">
                <div className="grid gap-3 px-3 md:grid-cols-4">
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Transaction Type Id
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <input
                      type="text"
                      id="Transaction Type Id"
                      defaultValue={typeid}
                      disabled
                      className="block w-full px-3 py-1 text-sm font-xs text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Id"
                      autoComplete="off"
                    />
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
                      defaultValue={typekey}
                      disabled
                      className="block w-full px-3 py-1 text-sm font-xs text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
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
                      defaultValue={typedescription}
                      disabled
                      className="block w-full px-3 py-1 text-sm font-xs text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Transaction Type Description"
                      autoComplete="off"
                    />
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
                      defaultValue={processingcode}
                      disabled
                      className="block w-full px-3 py-1 text-sm font-xs text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Processing Code"
                      autoComplete="off"
                    />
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
                        GL Account Type
                        <span className="text-red-600 px-2">*</span>
                      </label>
                      {/* <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                       
                        <span className="text-red-600 px-2">*</span>
                      </label> */}
                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={strGLAccountType}
                        onChange={setstrGLAccountType}
                        options={alldata2}
                        getOptionLabel={(wellet) =>
                          `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                        }
                        getOptionValue={(options) =>
                          `${options.strGLAccountType}-${options.strGLAccountNumber}`
                        }
                      />
                      {/* <select
                        type="text"
                        value={strGLAccountType}
                        onChange={(e) => setstrGLAccountType(e.target.value)}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value=""> Select</option>
                        <option value={strGLAccountType}>
                          {strGLAccountType}
                        </option>
                        {alldata2.map((data, index) => (
                          <option
                            key={index}
                            className="capatlize text-md] max-w-[20rem]"
                          >
                            {data.strGLAccountType +
                              "-" +
                              data.strGLAccountNumber || "-"}
                          </option>
                        ))}
                      </select> */}
                      {/* {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && strGLAccountType === null ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Select GL Account Type
                        </p>
                      ) : null} */}
                      {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && strGLAccountType === null ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Select GL Account Type
                        </p>
                      ) : null}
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
                      name="isMerchantTxnAllowed"
                      id="isMerchantTxnAllowed"
                      value={isMerchantTxnAllowed}
                      onChange={(e) => merchantTxnAllowedHandler(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                    >
                      <option value="">Select</option>
                      <option value="N">No</option>
                      <option value="Y">Yes</option>
                    </select>
                  </div>
                  {isMerchantTxnAllowed === "Y" && (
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
                        onChange={(e) => {
                          setIsHoldAmountApplicable(e.target.value);
                          setstage2HoldRelease("N");
                          setstage3HoldRelease("N");
                        }}
                        className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      >
                        <option value="">Select</option>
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
                      name="isInterestPayableApplicable"
                      id="isInterestPayableApplicable"
                      value={isInterestPayableApplicable}
                      onChange={(e) =>
                        setisInterestPayableApplicable(e.target.value)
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
                      id="interestPercentage"
                      value={interestPercentage + "%"}
                      onChange={(e) => {
                        const inputValue = e.target.value.replace("%", "");
                        if (
                          inputValue === "" ||
                          (parseFloat(inputValue) >= 0 &&
                            parseFloat(inputValue) <= 100)
                        ) {
                          setinterestPercentage(inputValue);
                        }
                      }}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Percentage"
                      autoComplete="off"
                    />
                    {error && interestPercentage.length <= 0 ? (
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
                      value={isTxnBatchRequired === "Y" ? "Yes" : "No"}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Stage2 Txn"
                    />
                  </div>
                  <div>
                    <label
                      htmlFor="text"
                      className="block text-xs font-semibold text-gray-700"
                    >
                      Process Batch Required
                      <span className="text-red-600 px-2">*</span>
                    </label>

                    <select
                      id="isProcessBatchRequired"
                      name="isProcessBatchRequired"
                      value={isProcessBatchRequired}
                      onChange={(e) => StageHandler4(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select Control Txn In"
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
                      value={isProcessBatchRequired === "Y" ? "Yes" : "No"}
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
                      onChange={(e) => mscAllowedHandler(e)}
                      className="block w-full px-3 py-1 text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder=" select MSC Type"
                    >
                      <option value="N"> No </option>
                      <option value="Y"> Yes </option>
                    </select>
                  </div>
                  {isMscApplicable === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        MSC Type <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={selectedOption1}
                        onChange={setSelectedOption1}
                        options={mscAllType}
                        getOptionLabel={(mscAllType) =>
                          `${mscAllType.mscTypeData}`
                        }
                        getOptionValue={(options) => `${options.mscTypeData}`}
                      />

                      {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && selectedOption1 === null ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Select MSC Type
                        </p>
                      ) : null}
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
                  {isConvenienceApplicable === "Y" && (
                    <div>
                      <label
                        htmlFor="text"
                        className="block text-xs font-semibold text-gray-700"
                      >
                        Convenience Type{" "}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={convenienceType}
                        onChange={setconvenienceType}
                        options={convenienceTypedata}
                        getOptionLabel={(convenienceTypedata) =>
                          `${convenienceTypedata.convenienceFeeType}`
                        }
                        getOptionValue={(options) =>
                          `${options.convenienceFeeType}`
                        }
                      />
                      {/* {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && convenienceType === null ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Select Convenience Type
                        </p>
                      ) : null} */}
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
                      placeholder=" select Convenience Fee Applicable"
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
                        Levy Fee Type{""}
                        <span className="text-red-600 px-2">*</span>
                      </label>

                      <Select
                        className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                        styles={customStyles}
                        defaultValue={levyfeeTypeData}
                        onChange={setlevyfeeTypeData}
                        options={alldataFeeType}
                        getOptionLabel={(alldataFeeType) =>
                          `${alldataFeeType.levyFeeType}`
                        }
                        getOptionValue={(options) => `${options.levyFeeType}`}
                      />
                      {errorMessage ? (
                        <p className="text-red-500 text-xs font-medium">
                          {errorMessage}
                        </p>
                      ) : error && levyfeeTypeData === null ? (
                        <p className="text-red-500 text-xs font-medium">
                          Please Select Levy Fee Type
                        </p>
                      ) : null}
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
                      Allow Common Montra Id
                      <span className="text-red-600 px-2">
                        {" "}
                        (Applicable for Load Money)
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
                          onChange={(e) => Stage2TxnAtAMSHandler(e)}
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
                              <option value=""> Select</option>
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
                              stage2BankDebitGlAccountNumber === "" ? (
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
                              <option value=""> Select</option>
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
                              stage2BankCredittGlAccountNumber === "" ? (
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
                              // onChange={(e) =>
                              //   setisStage2ControlTransferIn(e.target.value)
                              // }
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
                              <label className="w-full py-3 ms-2 text-sm font-medium text-gray-900 dark:text-gray-300 whitespace-nowrap ml-2">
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selected2DebitNo}
                              onChange={setSelected2DebitNo}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selected2DebitNo === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : null}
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
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selected2CreditNo}
                              onChange={setSelected2CreditNo}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selected2CreditNo === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Credit Account Type
                              </p>
                            ) : null}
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
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selectedWellet2Debit}
                              onChange={setSelectedWellet2Debit}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selectedWellet2Debit === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Debit GL Account No
                              </p>
                            ) : null}
                          </div>
                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Wallet Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selectedWellet2Credit}
                              onChange={setSelectedWellet2Credit}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selectedWellet2Credit === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Credit GL Account No
                              </p>
                            ) : null}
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
                      {isInterestPayableApplicable === "Y" && (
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

                <div className="shadow sm:rounded-md bg-white">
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
                          onChange={(e) => Stage3TxnAtAMSHandler(e)}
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
                              stage3BankDebitGlAccountNumber === "" ? (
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
                              stage3BankCreditGlAccountNumber === "" ? (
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
                              onChange={(e) => staging3Handler(e.target.value)}
                              // onChange={(e) =>
                              //   setisStage3ControlTransferIn(e.target.value)
                              // }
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
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selectedWellet3Debit}
                              onChange={setSelectedWellet3Debit}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />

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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selectedWellet3Debit === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Debit GL Account No
                              </p>
                            ) : null}
                          </div>

                          <div>
                            <label
                              htmlFor="text"
                              className="block text-xs font-semibold text-gray-700"
                            >
                              Wallet Credit GL Account No
                              <span className="text-red-600 px-2">*</span>
                            </label>
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selectedWellet3Credit}
                              onChange={setSelectedWellet3Credit}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />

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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selectedWellet3Credit === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Wallet Credit GL account No
                              </p>
                            ) : null}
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
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selected3DebitNo}
                              onChange={setSelected3DebitNo}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selected3DebitNo === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Debit Account Type
                              </p>
                            ) : null}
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
                            <Select
                              className=" w-full border  border-gray-500 rounded transition ease-in-out m-0 sm:text-xs"
                              styles={customStyles}
                              defaultValue={selected3CreditNo}
                              onChange={setSelected3CreditNo}
                              options={alldata2}
                              getOptionLabel={(wellet) =>
                                `${wellet.strGLAccountType}-${wellet.strGLAccountNumber}`
                              }
                              getOptionValue={(options) =>
                                `${options.strGLAccountType}-${options.strGLAccountNumber}`
                              }
                            />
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
                                  {data.strGLAccountType}
                                  {"-"}
                                  {data.strGLAccountNumber || "-"}
                                </option>
                              ))}
                            </select> */}
                            {errorMessage ? (
                              <p className="text-red-500 text-xs font-medium">
                                {errorMessage}
                              </p>
                            ) : error && selected3CreditNo === null ? (
                              <p className="text-red-500 text-xs font-medium">
                                Please Select Credit Account Type
                              </p>
                            ) : null}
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
                          Processor Fee Applicable{" "}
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
                      {isInterestPayableApplicable === "Y" && (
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
              title="Go Back"
              type="button"
              onClick={() => navigate(-1)}
              className="bg-gray-500 hover:bg-gray-700 focus:ring-2 focus:ring-gray-800 focus:ring-offset-2 text-white  py-1 text-sm  px-4 mx-2 border border-gray-700 rounded"
            >
              Back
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
    </AppLayout>
  );
}
