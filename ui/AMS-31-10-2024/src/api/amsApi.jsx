import Axios from "axios";

const apiBaseUrl =
  process.env.REACT_APP_API_BASE_URL || "http://localhost:8185/AmsAPI/";

const amsApi = Axios.create({
  baseURL: apiBaseUrl,
});

amsApi.interceptors.request.use((config) => {
  const token = sessionStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

export default amsApi;
