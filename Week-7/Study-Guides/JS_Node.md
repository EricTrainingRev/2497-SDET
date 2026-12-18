# JavaScript: Node.js Setup & Running Scripts

## Table of Contents

* [1. What Is Node.js?](#1-what-is-nodejs)
* [2. Installing and Verifying](#2-installing-and-verifying)
* [3. The REPL](#3-the-repl)
* [4. Your First Script](#4-your-first-script)
* [5. console Methods](#5-console-methods)
* [6. Modules: import and export](#6-modules-import-and-export)
* [7. npm Basics](#7-npm-basics)

***

## 1. What Is Node.js?

**Node.js** is a JavaScript runtime built on Chrome's V8 engine that runs JavaScript **outside the browser** — on servers, in build tools, and in test runners. It also ships with **npm**, the package manager used to install the libraries your projects depend on.

| Capability | What it enables |
| :--- | :--- |
| **Server-side JavaScript** | Backend APIs, file access, databases |
| **Build tooling** | Bundlers, linters, transpilers |
| **Test runners** | Executing test suites (e.g., Jest, Mocha) |
| **npm ecosystem** | Hundreds of thousands of installable packages |

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Installing and Verifying

Download the **LTS (Long-Term Support)** installer from the official Node.js website and run it. Then verify the installation from a terminal:

```bash
node --version   # v26.12.1 (or your installed version)
npm --version    # 12.2.2 (or your installed version)
```

> [!TIP]
> **Prefer the LTS release** over "Current" for stability — LTS is what most production tooling targets.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. The REPL

Typing `node` with no arguments opens the **REPL** (Read-Eval-Print Loop) — an interactive prompt that evaluates each line as you type it.

```bash
$ node
> 2 + 2
4
> const x = 10
undefined
> x * 3
30
> .exit
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Your First Script

Create a file named `hello.js`:

```javascript
const greeting = "Hello, Node!";
console.log(greeting);
```

Run it from the terminal:

```bash
node hello.js
# Hello, Node!
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 5. console Methods

`console` is the built-in output object. Different methods route to different streams and styles.

```javascript
console.log("info");      // standard output
console.warn("careful");  // warning styling
console.error("oops");    // error output (stderr)
console.table([{ name: "Alice", age: 30 }]); // tabular data
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 6. Modules: import and export

**Modules** split code across files. ES modules use `export` to expose values and `import` to consume them.

```javascript
// math.js
export const add = (a, b) => a + b;

export default function multiply(a, b) {
  return a * b;
}
```

```javascript
// main.js
import multiply, { add } from "./math.js";

console.log(add(2, 3));      // 5
console.log(multiply(2, 3)); // 6
```

> [!IMPORTANT]
> **Node treats `.js` as CommonJS by default.** To use `import`/`export` in a `.js` file, add `"type": "module"` to `package.json` — or name the files `.mjs`. The older CommonJS style (`require()` / `module.exports`) is still widely used and works everywhere. ES modules are also **automatically in strict mode** — no `"use strict";` directive is needed.

[↑ Back to Table of Contents](#table-of-contents)

***

## 7. npm Basics

**npm** (Node Package Manager) installs and manages third-party packages.

```bash
npm init -y         # create a package.json manifest
npm install lodash  # install a package into node_modules/
```

| Artifact | Purpose |
| :--- | :--- |
| **`package.json`** | Manifest: name, version, scripts, dependencies |
| **`node_modules/`** | Folder where installed packages live |
| **`npm install <pkg>`** | Adds a package and records it in `package.json` |

[↑ Back to Table of Contents](#table-of-contents)
