# 🚀 Spring AI RAG Application (Ollama + Vector Store)

## 📌 Overview

This project demonstrates a **Retrieval-Augmented Generation (RAG)** pipeline using:

* Java + Spring Boot
* Spring AI
* Ollama (Local LLM)
* Vector Store (for semantic search)

The application allows users to ask questions, retrieves relevant context from documents, and generates AI-powered answers.

---

## 🧠 How It Works (RAG Flow)

1. Load documents (PDF)
2. Split into smaller chunks
3. Convert chunks into embeddings
4. Store embeddings in vector store
5. User asks a question via API
6. Retrieve similar chunks from vector store
7. Send context + question to LLM (Ollama)
8. Return generated answer

---

## 🏗️ Project Structure

```
src/main/java/com/ai/rag/integration
│
├── Application.java              # Main Spring Boot app
├── RagController.java           # REST API endpoints
├── RagService.java              # Core RAG logic
├── DocumentLoaderService.java   # Loads & processes PDF
├── VectorStoreConfig.java       # Vector store configuration
├── Question.java                # Request model
└── Answer.java                  # Response model
```

---

## ⚙️ Technologies Used

* Java 17+
* Spring Boot
* Spring AI
* Ollama (Local LLM)
* Apache Tika (PDF parsing)
* Vector Store (SimpleVectorStore)

---

## 📄 Document Processing

* PDF is loaded from:

```
classpath:pdf/spring-boot-reference.pdf
```

* Process:

  * Read using Tika
  * Split using TokenTextSplitter
  * Store in vector DB

---

## 🚀 API Endpoints

### ✅ Health Check

```
GET /health
```

Response:

```
RAG service is running!
```

---

### ✅ Ask Question

```
POST /ask
```

Request Body:

```json
{
  "question": "What is Spring Boot?"
}
```

Response:

```json
{
  "answer": "Spring Boot is a framework..."
}
```

---

## 🐳 Ollama Setup

1. Install Ollama
2. Pull a model:

```bash
ollama pull llama3
```

3. Run Ollama:

```bash
ollama run llama3
```

4. Configure in `application.properties`:

```
spring.ai.ollama.base-url=http://localhost:11434
```

---

## ▶️ Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

---

## 🧪 Testing the API

Using curl:

```bash
curl -X POST http://localhost:8080/ask \
-H "Content-Type: application/json" \
-d '{"question":"What is Spring Boot?"}'
```

---

## 🐞 Debug Tips

### Check vector results:

```java
System.out.println("Total results: " + results.size());
```

### Print retrieved content:

```java
for (Document doc : results) {
    System.out.println(doc.getContent());
}
```

---

## ⚠️ Common Issues

| Issue                  | Cause                | Fix                 |
| ---------------------- | -------------------- | ------------------- |
| Same answer every time | No context retrieved | Check vector store  |
| Empty results          | Documents not loaded | Verify PDF loading  |
| Model not responding   | Ollama not running   | Start Ollama        |
| Wrong output           | Prompt issue         | Fix prompt template |

---

## 🔮 Future Improvements

* Persist vector store to disk
* Add multiple document support
* Improve prompt engineering
* Add UI (React/Angular)
* Use advanced vector DB (Pinecone, Weaviate)

---

## 🙌 Author

**Rohit Talathi**
Java Developer | Spring Boot | AI Enthusiast

---

## ⭐ If you like this project

Give it a ⭐ on GitHub and share!
