///
import Crypto from 'react-native-crypto-js';
const CryptoJS = require("crypto-js");



export class AesUtils {
  constructor(keySize, iterationCount) {
    this.keySize = keySize / 32;
    this.iterationCount = iterationCount;
  }
  getSalt() {
    return Crypto.lib.WordArray.random(128 / 8).toString();

  }
  generateKey(salt, passPhrase) {
    var key = CryptoJS.PBKDF2(
      passPhrase,
      CryptoJS.enc.Hex.parse(salt),
      { keySize: this.keySize, iterations: this.iterationCount }
    );
    return key;
  }

  encryption(salt, iv, passPhrase, plainText) {

    const key = this.generateKey(salt, passPhrase);



    const encrypted = CryptoJS.AES.encrypt(
      plainText,
      key,
      { iv: CryptoJS.enc.Hex.parse(iv) }
    );
    return encrypted.ciphertext.toString(CryptoJS.enc.Base64);
  }

  decrypt(salt, iv, passPhrase, cipherText) {
    const key = this.generateKey(salt, passPhrase);

    const cipherParams = CryptoJS.lib.CipherParams.create({
      ciphertext: CryptoJS.enc.Base64.parse(cipherText)
    });
    const decrypted = CryptoJS.AES.decrypt(
      cipherParams,
      key,
      { iv: CryptoJS.enc.Hex.parse(iv) }
    );
    return JSON.parse(decrypted.toString(CryptoJS.enc.Utf8));
  }
}