import React, { useEffect, useState } from "react";
import CustomAlert from "../../layout/CustomAlert";
import AppLayout from "../../layout/AppLayout";
import { useNavigate } from "react-router-dom";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function CloserAccountList() {
  const [showAlert, setShowAlert] = useState(false);
  const [alertTitle, setAlertTitle] = useState("");
  const [alertType, setAlertType] = useState("");
  const [alertMessage, setAlertMessage] = useState("");
  let navigate = useNavigate();
  const [alldata, setAlldata] = useState([]);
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
    handleSubmit();
  }, []);

  const handleSubmit = async () => {
    try {
      const response = await apiUtils.getGet(
        ApiPathName.accountmasterclouserlist
      );

      if (response.data.code === "S0000") {
        setAlldata(response.data.listOfAccountClousers);
        // setCheckpoint1(1);
      } else {
        handleShowError(response.data.message);
      }
    } catch (error) {
      handleShowError(error.response.data.message);
    }
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full ">
        <div className="w-full shadow-md mt-2 ">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Close Account List
              </p>
            </div>
          </div>
        </div>
        {/* table */}
        <div className="overflow-x-auto relative shadow-md mt-1 ">
          <>
            <div className="table-wrp block max-h-[30rem]">
              <table className=" max-h-[29rem] max-w-[38rem] text-xs  text-left text-black dark:text-blue-100">
                <thead className="w-full text-white border-b sticky top-0 bg-blue-500">
                  <tr>
                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Closure Request Date
                    </th>
                    <th
                      scope="col"
                      className="py-1 px-14  whitespace-nowrap text-xs"
                    >
                      Closure Request Time
                    </th>
                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Account Type
                    </th>
                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Account No
                    </th>
                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Account Name
                    </th>
                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Cust Id
                    </th>

                    <th
                      scope="col"
                      className="py-1  px-14  whitespace-nowrap text-xs"
                    >
                      Account Close
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {alldata.map(
                    ({
                      strClouserReqDate,
                      strClouserReqTime,
                      strAccountType,
                      strAccountNumber,
                      accountHolderName,
                      strCustId,
                    }) => (
                      <tr className="border-b dark:border-neutral-500">
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {strClouserReqDate}
                        </td>
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {strClouserReqTime}
                        </td>
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {strAccountType}
                        </td>
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {strAccountNumber}
                        </td>
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {accountHolderName}
                        </td>
                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          {strCustId}
                        </td>

                        <td className="px-14 py-1  whitespace-nowrap text-1">
                          <button
                            type="button"
                            onClick={() =>
                              navigate("/accountcloserequest", {
                                state: {
                                  accountHolderName,
                                  strCustId,
                                  strAccountNumber,
                                },
                              })
                            }
                          >
                            {""}
                            <span text={"red"}>Click here to link</span>
                          </button>
                        </td>
                      </tr>
                    )
                  )}
                </tbody>
              </table>
            </div>
          </>
        </div>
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
