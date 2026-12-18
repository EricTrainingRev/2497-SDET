# JavaScript Intro: Language Foundations

## Table of Contents

* [1. JavaScript Introduction](#1-javascript-introduction)
* [2. Datatypes](#2-datatypes)
    * [2.1 Primitives](#21-primitives)
    * [2.2 Objects](#22-objects)
    * [2.3 Primitives vs. Objects](#23-primitives-vs-objects)
* [3. Type Coercion](#3-type-coercion)
    * [3.1 Loose vs. Strict Equality](#31-loose-vs-strict-equality)
    * [3.2 Truthy and Falsy Values](#32-truthy-and-falsy-values)
* [4. Variable Scopes](#4-variable-scopes)
    * [4.1 Let and Const Keywords](#41-let-and-const-keywords)
    * [4.2 Practical Examples](#42-practical-examples)
* [5. Hoisting](#5-hoisting)
    * [5.1 Hoisting Behaviors by Declaration Type](#51-hoisting-behaviors-by-declaration-type)
    * [5.2 The Temporal Dead Zone (TDZ)](#52-the-temporal-dead-zone-tdz)
    * [5.3 Practical Examples](#53-practical-examples)
* [6. Strict Mode](#6-strict-mode)
    * [6.1 Why Use Strict Mode?](#61-why-use-strict-mode)
    * [6.2 Implementation & Examples](#62-implementation--examples)
    * [6.3 Comparison: Sloppy vs. Strict Mode](#63-comparison-sloppy-vs-strict-mode)

***

## 1. JavaScript Introduction

**JavaScript** is a high-level, **interpreted** (just-in-time compiled) programming language that conforms to the **ECMAScript specification**. It is a **multi-paradigm** language, supporting **event-driven**, **functional**, and **imperative** programming styles.

In modern web development, JavaScript is the engine of interactivity, enabling everything from simple form validation to complex **single-page applications (SPAs)**.

```javascript
// A simple example of JavaScript logic
const greeting = "Hello, World!";
console.log(greeting);

function add(a, b) {
  return a + b;
}
console.log(`Sum: ${add(5, 10)}`);
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. Datatypes

In JavaScript, data is categorized into two primary groups: **Primitives** and **Objects**.

### 2.1 Primitives
**Primitives** are immutable and represent a single value.

*   **String**: Textual data.
*   **Number**: Integers and floating-point numbers.
*   **Boolean**: `true` or `false`.
*   **Undefined**: A variable that has been declared but not assigned a value.
*   **Null**: Represents the intentional absence of any object value.
*   **Symbol**: A unique and immutable identifier.
*   **BigInt**: For integers larger than the **Number** limit.

### 2.2 Objects
**Objects** are collections of properties (key-value pairs) and are mutable. This includes **Arrays**, **Functions**, and **Dates**.

```javascript
// Example of Primitives
let name = "Alice"; // String
let age = 30;       // Number
let isStudent = true; // Boolean

// Example of Objects
let user = { name: "Alice", age: 30 }; // Object
let colors = ["red", "green", "blue"]; // Array (a type of Object)
let today = new Date("2026-12-15");    // Date (a type of Object)
```

### 2.3 Primitives vs. Objects
Understanding the conceptual boundary between **Primitives** and **Objects** is crucial for mastering JavaScript memory management and behavior.

*   **Value vs. Reference**: **Primitives** are passed by **value**. When you assign one primitive to another, a copy of the value is created. **Objects** are passed by **reference**. When you assign one object to another, both variables point to the same memory address.
*   **Immutability vs. Mutability**: **Primitives** are **immutable**; you cannot change the value of a primitive itself, only reassign the variable. **Objects** are **mutable**; you can modify their properties or elements without changing the reference.

| Feature | Primitives | Objects |
| :--- | :--- | :--- |
| **Storage** | Stored on the **Stack** | Stored on the **Heap** |
| **Access** | Direct value access | Via reference/pointer |
| **Behavior** | Passed by value | Passed by reference |

> [!NOTE]
> The **Stack vs. Heap** row is a useful mental model, but it is a simplification. Modern JavaScript engines may place primitives on the heap too (e.g., large strings or primitives captured by a closure). The important, always-true distinction is **value vs. reference** and **immutability vs. mutability**.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Type Coercion

**Type Coercion** is the automatic or implicit conversion of values from one data type to another (e.g., strings to numbers).

| Type of Coercion | Description | Example |
| :--- | :--- | :--- |
| **Implicit Coercion** | Performed by JS during operations. | `5 + "5" // "55"` (Number to String) |
| **Explicit Coercion** | Performed by the developer manually. | `Number("5") // 5` |

> [!WARNING]
> **Implicit Coercion** can lead to unexpected bugs. Always prefer **Explicit Coercion** to make your intent clear and code predictable.

### Examples of Coercion

```javascript
// Implicit Coercion (Numeric to String)
console.log("The answer is " + 42); // "The answer is 42"

// Implicit Coercion (String to Number)
console.log("10" - 5); // 5

// Explicit Coercion (String to Number)
const strNum = "100";
const actualNum = Number(strNum);
console.log(actualNum + 50); // 150

// Explicit Coercion (Boolean)
console.log(Boolean(1)); // true
console.log(Boolean(0)); // false
```

### 3.1 Loose vs. Strict Equality

Equality is where coercion most often bites. The **loose** operators (`==` / `!=`) coerce both sides before comparing, while the **strict** operators (`===` / `!==`) compare type **and** value with no coercion.

| Operator | Name | Coerces? | Example | Result |
| :--- | :--- | :--- | :--- | :--- |
| `==` | Loose equality | ✅ Yes | `5 == '5'` | `true` |
| `===` | Strict equality | ❌ No | `5 === '5'` | `false` |
| `!=` | Loose inequality | ✅ Yes | `5 != '5'` | `false` |
| `!==` | Strict inequality | ❌ No | `5 !== '5'` | `true` |

```javascript
// Loose equality coerces, which produces surprising results:
console.log(0 == '');            // true  ('' coerces to 0)
console.log(0 == false);        // true  (false coerces to 0)
console.log(null == undefined); // true  (special rule: they are "equal")
console.log([] == '');          // true  ([] coerces to '')

// Strict equality compares type AND value, so no coercion happens:
console.log(0 === '');          // false
console.log(0 === false);       // false
console.log(null === undefined); // false

// NaN is never equal to itself, even with ===:
console.log(NaN === NaN);       // false
```

> [!WARNING]
> **Always prefer `===` and `!==`.** Loose equality (`==`) performs type coercion, which can silently produce `true` for values that look different (e.g., `0 == ''`). Strict equality is predictable and avoids these bugs. The one common exception is checking for both `null` and `undefined` at once: `value == null` is `true` for both, whereas `value === null` only matches `null`.

### 3.2 Truthy and Falsy Values

**Truthiness** decides how a value behaves in a boolean context (an `if` condition, `&&`, `||`, `!`). JavaScript has exactly **seven falsy values**; everything else is truthy.

| Falsy Value | Why It's Falsy |
| :--- | :--- |
| `false` | The boolean itself |
| `0` / `-0` | Numeric zero |
| `0n` | BigInt zero |
| `""` | Empty string |
| `null` | No value |
| `undefined` | Unassigned |
| `NaN` | Not a number |

```javascript
// The seven falsy values - Boolean() reveals the truth
console.log(Boolean(false));      // false
console.log(Boolean(0));          // false
console.log(Boolean(-0));         // false
console.log(Boolean(0n));         // false
console.log(Boolean(""));         // false
console.log(Boolean(null));       // false
console.log(Boolean(undefined));  // false
console.log(Boolean(NaN));        // false

// Everything else is truthy - including these surprises:
console.log(Boolean("0"));    // true  (a non-empty string)
console.log(Boolean("false")); // true  (still a non-empty string)
console.log(Boolean([]));     // true  (empty array)
console.log(Boolean({}));     // true  (empty object)
```

> [!WARNING]
> **Empty arrays and objects are truthy.** `if ([])` runs its body — a common source of "why did this branch execute?" confusion. Check `.length` or `Object.keys().length` explicitly when you mean "is it empty?".

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Variable Scopes

**Scope** determines the accessibility (visibility) of variables within different parts of your code. Understanding scope is fundamental to preventing variable collisions and managing memory efficiently.

*   **Global Scope**: Variables declared outside any function or block. They are accessible from anywhere in the script.
*   **Function Scope**: Variables declared within a function. They are only accessible within that specific function.
*   **Block Scope**: Variables declared within a `{}` block (like `if` statements or `for` loops). This was introduced in ES6 to provide more granular control.

### 4.1 Let and Const Keywords

Before ES6, `var` was the primary way to declare variables. However, `var` is function-scoped and can lead to unpredictable behavior due to hoisting. Modern JavaScript relies on `let` and `const` to provide predictable **block-level scoping**.

| Keyword | Scope | Re-assignable? | Redeclarable? | Behavior |
| :--- | :--- | :--- | :--- | :--- |
| `var` | Function | ✅ Yes | ✅ Yes | Subject to hoisting; can leak out of blocks. |
| `let` | Block | ✅ Yes | ❌ No | Predictable; stays within its `{}` block. |
| `const` | Block | ❌ No | ❌ No | Constant reference; requires immediate initialization. |

**`const` vs `let`**
Use `const` by default for all variables that do not need to be reassigned. This signals intent to other developers and prevents accidental bugs. Use `let` only when you know the variable's value must change (e.g., a loop counter or a toggle).

> [!TIP]
> **Prefer `const` over `let`.** Even if you think a value might change, try to use `const` first. If you find you need to reassign it, refactor to `let`. This makes your code easier to reason about.

### 4.2 Practical Examples

The following examples demonstrate how scope boundaries behave in real-world scenarios.

```javascript
// 1. Global Scope
const globalVar = "I am everywhere";

function scopeDemo() {
  // 2. Function Scope
  const functionVar = "I am only inside this function";
  
  if (true) {
    // 3. Block Scope
    let blockVar = "I only exist inside this IF block";
    const constantBlockVar = "I am also trapped in this block";
    
    console.log(blockVar); // Works
    console.log(constantBlockVar); // Works
  }

  console.log(functionVar); // Works
  // console.log(blockVar); // ❌ ReferenceError: blockVar is not defined
}

scopeDemo();
console.log(globalVar); // Works
// console.log(functionVar); // ❌ ReferenceError: functionVar is not defined
```

**The "Var" Pitfall (Function vs Block Scope):**
Unlike `let` and `const`, `var` does not respect block boundaries, which often leads to "leaked" variables.

```javascript
if (true) {
  var leakedVar = "I leaked out of the block!";
  let trappedVar = "I am safely contained.";
}

console.log(leakedVar); // "I leaked out of the block!" (Unexpected behavior)
// console.log(trappedVar); // ❌ ReferenceError: trappedVar is not defined (Expected behavior)
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 5. Hoisting

**Hoisting** is a JavaScript mechanism where variables and function declarations are moved to the top of their containing scope during the compilation phase. This allows some functions to be called before they appear to be defined in the code.

However, how "hoisting" behaves depends entirely on how the variable was declared.

### 5.1 Hoisting Behaviors by Declaration Type

| Declaration Type | Hoisted? | Initialized Value | Result of Accessing Before Declaration |
| :--- | :--- | :--- | :--- |
| **Function Declaration** | ✅ Yes | The actual function | ✅ Works perfectly. |
| **`var`** | ✅ Yes | `undefined` | ⚠️ Returns `undefined` (can cause silent bugs). |
| **`let` / `const`** | ✅ Yes | None | ❌ `ReferenceError` (due to Temporal Dead Zone). |

### 5.2 The Temporal Dead Zone (TDZ)

While `let` and `const` are technically hoisted, they are not initialized. The period between the entering of the scope and the actual line of declaration is known as the **Temporal Dead Zone (TDZ)**. Accessing the variable in this zone results in a `ReferenceError`.

> [!IMPORTANT]
> The TDZ is a safety feature. It prevents you from using variables before they are properly initialized, which helps avoid the "silent failure" bugs common with `var`.

### 5.3 Practical Examples

The following examples contrast the different behaviors in action.

```javascript
// 1. Function Declaration Hoisting
greet(); // ✅ "Hello!" (Works because the whole function is hoisted)

function greet() {
  console.log("Hello!");
}

// 2. The 'var' Pitfall (Undefined, not Error)
console.log(myVar); // ⚠️ undefined (Hoisted, but initialized as undefined)
var myVar = "I am a var";

// 3. The 'let/const' Safety (TDZ)
// console.log(myLet); // ❌ ReferenceError: Cannot access 'myLet' before initialization
let myLet = "I am a let";

// 4. Function Expressions (Follow variable rules)
// try {
//   sayHi(); 
// } catch (e) {
//   console.log(e.message); // ❌ "sayHi is not a function" (TypeError: var name is undefined at call time)
// }
// var sayHi = () => console.log("Hi!"); 
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 6. Strict Mode

**Strict Mode** (`"use strict";`) is a way to opt into a restricted variant of JavaScript. It is not a separate language, but a mode that makes the engine enforce stricter parsing and error handling, helping you write more secure and optimized code.

### 6.1 Why Use Strict Mode?

Without strict mode, JavaScript often fails silently or allows "bad" code to run, which can lead to difficult-to-debug issues.

**Key Benefits:**
*   **Prevents Accidental Globals:** In sloppy mode, assigning a value to an undeclared variable automatically creates a global variable. Strict mode throws a `ReferenceError`.
*   **Eliminates Silent Errors:** It turns silent failures (like assigning to a read-only property) into explicit errors.
*   **Secures the `this` Keyword:** In sloppy mode, if `this` is null or undefined, it defaults to the global object. In strict mode, it remains `undefined`.
*   **Optimization Ready:** It allows JavaScript engines to perform more aggressive optimizations because the code follows more predictable rules.

### 6.2 Implementation & Examples

To enable strict mode, you place the `"use strict";` directive at the very top of your script or within a function.

```javascript
// --- Example 1: Preventing Global Leaks ---

// Sloppy Mode (Default)
function sloppyFunction() {
  leakedVar = "I am a global variable now!"; // No declaration!
}
sloppyFunction();
console.log(leakedVar); // "I am a global variable now!"

// Strict Mode
function strictFunction() {
  "use strict";
  // leakedVar = "I am a global variable now!"; // ❌ ReferenceError: leakedVar is not defined
}
strictFunction();


// --- Example 2: The 'this' Keyword Behavior ---

// Sloppy Mode: a plain function call sets `this` to the global object.
function checkThis() {
  console.log("this is:", this);
}
checkThis(); // ⚠️ logs the Window/Global object

// Strict Mode: `this` stays undefined inside a strict function.
// Note: strictness is per-function, so "use strict" must be INSIDE the
// function whose `this` we are inspecting.
function strictCheckThis() {
  "use strict";
  console.log("this is:", this);
}
strictCheckThis(); // ✅ logs undefined
```

### 6.3 Comparison: Sloppy vs. Strict Mode

| Feature | Sloppy Mode | Strict Mode |
| :--- | :--- | :--- |
| **Undeclared Variables** | Creates a global variable | Throws `ReferenceError` |
| **`this` in global function** | Refers to `window` / `global` | Is `undefined` |
| **Duplicate Parameter Names** | Allowed | Throws `SyntaxError` |
| **Deleting non-deletable props** | Fails silently | Throws `TypeError` |

> [!IMPORTANT]
> **Modern JavaScript (ES6 Modules):** All code inside ES6 modules is **automatically in strict mode**. You do not need to add `"use strict";` if you are using `import` and `export` statements.

[↑ Back to Table of Contents](#table-of-contents)
