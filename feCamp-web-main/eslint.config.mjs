import eslintPluginQuery from "@tanstack/eslint-plugin-query";
import eslintConfigPrettier from "eslint-config-prettier";
import unicorn from "eslint-plugin-unicorn";
import tseslint from "typescript-eslint";

const ignorePaths = {
  ignores: [".next/*", "node_modules/*", "build/*", "out/*", "next-env.d.ts"],
};

const typescriptLints = {
  languageOptions: {
    parser: tseslint.parser,
    parserOptions: {
      project: true,
    },
  },
  plugins: {
    "@typescript-eslint": tseslint.plugin,
  },
  rules: {
    "@typescript-eslint/array-type": [
      "warn",
      {
        default: "generic",
        readonly: "generic",
      },
    ],

    "@typescript-eslint/consistent-type-definitions": ["warn", "interface"],

    "@typescript-eslint/naming-convention": [
      "warn",
      {
        selector: "interface",
        format: ["PascalCase"],
      },
    ],

    "@typescript-eslint/no-empty-interface": "warn",

    "@typescript-eslint/no-explicit-any": "error",

    "@typescript-eslint/no-unused-vars": ["warn", { argsIgnorePattern: "^_" }],

    "no-restricted-syntax": [
      "error",
      {
        selector:
          "TSTypeAliasDeclaration[typeAnnotation.type='TSIntersectionType']",
        message: "Use interfaces instead of type aliases for intersections.",
      },
    ],
  },
};

const unicornLints = {
  plugins: {
    unicorn,
  },
  files: ["components/**/*.tsx"],
  ignores: ["types/api/**/*.d.ts", "components/ui/**/*.tsx"],

  rules: {
    "unicorn/filename-case": [
      "error",
      {
        cases: {
          pascalCase: true,
        },
      },
    ],
  },
};

const typescriptTypeFileLints = {
  files: ["**/*.d.ts"],

  rules: {
    "no-restricted-syntax": [
      "error",
      {
        selector: "TSEnumDeclaration",
        message:
          "Enums are not allowed in declaration files. Use a union type or type literal instead.",
      },
    ],
  },
};

const eslintConfig = [
  ...eslintPluginQuery.configs["flat/recommended"],
  ignorePaths,
  eslintConfigPrettier,
  unicornLints,
  typescriptLints,
  typescriptTypeFileLints,
];

export default eslintConfig;
