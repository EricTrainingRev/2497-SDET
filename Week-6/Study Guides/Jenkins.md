# Jenkins

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. Jobs & Builds](#2-jobs--builds)
    * [2.1 Jobs](#21-jobs)
    * [2.2 Freestyle vs Pipeline Jobs](#22-freestyle-vs-pipeline-jobs)
    * [2.3 Builds](#23-builds)
* [3. Creating a CICD Pipeline](#3-creating-a-cicd-pipeline)
    * [3.1 Freestyle Project](#31-freestyle-project)
    * [3.2 Pipeline Job](#32-pipeline-job)
* [4. The Declarative Jenkinsfile](#4-the-declarative-jenkinsfile)
    * [4.1 Anatomy of a Pipeline](#41-anatomy-of-a-pipeline)
    * [4.2 Stages & Fail-Fast Semantics](#42-stages--fail-fast-semantics)
    * [4.3 Post Blocks](#43-post-blocks)
* [5. Agents & Nodes](#5-agents--nodes)
* [6. Credentials Management](#6-credentials-management)
* [7. Plugins & Integrations](#7-plugins--integrations)
    * [7.1 Plugin Requirements per Step](#71-plugin-requirements-per-step)
    * [7.2 Plugin-Free Pipelines](#72-plugin-free-pipelines)
* [8. WebHooks](#8-webhooks)
* [9. Troubleshooting & Common Gotchas](#9-troubleshooting--common-gotchas)

***

## 1. High-Level Overview

**Jenkins** is a popular **open-source DevOps tool**. It lets you create a DevOps pipeline where pushes to the main GitHub repo of a project trigger Jenkins to **clone** the code to a **server** you provision, **test** it, **build** it, and **run** it. There are many other use cases; how many steps you need depends on the type of program and the level of automation you want in your Continuous Delivery (or Continuous Deployment) DevOps practice.

A typical Jenkins instance has a **main controller** that facilitates DevOps operations and **worker nodes** that actually execute your **Jobs**. For small DevOps jobs, the main controller itself can handle execution, so the extra worker nodes aren't required.

```mermaid
flowchart LR
    C[Controller] -->|dispatches jobs| W1[Worker Node]
    C -->|dispatches jobs| W2[Worker Node]
    C -->|executes small jobs| C
```

| Component | Role |
| :--- | :--- |
| **Controller** | Orchestrates jobs, stores configuration and build history, dispatches work. |
| **Worker Node** | Executes the jobs it is assigned; runs the actual build commands. |

[↑ Back to Table of Contents](#table-of-contents)

> [!NOTE]
> **The controller is for experimentation, not production.** Running jobs on the controller is fine for trying things out, but jobs of substance should not rely on it — the controller also has to orchestrate everything, and heavy builds compete with its own work.

***

*Two terms get used together constantly but mean different things: what Jenkins knows how to do (a Job) and what running it produces (a Build).*

## 2. Jobs & Builds

A Jenkins **Job** and a Jenkins **Build** represent different aspects of the DevOps process:

| Term | What It Is |
| :--- | :--- |
| **Job** | One or more associated **tasks** you configure Jenkins to execute. |
| **Build** | The **output** produced by executing a Job. |

### 2.1 Jobs

A **Job** is what we call one or more associated tasks Jenkins is configured to execute to facilitate the DevOps pipeline. Jobs can perform actions such as:

* Cloning a repository.
* Running tests.
* Pushing test reports to a remote location.
* Emailing notifications and/or results to designated individuals.
* Starting or restarting applications depending on whether a build succeeds.
* Any other action you want to happen as part of the DevOps process.

Jenkins offers different configuration options for jobs; two of the main ones are a **Freestyle** job and a **Pipeline** job.

### 2.2 Freestyle vs Pipeline Jobs

The two main job types differ in how they're configured and how well they scale:

| Aspect | Freestyle Job | Pipeline Job |
| :--- | :--- | :--- |
| **Configuration** | Set up directly through the Jenkins UI. | Initial config in the Jenkins UI, but the steps/actions live in a **Jenkinsfile** saved in the SCM repository. |
| **Language** | None (UI-based). | **Groovy** syntax in the `Jenkinsfile`. |
| **Complexity** | Fewer steps; easier to set up. | Can model complex flows. |
| **Scalability** | Doesn't scale as well for complex jobs — useful for **smaller** jobs. | **Programmable**, so it scales to larger, more complex DevOps jobs. |

The **`Jenkinsfile`** is what makes Pipeline jobs scale: writing the actions and agents involved in Groovy lets you configure the job **programmatically**, rather than through an options UI, and makes it much easier to see exactly what actions a job takes.

> [!TIP]
> **Freestyle for simple, Pipeline for complex.** Reach for a Freestyle job when a job has few steps and you want it up quickly; switch to a Pipeline job once a job needs real flow control, scale, or version control of its configuration in the repo.

### 2.3 Builds

A **Build** is what we call the **output** of a Jenkins Job — everything a run produces:

* Compiled code
* Test results
* Build artifacts
* Job outputs (job results, generated logs, etc.)

The resources created in a Build can be **used further down the line** in the DevOps process, or they can be **archived** for logging purposes.

[↑ Back to Table of Contents](#table-of-contents)

***

*With jobs and builds defined, creating a pipeline is a guided sequence of configuration sections — and the sections differ depending on whether you choose a Freestyle or a Pipeline job.*

## 3. Creating a CICD Pipeline

A CI/CD pipeline job is assembled from configuration sections. The sections you fill in depend on the job type: a **Freestyle** project is configured entirely through the UI, while a **Pipeline** job points at a `Jenkinsfile` stored in source control.

### 3.1 Freestyle Project

A Freestyle project with the recommended default plugins is the typical starting point. It is assembled from these configuration sections:

| Configuration Section | What You Set There |
| :--- | :--- |
| **General** | Description, GitHub project URL, and how many previous builds to keep. |
| **Source Code Management** | Which repository to clone for the job, plus the Git credentials needed to interact with it (using Jenkins-managed credentials). |
| **Build Triggers** | How the job triggers automatically — GitHub webhook, completion of another job, timer-based, and more. |
| **Build Environment** | Extra info for the environment Jenkins runs the job in — job-only environment variables, whether to delete old workspaces, what to do on timeout. |
| **Build Steps / Post-Build Steps** | The actual commands Jenkins executes during the Job. **Build steps** run before the Build completes; **post-build steps** run after it completes. |

### 3.2 Pipeline Job

A Pipeline job keeps the same idea but moves the work into a `Jenkinsfile` in the repository. The job configuration is mostly a pointer to that file:

| Configuration Field | What You Set There |
| :--- | :--- |
| **Definition** | `Pipeline script from SCM` — pull the pipeline definition from source control (the alternative, `Pipeline script`, is a script pasted directly into the job). |
| **SCM** | The source-control type to fetch the `Jenkinsfile` from — e.g. **Git**. |
| **Repository URL / Credentials** | Where the repo lives and which credentials to use, if any. |
| **Branches to build** | Which branch(es) the job runs against — e.g. `*/main` matches any ref named `main`. |
| **Script Path** | Where the `Jenkinsfile` lives in the repo — conventionally `Jenkinsfile` at the root. |
| **Lightweight checkout** | Optional optimization: fetch only the `Jenkinsfile` to define the pipeline, then let the pipeline's own checkout step do the full clone. |

[↑ Back to Table of Contents](#table-of-contents)

***

*A Pipeline job is only a pointer; the real definition lives in the Jenkinsfile. Understanding its structure is what turns a job into a pipeline.*

## 4. The Declarative Jenkinsfile

A **declarative Jenkinsfile** describes the pipeline in a structured, readable format: what to run, where to run it, and what to do when it finishes. It is written in **Groovy** but uses a fixed set of blocks rather than free-form code.

### 4.1 Anatomy of a Pipeline

A minimal declarative pipeline for a typical Maven project looks like this:

```groovy
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar'
        }
    }
}
```

| Block | What It Does |
| :--- | :--- |
| **`pipeline`** | The root block that wraps the entire definition. |
| **`agent`** | Declares **where** the pipeline runs — `any` means "whichever node is available". |
| **`stages`** | The ordered list of **`stage`** blocks that make up the work. |
| **`steps`** | The actual commands inside a stage — `sh` runs a shell command, `checkout scm` clones the repository configured in the job. |
| **`post`** | Runs **after** all stages finish, with conditions like `success` or `always`. |

```mermaid
flowchart LR
    A[Checkout] --> B[Build]
    B --> C[Test]
    C --> D[Package]
    D --> E[Archive]
```

### 4.2 Stages & Fail-Fast Semantics

**Stages run top-to-bottom, and a failed stage aborts the pipeline.** If `mvn test` fails, the Test stage goes red and every later stage is skipped — no explicit `if` or error handling is needed. This fail-fast behavior *is* the "only run X on success" mechanism.

> [!IMPORTANT]
> **A failing stage stops the pipeline.** The `sh` step fails the stage whenever the command exits non-zero, and a failed stage aborts the whole run. Later stages are skipped automatically — that is how Jenkins guarantees Package only runs after tests pass.

### 4.3 Post Blocks

The **`post`** block runs after the stages finish and lets you react to the outcome:

| Condition | Runs When |
| :--- | :--- |
| **`always`** | The pipeline finishes, regardless of result. |
| **`success`** | Every stage succeeded. |
| **`failure`** | Any stage failed. |
| **`unstable`** | The build completed but was marked unstable (e.g. failing tests that don't abort). |

Common uses: archiving the built artifact on `success`, archiving a test report on `always` so a failed run still leaves evidence, and sending notifications on `failure`.

> [!TIP]
> **`post` runs even when a stage fails.** A `post` block is not skipped by a failed stage — that is exactly when you want it. Use `always` for anything that must happen on every run, and `success`/`failure` to branch on the outcome.

[↑ Back to Table of Contents](#table-of-contents)

***

*The agent block decides where the work happens — and that decision is about nodes, not containers.*

## 5. Agents & Nodes

An **agent** is the environment a pipeline runs on. A worker node is just a machine that runs an agent process and connects back to the controller. There are several ways to set one up:

| Method | How It Works | Notes |
| :--- | :--- | :--- |
| **Built-in node** | The controller itself executes jobs. | Fine for small jobs; no extra setup. |
| **Standalone agent JAR** | Download `agent.jar` from the controller and run it on the worker: `java -jar agent.jar -url <controller-url> -secret <secret> -name <agent-name>`. | The worker needs Java and outbound network to the controller. |
| **SSH agent** | The controller connects to the worker over SSH and launches the agent remotely. | Needs the SSH Build Agents plugin and a reachable SSH port. |
| **Container agent** | A container (Docker/Kubernetes) is spun up per build to run the job. | Optional — great for isolation and scaling, not a requirement. |

**Labels** let you target specific nodes: `agent any` runs on whatever node is free, while `agent { label 'worker' }` forces the job onto a node carrying that label.

> [!NOTE]
> **The agent must have the tools the pipeline uses.** A pipeline that calls `mvn` and `git` via shell needs Maven, a JDK, and git installed on the agent. A bare agent that cannot run the pipeline's commands will simply fail the stages.

[↑ Back to Table of Contents](#table-of-contents)

***

*Many Jenkins plugins abstract away third-party tools like Git and SSH — and to work, those plugins need credentials. That's where credential management fits.*

## 6. Credentials Management

Many Jenkins plugins abstract away use of third-party tools such as Git and SSH. For those plugins to work correctly, they must be provided proper **credentials**. Jenkins **Credentials Management** lets you supply this data to the plugins while **keeping it hidden from plain-text use** in your jobs — though many credential details remain visible to users who can interact with the Jenkins instance.

Depending on what kind of credentials a plugin needs, you change the **type of credential** being saved in the management tool. The right type varies by plugin and by what it authenticates against:

| Credential Type | What It Stores | Typical Use |
| :--- | :--- | :--- |
| **Username with password** | A login and password. | HTTP authentication; a personal access token used as the password. |
| **SSH key** | A private key (optionally passphrase-protected). | SSH-based Git operations, remote shells. |
| **Secret text** | An arbitrary string. | API tokens, personal access tokens. |
| **Certificate** | A client certificate. | Mutual-TLS authentication. |

**Least privilege** applies to credentials just like it does to user accounts: give Jenkins only the access it needs. For cloning a repository, the options from most to least privileged are:

| Credential | Scope | Notes |
| :--- | :--- | :--- |
| **Classic personal access token** | All repositories, read/write. | Broadest; avoid unless something else needs it. |
| **Fine-grained personal access token** | One repository, read-only. | Scoped to exactly what cloning needs. |
| **Read-only deploy key** | One repository, read-only. | The most minimal option; cannot do anything but clone that repo. |

> [!IMPORTANT]
> **Public repositories need no credentials at all.** Jenkins clones them anonymously over HTTPS. Credentials only become necessary when the repository is private — and then the read-only deploy key is the minimal choice.

[↑ Back to Table of Contents](#table-of-contents)

***

*Jenkins is rarely used alone. Plugins extend it; integrations are outside systems that plug into it. The difference is easy to blur.*

## 7. Plugins & Integrations

Plugins and integrations are both ways of modifying the default implementation of a Jenkins instance, but they are not the same thing:

| Aspect | Plugin | Integration |
| :--- | :--- | :--- |
| **What it is** | A direct **add-on** that extends Jenkins' functionality. | **Third-party software** that connects with Jenkins to help facilitate your jobs. |
| **Part of Jenkins?** | Yes — changes how you interact with the UI and how Jobs behave. | **No** — it is external to Jenkins. |
| **Example** | A plugin that automates Git integration. | **Git** itself. |

> [!NOTE]
> **Git is a classic integration, not a plugin.** Jenkins has broad compatibility with Git and ships plugins that make automating with it easier — but Git is not part of the Jenkins application. They simply "integrate" well together.

### 7.1 Plugin Requirements per Step

Pipeline steps are not all built-in: some come from plugins. Knowing which is which explains a lot of "No such DSL method" errors:

| Step | Plugin Required | Notes |
| :--- | :--- | :--- |
| **`sh`**, **`dir`**, **`echo`** | None — core. | Available in every pipeline. |
| **`archiveArtifacts`** | None — core. | Saves build artifacts to the build page. |
| **`checkout scm`** | Pipeline: SCM Step. | Part of the standard Pipeline suite. |
| **`git`** | Git plugin. | Shorthand for cloning a repository. |
| **`junit`** | JUnit plugin. | Publishes test results to the Jenkins UI. |

### 7.2 Plugin-Free Pipelines

Because core steps like `sh`, `dir`, and `archiveArtifacts` cover a lot of ground, a pipeline can be written with **no plugins at all** — using plain shell commands (`git clone`, `mvn test`) instead of plugin-provided steps. The trade-off is what you give up: no test trend graphs, no per-test history in the UI, and no SCM integration — the results live only in the console log.

> [!TIP]
> **Plugins buy convenience, not capability.** A plugin-free pipeline can do the same work with shell commands; plugins add visibility and integration. Start plugin-free to understand what is actually happening, then add plugins where the visibility is worth it.

[↑ Back to Table of Contents](#table-of-contents)

***

*Once credentials and plugins are set, jobs still need a trigger. WebHooks are the common way to make a Jenkins job run automatically from an outside event.*

## 8. WebHooks

A common way to trigger automated Jenkins Jobs is by using a **WebHook**: typically an **HTTP request** made to your Jenkins instance that starts a Job.

Using a WebHook requires two pieces of configuration:

| Side | Configuration |
| :--- | :--- |
| **Jenkins** | Configure your instance to listen for the webhook (usually in the configuration of the Job you want automated). |
| **Third-party tool** | Configure the service (e.g. GitHub) to make an HTTP request (the hook) to your Jenkins application. |

For the hook to fire, the requesting service must have **permission to interact with your Jenkins instance**. On a cloud platform this is handled by configuring your **cloud firewall** (often exposed as security-group rules) to allow GitHub access to Jenkins — GitHub publishes the set of IP addresses its services use.

[↑ Back to Table of Contents](#table-of-contents)

***

*Even a well-configured pipeline hits the same handful of failures. Recognizing the pattern is faster than reading the whole log.*

## 9. Troubleshooting & Common Gotchas

Most Jenkins failures fall into a few recognizable patterns. When a build goes red, match the symptom before digging into the log:

| Symptom | Likely Cause | Fix |
| :--- | :--- | :--- |
| **"Tests run: 0"** even though tests exist. | The test runner (e.g. Maven Surefire) is too old to run the test framework in use — JUnit 5 support only arrived in Surefire 2.22.0. | Pin a newer version of the test-runner plugin in the project build file. |
| **"The plugin ... requires Maven version X"** | The plugin's prerequisite is newer than the Maven installed on the agent. | Pin a plugin version whose prerequisite matches the installed Maven, or upgrade Maven. |
| **"None of the test reports contained any result"** | The report step found no test results — either no tests ran, or the report path is wrong. | Fix test discovery, or allow empty results so a test-less build does not go red. |
| **Empty SCM dropdown in job config.** | The source-control plugin (e.g. Git) is not installed. | Install the plugin; the option appears. |
| **Artifacts missing after the build.** | The files were never archived, and the workspace was cleaned up. | Archive them with `archiveArtifacts` during the build. |
| **A stage that "should" run was skipped.** | An earlier stage failed — stages are fail-fast and later stages are skipped automatically. | Look at the failing stage, not the skipped one. |

> [!WARNING]
> **A red build is not always a broken build.** A report step that finds no results, or a plugin version mismatch, can fail a build whose code is perfectly fine. Read the error message before assuming the code is at fault.

[↑ Back to Table of Contents](#table-of-contents)
