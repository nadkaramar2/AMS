import React from "react";
export default function CustomAlert({ title, message, type, onClose }) {
  return (
    <div className="fixed inset-0 flex items-center justify-center z-50 ">
      <div className="bg-gray-100 rounded shadow-md w-1/3 ">
        <div className="bg-blue-900 text-white text-sm font-bold px-4 py-1.5 flex items-center justify-between ">
          <span className="flex w-full">
            <span className="flex px-1">
              <svg
                xmlns="http://www.w3.org/2000/svg"
                fill="none"
                viewBox="0 0 24 24"
                stroke-width="1.5"
                stroke="currentColor"
                className="w-6 h-6"
              >
                <path
                  stroke-linecap="round"
                  stroke-linejoin="round"
                  d="M12 9v3.75m-9.303 3.376c-.866 1.5.217 3.374 1.948 3.374h14.71c1.73 0 2.813-1.874 1.948-3.374L13.949 3.378c-.866-1.5-3.032-1.5-3.898 0L2.697 16.126zM12 15.75h.007v.008H12v-.008z"
                />
              </svg>
            </span>
            <h2 className={`text-white `}>{title}</h2>
          </span>
          <svg
            xmlns="http://www.w3.org/2000/svg"
            className="w-6 h-6 fill-current text-white"
            fill="none"
            viewBox="0 0 24 24"
            stroke="currentColor"
          >
            <path
              strokeLinecap="round"
              strokeLinejoin="round"
              strokeWidth="2"
              d="M6 18L18 6M6 6l12 12"
            />
          </svg>
        </div>

        <p className={`text-${type}-500 items-center flex justify-center mt-2`}>
          {message}
        </p>
        <div className="mt-4 text-center">
          <button
            onClick={onClose}
            className={`bg-white text-black px-4 py-1 mb-1 mt-2 rounded-md border-2 hover:bg-blue-600 focus:outline-none`}
          >
            OK
          </button>
        </div>
      </div>
    </div>
  );
}
