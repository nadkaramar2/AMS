/**
 * End-to-end login test against local AMS API (encrypted LogIn flow).
 */
const crypto = require("crypto");

const API = process.env.API_BASE || "http://localhost:8185/AmsAPI/";
const SECRET_KEY = "76849f90acecd0ba54478ff1055f5d2f";
const USER = process.env.LOGIN_USER || "Pankaj";
const PASS = process.env.LOGIN_PASS || "abcd@1234";
const PARTICIPANT = process.env.PARTICIPANT_ID || "MON232070000001";

function encryptRequest(plainRequest, secretKey) {
  const secretKeyBytes = Buffer.from(secretKey, "utf8");
  const iv = crypto.randomBytes(16);
  const cipher = crypto.createCipheriv("aes-256-cbc", secretKeyBytes, iv);
  const encrypted = Buffer.concat([
    cipher.update(plainRequest, "utf8"),
    cipher.final(),
  ]);
  return {
    payload: encrypted.toString("base64"),
    iv: iv.toString("base64"),
  };
}

function decryptResponse(ivBase64, payloadBase64, secretKey) {
  const secretKeyBytes = Buffer.from(secretKey, "utf8");
  const iv = Buffer.from(ivBase64, "base64");
  const encrypted = Buffer.from(payloadBase64, "base64");
  const decipher = crypto.createDecipheriv("aes-256-cbc", secretKeyBytes, iv);
  const decrypted = Buffer.concat([decipher.update(encrypted), decipher.final()]);
  return decrypted.toString("utf8");
}

async function postJson(url, body) {
  const res = await fetch(url, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(body),
  });
  const data = await res.json();
  if (!res.ok) throw new Error(JSON.stringify(data));
  return data;
}

async function main() {
  const ping = await postJson(`${API}test/ping`, {
    strParticipantSubSystem: "montra_backoffice",
  });
  const participantId =
    ping?.participantAppInfoMaster?.strParticipantId || PARTICIPANT;
  const secretKey =
    ping?.participantAppInfoMaster?.strSecretKey || SECRET_KEY;

  const payload = encryptRequest(
    JSON.stringify({ userId: USER, password: PASS, participantId }),
    secretKey
  );

  const loginRes = await postJson(`${API}LogIn`, payload);

  const decrypted = decryptResponse(loginRes.iv, loginRes.payload, secretKey);
  const body = JSON.parse(decrypted);
  console.log(JSON.stringify(body, null, 2));
  if (body.code !== "S0000") process.exit(1);
}

main().catch((err) => {
  console.error(err.message || err);
  process.exit(1);
});
