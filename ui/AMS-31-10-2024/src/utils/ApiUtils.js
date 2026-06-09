import amsApi from "../api/amsApi";
import decryptRequest from "../components/cryptography/decryptRequest";
import encryptRequest from "../components/cryptography/encryptRequest";

export class ApiUtils {
  async getGet(apiPathName) {
    const plainRequest = {};
    const secretKey = sessionStorage.getItem("secretkey");

    const payload = encryptRequest(JSON.stringify(plainRequest), secretKey);
    try {
      const accessToken = sessionStorage.getItem("token");
      const cleanAccessToken = accessToken ? accessToken.replace(/"/g, "") : "";
      console.log("token:" + cleanAccessToken);
      const response = await amsApi.get(apiPathName, {
        headers: {
          "Content-Type": "application/json",
          ...(cleanAccessToken ? { Authorization: `Bearer ${cleanAccessToken}` } : {}),
        },
      });
      const encryptedData = response?.data?.payload;
      const iv = response?.data?.iv;
      if (!encryptedData || !iv) {
        return { data: response?.data };
      }

      const decryptedResponse = decryptRequest(iv + encryptedData, secretKey);
      const responseObject = JSON.parse(decryptedResponse);
      return { data: responseObject };
    } catch (error) {
      const message =
        error?.response?.data?.message ||
        error?.response?.data?.msg ||
        error?.message ||
        "Request failed";
      return { data: [], code: "E0000", message };
    }
  }
  async getPost(apiPathName, plainRequest) {
    const secretKey = sessionStorage.getItem("secretkey");

    const payload = encryptRequest(JSON.stringify(plainRequest), secretKey);
    try {
      const accessToken = sessionStorage.getItem("token");
      const cleanAccessToken = accessToken ? accessToken.replace(/"/g, "") : "";
      console.log("token:" + cleanAccessToken);
      const response = await amsApi.post(apiPathName, payload, {
        headers: {
          "Content-Type": "application/json",
          ...(cleanAccessToken ? { Authorization: `Bearer ${cleanAccessToken}` } : {}),
        },
      });
      const encryptedData = response?.data?.payload;
      const iv = response?.data?.iv;
      if (!encryptedData || !iv) {
        return { data: response?.data };
      }

      const decryptedResponse = decryptRequest(iv + encryptedData, secretKey);
      const responseObject = JSON.parse(decryptedResponse);
      return { data: responseObject };
    } catch (error) {
      const message =
        error?.response?.data?.message ||
        error?.response?.data?.msg ||
        error?.message ||
        "Request failed";
      return { data: { code: "E0000", message }, code: "E0000", message };
    }
  }
}
