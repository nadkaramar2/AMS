import { createAsyncThunk } from "@reduxjs/toolkit";
// import amsApi from "../../api/amsApi";

// const storedToken = sessionStorage.getItem("token");
export const userLogin = createAsyncThunk("auth/userLogin");
