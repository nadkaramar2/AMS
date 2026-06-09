/**
 * Matches ams.cms.util.EncryptDecryptUtil (DESede / 3DES, key: ThisIsSpartaThisIsSparta)
 */
const crypto = require("crypto");

const KEY = "ThisIsSpartaThisIsSparta";
const password = process.argv[2] || "abcd@1234";

const cipher = crypto.createCipheriv(
  "des-ede3-ecb",
  Buffer.from(KEY, "utf8"),
  null
);
cipher.setAutoPadding(true);
const encrypted = Buffer.concat([
  cipher.update(password, "utf8"),
  cipher.final(),
]);
console.log(encrypted.toString("base64"));
