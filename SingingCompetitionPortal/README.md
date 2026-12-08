# Singing Competition Registration Portal
**Academic Web Technology Project (Postgraduate / Undergraduate Syllabus)**

---

## 1. Project Title
**Singing Competition Registration Portal**

## 2. Project Description
The **Singing Competition Registration Portal** is a complete, beginner-friendly web-based academic application engineered to automate the participant registration lifecycle for a collegiate or regional singing competition. Built using standard Web Technology principles—HTML5, CSS3, JavaScript, Java Servlets (Java EE), and Apache Tomcat—the system facilitates contestant registration, client- and server-side validation, HTTP GET/POST processing, session state tracking, in-memory collection management, search, filtering, and live analytical dashboard generation.

## 3. Problem Statement
Traditional singing competition registration relies on manual paperwork, physical registration desks, and hand-written record keeping. This archaic workflow causes:
- Severe registration bottlenecks and lengthy physical queues.
- Frequent data-entry and transcription errors (illegible handwriting, misspelled emails, incorrect phone numbers).
- Accidental duplicate participant registrations.
- Difficult and slow manual record lookup for organizers during audition scheduling.
- High administrative burden and physical paper waste.

## 4. Objectives
1. **Automate Participant Registration:** Allow singers to submit registration information digitally anytime.
2. **Eliminate Paper Dependency:** Replace physical registration forms and ledger books.
3. **Save Time & Labor:** Accelerate registration verification and stage line-up preparation.
4. **Enforce Dual Validation:** Prevent erroneous entries using client-side JavaScript and robust server-side Java Servlet validation.
5. **Centralize Data Management:** Organize contestant details in structured data models.
6. **Dynamic Audition Pass & ID Generation:** Generate unique sequence IDs (`SC001`, `SC002`, etc.) and instant confirmation passes.
7. **Session-Based State Management:** Retain candidate registration identity throughout the browser session using `HttpSession`.
8. **Real-Time Organizer Analytics:** Provide organizers with live category counts, search capabilities, and filtering tools.

## 5. Features
- **Responsive Landing Page:** Clear navigation, competition highlights, and call-to-actions.
- **Detailed About & Rules Page:** Outlines eligibility criteria (ages 5–100), stage duration limits, and jury evaluation rubrics.
- **Categorized Vocal Disciplines:** Dedicated profiles for Solo, Duet, Classical, Western, and Regional Folk vocals.
- **Multi-Field Registration Form:** Captures Name, Age, Gender, Email, Phone, Address, Category, Experience, Language, and Song Title.
- **Client-Side JavaScript Validation:** Immediate inline error highlighting and validation summary.
- **HTTP POST Data Submission:** Secure transmission of participant payload to backend servlet.
- **Server-Side Validation & Security:** Sanitizes and verifies parameters in Java before memory storage.
- **Dynamic Registration Confirmation:** Outputs formatted HTML response with assigned `SCXXX` ID and submission timestamp.
- **In-Memory Java Storage:** Thread-safe `ArrayList<Participant>` manager without external database dependencies.
- **Session Tracking via `HttpSession`:** Preserves participant identity for a dedicated "My Registration" audition slip view.
- **Participant Directory (HTTP GET):** Formatted data table displaying all registered contestants.
- **Search Engine (HTTP GET):** Real-time lookup by Registration ID or contestant name.
- **Category Filter (HTTP GET):** Filters contestants by singing discipline with dynamic subset counts.
- **Live Analytical Dashboard:** Dynamically computes total registrations, category breakdown, percentages, and progress bars.
- **Contact & Inquiry Module:** Event venue address, helpline numbers, and interactive coordinator inquiry form.

## 6. Technologies Used
| Component | Technology | Role |
|---|---|---|
| Frontend Markup | HTML5 | Semantic structure of all web pages and forms |
| Frontend Presentation | CSS3 | Responsive layouts, grid/flexbox, typography, cards, badges |
| Client Functionality | JavaScript (ES6) | Client-side validation, DOM manipulation, error feedback |
| Backend Server Language | Java (JDK 8 / 11 / 17 / 21) | Object-oriented logic, data models, business rules |
| Backend Component | Java Servlets (Servlet API 4.0/3.1) | Request handling (`doGet`, `doPost`), dynamic HTML generation |
| Web Application Server | Apache Tomcat 9 / 10 | Servlet container, HTTP request processing, session manager |
| Communication Protocol | HTTP (GET and POST) | Stateless client-server data transfer protocol |
| Data Storage | Java `ArrayList<Participant>` | Centralized in-memory collection storage |
| State Management | Java `HttpSession` | Session tracking across HTTP request cycles |
| Build Tool | Apache Maven | Project build, dependency management, and WAR packaging |

## 7. System Requirements
### Hardware Requirements
- Processor: Intel Core i3 / AMD Ryzen 3 or higher.
- RAM: 4 GB minimum (8 GB recommended).
- Storage: 500 MB free disk space.

### Software Requirements
- Operating System: Windows 10/11, macOS, or Linux (Ubuntu, Debian, Fedora).
- Java Development Kit: JDK 8, 11, 17, or 21.
- Servlet Container: Apache Tomcat 9.0.x (or Tomcat 10.x with Jakarta namespace).
- Web Browser: Google Chrome, Mozilla Firefox, Microsoft Edge, or Safari.
- IDE / Editor: VS Code, Eclipse IDE for Enterprise Java, or IntelliJ IDEA.

---

## 8. Project Architecture
The project follows the standard **Client-Server 3-Tier Architecture** for Web Technology:

```
[ Client Tier (Browser) ]
       │
       ├─ HTML5 Form Input & CSS3 Presentation
       ├─ JavaScript Client Validation (CLO1)
       │
       ▼  HTTP POST / HTTP GET
[ Web Container Tier (Apache Tomcat) ]
       │
       ├─ web.xml / @WebServlet URL Routing
       ├─ RegistrationServlet (doPost)
       ├─ ParticipantListServlet (doGet)
       ├─ SearchServlet & FilterServlet (doGet)
       ├─ DashboardServlet & MyRegistrationServlet (doGet)
       ├─ HttpSession State Management
       │
       ▼  Java Business Logic & Memory Storage
[ Business & Data Tier ]
       │
       ├─ Participant.java (JavaBean Model)
       └─ ParticipantStore.java (In-Memory ArrayList Collection)
```

---

## 9. Folder Structure
```
SingingCompetitionPortal/
├── pom.xml                                   # Maven project object model & war config
├── README.md                                 # Complete academic documentation
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── singingcompetition/
│       │           ├── model/
│       │           │   └── Participant.java       # Participant entity JavaBean
│       │           ├── store/
│       │           │   └── ParticipantStore.java  # In-memory ArrayList manager
│       │           └── servlet/
│       │               ├── RegistrationServlet.java     # POST /register (Public registration)
│       │               ├── ParticipantListServlet.java  # GET /participants (Table view)
│       │               ├── SearchServlet.java           # GET /search (Search by ID/Name)
│       │               ├── FilterServlet.java           # GET /filter (Filter by category)
│       │               ├── DashboardServlet.java        # GET /dashboard (Protected by HttpSession)
│       │               ├── LoginServlet.java            # POST /login (Organizer authentication)
│       │               ├── LogoutServlet.java           # GET/POST /logout (Invalidates session)
│       │               └── MyRegistrationServlet.java   # GET /my-registration
│       │
│       └── webapp/
│           ├── index.html                   # Home landing page
│           ├── about.html                   # Rules, purpose, eligibility
│           ├── categories.html              # Solo, Duet, Classical, Western, Folk
│           ├── registration.html            # Participant registration form
│           ├── login.html                   # Organizer login (admin@gmail.com / admin123)
│           ├── contact.html                 # Organizer contact and inquiry
│           ├── css/
│           │   └── style.css                # Global stylesheet
│           ├── js/
│           │   └── validation.js            # Client-side validation script
│           └── WEB-INF/
│               └── web.xml                  # Servlet mappings & deployment descriptor
```

---

## 10. Phase 1 Explanation — Basic Web Interface & Data Input (CLO1)
- **Use Case:** A prospective contestant navigates to the portal, reviews competition categories, opens the registration form, and inputs personal and vocal performance details.
- **HTML Structure:** Uses semantic tags (`<header>`, `<nav>`, `<main>`, `<section>`, `<form>`, `<table>`, `<footer>`) across `index.html`, `about.html`, `categories.html`, `registration.html`, and `contact.html`.
- **Form Controls:** Utilizes diverse HTML5 input types:
  - `text` (Full Name, Preferred Language, Song Title)
  - `number` (Age with `min="5"` and `max="100"`)
  - `radio` (Gender: Female, Male, Other)
  - `email` (Email address)
  - `tel` (10-digit Phone Number)
  - `select` (Singing Category, Experience level)
  - `textarea` (Residential address)
  - `checkbox` (Stage declaration agreement)
- **Client-Side Validation (`validation.js`):**
  - Executes `validateForm()` on `onsubmit`.
  - Validates minimum string length, age range (5–100), email regex, 10-digit telephone pattern, and category selection.
  - Highlights faulty inputs with red border (`.input-error`), displays descriptive inline hints, and compiles an error summary banner at the top of the form. Returns `false` to suppress network transmission if invalid.

---

## 11. Phase 2 Explanation — Client-Server Data Flow (CLO2)
- **Form Submission:** When `validateForm()` returns `true`, the browser dispatches an HTTP POST request to the action URL `register`.
- **Servlet Reception:** Apache Tomcat receives the request and routes it to `RegistrationServlet.java` based on the mapping defined in `web.xml` and `@WebServlet("/register")`.
- **Parameter Extraction:** The servlet reads incoming form fields using `request.getParameter("name")`, `request.getParameter("age")`, etc.
- **Server-Side Validation:** The servlet re-verifies that required parameters are non-null and valid. If invalid, it generates an error message response.
- **Dynamic HTML Response:** Upon valid data ingestion, the servlet:
  1. Calls `ParticipantStore.generateNextId()` to create a sequential ID (e.g., `SC006`).
  2. Constructs a new `Participant` object and saves it into memory.
  3. Outputs a customized HTML response page acknowledging the contestant by name, displaying their unique Registration ID badge, and listing their submitted details.

---

## 12. Phase 3 Explanation — Data Handling & State Management (CLO3)
- **Data Model:** Encapsulated in `Participant.java` with private variables, standard getter/setter methods, and constructors.
- **In-Memory Storage:** Handled by `ParticipantStore.java` using a synchronized `ArrayList<Participant>`:
  - `addParticipant(Participant p)`: Appends newly registered contestants.
  - `getAllParticipants()`: Retrieves a safe copy of all entries.
  - `findById(String id)`: Finds contestant by exact ID.
  - `search(String query)`: Finds contestants by case-insensitive substring search in ID or Name.
  - `filterByCategory(String cat)`: Extracts records matching a chosen singing category.
- **Session State Management via `HttpSession`:**
  - In `RegistrationServlet.doPost()`, the active session is obtained via `request.getSession(true)`.
  - Key attributes are set: `session.setAttribute("registrationId", regId)` and `session.setAttribute("participantName", name)`.
  - In `MyRegistrationServlet.doGet()`, the session is inspected via `request.getSession(false)`. If present, the user's audition pass is rendered with their exact details, demonstrating HTTP state preservation across stateless requests.

---

## 13. Phase 4 Explanation — Data Processing & Final Integration (CLO3)
- **Dynamic Data Aggregation:** `DashboardServlet.java` queries `ParticipantStore` and calculates:
  - `totalCount = ParticipantStore.getTotalCount()`
  - `soloCount = ParticipantStore.getCountByCategory("Solo")`
  - `duetCount = ParticipantStore.getCountByCategory("Duet")`
  - `classicalCount = ParticipantStore.getCountByCategory("Classical")`
  - `westernCount = ParticipantStore.getCountByCategory("Western")`
  - `folkCount = ParticipantStore.getCountByCategory("Folk")`
  - Relative percentage distributions: `(count * 100) / totalCount`.
- **Visual Presentation:** Renders real-time statistics cards, dynamic color-coded percentage progress bars, and recent registration tables.
- **Full Input → Process → Output Cycle:**
  ```
  [User Inputs Form] ──(JS Validate)──> [HTTP POST /register]
           │
           ▼
  [RegistrationServlet Validates & Stores in ArrayList]
           │
           ▼
  [HttpSession Created with Registration ID]
           │
           ▼
  [Dynamic Confirmation Page Rendered with ID SC00X]
           │
           ▼
  [Organizer Queries via GET /participants, /search, /filter, /dashboard]
           │
           ▼
  [Dynamic Tables & Real-Time Aggregated Metrics Displayed]
  ```

---

## 14. HTTP GET Explanation
- **Purpose:** Used to retrieve and display data from the server without altering the server state.
- **Characteristics:** Request parameters are appended to the URL query string (e.g., `/search?query=Ankita`, `/filter?category=Classical`). Safe, idempotent, bookmarkable, and cached by browsers.
- **Used in this project for:**
  - Viewing the full participant list (`GET /participants`).
  - Searching contestants by ID or Name (`GET /search?query=...`).
  - Filtering contestants by category (`GET /filter?category=...`).
  - Viewing the live analytics dashboard (`GET /dashboard`).
  - Retrieving active session audition pass (`GET /my-registration`).

---

## 15. HTTP POST Explanation
- **Purpose:** Used to submit data to the server to create or modify resources.
- **Characteristics:** Payload data is transmitted inside the HTTP request body rather than visible in the URL. Not cached by default, not bookmarkable, and suitable for large payloads and sensitive form data.
- **Used in this project for:**
  - Submitting the participant registration form (`POST /register`).
  - Secures phone numbers, addresses, and email details from being exposed in browser history or server URL access logs.

---

## 16. Servlet Explanation
A **Java Servlet** is a server-side Java program that runs within a web container (such as Apache Tomcat) to handle client requests and generate dynamic responses.
- Lifecycle:
  1. `init()`: Called once when the servlet is first instantiated.
  2. `service()`: Dispatches incoming requests to `doGet()` or `doPost()`.
  3. `destroy()`: Invoked when the servlet container shuts down or reloads.
- In our project, each servlet extends `HttpServlet` and overrides `doGet()` or `doPost()` to process HTTP requests using `HttpServletRequest` and generate customized HTML using `HttpServletResponse` and `PrintWriter`.

---

## 17. ArrayList & Data Storage Explanation
- `java.util.ArrayList` is a resizable-array implementation of the `List` interface in Java.
- It stores elements in sequential order, permits constant-time positional access `O(1)`, and expands its capacity automatically.
- In `ParticipantStore.java`, all methods modifying or iterating through the static list are marked `synchronized` to ensure thread-safety across concurrent HTTP requests from different clients.

---

## 18. Session Explanation
- HTTP is a stateless protocol; each request is executed independently without inherent memory of previous requests.
- `HttpSession` provides a mechanism to identify a user across more than one page request and store information about that user.
- Tomcat issues a cookie named `JSESSIONID` containing a unique session identifier. When the browser makes subsequent requests, it includes this cookie, allowing Tomcat to look up the corresponding `HttpSession` object in memory.
- We utilize `session.setAttribute("registrationId", id)` to preserve the registered contestant's ID, enabling the contestant to view their audition slip on `my-registration` throughout their browser session.

---

## 19. Data Processing Explanation
Data processing refers to taking raw participant inputs, validating them, transforming them into object models, and calculating aggregated metrics:
1. **Filtering:** Iterating through the list and picking only participants matching `p.getCategory().equalsIgnoreCase(targetCategory)`.
2. **Counting:** Incrementing an integer counter for each participant meeting criteria.
3. **Percentage Computation:** Calculating `(count * 100) / total` to render visual graphical bars.
4. **Substring Matching:** Checking if `query` is contained in `p.getRegistrationId()` or `p.getName()`.

---

## 20. How to Install JDK
1. Download JDK (JDK 8, 11, 17, or 21) from the official Oracle website or Eclipse Temurin (Adoptium).
2. Run the installer and complete setup.
3. Set Environment Variables (on Windows):
   - Add `JAVA_HOME` pointing to `C:\Program Files\Java\jdk-xx`.
   - Edit `Path` system variable and add `%JAVA_HOME%\bin`.
4. Verify in terminal/cmd:
   ```bash
   java -version
   javac -version
   ```

---

## 21. How to Install Apache Tomcat
1. Download **Apache Tomcat 9** (Zip or Core 64-bit Windows installer) from `https://tomcat.apache.org/download-90.cgi`.
2. Extract the downloaded zip file to a directory, e.g., `C:\apache-tomcat-9.0.xx` or `/opt/tomcat`.
3. Set Environment Variable:
   - Add `CATALINA_HOME` pointing to your extracted Tomcat directory.
4. Start Tomcat:
   - On Windows: run `bin\startup.bat`
   - On macOS/Linux: run `bin/startup.sh`
5. Open browser and visit: `http://localhost:8080/`. You should see the Apache Tomcat welcome screen.

---

## 22. How to Configure the Project
### Option A: Using Eclipse IDE / IntelliJ IDEA
1. Open Eclipse IDE for Enterprise Java and Web Developers.
2. Select **File → New → Dynamic Web Project**.
3. Name the project `SingingCompetitionPortal`.
4. Set Target Runtime to **Apache Tomcat v9.0**.
5. Copy the Java source files into `src/` (or `src/main/java`).
6. Copy HTML, CSS, JS, and `WEB-INF` into the `WebContent` or `src/main/webapp` folder.
7. Right-click project → **Build Path → Configure Build Path** → ensure `Server Runtime [Apache Tomcat]` is added.

### Option B: Using Maven
1. Open terminal in `SingingCompetitionPortal/` where `pom.xml` is located.
2. Run command:
   ```bash
   mvn clean package
   ```
3. A war file named `SingingCompetition.war` will be compiled and generated in the `target/` directory.

---

## 23. How to Run & Deploy the Project
1. Copy the generated `SingingCompetition.war` file into Tomcat's `webapps/` directory:
   ```bash
   copy target\SingingCompetition.war C:\apache-tomcat-9.0.xx\webapps\
   ```
2. Start Tomcat using `bin\startup.bat` (or `startup.sh`).
3. Tomcat automatically unpacks the WAR and deploys the application.
4. Open any modern browser and navigate to:
   ```
   http://localhost:8080/SingingCompetition/
   ```
5. You can now use all functions:
   - Home: `http://localhost:8080/SingingCompetition/index.html`
   - Register: `http://localhost:8080/SingingCompetition/registration.html`
   - Participants: `http://localhost:8080/SingingCompetition/participants`
   - Dashboard: `http://localhost:8080/SingingCompetition/dashboard`
   - My Registration: `http://localhost:8080/SingingCompetition/my-registration`

---

## 24. Testing Procedure & Academic Test Cases
The system has been evaluated against comprehensive functional and validation test cases:

| Test Case # | Feature / Scenario | Input Data | Expected Result | Actual Result | Status |
|---|---|---|---|---|---|
| TC-01 | Valid Registration | Name: "Ananya Roy", Age: 20, Email: "ananya@test.com", Phone: "9876543210", Category: "Classical" | Submits via HTTP POST, creates participant, returns ID (e.g. SC006), sets session | Confirmation page displayed with ID SC006 | PASS |
| TC-02 | Empty Name Validation | Name: "", Age: 21, Email: "test@mail.com", Phone: "9876543210", Category: "Solo" | Client JS blocks submission; highlights Name field; displays error message | JS blocks submission; shows "Full Name is required" | PASS |
| TC-03 | Invalid Email Format | Name: "Aarav", Age: 22, Email: "invalid-email-address", Phone: "9876543210", Category: "Solo" | Client JS blocks submission; indicates invalid email format | JS blocks submission; displays format error | PASS |
| TC-04 | Invalid Phone Number | Name: "Rohan", Age: 19, Email: "rohan@mail.com", Phone: "12345", Category: "Western" | Client JS blocks submission; requires exactly 10 digits | JS blocks submission; highlights phone input | PASS |
| TC-05 | Invalid Age Range | Name: "Sneha", Age: 3, Email: "sneha@mail.com", Phone: "9876543210", Category: "Folk" | JS blocks submission; requires age between 5 and 100 | JS blocks submission; shows age range error | PASS |
| TC-06 | Missing Category | Form filled but Category left as "-- Choose Category --" | JS blocks submission; requires valid category choice | JS highlights category dropdown | PASS |
| TC-07 | Successful POST Request | Valid form submitted via HTTP POST | Request reaches `RegistrationServlet.doPost()`; saves in `ArrayList` | Dynamic HTML response created with unique ID | PASS |
| TC-08 | Participant List GET Request | Navigate to `GET /participants` | `ParticipantListServlet` queries `ArrayList`; renders HTML table | Displays full table with all registered contestants | PASS |
| TC-09 | Search by Participant ID | Enter "SC001" in search box (`GET /search?query=SC001`) | `SearchServlet` locates record SC001; displays in results table | Returns record for Ankita Chanda | PASS |
| TC-10 | Search by Participant Name | Enter "Rahul" in search box (`GET /search?query=Rahul`) | Returns all participants whose name contains "Rahul" | Returns record for Rahul Sharma | PASS |
| TC-11 | Category Filtering | Select "Classical" from dropdown (`GET /filter?category=Classical`) | `FilterServlet` returns only classical vocalists with subset count | Displays classical contestants with matching count | PASS |
| TC-12 | Session State Retrieval | Access `GET /my-registration` after submitting registration | `MyRegistrationServlet` reads `registrationId` from session; renders pass | Displays personalized audition pass with user name | PASS |
| TC-13 | Dynamic Dashboard Counting | Access `GET /dashboard` | Calculates Total, Solo, Duet, Classical, Western, and Folk counts dynamically | Cards show accurate live counts matching ArrayList | PASS |

---

## 25. Expected Output
1. **Home Screen:** Professional responsive landing portal with links to competition rules, categories, and registration form.
2. **Registration Form:** Interactive input form with real-time feedback that blocks bad input before submission.
3. **Confirmation Page:** Displays a green success banner, unique ID (e.g. `SC006`), participant summary table, and quick action buttons.
4. **Participant Directory:** Clean tabular display of all registered contestants with search and filter controls.
5. **Dashboard:** 6 dynamic metric cards with accurate live counters and percentage distribution bars reflecting actual data.
6. **My Registration:** Personalized audition badge retrieved from `HttpSession`.

---

## 26. Future Enhancements
For future real-world scaling, the following extensions can be incorporated:
1. **Persistent Database Integration:** Connect via JDBC to MySQL or PostgreSQL.
2. **Organizer Authentication:** Role-based login (Admin/Judge) with password hashing.
3. **Online Audition Slot Booking:** Allow candidates to select audition date and timeslot.
4. **Digital Jury Scoring:** Live scoring interface for judges during auditions.
5. **PDF Audition Slip & Certificate Generation:** Automatic PDF generation via iText / Apache PDFBox.
6. **Payment Gateway Integration:** Collect nominal competition fees via UPI/Stripe.

---

## 27. Viva Questions and Answers (27 Comprehensive Questions)

### Q1: What is HTML?
**Answer:** HTML (HyperText Markup Language) is the standard markup language used to structure web pages. It defines elements such as headings, paragraphs, forms, tables, and hyperlinks.

### Q2: What is CSS?
**Answer:** CSS (Cascading Style Sheets) is a stylesheet language used to format the layout, visual appearance, colors, fonts, and responsiveness of HTML elements.

### Q3: What is JavaScript?
**Answer:** JavaScript is a lightweight, interpreted client-side scripting language that enables interactive features, form validation, and dynamic behavior inside the web browser.

### Q4: Why did you use JavaScript in this project?
**Answer:** JavaScript was used for client-side form validation (Phase 1, CLO1). It checks user inputs (empty fields, email regex, 10-digit phone, age range) instantly before submitting to the server, saving server bandwidth and providing fast user feedback.

### Q5: What is a Java Servlet?
**Answer:** A Servlet is a server-side Java class that handles client HTTP requests and dynamically generates responses (typically HTML). It runs inside a servlet container like Apache Tomcat.

### Q6: What is HTTP?
**Answer:** HTTP (HyperText Transfer Protocol) is an application-layer, request-response communication protocol used to deliver data (HTML, images, form payloads) across the World Wide Web.

### Q7: What is the difference between HTTP GET and POST?
**Answer:**
- **GET:** Appends parameters to the URL query string. It is idempotent, cacheable, bookmarkable, and intended for retrieving data.
- **POST:** Sends data inside the HTTP request body. It is non-idempotent, does not expose data in the URL, handles large data sizes, and is used for creating/submitting data.

### Q8: Why did you use POST for registration?
**Answer:** Because registration creates a new participant record and involves sensitive personal data (email, phone, address). Using POST prevents this data from appearing in browser URL bars and access logs.

### Q9: What is an ArrayList in Java?
**Answer:** `ArrayList` is a resizable array implementation of the `List` interface in `java.util`. It provides dynamic memory allocation and fast index-based retrieval.

### Q10: Why did you use an ArrayList instead of a database?
**Answer:** To satisfy the Phase 3 academic requirements for an in-memory data structure. It keeps the project self-contained, beginner-friendly, and eliminates external database installation dependencies.

### Q11: What is an HTTP Session?
**Answer:** An HTTP Session represents a conversational state between a specific client and server across multiple HTTP requests. Because HTTP is stateless, sessions maintain client state.

### Q12: Why is HttpSession used in this project?
**Answer:** After successful registration, the servlet saves the generated `registrationId` in `session.setAttribute()`. When the user later navigates to `my-registration`, the server recognizes the user from their session and displays their personalized audition slip.

### Q13: What is client-side validation?
**Answer:** Validation performed inside the browser (using JavaScript) before the form is sent to the server. It gives immediate feedback to the user.

### Q14: What is server-side validation?
**Answer:** Validation performed on the server (inside the Servlet). It is essential for security because client-side JavaScript can be bypassed or disabled.

### Q15: What is a Web Server / Servlet Container?
**Answer:** A Servlet Container (such as Apache Tomcat) is a web server component that manages the lifecycle of Java Servlets, maps URLs to servlet classes, and translates HTTP requests into `HttpServletRequest` objects.

### Q16: Why did you use Apache Tomcat?
**Answer:** Apache Tomcat is the industry-standard, open-source reference implementation of Java Servlet and JavaServer Pages technologies, required by the academic syllabus.

### Q17: How does data move from the HTML form to the Servlet?
**Answer:**
1. The user clicks Submit on the form (`action="register" method="post"`).
2. The browser packages the input values into the HTTP POST request body as key-value pairs (e.g., `name=Ankita&category=Classical`).
3. Tomcat receives the request, identifies the URL pattern `/register`, instantiates/invokes `RegistrationServlet`, and passes the request payload into `HttpServletRequest`.
4. The servlet retrieves the values using `request.getParameter("name")`.

### Q18: How is participant data stored?
**Answer:** In a thread-safe singleton store `ParticipantStore.java` that holds a static `ArrayList<Participant>`. When `addParticipant(p)` is called, the new `Participant` bean is appended to the list.

### Q19: How does search work in your project?
**Answer:** The user submits a search query via `GET /search?query=...`. `SearchServlet` reads the query, iterates over the `ArrayList`, and checks if the query matches the participant's `registrationId` or `name` using case-insensitive substring matching.

### Q20: How does category filtering work?
**Answer:** The user chooses a category from a dropdown (`GET /filter?category=Solo`). `FilterServlet` loops through the `ArrayList` and collects only those `Participant` objects where `p.getCategory()` equals the selected category.

### Q21: How is the total number of participants calculated?
**Answer:** Dynamically by calling `participants.size()` on the `ArrayList` in `ParticipantStore.getTotalCount()`. It is never hardcoded.

### Q22: What is a dynamic HTML response?
**Answer:** A dynamic response is an HTML page generated at runtime by server code (e.g., using `PrintWriter.println()`), embedding live participant variables, rather than serving a pre-existing static file.

### Q23: Explain the complete project flow.
**Answer:**
`User fills form → JavaScript validates → HTTP POST submitted → RegistrationServlet extracts parameters & validates → Model created & saved in ArrayList → HttpSession attribute stored → Dynamic confirmation HTML returned with unique ID → Data can be searched, filtered, and aggregated dynamically on the Organizer Dashboard.`

### Q24: How does Phase 1 fulfill CLO1?
**Answer:** By building multi-field HTML5 forms with diverse input types, semantic page navigation, CSS styling, and client-side JavaScript input validation.

### Q25: How does Phase 2 fulfill CLO2?
**Answer:** By implementing client-server communication using HTTP GET and POST, routing requests through Java Servlets, deploying to Apache Tomcat, and returning dynamic confirmation responses.

### Q26: How does Phase 3 fulfill CLO3?
**Answer:** By implementing structured data storage (`ArrayList<Participant>`), state management using `HttpSession`, structured HTML tables, and search/filter features.

### Q27: How does Phase 4 fulfill CLO3?
**Answer:** By implementing live analytical processing: computing total counts, category-wise breakdowns, percentage shares, dynamic dashboard summaries, and completing the full Input → Process → Output lifecycle.
