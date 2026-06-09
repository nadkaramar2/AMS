import "./App.css";
import React from "react";
import { useState } from "react";

import baseUrl from "./api/baseUrl";

import loadBalanceUrl from "./api/baseUrl";

function App() {
  
  const [MTI, setMti] = useState("");
  const [participantId, setparticipantId] = useState("");
  const [txnId, settxnId] = useState("");
  const [de037_rrn, setRRN] = useState("");
  const [de011_stan, setStan] = useState("");
  const [cardnmbr, setcardnmbr] = useState("");
  const [expiryDate, setexpiryDate] = useState("");
  const [cvv, setCvv] = useState("");
  const [de042_mid, setMID] = useState("");
  const [de004_amount, setAmnt] = useState("");
  const [de018_mcc, setMcc] = useState("");
  const [de041_terminal_id, setTID] = useState("");
  const [de042_CID, setCID] = useState("");
  const [de043_merchant_name_loc, setloc] = useState("");
  const [de049_tran_currency_code, setcrycode] = useState("");
  const [de039_response, setresponseContent] = useState(""); 
  const [accountNumber, setAccountNumber] = useState(""); 
  const [accountType, setAccountType] = useState(""); 
  const [channel, setLoadChannel] = useState("");
  const [txnvalue, setTxnValue] = useState("");
  const [de003_processing_code, setProcessingcode] = useState("");

  const SigninHandler = async (e) => {
    e.preventDefault();
    try {
       
        const response = await baseUrl.post(
          "/pushTxn/",
          {
            MTI,
            participantId,
            de037_rrn,
            txnId,
            de011_stan,
            cardnmbr,
            expiryDate,
            cvv,
            de042_mid,
            de004_amount,
            de018_mcc,
            de041_terminal_id,
            de042_CID,
            de043_merchant_name_loc,
            de049_tran_currency_code,
            de003_processing_code
          },
          {
            headers: {
              "Content-Type": "application/json",
            },
          }
        );
        if (response.status === 200) {
          console.log("Login Successfull");
          console.log(response)
          
          let resultdata = response.data.txnData
          if ("E0000" == response.data.response.code) 
          {
            setresponseContent(JSON.stringify(response.data.response));
          }
          else
          {
            console.log("RESULTDATA::::::::::",resultdata)
            console.log(resultdata)
            setresponseContent(JSON.stringify(resultdata))
          }
          
          showpopup("popup")
        }
      
    } catch (error) {
     console.log(error.response.data.message);
    }
  };
  
  const LoadBalanceHandler = async (e) => {
    e.preventDefault();
    try {
        const response = await loadBalanceUrl.post(
          "http://http://103.11.153.212:8485/AccountManagementAPI/transactionHandler/processToLoadBalance",
          {
            header: {
              MTI,
              channel,
              "App version":"SequroVer1.0"          
            },
            txnData : {
            "de003_processing_code":"000021",
            accountNumber,
            accountType,
            de004_amount,
            channel
            }
          },
        );
        if (response.status === 200) {
          console.log("Login Successfull");
          console.log(response)
          let resultdata = response.data.response
          if ("E0000" == resultdata.code) 
          {
            setresponseContent(JSON.stringify(resultdata));
          }
          else
          {
            console.log("RESULTDATA::::::::::",resultdata)
            console.log(resultdata)
            setresponseContent(JSON.stringify(response.data))
          }
        }
        showpopup("popuploadBalance")
      
    } catch (error) {
     console.log(error.response.data.message);
    }
  };
  

  const handleChange = (e) => {
    const seeData=e.target.value
    setTxnValue(seeData);
    changeStyles(seeData)
  };

  const handleChannelValue = (e) => {
    const channelValue = e.target.value
    console.log(channelValue)
    setLoadChannel(channelValue)
  };

  const changeStyles = (seeData) => {
    console.log(seeData)
    if(seeData === "loadBalance")
    {
      console.log("In loadBalance")
      let element = document.getElementById('loadBalance')
      element.setAttribute("style","display : inline")

      let elementform = document.getElementById('Purchase')
      elementform.setAttribute("style","display : none")
    }
    if(seeData === "Purchase")
    {
      console.log("In Purchase")
      let element = document.getElementById('Purchase')
      element.setAttribute("style","display : inline")

      let elementform = document.getElementById('loadBalance')
      elementform.setAttribute("style","display : none")
    }
    if(seeData === "DEPT")
    {
      console.log("In Purchase")
      let element = document.getElementById('Purchase')
      element.setAttribute("style","display : inline")

      let elementform = document.getElementById('loadBalance')
      elementform.setAttribute("style","display : none")
    }

    if(seeData === "Select")
    {
      console.log("In Purchase")
      let elementPurchase = document.getElementById('Purchase')
      elementPurchase.setAttribute("style","display : none")

      let elementformloadBal = document.getElementById('loadBalance')
      elementformloadBal.setAttribute("style","display : none")

    }
    
}

const showpopup = (id) => {
  console.log("id::::",id)
  let elementform = document.getElementById(id)
  elementform.setAttribute("style","display : block")
}

const hidepopup = (id) => {
  let elementform = document.getElementById('popup')
  elementform.setAttribute("style","display : none")
}

  return (
    <>
      <div className="App">
      <form className="formTransaction" id="formTransaction">
      <div className="formTransactionDiv">
        <label className="selectTransactionLabel formTransactionDiv">Select Transaction</label>
        <select  className="selectInput" value={txnvalue} onChange={handleChange}>
          <option>Select</option>
          <option value="loadBalance" className="labelAlign">Load Balance</option>
          <option value="Purchase" className="labelAlign">Purchase</option>
          <option value="DEPT" className="labelAlign">Deposit</option>                   
        </select>
        </div>
  
        </form>
        <form className="form" id="loadBalance">
        <label htmlFor="MTI" className="labelAlign">Account Type : </label>
        <label htmlFor="participantId" className="labelAlign">Account Number : </label>
        <div className="groupDiv">          
          <div className="input-group groupChild">
            <input
              value={accountType}
              onChange={(e) => {
                setAccountType(e.target.value);
              }}
              type="text"
              id="accountNumber"
              name="accountNumber"
            />
            </div>
            <div className="input-group groupChild">
            <input
              value={accountNumber}
              onChange={(e) => {
                setAccountNumber(e.target.value);
              }}
              type="text"
              id="accountType"
              name="accountType"
            />
            </div>
           </div>
          <label htmlFor="loadBalance" className="labelAlign">Load Balance : </label>
          <label htmlFor="loadChannel" className="labelAlign">Load Channel : </label>
          <div className="groupDiv">          
          <div className="input-group groupChild">
            <input
              value={de004_amount}
              onChange={(e) => {
                setAmnt(e.target.value);
              }}
              type="text"
              id="loadBalance"
              name="loadBalance"
            />
            </div>
            <div className="input-group groupChild">
            <select  className="selectInputLoadchannel" value={channel} onChange={handleChannelValue}>
            <option>Select</option>
            <option value="ULB" className="labelAlign">UPI</option>
            <option value="NLB" className="labelAlign">Net Banking</option>  
            <option value="CLB" className="labelAlign">Card</option>                 
            </select>
            </div>
           </div>
           <div className="input-group">
          <button onClick={LoadBalanceHandler} className="primary">
            Send Request
          </button>
          </div>

        <div className="popup popupdisplay" id="popuploadBalance">
        <div >
        <label className="reponsecontent" htmlFor="MTI">Response : </label>
        </div>
        <div>
        <textarea className="reponsecontentarea" value={de039_response} 
         onChange={(e) => {
          setresponseContent(e.target.value);
              }} id="responseContent" name="responseContent" rows={10} cols={55} />
        </div>
        <div>
          <button className="popupclosebutton" onClick={hidepopup}  >
            Close
          </button>
        </div>
        </div>
        </form>
        <form className="form" id="Purchase">
          <div>
          <div className="input-group groupChild">        
          <label htmlFor="parameters">Request Parameters : </label>
          </div>          
          <label htmlFor="MTI" className="labelAlign">MTI : </label>
          <label htmlFor="participantId" className="labelAlign">Participant ID : </label>
          <div className="groupDiv">          
          <div className="input-group groupChild">
            <input
              value={MTI}
              onChange={(e) => {
                setMti(e.target.value);
              }}
              type="text"
              id="MTI"
              name="MTI"
            />
            </div>
           
            <div className="input-group groupChild">           
            <input
              value={participantId}
              onChange={(e) => {
                setparticipantId(e.target.value);
              }}
              type="text"
              id="participantId"
              name="participantId"
            />
            </div>
          </div>
          <label htmlFor="txnId" className="labelAlign">Source Transaction ID : </label>
          <label htmlFor="txnDate" className="labelAlign" >RRN : </label>
          <div className="groupDiv">
            <div className="input-group groupChild">
           
            <input
              value={txnId}
              onChange={(e) => {
                settxnId(e.target.value);
              }}
              type="text"
              id="txnId"
              name="txnId"
            />
            </div>
            
            <div className="input-group groupChild">
           
            <input
              value={de037_rrn}
              onChange={(e) => {
                setRRN(e.target.value);
              }}
              type="text"
              id="rrn"
              name="rrn"
            />
            </div>
          </div>
          <label htmlFor="txnTime" className="labelAlign">STAN : </label>
          <label htmlFor="MTI" className="labelAlign">Card Number : </label>
          <div className="groupDiv">
            <div className="input-group groupChild">
           
            <input
              value={de011_stan}
              onChange={(e) => {
                setStan(e.target.value);
              }}
              type="text"
              id="stan"
              name="stan"
            />
            </div>
           
            <div className="input-group groupChild">
           
            <input
              value={cardnmbr}
              onChange={(e) => {
                setcardnmbr(e.target.value);
              }}
              type="text"
              id="cardnmbr"
              name="cardnmbr"
            />
            </div>
          </div>
          <label htmlFor="expiryDate" className="labelAlign">Expiry Date : </label>
          <label htmlFor="cvv" className="labelAlign">CVV : </label>
          <div className="groupDiv">
            <div className="input-group groupChild">
           
            <input
              value={expiryDate}
              onChange={(e) => {
                setexpiryDate(e.target.value);
              }}
              type="text"
              id="expiryDate"
              name="expiryDate"
            />
            </div>
           
            <div className="input-group groupChild">
           
            <input
              value={cvv}
              onChange={(e) => {
                setCvv(e.target.value);
              }}
              type="text"
              id="cvv"
              name="cvv"
            />
            </div>
          </div>
          <label htmlFor="tranType" className="labelAlign">MID : </label>
          <label htmlFor="tranType" className="labelAlign">TID : </label>
          <div className="groupDiv">     
            <div className="input-group groupChild">
           
            <input
              value={de042_mid}
              onChange={(e) => {
                setMID(e.target.value);
              }}
              type="text"
              id="MID"
              name="MID"
            />
            </div>
           
            <div className="input-group groupChild">
          
            <input
              value={de041_terminal_id}
              onChange={(e) => {
                setTID(e.target.value);
              }}
              type="text"
              id="TID"
              name="TID"
            />
            </div>
          </div>
          <label htmlFor="tranType" className="labelAlign">Card Acceptor ID : </label>
          <label htmlFor="tranType" className="labelAlign">Location : </label>
          <div className="groupDiv">  
            <div className="input-group groupChild">
           
            <input
              value={de042_CID}
              onChange={(e) => {
                setCID(e.target.value);
              }}
              type="text"
              id="CID"
              name="CID"
            />
            </div>
           
            <div className="input-group groupChild">
          
            <input
              value={de043_merchant_name_loc}
              onChange={(e) => {
                setloc(e.target.value);
              }}
              type="text"
              id="loc"
              name="loc"
            />
            </div>
          </div>
          <label htmlFor="amount" className="labelAlign">Amount : </label>
          <label htmlFor="tranType" className="labelAlign">Currency Code : </label>
          <div className="groupDiv">   
            <div className="input-group groupChild">
            
            <input
              value={de004_amount}
              onChange={(e) => {
                setAmnt(e.target.value);
              }}
              type="text"
              id="amount"
              name="amount"
            />
            </div>
           
            <div className="input-group groupChild">
          
            <input
              value={de049_tran_currency_code}
              onChange={(e) => {
                setcrycode(e.target.value);
              }}
              type="text"
              id="crycode"
              name="crycode"
            />
            </div>
          </div>  
          <label htmlFor="MTI" className="labelAlign">MCC : </label>
          <label htmlFor="tranType" className="labelAlign">Processing Code : </label>
          <div className="groupDiv">
            <div className="input-group groupChild">
            <input
              value={de018_mcc}
              onChange={(e) => {
                setMcc(e.target.value);
              }}
              type="text"
              id="mcc"
              name="mcc"
            />
          </div>
          <div className="input-group groupChild">
            <input
              value={de003_processing_code}
              onChange={(e) => {
                setProcessingcode(e.target.value);
              }}
              type="text"
              id="processingCode"
              name="processingCode"
            />
          </div>
          </div>
          <div className="input-group">
          <button onClick={SigninHandler} className="primary">
            Send Request
          </button>
          </div>
        <div className="popup popupdisplay" id="popup">
        <div>
        <label className="reponsecontent" htmlFor="MTI">Response : </label>
        </div>
        <div>
        <textarea className="reponsecontentarea" value={de039_response} 
         onChange={(e) => {
          setresponseContent(e.target.value);
              }} id="responseContent" name="responseContent" rows={10} cols={55} />
          
        </div>
        <div>
          <button className="popupclosebutton" onClick={hidepopup}  >
            Close
          </button>
        </div>
        </div>
        </div>
        </form>
      </div>
    </>
  );
}

export default App;
