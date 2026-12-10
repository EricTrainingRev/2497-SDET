# SDET Client Interview — Question Bank

> Questions and topics asked in previous client interviews, organized by topic.

## 1. Recent interview rounds

### 1.1 Technical topics covered

- Java, Selenium, Manual Testing
- API, Selenium, SQL, Java, Postman, Agile, Defect Lifecycle
- XPath, testing mentality, Java challenges
- Selenium methods, Java
- Selenium, Java, Rest Assured

### 1.2 Behavioral questions

- Tell me about yourself
- Background
- Project discussion — working alone vs. in a group; how long with Revature
- How Agile was used; what Agile "ceremonies" we did
- Agile-related questions
- "Do you have any questions for us?"

### 1.3 The 45-minute interview

1. Can you write code and explain how it shows polymorphism in Java?
2. Can you explain how to take a screenshot in Selenium?
3. Can you show us how to use Selenium to wait for an object besides `Thread.sleep`?
4. Can you show us how to take a screenshot in Playwright?
5. When using Cucumber, how do you link it to your test suites?
6. Can you write an inner join statement in SQL?
7. How do you plan your test cases to implement them in Cucumber?

Other topics from that round: Selenium and its personal use cases on the project, the testing lifecycle process, Cucumber details, and how the application's entities were set up.

## 2. Historic question bank (by topic)

### 2.1 Selenium & Web Automation

- What is Selenium?
- What is POM in Selenium?
- What are the different selectors / locators in Selenium? List and explain them.
- What is the best locator to use if available?
- How can we locate web elements? Are there different ways to get elements?
- What is XPath? What types of XPaths are there? How do you use XPath in Selenium?
- Difference between `findElement` and `findElements`
- What does `sendKeys` do?
- Syntax for finding a username, password and button element — and how do we verify the correct credentials were input?
- Explain the syntax of instantiating the WebDriver. What does it do?
- Explain the syntax of getting the URL in Selenium
- Explain the various waits in Selenium
- What are action classes and what are they used for?
- How to instantiate elements and provide information with them
- Do you know how to use JavaScript with Selenium? Where do we use it?
- How do you generate Selenium reports?
- How do we set up and implement Selenium? Where do we put the dependencies?
- How to take a screenshot in Selenium

### 2.2 Java & OOP

- What do you know about Java?
- The 4 principles of OOP — explain each
- What is polymorphism? Give an example. Difference between polymorphism and inheritance
- Rules we need to follow in method overriding and overloading
- What is method overloading?
- What is an abstract class? What is the difference between an abstract class and an interface?
- What is an interface? Why would we use abstract classes and interfaces?
- What is a constructor? What does a constructor do?
- What is the static keyword? What is the final keyword?
- How do we create a constant variable in Java?
- What is the difference between a static class and a public class?
- What are wrapper classes?
- What do you know about Java Collections? What collection frameworks have you used in your project?
- Difference between a List and a Set
- What happens when you add a duplicate key to a Map? A duplicate value to a Map? A duplicate value in a Set?
- Exceptions / exception handling in Java; what is the `throws` keyword; what is a try/catch block; how do you write a try/catch when you don't know what exception is thrown?

### 2.3 SQL & Databases

- How familiar are you with SQL?
- What are joins? List and explain them
- How does an outer join work? (follow-up: how does it work with tables with mismatching keys)
- What is a primary key and a foreign key?
- Given two tables, employee (id, name) and employee_salary (id, salary) — what type of query would we need to get the highest salary?
- What are safe data transfer practices for SQL?
- How would you protect data in a database?

### 2.4 Testing fundamentals (SDLC / STLC / test types)

- What is the Software Development Lifecycle?
- What are the levels of testing?
- List different testing types
- Functional and non-functional testing
- What is the difference between System testing and Integration testing?
- What is integration testing?
- What is regression testing?
- Why would you use automation testing?
- What is the Testing defect lifecycle?
- What is a Test Plan Document?
- What are test scripts?
- What are the different things needed when writing a test case?
- What is an API? What is API testing?
- How do we test an entire backend?
- What is TDD? What is the difference between BDD and TDD?

### 2.5 Cucumber & BDD

- What is Cucumber? Why do we use it with Selenium?
- How do you use Cucumber?
- What is the difference between a Feature and Scenarios?
- How do we write a login feature using Cucumber?
- What is a runner class?
- How is Cucumber essential in automation?
- How do you download/install Cucumber?
- How do feature files run?
- Give an example of a Scenario
- What is BDD?

### 2.6 Tools & frameworks

- What is Maven? How does Maven use dependencies? Where are dependencies located?
- What is Jenkins?
- What is JUnit? What are the different assertions?
- What is Mockito?
- Postman, Rest Assured, CI/CD ("have we interacted with CI/CD and if I can define them")

### 2.7 Background, career & behavioral

- Tell me about yourself
- Personal experience prior to Revature; educational background
- What you have done at Revature; how long with Revature
- Why did you make a career change?
- Why are you interested in testing?
- If you got to choose between working in testing or development, where would you want to work?
- Are you interested in different roles like data analyst, tester?
- Tell me about your experience in computer science
- What is your experience with project management?
- What technologies did you learn in your training?
- Challenges you faced as a team lead; how did you keep track of tasks as a team lead?
- In your portfolio you said you built your own PC — what components did you use?
- Do you have any questions for us?

## 3. Live coding activities

- Write unit tests to pull specific information from a database
- Given an input that is a number, return the next 20 odd numbers after that number
- Given an input, determine if it's a number and whether or not it's an even number
- Screen share: write a login feature for Selenium, add waits to everything, then verify user information is present after logging in
- Write a method to reverse a String
- Write a method to add spaces in a given String and then reverse it — no built-in methods
- SQL: given an employee table and a salary table, write a select statement to get the highest salaried employee in each department
