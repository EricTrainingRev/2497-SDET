# Introduction to AI Agents & Tooling

## Table of Contents

* [1. High-Level Overview](#1-high-level-overview)
* [2. What Is an Agent Harness?](#2-what-is-an-agent-harness)
* [3. The Agentic Loop](#3-the-agentic-loop)
* [4. Agent Tools: How the Agent Acts](#4-agent-tools-how-the-agent-acts)
    * [4.1 The Tool Catalog](#41-the-tool-catalog)
    * [4.2 Anatomy of a Tool Call](#42-anatomy-of-a-tool-call)
    * [4.3 Tools Make a Model an Agent](#43-tools-make-a-model-an-agent)
* [5. Agent Memory](#5-agent-memory)
* [6. Agent Skills](#6-agent-skills)
* [7. Oversight & Safety](#7-oversight--safety)
* [8. Troubleshooting & Common Gotchas](#8-troubleshooting--common-gotchas)

***

## 1. High-Level Overview

**AI agents** are software systems that use a language model to decide *what to do* and then actually *do it* — not just answer a question, but act on your system, browse the web, read and edit files, and chain those actions toward a goal. The piece of infrastructure that connects the model to the resources it acts on is called an **agent harness**.

An agent harness is the runtime that puts a model in a loop with **tools**, **memory**, and a way to be **directed** by a human. Different harnesses differ in the details, but the loop they run is the same, and the tools they expose are the universal core this note covers.

[↑ Back to Table of Contents](#table-of-contents)

***

*Before examining how an agent acts, it helps to pin down what the harness actually is — the scaffolding that turns a capable model into a working agent.*

## 2. What Is an Agent Harness?

A harness is the scaffolding around the model that turns a *capable language model* into a *working agent*. The model, on its own, can only produce text. It needs the harness to connect that output to **real actions**.

```mermaid
flowchart LR
    U[User] -->|directs| H[Harness]
    M[Model] <-->|decides / context| H
    H -->|calls| T[Tools]
    T -->|results| H
    H <-->|reads / writes| MEM[Memory]
```

| Part | What It Provides |
| :--- | :--- |
| **Model** | The reasoning engine that reads the task and decides what to do next. |
| **Tools** | The actions the agent can perform — run a command, edit a file, query the web. |
| **Memory / context** | What the agent "knows" — the conversation, plus longer-term stored knowledge. |
| **Oversight** | Where and how a human confirms or redirects the agent's actions. |

A harness takes different physical forms, but they all solve the same problem:

| Form | What It Looks Like | Best For |
| :--- | :--- | :--- |
| **Embedded library** | A library you link into your own product. | Adding agent behavior to an existing application. |
| **CLI** | A command-line program you run in a terminal. | Scripted, headless, or server-side work. |
| **IDE / editor plugin** | An extension inside your development environment. | Coding workflows where the agent works alongside you. |
| **Desktop app** | A standalone graphical application. | Interactive sessions with a visible chat and preview surface. |

Whatever the form, the job is the same: *give the model real capabilities and keep it pointed at the user's goal.*

[↑ Back to Table of Contents](#table-of-contents)

***

*With the harness defined, the real behavior comes from its loop — the pattern an agent repeats over and over until the work is done.*

## 3. The Agentic Loop

An agent doesn't answer once; it works in a **loop**, repeating the same pattern until the task is complete:

```mermaid
graph LR
    P[Perceive] --> D[Decide]
    D --> A[Act]
    A --> O[Observe]
    O --> D
```

| Stage | What Happens |
| :--- | :--- |
| **Perceive** | The agent reads the task plus its context — the conversation, files, prior results. |
| **Decide** | The model picks the next action: which tool to call, with what arguments. |
| **Act** | The tool executes — a test runs, a file is edited, a page is fetched. |
| **Observe** | The tool's result feeds back in, and the loop repeats. |

This is the key difference from plain chat: the model isn't producing a single final answer — it's **iterating**, acting, seeing results, and adjusting until the goal is met.

A concrete trace of a "make the failing test pass" task shows the loop in action:

| Pass | Perceive | Decide | Act | Observe |
| :--- | :--- | :--- | :--- | :--- |
| **1** | Task: make the failing test pass. | Run the suite to see the failure. | `run_command("mvn test")` | 3 tests fail; `LoginTest` times out. |
| **2** | The timeout is in `LoginTest`. | Read the test and the login code. | `read_file("LoginTest.java")`, `read_file("LoginService.java")` | The test waits 30s for a response the service never sends. |
| **3** | The service never responds. | Fix the missing response path. | `edit_file("LoginService.java")` | The edit is applied. |
| **4** | The code changed. | Re-run the tests to confirm. | `run_command("mvn test")` | All tests pass — goal met, loop ends. |

The loop also needs a defined **exit** — it cannot run forever:

| Condition | What Happens |
| :--- | :--- |
| **Goal met** | The agent reports completion; the loop ends normally. |
| **Max iterations** | The harness stops the loop after a configured limit to prevent runaway work. |
| **Human interrupt** | The user stops the agent; the harness halts and reports where it was. |
| **Unrecoverable error** | A tool fails in a way the agent cannot work around; the loop ends in failure. |

> [!IMPORTANT]
> **The model decides, but the harness controls the loop.** The language model chooses *what* action to take, but the harness decides *which* tools exist, *when* the loop may stop, and *what the model can and cannot do*. Real capability lives in the harness as much as in the model.

> [!TIP]
> **The loop needs an exit, not just a goal.** An agent that keeps acting without converging is usually missing a stopping signal — no clear success criterion, no iteration cap. Guaranteeing the loop ends is the harness's job; making it end well is the model's.

[↑ Back to Table of Contents](#table-of-contents)

***

*The loop only produces real results because the agent has tools to act through. Those tools are the interface between the model's decisions and the world.*

## 4. Agent Tools: How the Agent Acts

Tools are the interface between the model's decisions and the real world. A minimal harness may expose just one or two; a full one exposes dozens. The categories below are universal across harnesses.

### 4.1 The Tool Catalog

| Tool Category | Examples of What It Does |
| :--- | :--- |
| **Command / terminal** | Run shell commands, scripts, builds, and tests. |
| **File read & edit** | Open, search, and modify source files and documents. |
| **Retrieval / search** | Look up information inside your own codebase or documentation. |
| **Web / external** | Fetch pages, query APIs, call external services. |
| **System / harness** | Manage sessions, schedule tasks, and coordinate other resources. |

### 4.2 Anatomy of a Tool Call

A **tool call** is the concrete unit of action — the model's decision rendered as a structured request. The model writes a tool name plus argument values; the harness executes it and returns the result:

```json
{
  "name": "run_command",
  "arguments": {
    "command": "mvn test",
    "timeout": 120
  }
}
```

```text
BUILD SUCCESS — 42 tests passed, 0 failed
```

| Part | What It Is |
| :--- | :--- |
| **Tool definition** | The schema the model sees — name, description, and the arguments the tool accepts. |
| **Tool call** | The model's structured request: a chosen tool name plus concrete argument values. |
| **Result** | What the harness returns after executing — output, exit code, or an error. |

> [!NOTE]
> **The model proposes; the harness executes.** A tool call is a *request*, not an action. The model writes the JSON; the harness decides whether to run it, with what permissions, and what to return. This separation is what makes oversight possible.

### 4.3 Tools Make a Model an Agent

A model with no tools can only produce text — limited to what it already "knows." Give it tools — file access, command execution, web retrieval — and it becomes an agent that can *verify* its answers, *act* on your system, and use *up-to-date* information instead of guessing.

> [!NOTE]
> **Tools are what turn chat into action.** The same reasoning engine that produces a thoughtful answer is, once tooled, able to run your tests, edit your code, and fetch live data. The difference between a chatbot and an agent is, at root, the tools.

> [!WARNING]
> **More tools is not automatically better.** Every tool is also an attack surface and a source of errors — a poorly chosen tool can corrupt a file or run a destructive command. Competent harnesses scope which tools exist and gate dangerous ones; the Oversight & Safety section covers how.

[↑ Back to Table of Contents](#table-of-contents)

***

*The loop and the tools decide what an agent can do; memory decides what it knows. The two are easy to conflate.*

## 5. Agent Memory

**Agent memory** is what the agent "knows" — but the term covers two things that are easy to conflate: the **context window** the model sees, and the **persistent memory** that helps fill it.

| Kind | What It Is | How the Model Sees It |
| :--- | :--- | :--- |
| **Context window** | The model's working set — the conversation, files read, tool results, and anything else loaded for the current task. | Directly. Every token the model reasons over lives here. |
| **Persistent memory** | Knowledge stored across sessions — facts and preferences about the user and project. | Only indirectly. It reaches the model by being retrieved and loaded into the context window. |

The **context window** is what the model actually sees when it decides — every token of conversation, file content, and tool result competes for the same finite space. **Persistent memory** is not a second, parallel view the model consults; it is a *source* that helps make up the context. Stored knowledge only matters once it is retrieved and injected into the window — which is why the two are easy to conflate, and why persistent memory is what lets an agent remember your preferences, your project's conventions, and past decisions without being re-taught from scratch.

> [!TIP]
> **The context window is a scarce resource.** Every file read, tool result, and recalled memory competes with the conversation for the same finite space — and when it fills, the oldest material is dropped. Retrieval beats reading: search for the relevant slice instead of loading everything, and summarize before moving on.

[↑ Back to Table of Contents](#table-of-contents)

***

*An agent that knows things still needs to know how to do things. Skills capture that know-how as reusable, named procedures.*

## 6. Agent Skills

**Agent skills** are named, reusable capability definitions that capture *how* to perform a task or procedure, and can be loaded into a session on demand. Where a tool is a single atomic action, a skill bundles a sequence of steps — often for a recognizable task — that the agent can invoke by name.

| Part | What It Is |
| :--- | :--- |
| **Name** | The identifier the agent uses to invoke the skill. |
| **Description** | What the skill is for and when to use it — the text the harness matches against the request. |
| **Body** | The steps or instructions the agent follows once the skill is loaded. |

A minimal skill definition looks like this:

```text
name: run-tests
description: Run the project's test suite and summarize any failures.
steps:
  1. Run the test command for the project.
  2. Read the output and identify the failing tests.
  3. Report each failure with its cause.
```

Because skills are named and described, the harness can surface them at the right time — when a request matches the description, the skill is offered or loaded. Well-maintained skills let an agent act on recurring tasks without being re-taught each time.

| Resource | Captures | When Used |
| :--- | :--- | :--- |
| **Skill** | The *how-to* — a named, reusable procedure. | Loaded on demand to perform a recognizable task. |
| **Tool** | A single atomic action. | Called directly by the model during the loop. |
| **Memory** | *Facts, preferences, and context* about the user/project. | Consulted across sessions. |

> [!NOTE]
> **Skills are a harness feature, not a given.** Not every harness ships a skill system; where one does exist, skills are a core resource for making an agent faster and more consistent.

[↑ Back to Table of Contents](#table-of-contents)

***

*Skills make an agent capable; oversight keeps that capability pointed the right way. A harness is as much guardrails as it is a loop.*

## 7. Oversight & Safety

**Oversight** is how a human stays in control of an agent that acts on real systems. Because a wrong action can corrupt files, run destructive commands, or leak data, the harness needs mechanisms to scope, gate, and review what the agent does:

| Mechanism | What It Does |
| :--- | :--- |
| **Human confirmation** | The harness pauses before a risky action and asks the user to approve or reject it. |
| **Tool scoping** | Only the tools the task needs are exposed — the agent cannot call what it cannot see. |
| **Permission gating** | Dangerous operations — deletes, network calls, credential access — require explicit approval. |
| **Least privilege** | The agent runs with the minimum access the task needs, not the maximum available. |
| **Audit trail** | Every tool call and its result is logged, so a wrong action can be traced and reverted. |

> [!WARNING]
> **A capable model will not police itself.** If the task seems to call for a destructive command, the model will happily propose it — safety cannot come from the model's judgment. It comes from what the harness exposes, gates, and logs.

[↑ Back to Table of Contents](#table-of-contents)

***

*Agents fail in patterns, not at random. Recognizing the pattern is faster than re-debugging from scratch.*

## 8. Troubleshooting & Common Gotchas

Most agent failures fall into a few recognizable patterns. When an agent misbehaves, match the symptom before digging into the logs:

| Symptom | Likely Cause | Fix |
| :--- | :--- | :--- |
| **The agent calls the wrong tool** | Tool descriptions are vague or overlapping, so the model cannot tell them apart. | Write precise descriptions; give each tool a distinct, narrow purpose. |
| **The agent loops without finishing** | No clear success criterion or iteration cap — the loop has no exit. | Define what "done" looks like; set a max-iteration limit in the harness. |
| **The agent forgets earlier context** | The context window filled up and older material was dropped. | Summarize or retrieve the relevant slice instead of re-reading everything. |
| **Tool output floods the conversation** | A tool returned a huge result that crowds out the model's reasoning. | Cap output size, or have the tool return a summary or a pointer to the full result. |
| **The agent invents tool arguments** | The model guessed parameter values it could not know. | Give the model a way to look up the real values before calling. |
| **A skill is never used** | The skill's description does not match how requests are phrased. | Rewrite the description around the trigger phrases users actually use. |

> [!WARNING]
> **Trust the system, not the summary.** An agent can report success without it being true — a tool call that failed silently, an edit that never landed, a test that never ran. When the stakes are real, verify the result directly (read the file, check the exit code) instead of trusting the agent's account of it.

[↑ Back to Table of Contents](#table-of-contents)
