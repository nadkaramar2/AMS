import React, { useState, useEffect } from "react";
import AppLayout from "../../layout/AppLayout";
import CustomAlert from "../../layout/CustomAlert";
import swal from "sweetalert";
import { ApiPathName } from "../../api/ApiPathName";
import { ApiUtils } from "../../utils/ApiUtils";
var apiUtils = new ApiUtils();
export default function CreateCreditLimitCategory() {
  const [creditlimit, setCreditLimit] = useState("");
  const [creditcategory, setCreditCategory] = useState("");
  const [alldata, setAlldata] = useState([]);
  const [error, setError] = useState("");
  const [errorMessage, setErrorMessage] = useState("");
  let participantID = sessionStorage.getItem("Participantid");
  const [checkpoint, setCheckpoint] = useState(0);
  const [searchKeyword, setSearchKeyword] = useState("");
  // Function to handle changes in the search input field
  const handleSearch = (event) => {
    setSearchKeyword(event.target.value);
  };
  // Filter the acceptData array based on the searchKeyword
  const filteredData = alldata.filter((data) => {
    const { strCreditType, strCreditLimit } = data;
    const lowerCasedSearchKeyword = searchKeyword.toLowerCase();
    return (
      (strCreditType &&
        strCreditType.toLowerCase().includes(lowerCasedSearchKeyword)) ||
      (strCreditLimit &&
        strCreditLimit.toLowerCase().includes(lowerCasedSearchKeyword))
    );
  });
  const highlightKeyword = (text, keyword) => {
    if (!keyword || typeof text !== "string") {
      return text; // No keyword to highlight or invalid text
    }

    const regex = new RegExp(`(${escapeRegExp(keyword)})`, "gi");
    const highlightedText = text.replace(
      regex,
      '<span className="bg-yellow-200">$1</span>'
    );
    return <div dangerouslySetInnerHTML={{ __html: highlightedText }} />;
  };
  const escapeRegExp = (string) => {
    return string.replace(/[.*+?^${}()|[\]\\]/g, "\\$&"); // Escape special characters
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
    tabledata();
  }, []);

  const tabledata = async () => {
    try {
      const plainRequest = {
        strParticipantId: participantID,
      };
      const response = await apiUtils.getPost(
        ApiPathName.getCreditLimitListByParticpantWise,
        plainRequest
      );
      if (response.data.code === "S0000") {
        setAlldata(response.data.accountCreditLimitCategoriesList);
        setCheckpoint(1);
      } else {
        // showError(response.data.message);
      }
    } catch (error) {
      // showError(error.response.data.message);
    }
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    if (
      creditlimit === "" ||
      creditlimit.length === 0 ||
      creditcategory === "" ||
      creditcategory.length === 0
    ) {
      setError(true);
    } else if (!participantID) {
      swal("Please check your participantID ");
    } else {
      try {
        const plainRequest = {
          strCreditType: creditcategory,
        };
        const response = await apiUtils.getPost(
          ApiPathName.isCreditTypeExst,
          plainRequest
        );

        if (response.data.code !== "S0000") {
          const plainRequest = {
            strCreditType: creditcategory,
            strCreditLimit: creditlimit,
            strParticipantId: participantID,
          };
          const response1 = await apiUtils.getPost(
            ApiPathName.addcreditAccount,
            plainRequest
          );
          if (response1.data.code === "S0000") {
            handleShowSuccess(response1.data.message);
            setError("");
            setCreditLimit("");
            setCreditCategory("");
            tabledata();
          } else {
            handleShowError(response1.data.message);
          }
        } else {
          handleShowError("Duplicate Account Type. Account Already Exist!");
        }
      } catch (error) {
        handleShowError(error.response.data.message);
      }
    }
  };
  const [editingRow, setEditingRow] = useState(null);
  const startEdit = (txnId) => {
    setEditingRow(txnId);
  };
  const handleEditChange = (e, strID, field) => {
    const updatedData = alldata.map((data) => {
      if (data.strID === strID) {
        return { ...data, [field]: e.target.value };
      }
      return data;
    });
    setAlldata(updatedData);
  };

  const handleUpdate = async (strID) => {
    try {
      const updatedRow = alldata.find((data) => data.strID === strID);
      const plainRequest = {
        strCreditType: updatedRow.strCreditType,
        strCreditLimit: updatedRow.strCreditLimit,
      };
      const response = await apiUtils.getPost(
        ApiPathName.updateCrditTypeCategoryLimit,
        plainRequest
      );
      if (response.data.code === "S0000") {
        handleShowSuccess("Account Credit Limit Updated Successfully");
        setEditingRow(null);
      } else {
        handleShowError(" Updated Un Successfully");
      }
    } catch (error) {
      handleShowError(error);
    }
  };
  const cancelEdit = () => {
    setEditingRow(null);
  };

  // clear input data
  const handleClick = () => {
    setCreditLimit("");
    setCreditCategory("");
  };
  return (
    <AppLayout>
      <div className="max-w-full mx-auto h-full">
        <div className="w-full shadow-md mt-2 bg-blue-200">
          <div className="px-1 sm:px-1 bg-blue-800">
            <div className=" flex  items-center justify-between">
              <p className="flex justify-start  text-white text-md  font-semibold leading-normal">
                Create Credit Limit Category Configuration
              </p>
            </div>
          </div>
        </div>
        <div className="bg-white sm:rounded-md">
          <form className="" onSubmit={handleSubmit}>
            <div className="overflow-hidden shadow sm:rounded-md">
              <div className=" px-4 py-1 sm:p-1 bg-white  ">
                <div className="grid gap-4  grid-cols-1 px-8 ">
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3 py-1 text-base font-normal text-gray-700 bg-white  "
                    >
                      Define Credit Category{""}
                      <span className="text-red-600 px-1  ">*</span>
                    </label>
                    <input
                      type="text"
                      id="DefineCreditCategory"
                      value={creditcategory}
                      onChange={(e) => setCreditCategory(e.target.value)}
                      className="block w-60 px-3 py-1 sm:text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Credit Category"
                      autoComplete="off"
                    />
                    {error && creditcategory.length <= 0 ? (
                      <p className="text-red-500   text-xs font-medium">
                        Please Enter Credit Category
                      </p>
                    ) : (
                      ""
                    )}
                  </div>
                  <div className="flex">
                    <label
                      htmlFor="text"
                      className="block w-auto px-3 mr-5 py-1 text-base font-normal text-gray-700 bg-white  "
                    >
                      Define Credit Limit{""}
                      <span className="text-red-600 px-2">*</span>
                    </label>
                    <input
                      type="text"
                      id="DefineCreditLimit"
                      value={creditlimit}
                      disabled={!creditcategory}
                      // onChange={(e) => setCreditLimit(e.target.value)}
                      onChange={(e) => {
                        const value = e.target.value;
                        setCreditLimit(value);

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
                        if (creditlimit.length === 0) {
                          setError("Please enter Credit Limit!");
                          setErrorMessage("");
                        }
                      }}
                      className="block w-60 px-3 py-1 sm:text-sm font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                      placeholder="Enter Credit Limit"
                      autoComplete="off"
                    />
                    {errorMessage ? (
                      <p className="text-red-500 text-xs font-medium">
                        {errorMessage}
                      </p>
                    ) : error && creditlimit.length <= 0 ? (
                      <p className="text-red-500 text-xs font-medium">
                        Please enter Credit Limit!
                      </p>
                    ) : null}
                  </div>
                </div>
              </div>
              <div className="bg-gray-100 px-4  text-right sm:px-2 ">
                <button
                  title="Click Submit Button"
                  type="submit"
                  // disabled={!creditcategory}
                  data-modal-toggle="defaultModal"
                  className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1.5 px-5 mx-2 my-2  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                >
                  Submit
                </button>
                <button
                  title="Clear Data"
                  type="button"
                  onClick={handleClick}
                  className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1.5 px-5 mx-2 text-xs font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                >
                  Clear
                </button>
              </div>
            </div>
          </form>
        </div>
        <div className="flex justify-end items-center sm:px-2 lg:px-2 bg-blue-100  rounded-t-lg ">
          <div className=" flex justify-center  rounded-md border border-transparent  px-5 mx-4 text-xs  font-medium text-white ">
            <div className="pt-1  py-0.5 relative  mx-auto text-gray-600">
              <input
                title="Search Data"
                type="text"
                value={searchKeyword}
                onChange={handleSearch}
                className="block w-full px-3 py-1 text-base font-normal text-gray-700 bg-white bg-clip-padding border border-solid border-gray-500 rounded transition ease-in-out m-0"
                placeholder="Search.."
                style={{
                  backgroundColor: checkpoint === 1 ? "white" : "lightgray",
                  // You can set other styles here as needed
                }}
                disabled={checkpoint !== 1}
              />
              {""}
              <button
                type="submit"
                className="absolute right-0 top-0 mt-3 mr-1   "
              >
                <svg
                  xmlns="http://www.w3.org/2000/svg"
                  fill="none"
                  viewBox="0 0 24 24"
                  strokeWidth={1.5}
                  stroke="currentColor"
                  className="w-5 h-5"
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

        <div className="overflow-x-auto relative shadow-md ">
          <div className="table-wrp block max-h-[27rem]">
            <table className="w-full text-xs text-left text-clack dark:text-blue-100">
              <thead className="w-full text-white border-b sticky top-0   bg-blue-500">
                <tr>
                  <th scope="col" className="py-1 px-6">
                    Credit Type
                  </th>
                  <th scope="col" className="py-1 px-6">
                    Credit Limit
                  </th>
                  <th scope="col" className="py-1 px-6">
                    Edit
                  </th>
                </tr>
              </thead>

              <tbody>
                {filteredData.length > 0 ? (
                  <>
                    {filteredData.map(
                      ({ strCreditType, strCreditLimit, strID }) => (
                        <tr
                          key={strID}
                          className="border-b dark:border-neutral-500"
                        >
                          <td className="px-6 py-1 whitespace-nowrap">
                            {editingRow === strID ? (
                              <input
                                type="text"
                                value={strCreditType}
                                onChange={(e) =>
                                  handleEditChange(e, strID, "strCreditType")
                                }
                                className=" border border-gray-300 text-gray-900 text-xs rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-60 p-1 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500"
                              />
                            ) : (
                              <div className="text-xsclassName text-gray-900">
                                {highlightKeyword(
                                  strCreditType || "",
                                  searchKeyword
                                )}
                              </div>
                            )}
                          </td>
                          <td className="px-6 py-1 whitespace-nowrap">
                            {editingRow === strID ? (
                              <input
                                type="text"
                                value={strCreditLimit}
                                onChange={(e) =>
                                  handleEditChange(e, strID, "strCreditLimit")
                                }
                                className=" border border-gray-300 text-gray-900 text-xs rounded-lg focus:ring-blue-500 focus:border-blue-500 block w-60 p-1 dark:bg-gray-700 dark:border-gray-600 dark:placeholder-gray-400 dark:text-white dark:focus:ring-blue-500 dark:focus:border-blue-500"
                              />
                            ) : (
                              <div className="text-xsclassName text-gray-900">
                                {highlightKeyword(
                                  strCreditLimit || "",
                                  searchKeyword
                                )}
                              </div>
                            )}
                          </td>
                          <td className="whitespace-nowrap">
                            {editingRow === strID ? (
                              <div>
                                <button
                                  title="Click Update Button"
                                  className="inline-flex justify-center rounded-md border border-transparent bg-blue-500 py-1 px-2  text-xs font-medium text-white shadow-sm hover:bg-blue-700 focus:outline-none focus:ring-2 focus:ring-blue-500 focus:ring-offset-2"
                                  onClick={() => handleUpdate(strID)}
                                >
                                  Update
                                </button>
                                <button
                                  title="Click Cancel Button"
                                  className="inline-flex justify-center rounded-md border border-transparent bg-rose-500 py-1 px-2  mx-4 text-xs font-medium text-white shadow-sm hover:bg-gray-700 focus:outline-none focus:ring-2 focus:ring-gray-500 focus:ring-offset-2"
                                  onClick={() => cancelEdit()}
                                >
                                  Cancel
                                </button>
                              </div>
                            ) : (
                              <button
                                title="Click Edit Button"
                                // onClick={() => proCategoryViewModel(id)}
                                type="button"
                                onClick={() => startEdit(strID)}
                                className="px-6 py-1 whitespace-nowrap"
                              >
                                <svg
                                  className="w-5 h-5 ml-1"
                                  fill="currentColor"
                                  viewBox="0 0 20 20"
                                  xmlns="http://www.w3.org/2000/svg"
                                >
                                  <path d="M10 12a2 2 0 100-4 2 2 0 000 4z"></path>
                                  <path
                                    fillRule="evenodd"
                                    d="M.458 10C1.732 5.943 5.522 3 10 3s8.268 2.943 9.542 7c-1.274 4.057-5.064 7-9.542 7S1.732 14.057.458 10zM14 10a4 4 0 11-8 0 4 4 0 018 0z"
                                    clipRule="evenodd"
                                  ></path>
                                </svg>
                              </button>
                            )}
                          </td>
                        </tr>
                      )
                    )}
                  </>
                ) : (
                  <tr>
                    <td colSpan="12" className="px-6 py-1 text-center">
                      <span className="text-lg font-medium text-gray-500">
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
