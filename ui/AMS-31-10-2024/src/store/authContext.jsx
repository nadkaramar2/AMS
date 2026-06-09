import React, { useState, useEffect, useCallback } from "react";
let SignoutTimer;
const AuthContext = React.createContext({
  token: "",
  authInfo: "",
  refreshToken: "",
  isAuthenticated: false,
  Signin: () => {},
  Signout: () => {},
});

const calculateRemainingTime = (expirationTime) => {
  const currentTime = new Date().getTime();
  const adjustedExpirationTime = new Date(expirationTime).getTime();
  return adjustedExpirationTime - currentTime;
};
const retrieveStoredToken = () => {
  const storedToken = sessionStorage.getItem("token");
  const storedAuth = sessionStorage.getItem("authInfo");
  const storedRefreshToken = sessionStorage.getItem("refreshToken");
  const storedExpirationTime = sessionStorage.getItem("expirationTime");
  const remainingTime = calculateRemainingTime(storedExpirationTime);

  if (remainingTime <= 3600) {
    sessionStorage.removeItem("token");
    sessionStorage.removeItem("refreshToken");
    sessionStorage.removeItem("expirationTime");
    return null;
  }
  return {
    token: storedToken,
    authInfo: storedAuth,
    refreshToken: storedRefreshToken,
    duration: remainingTime,
  };
};

export const AuthContextProvider = (props) => {
  const tokenData = retrieveStoredToken();
  let initialToken;
  let initialauthInfo;
  let initialRefreshToken;

  if (tokenData) {
    initialToken = tokenData.token;
    initialauthInfo = tokenData.authInfo;
    initialRefreshToken = tokenData.refreshToken;
  }

  const [token, setToken] = useState(initialToken);
  const [authInfo, setAuthInfo] = useState(initialauthInfo);
  const [refreshToken, setRefreshToken] = useState(initialRefreshToken);
  const userIsAuthenticated = !token;

  const SignoutHandler = useCallback(() => {
    setToken(null);
    setAuthInfo(null);
    setRefreshToken(null);
    sessionStorage.clear();
    if (SignoutTimer) {
      clearTimeout(SignoutTimer);
    }
  }, []);

  const udatakey = (token, role, expirationTime) => {
    setToken(token);
    setAuthInfo(role);
    sessionStorage.setItem("token", token);
    localStorage.setItem("authInfo", authInfo);
    sessionStorage.setItem("refreshToken", refreshToken);
    sessionStorage.setItem("expirationTime", expirationTime);
    const remainingTime = calculateRemainingTime(expirationTime);
    SignoutTimer = setTimeout(SignoutHandler, remainingTime);
  };
  useEffect(() => {
    if (tokenData) {
      SignoutTimer = setTimeout(SignoutHandler, tokenData.duration);
    }
  }, [tokenData, SignoutHandler]);
  const contextValue = {
    token: token,
    authInfo: authInfo,
    refreshToken: refreshToken,
    isAuthenticated: userIsAuthenticated,
    Signin: udatakey,
    Signout: SignoutHandler,
  };
  return (
    <AuthContext.Provider value={contextValue}>
      {props.children}
    </AuthContext.Provider>
  );
};

export default AuthContext;
