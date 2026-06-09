import React from "react";

const AppLayout = ({ children }) => {
  const dtata = sessionStorage.getItem("OpenModel");
  return (
    <>
      <main className="w-full">
        <div className="px-4 mx-auto w-full  ">{children}</div>
      </main>
    </>
  );
};

export default AppLayout;
