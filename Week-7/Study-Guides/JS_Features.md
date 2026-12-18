# JavaScript Features: Working with the Language

## Table of Contents

* [1. Functions](#1-functions)
    * [1.1 Function Declarations vs. Expressions](#11-function-declarations-vs-expressions)
    * [1.2 Arrow Functions and Default Parameters](#12-arrow-functions-and-default-parameters)
    * [1.3 Closures and the 'this' Context](#13-closures-and-the-this-context)
* [2. The 'this' Keyword](#2-the-this-keyword)
    * [2.1 The Four Binding Rules](#21-the-four-binding-rules)
    * [2.2 Implicit, Explicit, and Default Binding](#22-implicit-explicit-and-default-binding)
    * [2.3 Arrow Functions and Lexical 'this'](#23-arrow-functions-and-lexical-this)
* [3. Template Literals](#3-template-literals)
    * [3.1 Key Features](#31-key-features)
    * [3.2 Implementation & Examples](#32-implementation--examples)
* [4. Arrays](#4-arrays)
    * [4.1 Array Fundamentals](#41-array-fundamentals)
    * [4.2 Common Array Methods](#42-common-array-methods)
* [5. Spread and Rest Operators](#5-spread-and-rest-operators)
    * [5.1 The Spread Operator (`...`)](#51-the-spread-operator-)
    * [5.2 The Rest Operator (`...`)](#52-the-rest-operator-)
    * [5.3 Summary Comparison](#53-summary-comparison)
* [6. Errors](#6-errors)
    * [6.1 The Error Object Hierarchy](#61-the-error-object-hierarchy)
    * [6.2 Exception Handling: `try...catch...finally`](#62-exception-handling-trycatchfinally)
    * [6.3 Throwing Custom Errors](#63-throwing-custom-errors)
* [7. Classes](#7-classes)
    * [7.1 Core Components](#71-core-components)
    * [7.2 Basic Implementation](#72-basic-implementation)
    * [7.3 Inheritance: The `extends` and `super` Keywords](#73-inheritance-the-extends-and-super-keywords)
    * [7.4 Getters and Setters](#74-getters-and-setters)
* [8. Data Structures](#8-data-structures)
    * [8.1 Map](#81-map)
    * [8.2 Set](#82-set)
    * [8.3 WeakMap and WeakSet](#83-weakmap-and-weakset)
    * [8.4 Map vs. Object](#84-map-vs-object)
    * [8.5 Iterating: for...of and for...in](#85-iterating-forof-and-forin)
    * [8.6 Choosing the Right Structure](#86-choosing-the-right-structure)
* [9. Working with Objects](#9-working-with-objects)
    * [9.1 Property Shorthand and Computed Keys](#91-property-shorthand-and-computed-keys)
    * [9.2 Destructuring](#92-destructuring)
    * [9.3 Object.keys, values, and entries](#93-objectkeys-values-and-entries)
    * [9.4 Copying and Merging Objects](#94-copying-and-merging-objects)
    * [9.5 Checking for Properties](#95-checking-for-properties)
    * [9.6 Optional Chaining and Nullish Coalescing](#96-optional-chaining-and-nullish-coalescing)
* [10. Common Pitfalls (Gotchas)](#10-common-pitfalls-gotchas)
    * [10.1 The Pitfall Catalog](#101-the-pitfall-catalog)
    * [10.2 Floating-Point Precision](#102-floating-point-precision)
    * [10.3 Mutation Side-Effects](#103-mutation-side-effects)

***

## 1. Functions

**Functions** are the fundamental building blocks of JavaScript. They are reusable blocks of code designed to perform specific tasks, allowing for abstraction, modularity, and the implementation of complex logic through composition.

In JavaScript, functions are **First-Class Citizens**, meaning they can be treated like any other variable: they can be passed as arguments to other functions, returned from functions, and assigned to variables.

### 1.1 Function Declarations vs. Expressions

The way a function is defined in JavaScript significantly impacts its behavior, particularly regarding **hoisting** and **scope**.

| Feature | Function Declaration | Function Expression |
| :--- | :--- | :--- |
| **Syntax** | `function name() { ... }` | `const name = function() { ... };` |
| **Hoisting** | ✅ **Fully hoisted**. Can be called before definition. | ⚠️ The binding follows its variable's hoisting rules (`var` → `undefined`; `const`/`let` → TDZ), so it cannot be called before the assignment runs. |
| **Use Case** | General-purpose, top-level logic. | Closures, callbacks, and limiting scope. |
| **Flexibility** | Fixed name and structure. | Can be anonymous or assigned to variables. |

> [!TIP]
> Use **Function Declarations** when you want a function to be available throughout the entire scope. Use **Function Expressions** when you want to control exactly when the function becomes available, which is often safer in large-scale applications.

```javascript
// 1. Function Declaration (Hoisted)
greet(); // ✅ Works!

function greet() {
  console.log("Hello from the declaration!");
}

// 2. Function Expression (Not Hoisted)
// sayHi(); // ❌ ReferenceError: Cannot access 'sayHi' before initialization

const sayHi = function() {
  console.log("Hi from the expression!");
};
sayHi(); // ✅ Works!
```

### 1.2 Arrow Functions and Default Parameters

Modern JavaScript (ES6+) introduced more concise ways to write functions, specifically targeting common patterns like short callbacks and parameter handling.

#### Arrow Functions
**Arrow functions** provide a compact syntax and, crucially, **lexical `this` binding**. Unlike traditional functions, they do not create their own `this` context; instead, they inherit it from the enclosing scope.

```javascript
// Traditional Function
const multiply = function(a, b) {
  return a * b;
};

// Arrow Function (Concise)
const multiplyArrow = (a, b) => a * b;

// Single Parameter (No parentheses needed)
const square = x => x * x;

// Multi-line Body (Requires explicit return)
const complexTask = (x) => {
  const y = x * 2;
  return y + 10;
};
```

#### Default Parameters
To prevent errors caused by `undefined` arguments, **Default Parameters** allow you to specify fallback values directly in the function signature.

```javascript
function createUser(name, role = "Guest", status = "Active") {
  console.log(`User: ${name}, Role: ${role}, Status: ${status}`);
}

createUser("Alice");                // User: Alice, Role: Guest, Status: Active
createUser("Bob", "Admin");         // User: Bob, Role: Admin, Status: Active
createUser("Charlie", undefined);   // User: Charlie, Role: Guest, Status: Active
```

### 1.3 Closures and the 'this' Context

The most common source of bugs in JavaScript is the misunderstanding of how `this` and **Closures** interact within functions.

#### The `this` Context
The value of `this` is determined by **how** a function is called, not where it is defined (except for arrow functions).

> [!WARNING]
> When passing a method as a callback (e.g., in `setTimeout` or an event listener), the `this` context is often lost and reverts to the global object or `undefined`. Use **Arrow Functions** or `.bind()` to preserve the context.

```javascript
const user = {
  name: "Alice",
  greet: function() {
    console.log(`Hi, I am ${this.name}`);
  },
  // The Arrow Function trap
  greetArrow: () => {
    console.log(`Hi, I am ${this.name}`); 
  }
};

user.greet();      // ✅ "Hi, I am Alice"
user.greetArrow(); // ❌ "Hi, I am " (this is the global/window object — its .name is not the user's)
```

#### Closures: Function + Lexical Environment
A **Closure** is the combination of a function bundled together with references to its surrounding state (the lexical environment). This allows an inner function to access variables from an outer function even after the outer function has finished executing.

```javascript
function createCounter() {
  let count = 0; // Private variable

  return {
    increment: () => {
      count++;
      return count;
    },
    decrement: () => {
      count--;
      return count;
    }
  };
}

const myCounter = createCounter();
console.log(myCounter.increment()); // 1
console.log(myCounter.increment()); // 2
// count is inaccessible from the outside, providing true encapsulation.
```

[↑ Back to Table of Contents](#table-of-contents)

***

## 2. The 'this' Keyword

**`this`** is one of the most misunderstood concepts in JavaScript. It is a keyword that refers to an **execution context**—essentially, it points to the object that is currently "owning" or executing the code.

Unlike variables, the value of `this` is not static. It is **dynamically determined** at runtime based on *how* a function is invoked, rather than where it is defined (with the notable exception of arrow functions).

> [!IMPORTANT]
> Mastering `this` is the key to understanding object-oriented programming in JavaScript and avoiding the common "lost context" bugs that occur when passing methods as callbacks.

### 2.1 The Four Binding Rules

To predict the value of `this`, you must identify which of the following four binding rules applies to the current call site.

| Binding Type | Rule | Context / Target |
| :--- | :--- | :--- |
| **1. Default Binding** | Function called as a standalone function. | The **Global Object** (`window` in browsers) or `undefined` in strict mode. |
| **2. Implicit Binding** | Function is called as a method of an object. | The **Object** before the dot (the "owner"). |
| **3. Explicit Binding** | Function is called using `.call()`, `.apply()`, or `.bind()`. | The **first argument** passed to those methods. |
| **4. `new` Binding** | Function is invoked as a constructor with the `new` keyword. | The **newly created empty object**. |

---

### 2.2 Implicit, Explicit, and Default Binding

#### 1. Default & Implicit Binding
The difference between a standalone function call and a method call is the presence of an "owner" object.

```javascript
const user = {
  name: "Alice",
  // Implicit Binding: 'this' refers to 'user'
  greet() {
    console.log(`Hello, my name is ${this.name}`);
  }
};

function standalone() {
  // Default Binding: 'this' refers to Window/Global
  console.log("Global name:", this.name);
}

user.greet();      // ✅ "Hello, my name is Alice"
standalone();      // ⚠️ "Global name: " (in non-strict mode; this.name is the window's, which is empty/undefined)
```

#### 2. Explicit Binding (`call`, `apply`, `bind`)
You can manually "force" a function to use a specific object as its `this` context.

```javascript
function introduce(greeting, punctuation) {
  console.log(`${greeting}, I am ${this.name}${punctuation}`);
}

const person = { name: "Bob" };

// .call() - Arguments passed individually
introduce.call(person, "Hi", "!"); // "Hi, I am Bob!"

// .apply() - Arguments passed as an array
introduce.apply(person, ["Hey", "."]); // "Hey, I am Bob."

// .bind() - Returns a NEW function with 'this' permanently bound
const boundIntroduce = introduce.bind(person);
boundIntroduce("Greetings", "..."); // "Greetings, I am Bob..."
```

#### 3. Constructor Binding (`new`)
When you use the `new` keyword, JavaScript creates a new object and sets `this` to point to that object.

```javascript
function Car(make, model) {
  this.make = make;
  this.model = model;
}

const myCar = new Car("Tesla", "Model 3");
console.log(myCar.make); // ✅ "Tesla"
```

---

### 2.3 Arrow Functions and Lexical 'this'

#### The Arrow Function Exception (Lexical `this`)
Arrow functions do **not** have their own `this` binding. Instead, they capture the `this` value of the enclosing lexical scope at the time they are created. This makes them perfect for callbacks but dangerous for object methods.

```javascript
const timer = {
  seconds: 0,
  start() {
    // Arrow function inherits 'this' from start(), which is 'timer'
    setInterval(() => {
      this.seconds++;
      console.log(this.seconds);
    }, 1000);
  }
};

timer.start(); // ✅ Works perfectly. 'this' is correctly 'timer'.
```

#### Comparative Analysis: `this` Behavior Summary

| Context | `this` Value | Typical Use Case |
| :--- | :--- | :--- |
| **Global Scope** | `window` / `global` | Top-level variables/functions |
| **Object Method** | The Object itself | Encapsulated object logic |
| **Arrow Function** | Inherited from parent | Callbacks (e.g., `setTimeout`, `.map`) |
| **Constructor** | The new instance | Creating multiple similar objects |

> [!WARNING]
> **The Callback Trap:** When you pass an object method as a callback (e.g., `setTimeout(user.greet, 1000)`), the implicit binding is lost, and `this` reverts to the global object. Always use an arrow function or `.bind()` to maintain context.

[↑ Back to Table of Contents](#table-of-contents)

***

## 3. Template Literals

**Template Literals** are a modern, more powerful way to work with strings in JavaScript. Introduced in ES6, they replace the older method of string concatenation (using the `+` operator) with a much cleaner, more readable syntax using **backticks** (`` ` ``).

Template literals are essential for creating dynamic strings where variables or complex logic need to be embedded directly within the text.

### 3.1 Key Features

*   **String Interpolation:** Use the `${expression}` syntax to embed variables, function calls, or any JavaScript expression directly into the string.
*   **Multi-line Strings:** Unlike standard single or double-quoted strings, template literals preserve line breaks, allowing you to write multi-line text without using escape characters like `\n`.
*   **Expression Evaluation:** You can perform math or logic inside the interpolation braces, making the string a dynamic result of code execution.

### 3.2 Implementation & Examples

The following examples demonstrate the transition from traditional concatenation to modern template literals.

```javascript
const user = "Alice";
const itemsCount = 5;
const price = 19.99;

// --- 1. Traditional Concatenation (The "Old" Way) ---
// Hard to read, error-prone with spaces, and messy with newlines.
const oldWay = "Hello, " + user + "!\n" + 
               "You have " + itemsCount + " items in your cart.\n" + 
               "Total: $" + price;

console.log("--- Old Way ---");
console.log(oldWay);


// --- 2. Template Literals (The Modern Way) ---
// Highly readable, easy to maintain, and handles newlines naturally.
const modernWay = `Hello, ${user}!
You have ${itemsCount} items in your cart.
Total: $${price}`;

console.log("\n--- Modern Way ---");
console.log(modernWay);


// --- 3. Embedding Expressions & Logic ---
// You aren't limited to just variables; you can run code inside the `${}`.
const isPremium = true;

const statusMessage = `Account Status: ${isPremium ? "⭐ Premium Member" : "Standard Member"}
Next billing cycle: ${new Date().toLocaleDateString()}
Discount Applied: ${10 * 0.5}%`; // Calculating 50% of 10 inline

console.log("\n--- Logic in Literals ---");
console.log(statusMessage);
```

> [!TIP]
> **Avoid "String Soup":** If you find yourself using more than two `+` operators to build a single string, refactor it to a **Template Literal**. It significantly reduces the chance of missing a space or a comma.

[↑ Back to Table of Contents](#table-of-contents)

***

## 4. Arrays

**Arrays** are high-level, list-like objects used to store ordered collections of multiple values under a single variable name. Unlike many other languages, JavaScript arrays are **dynamic**—they can grow or shrink in size automatically, and they can hold a mix of different data types (though keeping them homogeneous is a best practice for clarity).

In JavaScript, arrays are specialized objects that come equipped with a vast library of built-in methods for searching, transforming, and manipulating data.

### 4.1 Array Fundamentals

| Feature | Description |
| :--- | :--- |
| **Indexing** | Elements are accessed via a **zero-based index** (the first element is at index `0`). |
| **Length Property** | The `.length` property automatically tracks the number of elements in the array. |
| **Mutability** | Arrays are **mutable**; you can change, add, or remove elements without creating a new array. |
| **Heterogeneity** | An array can contain primitives, objects, other arrays, or even functions. |

### 4.2 Common Array Methods

To master arrays, you must understand the distinction between methods that **mutate** (change) the original array and those that are **non-mutating** (return a new array).

#### A. Basic Manipulation (Mutating)
These methods directly alter the array they are called upon.

```javascript
const fruits = ["Apple", "Banana"];

// .push() - Adds to the end
fruits.push("Cherry"); // ["Apple", "Banana", "Cherry"]

// .pop() - Removes from the end
fruits.pop(); // ["Apple", "Banana"]

// .unshift() - Adds to the beginning
fruits.unshift("Mango"); // ["Mango", "Apple", "Banana"]

// .shift() - Removes from the beginning
fruits.shift(); // ["Apple", "Banana"]

console.log("Basic Manipulation:", fruits);
```

#### B. Transformation & Iteration (Non-Mutating)
These are the "workhorse" methods of modern JavaScript. They do not change the original array but instead return a new version of the data.

```javascript
const numbers = [1, 2, 3, 4, 5];

// .map() - Transforms every element
// Creates a new array where every number is doubled
const doubled = numbers.map(num => num * 2); 
// doubled: [2, 4, 6, 8, 10]

// .filter() - Selects elements based on a condition
// Creates a new array containing only numbers greater than 3
const filtered = numbers.filter(num => num > 3); 
// filtered: [4, 5]

// .reduce() - Accumulates array values into a single result
// Calculates the sum of all numbers
const sum = numbers.reduce((accumulator, current) => accumulator + current, 0); 
// sum: 15

console.log("Mapped:", doubled);
console.log("Filtered:", filtered);
console.log("Reduced Sum:", sum);
```

#### C. Searching & Inspection
Methods used to find specific elements or check for existence.

```javascript
const colors = ["red", "green", "blue", "green"];

// .indexOf() - Returns the first index of a value, or -1 if not found
console.log(colors.indexOf("green")); // 1

// .includes() - Returns true/false if the value exists
console.log(colors.includes("blue")); // true

// .find() - Returns the first element that passes a test
const found = colors.find(color => color.startsWith("b")); 
// found: "blue"
```

> [!WARNING]
> **Mutation Side-Effects:** Be careful when using mutating methods like `.push()` or `.splice()` on arrays that are being used as "state" in frameworks like React. In those environments, you should almost always use non-mutating methods (like the spread operator or `.map()`) to ensure predictable data flow.

#### D. Iterating with for...of

The `for...of` loop iterates over the **values** of any iterable — arrays included — without index bookkeeping.

```javascript
const fruits = ["apple", "banana", "cherry"];

for (const fruit of fruits) {
  console.log(fruit);
}
// apple
// banana
// cherry
```

> [!TIP]
> `for...of` also works on `Map`, `Set`, and strings. See [§8.5](#85-iterating-forof-and-forin) for the full iteration story, including `for...in` for object keys.

[↑ Back to Table of Contents](#table-of-contents)

***

## 5. Spread and Rest Operators

While they look identical in syntax—using the triple-dot (`...`)—the **Spread** and **Rest** operators serve diametrically opposite purposes. The easiest way to distinguish them is by their context: **Spread** "unpacks" an array into individual elements, while **Rest** "packs" multiple elements into a single array.

---

### 5.1 The Spread Operator (`...`)
**Role: Unpacking.**
Spread takes an iterable (like an array or an object) and expands its contents into individual components. This is incredibly useful for copying, merging, and passing arguments.

#### A. Copying and Merging Arrays
Instead of using complex loops, you can use spread to create shallow copies or combine multiple arrays.

```javascript
const basicTask = ["Code", "Test"];
const advancedTask = ["Deploy", "Monitor"];

// Merging arrays
const fullWorkflow = [...basicTask, ...advancedTask]; 
// ["Code", "Test", "Deploy", "Monitor"]

// Creating a shallow copy (Prevents mutating the original)
const original = [1, 2, 3];
const copy = [...original];

copy.push(4);
console.log(original); // [1, 2, 3] (Stays safe!)
console.log(copy);     // [1, 2, 3, 4]
```

#### B. Merging Objects
Spread works on objects too, allowing you to combine properties or overwrite existing ones.

```javascript
const userBase = { name: "Alice", role: "User" };
const userPermissions = { permissions: ["read", "write"] };

// Combining objects
const completeUser = { ...userBase, ...userPermissions, role: "Admin" };

console.log(completeUser);
// { name: "Alice", role: "Admin", permissions: ["read", "write"] }
// Note: 'role' was overwritten by the later property.
```

---

### 5.2 The Rest Operator (`...`)
**Role: Gathering.**
Rest is used in function parameters or destructuring assignments. It "gathers" the remaining parts of an argument list or an object into a single, cohesive array or object.

#### A. Gathering Function Arguments
When you don't know how many arguments will be passed to a function, use Rest to capture them all.

```javascript
// The 'rest' parameter gathers all arguments into an array named 'args'
function sumAll(...args) {
  return args.reduce((total, current) => total + current, 0);
}

console.log(sumAll(1, 2));          // 3
console.log(sumAll(10, 20, 30, 40)); // 100
```

#### B. Destructuring with Rest
Rest is powerful when you want to extract specific pieces of data and group "everything else" together.

```javascript
const settings = {
  theme: "dark",
  fontSize: "16px",
  language: "en",
  timezone: "UTC"
};

// Extract 'theme', and gather everything else into 'otherSettings'
const { theme, ...otherSettings } = settings;

console.log(theme);          // "dark"
console.log(otherSettings);  // { fontSize: "16px", language: "en", timezone: "UTC" }
```

---

### 5.3 Summary Comparison

| Feature | **Spread** (`...`) | **Rest** (`...`) |
| :--- | :--- | :--- |
| **Action** | **Unpacks** elements/properties | **Gathers** elements/properties |
| **Location** | In an array literal, object literal, or function call | In a function parameter list or destructuring pattern |
| **Goal** | To expand/distribute data | To collect/condense data |
| **Visual Aid** | `[...array]` → `element1, element2...` | `[first, ...rest]` → `rest` becomes `[second, third...]` |

> [!IMPORTANT]
> **The "Last Position" Rule:** When using the **Rest** operator in destructuring or function parameters, it **must be the very last element**. You cannot have another variable following a rest parameter (e.g., `function(...args, last) {}` is a `SyntaxError`).

[↑ Back to Table of Contents](#table-of-contents)

***

## 6. Errors

In JavaScript, an **Error** is an object that represents a problem encountered during the execution of a script. Rather than allowing a program to continue in an unstable or unpredictable state, JavaScript uses an **Exception** mechanism to signal that something has gone wrong, allowing the developer to "catch" the error and handle it gracefully.

---

### 6.1 The Error Object Hierarchy

All errors in JavaScript are instances of the built-in `Error` class. This class provides three fundamental properties:
*   **`name`**: The type of error (e.g., `"TypeError"`).
*   **`message`**: A human-readable description of the error.
*   **`stack`**: (Non-standard but widely supported) A trace of the function calls that led to the error.

#### Common Built-in Error Types

| Error Type | Trigger Condition | Example |
| :--- | :--- | :--- |
| **`Error`** | Generic error used for custom logic. | `throw new Error("Something went wrong");` |
| **`SyntaxError`** | Code that breaks the rules of the language. | `const x = ; // Missing value` |
| **`ReferenceError`** | Attempting to access a variable that doesn't exist. | `console.log(nonExistentVar);` |
| **`TypeError`** | Performing an operation on an incompatible type. | `"string".toUpperCase()` is fine, but `null.toUpperCase()` throws this. |
| **`RangeError`** | A numeric value is outside its allowed range. | `new Array(-1);` |

---

### 6.2 Exception Handling: `try...catch...finally`

To prevent a single error from crashing your entire application, you use a `try...catch` block. This creates a "safety net" around risky code.

#### The Workflow
1.  **`try`**: The block of code you want to attempt to run.
2.  **`catch`**: The block that executes **only if** an error occurs inside the `try` block. It receives the error object as an argument.
3.  **`finally`**: A block that executes **regardless** of whether an error occurred or not. This is ideal for "cleanup" tasks (like closing a file or stopping a loading spinner).

```javascript
function processData(data) {
  console.log("Starting process...");

  try {
    // Risky operation: accessing a property on potentially null data
    if (!data) {
      throw new Error("No data provided!"); // Manually throwing an error
    }
    
    console.log(`Processing: ${data.name}`);
    
    if (data.value < 0) {
      throw new RangeError("Value cannot be negative!");
    }

  } catch (error) {
    // Handle the error
    console.error(`❌ ERROR: [${error.name}] ${error.message}`);
  } finally {
    // This always runs, whether the try succeeded or the catch triggered
    console.log("Cleanup: Process attempt complete.\n");
  }
}

// Case 1: Success
processData({ name: "Alice", value: 10 });

// Case 2: Manual Error (No data)
processData(null);

// Case 3: Range Error
processData({ name: "Bob", value: -5 });
```

---

### 6.3 Throwing Custom Errors

You are not limited to the built-in error types. You can use the `throw` keyword to trigger your own errors based on your application's specific business logic.

```javascript
class AuthenticationError extends Error {
  constructor(message) {
    super(message);
    this.name = "AuthenticationError";
  }
}

function login(password) {
  if (password !== "secret123") {
    throw new AuthenticationError("Invalid credentials provided.");
  }
  return "Login successful!";
}

try {
  console.log(login("wrong_password"));
} catch (err) {
  if (err instanceof AuthenticationError) {
    console.error("Security Alert:", err.message);
  } else {
    console.error("General Error:", err.message);
  }
}
```

> [!IMPORTANT]
> **Don't Swallow Errors:** Avoid empty `catch` blocks (e.g., `catch (e) {}`). This is known as "swallowing" an error. It makes debugging nearly impossible because the failure happens silently, leaving the application in an unknown state. Always at least `console.error` the error or log it to a monitoring service.

[↑ Back to Table of Contents](#table-of-contents)

***

## 7. Classes

**Classes** in JavaScript are a syntactic sugar built on top of the language's existing **prototypal inheritance**. While JavaScript remains a prototype-based language under the hood, the `class` syntax provides a much cleaner, more familiar, and more organized way to implement **Object-Oriented Programming (OOP)**.

Classes act as "blueprints" for creating objects, allowing you to group data (properties) and behavior (methods) together into a single, reusable structure.

---

### 7.1 Core Components

A standard class consists of several key elements that define its structure and lifecycle.

| Component | Purpose |
| :--- | :--- |
| **`constructor`** | A special method that runs automatically when a new instance is created. It is used to initialize object properties. |
| **Properties** | Variables attached to the class that hold the state of the object. |
| **Methods** | Functions defined within the class that define the behavior of the objects. |
| **`extends`** | The keyword used to create a **Subclass**, inheriting all properties and methods from a **Parent Class**. |
| **`super()`** | A function called within a subclass constructor to execute the parent class's constructor. |

---

### 7.2 Basic Implementation

Here is a fundamental example of a class defining a blueprint for a `User`.

```javascript
class User {
  // The constructor initializes the unique state of each user
  constructor(name, email) {
    this.name = name;
    this.email = email;
    this.isLoggedIn = false;
  }

  // A method defining behavior
  login() {
    this.isLoggedIn = true;
    console.log(`${this.name} has logged in.`);
  }

  logout() {
    this.isLoggedIn = false;
    console.log(`${this.name} has logged out.`);
  }
}

// Creating "instances" of the User class
const user1 = new User("Alice", "alice@example.com");
const user2 = new User("Bob", "bob@example.com");

user1.login();   // "Alice has logged in."
console.log(user2.isLoggedIn); // false (Bob's state is independent)
```

---

### 7.3 Inheritance: The `extends` and `super` Keywords

Inheritance allows you to create specialized versions of a general class. This follows the **"is-a" relationship** (e.g., a `Dog` *is a* `Animal`).

```javascript
// Parent Class
class Animal {
  constructor(name) {
    this.name = name;
  }

  makeSound() {
    console.log(`${this.name} makes a generic noise.`);
  }
}

// Subclass (Child)
class Dog extends Animal {
  constructor(name, breed) {
    // 1. Call the parent constructor using super()
    // This MUST be called before using 'this' in a subclass
    super(name); 
    
    // 2. Add new properties unique to Dog
    this.breed = breed;
  }

  // Method Overriding: Replacing a parent method with a specific version
  makeSound() {
    console.log(`${this.name} (a ${this.breed}) barks: Woof! Woof!`);
  }
}

const myDog = new Dog("Buddy", "Golden Retriever");
myDog.makeSound(); // "Buddy (a Golden Retriever) barks: Woof! Woof!"
```

---

### 7.4 Getters and Setters

Classes allow you to control how properties are accessed and modified using **Accessors**. This is useful for validation or performing logic whenever a value is read or changed.

```javascript
class BankAccount {
  #balance = 0; // Private field (denoted by #)

  constructor(owner) {
    this.owner = owner;
  }

  // Getter: Allows reading a property like a regular variable
  get balance() {
    return `Your current balance is $${this.#balance}`;
  }

  // Setter: Allows logic to run when a property is assigned
  set balance(amount) {
    if (amount <= 0) {
      console.error("Deposit must be a positive number!");
      return;
    }
    this.#balance += amount;
    console.log(`Successfully deposited $${amount}`);
  }
}

const account = new BankAccount("Charlie");

account.balance = 100;  // Triggers the setter
account.balance = -50;  // Triggers validation error

console.log(account.balance); // Triggers the getter: "Your current balance is $100"
```

> [!IMPORTANT]
> **Private Fields (`#`):** By prefixing a property name with `#`, you make it truly private. It cannot be accessed or modified from outside the class instance, ensuring strict **encapsulation** and preventing accidental state corruption.

[↑ Back to Table of Contents](#table-of-contents)

***

## 8. Data Structures

**Data Structures** are specialized containers that store and organize data so it can be accessed and modified efficiently. Beyond the **Array** (§4), JavaScript ships with four more built-in structures: **Map**, **Set**, **WeakMap**, and **WeakSet**.

---

### 8.1 Map

A **Map** holds **key-value pairs** where the keys can be **any value** — strings, numbers, objects, even functions. Unlike plain objects, a Map remembers the **insertion order** of its entries and exposes a dedicated `.size` property.

```javascript
const cart = new Map();

// .set(key, value) - add or update an entry
cart.set("apple", 3);
cart.set("banana", 5);

// .get(key) - read a value
console.log(cart.get("apple"));   // 3

// .has(key) - check existence
console.log(cart.has("banana"));  // true

// .size - number of entries
console.log(cart.size);           // 2

// .delete(key) - remove an entry
console.log(cart.delete("apple")); // true
console.log(cart.size);            // 1
```

**Objects as keys** are where Map shines — an object's identity (not its string form) becomes the key.

```javascript
const user1 = { id: 1 };
const visits = new Map();

visits.set(user1, 10);
console.log(visits.get(user1)); // 10
```

> [!TIP]
> **Map keys use identity, not string conversion.** `visits.get({ id: 1 })` returns `undefined` — a *different* object, even with identical content, is a different key.

---

### 8.2 Set

A **Set** stores **unique values** of any type. Adding a value that is already present is a no-op, which makes Set the idiomatic tool for **deduplication**.

```javascript
const tags = new Set();

// .add(value) - duplicates are silently ignored
tags.add("js");
tags.add("js");   // ignored - already present
tags.add("node");

console.log(tags.size);         // 2
console.log(tags.has("js"));    // true
console.log(tags.delete("js")); // true
```

**Deduplication** — the classic one-liner:

```javascript
const duplicates = [1, 2, 2, 3, 3, 3];
const unique = [...new Set(duplicates)]; // [1, 2, 3]
```

---

### 8.3 WeakMap and WeakSet

**WeakMap** and **WeakSet** are the "weak" variants: their keys must be **objects**, and they hold only **weak references**. When no other reference to a key object remains, the entry is garbage-collected — the structure cannot leak memory.

```javascript
let user = { name: "Alice" };

const cache = new WeakMap();
cache.set(user, { lastLogin: "2026-12-15" });
console.log(cache.get(user).lastLogin); // 2026-12-15

const seen = new WeakSet();
seen.add(user);
console.log(seen.has(user)); // true

user = null; // No other references remain - the entry is now collectable
```

> [!IMPORTANT]
> **Weak structures are not iterable and have no `.size`.** Because entries can disappear at any moment (garbage collection), you cannot loop over a WeakMap/WeakSet or ask how many entries it holds. Use them for **caches** and **object-membership tracking** — never for data you need to enumerate.

---

### 8.4 Map vs. Object

| Feature | Object | Map |
| :--- | :--- | :--- |
| **Key types** | Strings and Symbols only | Any value (objects, functions, numbers) |
| **Order** | Insertion order for string keys (mostly) | Guaranteed insertion order |
| **Size** | Manual: `Object.keys(obj).length` | Built-in `.size` property |
| **Iteration** | `for...in` / `Object.entries()` | Directly iterable with `for...of` |
| **Performance** | General-purpose | Optimized for frequent add/delete |
| **Best for** | Fixed-shape records, JSON data | Dynamic key-value data, non-string keys |

> [!TIP]
> **Reach for Map when the keys are dynamic or non-string.** If your data is a fixed record that will be serialized to JSON, an Object is the right tool; if you are constantly adding/removing entries or keying by objects, use a Map.

---

### 8.5 Iterating: for...of and for...in

**`for...of`** iterates over the **values** of any *iterable* — arrays, strings, Maps, and Sets. **`for...in`** iterates over the **keys** of an object.

```javascript
// for...of: values of an array
const fruits = ["apple", "banana"];
for (const fruit of fruits) {
  console.log(fruit);
}

// for...of: entries of a Map (destructuring the [key, value] pair)
const cart = new Map([["apple", 3], ["banana", 5]]);
for (const [item, qty] of cart) {
  console.log(`${item}: ${qty}`);
}

// for...in: keys of an object
const user = { name: "Alice", age: 30 };
for (const key in user) {
  console.log(key, user[key]);
}
```

| Loop | Iterates | Works on | Gotcha |
| :--- | :--- | :--- | :--- |
| `for...of` | **Values** | Arrays, strings, Map, Set | Not usable on plain objects |
| `for...in` | **Keys** | Objects | Includes inherited enumerable properties; use `hasOwnProperty` to filter |

> [!WARNING]
> **`for...in` on an array is a trap.** It yields *indexes as strings* (`"0"`, `"1"`), not values, and can include inherited properties. Use `for...of` for arrays.

---

### 8.6 Choosing the Right Structure

| Need | Use |
| :--- | :--- |
| Ordered list of values, possibly duplicates | **Array** (§4) |
| Unique values / deduplication | **Set** |
| Key-value pairs with non-string keys | **Map** |
| Fixed-shape record, JSON serialization | **Object** |
| Cache or private data tied to objects | **WeakMap** |
| Membership tracking of objects | **WeakSet** |

[↑ Back to Table of Contents](#table-of-contents)

***

## 9. Working with Objects

**Working with Objects** means more than defining them — it means reading, copying, merging, and safely navigating their properties. This section covers the practical manipulation toolkit: shorthand, destructuring, `Object.keys/values/entries`, `Object.assign`, property checks, and the modern safe-access operators.

---

### 9.1 Property Shorthand and Computed Keys

**Property shorthand** lets you drop the `key: value` boilerplate when the variable name matches the key. **Computed keys** let you build property names dynamically with `[expression]`.

```javascript
const name = "Alice";
const age = 30;

// Shorthand: variable name becomes the key
const user = { name, age };
console.log(user); // { name: "Alice", age: 30 }

// Computed key: the key is evaluated at runtime
const key = "role";
const employee = { [key]: "Admin" };
console.log(employee); // { role: "Admin" }
```

---

### 9.2 Destructuring

**Destructuring** unpacks values from objects or arrays into individual variables in one statement. It is the modern replacement for repetitive `obj.prop` / `arr[0]` access.

#### Object Destructuring

```javascript
const user = { name: "Alice", age: 30, city: "London" };

// Extract properties by name
const { name, age } = user;
console.log(name, age); // Alice 30

// Rename with ':'
const { name: fullName } = user;
console.log(fullName); // Alice

// Default values - only used when the property is undefined
const { city = "Unknown", country = "Unknown" } = user;
console.log(city, country); // London Unknown

// Nested destructuring
const profile = { user: { name: "Bob" } };
const { user: { name: userName } } = profile;
console.log(userName); // Bob
```

#### Array Destructuring

```javascript
const colors = ["red", "green", "blue"];

// Positional extraction
const [first, second] = colors;
console.log(first, second); // red green

// Skipping elements with empty slots
const [, , third] = colors;
console.log(third); // blue

// Swapping variables without a temp variable
let a = 1, b = 2;
[a, b] = [b, a];
console.log(a, b); // 2 1
```

#### Destructuring in Function Parameters

```javascript
function greet({ name, age }) {
  return `Hello, ${name}! You are ${age}.`;
}

console.log(greet({ name: "Alice", age: 30 })); // Hello, Alice! You are 30.
```

> [!TIP]
> **Combine destructuring with Rest (§5.2B)** to extract known properties and gather the rest: `const { theme, ...otherSettings } = settings;`

---

### 9.3 Object.keys, values, and entries

These three static methods convert an object's contents into arrays, unlocking the full array toolkit (`.map`, `.filter`, `for...of`) for object data.

```javascript
const user = { name: "Alice", age: 30, city: "London" };

console.log(Object.keys(user));    // ["name", "age", "city"]
console.log(Object.values(user));  // ["Alice", 30, "London"]
console.log(Object.entries(user)); // [["name", "Alice"], ["age", 30], ["city", "London"]]

// The idiomatic object loop: entries + destructuring
for (const [key, value] of Object.entries(user)) {
  console.log(`${key}: ${value}`);
}
```

---

### 9.4 Copying and Merging Objects

**`Object.assign(target, ...sources)`** copies properties from source objects into a target. The **spread operator** (§5.1B) does the same with cleaner syntax. Both produce **shallow** copies.

```javascript
const base = { name: "Alice", role: "User" };
const permissions = { canEdit: true };

// Object.assign - first argument is the target
const merged = Object.assign({}, base, permissions);
console.log(merged); // { name: "Alice", role: "User", canEdit: true }

// Spread - the modern equivalent
const merged2 = { ...base, ...permissions };
console.log(merged2); // { name: "Alice", role: "User", canEdit: true }
```

> [!WARNING]
> **Shallow means one level deep.** Nested objects are shared, not copied — mutating a nested property through the copy mutates the original too.

```javascript
const original = { nested: { count: 1 } };
const copy = { ...original };

copy.nested.count = 99;
console.log(original.nested.count); // 99 (⚠️ the original changed too!)
```

---

### 9.5 Checking for Properties

**`in`** checks a property anywhere in the prototype chain; **`hasOwnProperty()`** checks only the object's own properties.

```javascript
const user = { name: "Alice" };

console.log("name" in user);   // true
console.log("age" in user);    // false
console.log(user.hasOwnProperty("name")); // true

// The difference: inherited properties
const proto = { inherited: true };
const obj = Object.create(proto);

console.log("inherited" in obj);              // true  (inherited from proto)
console.log(obj.hasOwnProperty("inherited")); // false (not an own property)
```

> [!TIP]
> **Prefer `Object.hasOwn(obj, key)`** (ES2022) over `obj.hasOwnProperty(key)` — it works even when the object has no prototype or overrides `hasOwnProperty`.

---

### 9.6 Optional Chaining and Nullish Coalescing

**Optional chaining (`?.`)** short-circuits to `undefined` when the value before it is `null` or `undefined`, instead of throwing a `TypeError`. **Nullish coalescing (`??`)** supplies a fallback only for `null`/`undefined` — unlike `||`, it respects `0`, `""`, and `false` as valid values.

```javascript
const user = { profile: { name: "Alice" } };

// Safe access through possibly-missing levels
console.log(user.profile.name);  // Alice
console.log(user.address?.city); // undefined (no error!)
// user.address.city;            // ❌ TypeError: Cannot read properties of undefined

// Works on method calls too
const formatter = { format: (v) => v.toUpperCase() };
console.log(formatter.format?.("hi")); // HI
console.log(formatter.missing?.());    // undefined (no error)
```

```javascript
const config = { retries: 0 };

// ?? only falls back for null/undefined
console.log(config.retries ?? 10); // 0   (0 is a valid value)
console.log(config.missing ?? 10); // 10

// || falls back for ANY falsy value - often a bug
console.log(config.retries || 10); // 10  (⚠️ 0 was replaced!)
```

> [!IMPORTANT]
> **`??` and `||` are not interchangeable.** Use `??` when `0`, `""`, or `false` are legitimate values; use `||` only when you want a fallback for every falsy value. Also note: `?.` and `??` cannot be mixed with `&&`/`||` in the same expression without parentheses (`a ?? b || c` is a `SyntaxError`).

[↑ Back to Table of Contents](#table-of-contents)

***

## 10. Common Pitfalls (Gotchas)

**Common Pitfalls** are the JavaScript behaviors that surprise even experienced developers. Most trace back to a handful of root causes — coercion, scope, `this`, and mutation. This section consolidates them into one quick-reference.

---

### 10.1 The Pitfall Catalog

| Pitfall | Why It Bites | The Fix | Deep Dive |
| :--- | :--- | :--- | :--- |
| **Implicit coercion** | `5 + "5"` → `"55"`, not `10` | Prefer explicit `Number()` / `String()` | Type Coercion |
| **`var` leaks out of blocks** | Loop/`if` variables survive the block | Use `let` / `const` | Variable Scopes |
| **Losing `this` in callbacks** | `setTimeout(user.greet)` loses the owner | Arrow function or `.bind()` | §2.3 |
| **`NaN` never equals itself** | `NaN === NaN` → `false` | Use `Number.isNaN()` | Loose vs. Strict Equality |
| **Truthy/falsy surprises** | `0 == ""` → `true`; `[]` is truthy | Use `===`; know the falsy list | Truthy and Falsy Values |
| **Floating-point drift** | `0.1 + 0.2` ≠ `0.3` | Round explicitly or use integers | §10.2 |
| **Mutating shared state** | `.push()` changes the original array | Spread / `.map()` | §10.3 |

---

### 10.2 Floating-Point Precision

JavaScript numbers are IEEE-754 doubles, so most decimal fractions cannot be represented exactly. Arithmetic on them drifts.

```javascript
console.log(0.1 + 0.2);              // 0.30000000000000004
console.log(0.1 + 0.2 === 0.3);      // false

// Fix 1: round at the point of display
console.log((0.1 + 0.2).toFixed(2)); // "0.30"

// Fix 2: work in integer units (cents, not dollars)
console.log(Math.round((0.1 + 0.2) * 100) / 100); // 0.3
```

> [!WARNING]
> **Never compare floats with `===`.** Compare rounded values, or compare against a small epsilon (`Math.abs(a - b) < 1e-9`).

---

### 10.3 Mutation Side-Effects

Arrays and objects are **references**. Assigning one variable to another does not copy the data — both names point at the same memory, so mutating through one changes the other.

```javascript
const original = [1, 2, 3];
const copy = original; // same reference, NOT a copy

copy.push(4);
console.log(original); // [1, 2, 3, 4] (⚠️ the "original" changed!)

// A real copy: spread creates a new array
const safe = [...original];
safe.push(5);
console.log(original); // [1, 2, 3, 4] (untouched)
console.log(safe);     // [1, 2, 3, 4, 5]
```

> [!TIP]
> **Prefer non-mutating methods** (`.map()`, `.filter()`, spread) over mutating ones (`.push()`, `.splice()`) when data flows through functions or state — see the warning in §4.2.

[↑ Back to Table of Contents](#table-of-contents)
