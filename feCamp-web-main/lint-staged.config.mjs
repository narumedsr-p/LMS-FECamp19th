export default {
  "*/**/*.{js,jsx,ts,tsx}": ["eslint --fix"],
  "**/*.ts?(x)": () => "tsc -p tsconfig.json --noEmit",
  "*/**/*.{json,css,md}": ["prettier --write"],
};
