# DevOps

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. The DevOps Process](#2-the-devops-process)
* [3. DevOps Practices: The Agile Continuum](#3-devops-practices-the-agile-continuum)
    * [3.1 Continuous Integration](#31-continuous-integration)
    * [3.2 Continuous Delivery](#32-continuous-delivery)
    * [3.3 Continuous Deployment](#33-continuous-deployment)
* [4. Static Code Analysis Tools](#4-static-code-analysis-tools)
    * [4.1 Code Smells](#41-code-smells)
    * [4.2 Static Analysis in the Pipeline](#42-static-analysis-in-the-pipeline)
    * [4.3 SonarQube IDE vs SonarQube Cloud](#43-sonarqube-ide-vs-sonarqube-cloud)
* [5. Troubleshooting & Common Gotchas](#5-troubleshooting--common-gotchas)

***

## 1. High-Level Overview

**DevOps** — **Dev**elopment and **Op**erations — is a methodology that combines the development, deployment, and maintenance of code into a single, streamlined process. Ideally, that process is **automated as much as possible**, and its goal is to move software from idea to release quickly while shortening the feedback loop.

This guide covers the five-step DevOps process, the three Agile practices that smooth the pipeline (Continuous Integration, Continuous Delivery, Continuous Deployment), and the static code analysis tools that catch quality issues early.

[↑ Back to Table of Contents](#table-of-contents)

***

*The heart of DevOps is a repeatable pipeline. These five steps are the journey every change takes from a developer's editor to the end user.*

## 2. The DevOps Process

There are **five general steps** to a DevOps process, each feeding the next:

```mermaid
graph LR
    S[Source Code Control] --> B[Build & Test Automation]
    B --> ST[Deploy to Staging]
    ST --> A[Acceptance Testing]
    A --> P[Deployment to Production]
```

| Step | What Happens | Notes |
| :--- | :--- | :--- |
| **1. Source Code Control** | Write (produce) code and push it to a repository. | This is just your normal development — following TDD and utilizing BDD — published to a central repository. |
| **2. Building & Testing Automation** | Test basic functionality (generally unit testing) and create a new, working build. | The first automated gate — every merge is tested before a build is produced. A failing test or broken build stops the pipeline here. |
| **3. Deploying to Staging** | Deploy the working build to a temporary environment. | A pre-configured environment where you test the *entirety* of the application without affecting production. |
| **4. Acceptance Testing** | Undergo more complex tests (systems, integration) within the temporary environment. | The final, official E2E test — the whole (supposedly) working application is put to the test. Save the generated report for the client or other developers. |
| **5. Deployment of Build** | Migrate the working build to the production environment accessible by end users. | The actual release of your product. |

[↑ Back to Table of Contents](#table-of-contents)

***

*The five steps describe the what; the three Agile practices describe how much of it you automate. They form a continuum.*

## 3. DevOps Practices: The Agile Continuum

Developing with an **Agile mindset**, three practices assist in creating a smooth DevOps pipeline. Each automates a successively larger slice of the five-step process:

**Continuous Integration** (step 1–2 focused) → **Continuous Delivery** (through step 4) → **Continuous Deployment** (everything, including step 5).

| Practice | What It Automates | Production Deployment (step 5) | Relationship |
| :--- | :--- | :--- | :--- |
| **Continuous Integration** | Merging code and testing it. | Manual / out of scope. | The foundation of everything downstream. |
| **Continuous Delivery** | Everything up to but *not including* deployment. | **Manual** — a push of a button. | Depends on CI; a stepping stone to Continuous Deployment. |
| **Continuous Deployment** | The **entire** pipeline, including production deployment. | **Automated**. | The all-encompassing practice; the others are subsets of it. |

> [!IMPORTANT]
> **The three practices are a continuum, easily conflated.** Continuous Integration merges and tests code (the foundation). Continuous Delivery automates *everything up to but not including* production — step 5 stays manual. Continuous Deployment automates the *entire* pipeline, so merged changes are already on their way to end users. The distinguishing question: *is step 5 (production) automated?* Only Continuous Deployment can answer yes.

DevOps is about automating and streamlining the parts of development that give developers feedback. CI married with testing is the first step toward a fully autonomous pipeline; CDelivery and CDeployment carry that automation the rest of the way.

### 3.1 Continuous Integration

**Continuous Integration (CI)** is the most fundamental step in creating an autonomous development pipeline. CI is the practice of **regularly and consistently merging code** into a central repository, along with **reviewing** that integration to keep it smooth. CI benefits greatly from **rigorous testing** as part of the process — particularly **unit and integration testing**.

Each time a developer completes work and merges it, every unit of the new code is tested, then integrated and tested with the rest of the code. Done well, this provides **rapid feedback about defects** as each module develops.

CI establishes the foundation for an automated DevOps pipeline because it provides these benefits:

* **Ensures the whole team works on up-to-date code** — frequently pushing lets developers account for teammates' changes quickly.
* **Detects broken builds quickly** — version control helps find the root cause or roll back changes when necessary.
* **Code is easy to test** — create separate test or development branches based on the main code.
* **Reduces risk** when a large codebase is already established.
* **Reduces the overall amount of defects** in a project.

### 3.2 Continuous Delivery

**Continuous Delivery** is a paradigm in which the **building, management, and testing** of produced software is automated, so that deployments can be performed **at the push of a button**. It seeks to automate every possible step **up to but not including deployment**.

```mermaid
graph LR
    M[Merge to central repo] -->|auto| BT[Build & test]
    BT -->|auto| ST[Staging]
    ST --> U[Final user testing]
    U --> P[Deploy to production]
```

| Step | Automated? |
| :--- | :--- |
| Merge → Build → Test (steps 1–2) | Yes |
| Deploy to staging (step 3) | Yes |
| Acceptance testing (step 4) | Yes, when manageable |
| Deploy to production (step 5) | **Manual** — pushed when ready |

Continuous Delivery depends on **Continuous Integration** and is a **stepping stone** to Continuous Deployment. Because production deployment is *not* included, you can still perform **final user testing** and/or leave production deployment on a **regular schedule**.

### 3.3 Continuous Deployment

**Continuous Deployment (CD)** advances Continuous Delivery by **also automating the deployment** of software to production environments. CD refers to the entire automated development pipeline — merging code, testing, staging, and finally **deployment**. As changes are merged into the central repository, they are **already on their way to the end users**.

```mermaid
graph LR
    M[Merge to central repo] --> BT[Build & test]
    BT --> ST[Staging]
    ST --> P[Deploy to production]
```

*All* stages — including production — are automated; merged changes flow straight to users.

**Benefits of Continuous Deployment:**

* **Rapid development process** — changes ship immediately.
* **Rapid feedback** — issues surface as soon as code reaches users.
* **Smaller, less risky releases**.
* **Regular updates** offer users continuous improvements.

**Costs of Continuous Deployment:**

* **Substantial initial investment** — money, time, and a major paradigm shift.
* **Continuous investment** in maintaining the pipeline.
* **Documentation, communication, and coordination become even more important.**

[↑ Back to Table of Contents](#table-of-contents)

***

*Before code ships, quality matters. Static code analysis is a common, low-cost check in the DevOps process for catching code smells early.*

## 4. Static Code Analysis Tools

**Static code analysis** examines source code *without running it*, looking for problems a compiler or a test suite would miss. It is a cheap, fast check that slots into the build & test stage of the pipeline and runs on every merge.

### 4.1 Code Smells

**Static testing** is common in the DevOps process, and code-quality tools help you find **code "smells"** — problems in the code that hint at deeper issues. These include:

* Data security issues
* Bugs
* Confusing code
* Redundant code
* Unused imports
* Empty code blocks

Most IDEs have code-quality tools built in, but dedicated tools provide **more in-depth analysis** of the codebase.

> [!NOTE]
> **SonarQube separates the categories.** What the list above calls "smells" actually spans three distinct issue types in SonarQube: **bugs** (code that will misbehave), **vulnerabilities** (security weaknesses), and **code smells** (maintainability problems). The split matters when you read a report — a project can be clean of bugs yet drowning in smells.

### 4.2 Static Analysis in the Pipeline

Static analysis runs in the **build & test stage (step 2)**, alongside unit tests, on every merge. Its result feeds a **quality gate** — a threshold the analysis must pass before the change is allowed to continue:

```mermaid
graph LR
    M[Merge to central repo] --> B[Build & test]
    B --> SA[Static analysis]
    SA -->|gate passes| ST[Deploy to staging]
    SA -->|gate fails| F[Fix and re-merge]
```

| Element | Role |
| :--- | :--- |
| **Merge → Build & test** | Static analysis runs here, on every merge, alongside the unit tests. |
| **Quality gate** | A threshold the analysis result must meet — e.g. zero new bugs, no new vulnerabilities, a coverage floor. |
| **Gate passes** | The change proceeds to staging. |
| **Gate fails** | The change is blocked and sent back for fixes — the pipeline stops before staging. |

Static analysis is fast and broad, but it has a hard limit — it never executes the code:

| Static analysis **can** catch | Static analysis **cannot** catch |
| :--- | :--- |
| Bugs and security weaknesses in the code as written | Runtime behavior — crashes, race conditions, memory leaks under load |
| Maintainability problems: dead code, unused imports, empty blocks, confusing or redundant code | Integration problems between components |
| Problems across the whole codebase instantly, without running anything | Problems that only appear with real data, real users, or real scale |

> [!TIP]
> **A quality gate is a floor, not a ceiling.** Passing static analysis means the code is free of the problems the tool can see — it says nothing about whether the code behaves correctly. Use the gate to keep quality from sliding; use tests to prove behavior.

### 4.3 SonarQube IDE vs SonarQube Cloud

SonarQube comes in two forms suited to different working styles:

| Aspect | SonarQube IDE | SonarQube Cloud |
| :--- | :--- | :--- |
| **Form** | An IDE extension. | A SaaS (cloud) solution. |
| **Capability** | Powerful **linting** for free, in the editor. | More in-depth linting solutions for projects. |
| **Setup** | Install the extension. | Connect your remote repo to the service. |
| **Cost** | Free. | Paid, with some free-tier options. |

> [!NOTE]
> **There is a third form: SonarQube Server.** The IDE extension and the cloud service are the two forms most developers touch, but SonarQube also ships as a self-hosted **Server** you run on your own infrastructure — the same analysis engine, hosted by you. (The IDE extension was formerly called **SonarLint** and the cloud service **SonarCloud**.)

> [!TIP]
> **Start in the IDE, scale to a project.** SonarQube IDE gives instant in-editor linting for free; SonarQube Cloud adds deeper, project-wide analysis once you connect your remote repository. Use the lightweight editor pass during development and the cloud analysis as a project-level gate.

[↑ Back to Table of Contents](#table-of-contents)

***

*The pipeline concepts are simple; the confusion comes from a handful of recurring mistakes. Recognizing the pattern is faster than re-debugging from scratch.*

## 5. Troubleshooting & Common Gotchas

Most DevOps confusion falls into a few recognizable patterns. When a pipeline misbehaves — or a discussion stalls — match the pattern before redesigning anything:

| Common Mistake | Why It Happens | The Fix |
| :--- | :--- | :--- |
| **Calling frequent merges "Continuous Integration"** | Merging is only half of CI — the automated test gate is the other half. | CI = merge + automated build and test on every merge. No test gate, no CI. |
| **Using "CD" for both Continuous Delivery and Continuous Deployment** | Both abbreviate to "CD" and both automate most of the pipeline, so the names blur. | Ask the one distinguishing question: is step 5 (production deployment) automated? Only Continuous Deployment answers yes. |
| **Trusting a green quality gate as proof the code works** | Static analysis never executes the code, so it cannot see runtime behavior. | Treat the gate as a floor: pass it, then rely on functional tests to prove behavior. |
| **Letting staging drift from production** | Staging is treated as "just a test environment", so configuration, data, and scale diverge. | Keep staging as close to production as possible — acceptance results only transfer if the environments match. |
| **Expecting automation to replace process** | Automation removes manual steps, not the need for coordination. | Budget for documentation, communication, and pipeline maintenance — they grow with automation, not shrink. |

> [!WARNING]
> **A pipeline that never fails is not working — it is theater.** If merges never go red, the gates are not actually checking anything: tests may be running zero cases, the quality gate may be misconfigured, or failures are being ignored to keep the board green. A pipeline that occasionally fails — and gets fixed — is a pipeline doing its job.

[↑ Back to Table of Contents](#table-of-contents)
