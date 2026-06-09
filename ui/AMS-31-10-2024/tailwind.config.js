/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/**/*.{js,jsx,ts,tsx}"],
  theme: {
    extend: {
      colors: {
        "custom-blue": "#5B9BD5",
      },
      fontFamily: {
        glimer: ['"Glimer"'],
      },
    },
  },
  plugins: [],
};
