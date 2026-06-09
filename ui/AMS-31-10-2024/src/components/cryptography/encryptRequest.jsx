// import CryptoJS from "crypto-js";

// const encryptRequest = (plainRequest) => {
//   const secretKey = sessionStorage.getItem("responsesecretKey");
//   console.log(secretKey);
//   //const secretKey = "76849f90acecd0ba54478ff1055f5d2f";
//   const secretKeyBytes = CryptoJS.enc.Utf8.parse(secretKey);
//   const iv = CryptoJS.lib.WordArray.random(16);

//   const encrypted = CryptoJS.AES.encrypt(plainRequest, secretKeyBytes, {
//     iv: iv,
//     mode: CryptoJS.mode.CBC,
//     padding: CryptoJS.pad.Pkcs7,
//   });
//   console.log("The encrypted Data is " + encrypted);
//   const encryptedBase64 = encrypted.ciphertext.toString(CryptoJS.enc.Base64);
//   console.log(
//     "encrypted.ciphertext.toString(CryptoJS.enc.Base64)" + encryptedBase64
//   );
//   const ivBase64 = CryptoJS.enc.Base64.stringify(iv);
//   console.log("CryptoJS.enc.Base64.stringify(iv)" + encryptedBase64);
//   const encryptedData = ivBase64 + encryptedBase64;

//   console.log("The Final Encrypted Data is " + encryptedData);
//   return encryptedData;
// };

// export default encryptRequest;

// const encryptRequest = () => {
//   return <div>encryptRequest</div>;
// };

// export default encryptRequest;

import CryptoJS from "crypto-js";

const encryptRequest = (plainRequest, secretKey) => {
  //const secretKey = "76849f90acecd0ba54478ff1055f5d2f";
  const secretKeyBytes = CryptoJS.enc.Utf8.parse(secretKey);
  const iv = CryptoJS.lib.WordArray.random(16);

  const encrypted = CryptoJS.AES.encrypt(plainRequest, secretKeyBytes, {
    iv: iv,
    mode: CryptoJS.mode.CBC,
    padding: CryptoJS.pad.Pkcs7,
  });
  console.log("The encrypted Data is " + encrypted);

  const encryptedBase64 = encrypted.ciphertext.toString(CryptoJS.enc.Base64);
  console.log(
    "encrypted.ciphertext.toString(CryptoJS.enc.Base64)" + encryptedBase64
  );
  const ivBase64 = CryptoJS.enc.Base64.stringify(iv);
  console.log("CryptoJS.enc.Base64.stringify(iv)" + encryptedBase64);
  //const encryptedData = ivBase64 + encryptedBase64;
  const encryptedData = {
    payload: encryptedBase64,
    iv: ivBase64,
  };
  //console.log("The Final Encrypted Data is " + encryptedData);
  return encryptedData;
};

export default encryptRequest;
// import React from "react";
