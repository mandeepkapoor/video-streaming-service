# Video Streaming Service

Spring Boot microservice for the **Glue Reply Java Developer Assessment**.

---

## Prerequisites

| Tool | Version | Notes |
|------|----------|-------|
| **Java JDK** | 17 or higher | Java 21 recommended |
| **Maven** | 3.9+ | Optional — the project includes a Maven Wrapper (`mvnw` / `mvnw.cmd`) |
| **Git** | Latest | Required to clone the repository |


---

##  Git Clone Instructions

Clone the repository and navigate into the project directory:

```bash
git clone https://github.com/mandeepkapoor/video-streaming-service.git
cd video-streaming-service/video-streaming-service
```

Alternatively, extract the attached `video-streaming-service.zip` and open a terminal in the same folder.

---

##  Run Instructions

You can run the application using the included **Maven Wrapper** — this ensures consistent builds even if Maven isn’t installed globally.

### **Windows (PowerShell / CMD)**
```bat
.\mvnw.cmd clean compile
.\mvnw.cmd spring-boot:run
```

### **macOS / Linux**
```bash
./mvnw clean compile
./mvnw spring-boot:run
```

After successful startup, you’ll see messages similar to:
```
Tomcat started on port 8080 (http)
Started VideoStreamingServiceApplication
```

Then access the app at:
- **Base URL:** [http://localhost:8080](http://localhost:8080)
- **H2 Console:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

**H2 Database Credentials:**
```
JDBC URL: jdbc:h2:mem:videodb
Username: sa
Password: (leave blank)
```

---

## Sample API Payloads

### **Register a User**
**POST** `/users`
```json
{
  "username": "Alice02",
  "password": "StrongPass1",
  "email": "alice02@example.com",
  "dob": "1990-05-15",
  "creditCardNumber": null
}
```

---

###  **Record a Payment**
**POST** `/payments`
```json
{
  "creditCardNumber": "1234567812345678",
  "amount": 2502
}
```

---

###  **List or Filter Users**
| Description | Endpoint |
|--------------|-----------|
| All users | `GET /users` |
| Users with credit cards | `GET /users?creditCard=yes` |
| Users without credit cards | `GET /users?creditCard=no` |

---

**Repository:**  
[https://github.com/mandeepkapoor/video-streaming-service](https://github.com/mandeepkapoor/video-streaming-service)
