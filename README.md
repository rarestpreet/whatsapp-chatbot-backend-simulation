# WhatsApp Chatbot Webhook Backend

Spring Boot backend that simulates a WhatsApp chatbot webhook with persistent chat history.

**Live at: https://whatsapp-chatbot-backend-simulation-bget.onrender.com**

## Run locally

```bash
mvn spring-boot:run
```

Base URL: `http://localhost:8080`

## APIs

### POST `/webhook`

Request:

```json
{
  "userId": 101,
  "message": "Hi"
}
```

Response:

```json
{
  "reply": "Hello"
}
```

### GET `/history`

Returns all chats sorted by timestamp ascending.

### GET `/history?userId=101`

Returns chat history for one user only.

## Message matching rules

- `hi`, `hello`, `hey` -> `Hello`
- `bye` -> `Goodbye`
- empty/null message -> `Invalid message`
- default -> `Sorry, I don't understand`
