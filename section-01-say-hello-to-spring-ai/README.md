\# Section 01 - Say Hello to Spring AI



\## Overview



This section introduces Spring AI and demonstrates how to integrate Large Language Models (LLMs) into Java applications using Spring Boot.



The goal is to understand how Spring AI simplifies communication with different AI model providers through familiar Spring development patterns.



\## Course Topics



\- OpenAI integration

\- Ollama integration

\- Docker Model Runner

\- AWS Bedrock



\## Technologies Used



\- Java

\- Spring Boot

\- Spring AI

\- OpenAI

\- Ollama

\- Maven

\- REST APIs



\## Project 01: Hello World - OpenAI \& Ollama



A Spring Boot application demonstrating AI-powered chat functionality using OpenAI and locally hosted Ollama models.



\### Implemented Features



\- OpenAI chat model configuration.

\- Ollama integration with the locally hosted Llama 3.2 model.

\- Spring AI ChatClient configuration.

\- REST APIs for interacting with AI models.

\- Multi-model chat controller.



\### Project Structure



```text

hello-world-openai-ollama/

├── src/

│   ├── main/

│   │   ├── java/com/eazybytes/openAI/

│   │   │   ├── Config/

│   │   │   │   └── ChatClientConfig.java

│   │   │   ├── Controller/

│   │   │   │   ├── ChatController.java

│   │   │   │   └── MultiModelChatController.java

│   │   │   └── OpenAiApplication.java

│   │   └── resources/

│   │       └── application.properties

│   └── test/

├── pom.xml

└── mvnw

```



\## Configuration



\### 1. OpenAI



Configure the API key using an environment variable.



Windows CMD:



```cmd

set OPENAI\_API\_KEY=your\_api\_key

```



The application reads the key using:



```properties

spring.ai.openai.api-key=${OPENAI\_API\_KEY}

```



Never commit actual API keys to GitHub.



\### 2. Ollama



Install Ollama and download the Llama 3.2 model:



```bash

ollama pull llama3.2

```



Ollama runs locally at:



```text

http://localhost:11434

```



\## Run the Application



Navigate to the project directory:



```cmd

cd hello-world-openai-ollama

```



Set the OpenAI API key in the current CMD session if you intend to use OpenAI.



Start the application:



```cmd

mvnw.cmd spring-boot:run

```



Application port:



```text

http://localhost:8080

```



\## Learning Outcomes



\- Understand the fundamentals of Spring AI.

\- Integrate OpenAI with Spring Boot.

\- Connect locally hosted LLMs using Ollama.

\- Configure ChatClient in Spring AI.

\- Build REST APIs that communicate with AI models.

\- Understand multi-model integration.



\## Future Course Topics



\- Docker Model Runner

\- AWS Bedrock



\## Progress



\- \[x] OpenAI integration

\- \[x] Ollama integration

\- \[ ] Docker Model Runner

\- \[ ] AWS Bedrock



\---



\*\*Course:\*\* From Java Dev to AI Engineer - Spring AI Fast Track



\*\*Section:\*\* 01 - Say Hello to Spring AI



\*\*Author:\*\* Nimesh Jumde

