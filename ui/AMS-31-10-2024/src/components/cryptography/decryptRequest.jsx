import CryptoJS from "crypto-js";

const decryptRequest = (requestEncryptedData, secretKey) => {
  // const secretKey = "76849f90acecd0ba54478ff1055f5d2f";
  const secretKeyBytes = CryptoJS.enc.Utf8.parse(secretKey);
  const ivBase64 = requestEncryptedData.substr(0, 24);
  // console.log("Base 64 Iv is " + ivBase64);
  const iv = CryptoJS.enc.Base64.parse(ivBase64);
  // console.log("The Plain Iv is " + iv);

  const encryptedBase64 = requestEncryptedData.substr(24);
  // console.log("Base 64 encryptedBase64 Data is " + encryptedBase64);
  const encryptedData = CryptoJS.enc.Base64.parse(encryptedBase64);
  // console.log("Plain Data is " + encryptedData);
  const decrypted = CryptoJS.AES.decrypt(
    {
      ciphertext: encryptedData, // Use the extracted ciphertext directly
    },
    secretKeyBytes,
    {
      mode: CryptoJS.mode.CBC,
      iv: iv, // Pass the extracted IV
      padding: CryptoJS.pad.Pkcs7,
    }
  );

  // Use the toString() method without specifying the output encoding
  const decryptedText = decrypted.toString(CryptoJS.enc.Utf8);

  return decryptedText;
};

export default decryptRequest;
