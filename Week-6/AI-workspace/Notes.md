# AI Introduction

A typical approach to leveraging AI in a codebase is to spin up a harness of choice in a terminal (prefer using GPU
accelerated terminals where possible). The harness is the API for the user to interact with the LLM model, and for the
model to interact with the user and system.

When setting up your harness the first thing you want to do is decide on the LLM model you connect to. Depending on
your harness and your provider the options you will have available to you will be different

Something to keep in mind: open source harnesses are great for getting access to a wide variety of LLMs, and the 
primary maintainers of those harnesses often have their own subscriptions you pay for that give access to the top 
models available on the market. However, for the big models based in the USA, (openAI and Anthropic) it will almost
always be cheaper for you as an individual to pay for their subscription and use their harness to access their models
- track the $/M input cost
- track the $/M output cost

When reading model names often the number of parameters it was trained on are included in the name: gemma-4-26B-A4B-it
- gemma-4 -> this is the name and version of the model
- 26B -> this is the number of parameters included with the model. This directly correlates to the amount of memory needed to run the model
- A4B -> this is the number of "Active" paramters. These are the parameters that are actually leveraged during the response returned to you

Another point of consideration when deciding on what model to use is the quantization of the model weights. The standard quant
for model weights is BF16 -> anything beyond this is not realistically meant for consumer hardware. The online community does
a really good job of providing smaller quantizations that make these models useable on consumer hardware. Each quantization
halves the memory requirement for hosting the LLM for inference. This can make very capable models able to be run on 
consumer hardware. The tradeoff is every time you lower the qunatization of the model, you lose precision in your responses
from the model due to the amount of data stored in its weights being cut off. 

This used to be a serious problem: older models with lower quantizations were practically unusable: however, there are now
techniques for lowering the qunatization of models while maintining most of the accuracey of the original quantization. This
means many modern models that have their normal release weights at BF16 can be qunatized to BF4, sometimes even BF2, and still
maintain 80-90% of their original precision

Circling back to setting up your harness, once your model is selected, if you are using a thinking model you need to
decide on the level of "thinking" the model will do. "Thinking" is just the AI talking with itself in order to produce
a higher quality response for you. Think of it as being similar to when you talk to yourself outloud to process your
own thoughts. The AI does not have "thoughts" like we do, it only has the context that has been provided to it, so "thinking"
is a way for the AI to expand its context in order to best provide a response to the query you send it. Most harnesses give
you the ability to see the "thought" process of the agent.

Context in regards to Agentic work is the inputs and outputs produced by you and the AI. The AI can only act based on the
context it is provided with. Your harness will provide some basic starting context for your AI: it provides the working directory,
tools and skills available to the AI, and the previous conversation history.
- Tools -> these are the actions your AI can take. Creating, reading, editing, deleting files, searching the web, executing code, image generation, etc.
  - these are typically built-in to the harness, it requires more work to add new tooling to your agent than the other resources available to use
- skills -> these are fundamentally pre-made prompts you can give to your AI. For instance, if you have a workflow that requires following specific steps, you can put those instructions in a "skill" and tell the AI to use that skill to do the work
- AGENTS.md -> this document is a widely accepted document that most harnesses will include as part of the context given to your AI
- Conversation -> as you converse with the AI,your previous messages and the AI responses are all included in the queries you send to the AI. this makes it so you don't have to repeat yourself constantly to the AI

Once you have your Agent set up (harness chosen, model chosen, thinking mode decided on, tools/skills setup, initial context provideded)
you have to decide what kind of workflow you will use with the agent. There are a couple common workflows to be aware of
- **minimal version**: the agent is essentially a chat tool, you use user implement everthing
  - this is no longer a common workflow
- **human in the loop**: Agent does the work broken into phases, you the user review the work at the end of each step
  - makes it easier to maintain "ownership" of the code
  - this is a "slow" way of working with the AI
- **agentic coding**: Agent does the majority of the planning, building, testing, and deploying, with minimal user interaction
  - this is the "recommended" way to utilize AI
  - requires robust guardrails to minimize the chance of the agent performing destructive acts that you can not recover from