\# InvoiceIQ – AI-Assisted Invoice Processing System



\## 1. Project Overview



InvoiceIQ is a full-stack invoice processing application designed to simplify invoice review and approval using a human-in-the-loop workflow.



The application allows users to upload invoice documents, view predefined mock AI extraction results, review confidence scores, edit extracted information, retry extraction, and explicitly approve invoices.



\## 2. Technology Stack



\*\*Frontend\*\*

\- Angular

\- TypeScript

\- HTML and CSS



\*\*Backend\*\*

\- Java 21

\- Spring Boot

\- Spring Data JPA

\- REST APIs



\*\*Database\*\*

\- MySQL 8.4



\## 3. Key Features



\- Invoice upload supporting PDF, PNG and JPG.

\- Mock AI extraction with a simulated processing delay.

\- Field-level confidence scores.

\- Editable invoice information.

\- Low-confidence field highlighting.

\- Retry extraction functionality.

\- Explicit invoice approval workflow.

\- MySQL database persistence.

\- Invoice history dashboard.



\## 4. Application Architecture



Angular Frontend → Spring Boot REST APIs → Spring Data JPA → MySQL Database.



\## 5. Backend API Endpoints



| Method | Endpoint | Purpose |

|---|---|---|

| POST | /api/invoices/extract | Upload and extract invoice |

| GET | /api/invoices | Retrieve all invoices |

| GET | /api/invoices/{id} | Retrieve invoice by ID |

| PUT | /api/invoices/{id} | Update invoice |

| POST | /api/invoices/{id}/approve | Approve invoice |

| POST | /api/invoices/{id}/retry | Retry extraction |



\## 6. Database Configuration



Create the database:



```sql

CREATE DATABASE invoiceiq;

```



Configure the application database credentials using environment variables.



In `application.properties`:



```properties

spring.datasource.url=jdbc:mysql://localhost:3306/invoiceiq

spring.datasource.username=invoiceiq\_user

spring.datasource.password=${DB\_PASSWORD}

spring.jpa.hibernate.ddl-auto=update

```



\## 7. Running the Application



\### Backend



Open a terminal in the backend directory:



```cmd

cd backend

set "DB\_PASSWORD=YOUR\_DATABASE\_PASSWORD"

mvnw.cmd spring-boot:run

```



Backend URL: http://localhost:8080



\### Frontend



Open another terminal:



```cmd

cd frontend

npm install

npm start

```



Frontend URL: http://localhost:4200



\## 8. Mock AI Extraction



This assignment implementation uses predefined mock extraction data with a simulated three-second delay instead of an external OCR or LLM service.



Example extracted information:



\- Vendor: Northline Supplies

\- Amount: ₹12,800

\- Invoice Date: 4 December 2026

\- Vendor Confidence: 96%

\- Amount Confidence: 74%

\- Date Confidence: 94%



The retry operation simulates an improved extraction result.



\## 9. Human-in-the-Loop Workflow



1\. User uploads an invoice.

2\. The application simulates AI extraction.

3\. Extracted information and confidence scores are displayed.

4\. User reviews and edits the extracted fields.

5\. User saves changes if necessary.

6\. User explicitly approves the invoice.

7\. Approved invoice information is persisted in MySQL.



\## 10. Project Objective



The objective of InvoiceIQ is to demonstrate a human-in-the-loop invoice processing workflow that combines a modern frontend, REST API backend, database persistence, confidence-based review, and explicit human approval.


---

## 11. Engineering & AI Log

### 1. Stack

- Frontend: Angular, TypeScript, HTML and CSS.
- Backend: Java 21 with Spring Boot and Spring Data JPA.
- Database: MySQL 8.4.
- Build tool: Maven.
- Spring Boot version: Refer to the version declared in `backend/pom.xml`.

The frontend is organised as an Angular application, while the backend uses Spring Boot REST controllers, entities and repositories to handle invoice operations and database persistence.

### 2. AI Integration

This project uses predefined mock extraction data instead of an external hosted AI model or Ollama.

The backend simulates a three-second extraction delay and returns predefined invoice fields with individual confidence scores.

No external AI provider key is required because the project uses mock extraction.

### 3. Rejected Approach

An automatic approval approach was rejected because extracted invoice information must be reviewed by a human before approval.

Example of the rejected approach:

```java
invoice.setStatus("APPROVED");
```

Instead, the application initially saves extracted invoices with `PENDING_REVIEW`. A separate approval API changes the status to `APPROVED` only after the user explicitly clicks Approve.

### 4. Design Choice

The application uses synchronous REST API requests for invoice extraction and review operations.

The extraction endpoint simulates processing with a three-second delay. Angular sends the request asynchronously, allowing the interface to remain responsive while extraction is in progress.

The frontend handles:
- Loading: displays extraction progress.
- Success: displays extracted invoice details and confidence scores.
- Failure: displays an error message and provides a retry action.
- Approval: updates the invoice status after explicit user confirmation.

The first retry simulates a temporary failure. A subsequent retry succeeds.

### 5. Hardest Bug and Fix

One of the main issues encountered was the invoice dashboard not updating immediately after receiving API responses.

The issue was addressed using Angular's `ChangeDetectorRef` and `markForCheck()` to trigger the required view update.

The application was tested by uploading invoices, checking the dashboard, retrying extraction, editing invoice details and verifying approved records in MySQL.

Database verification:

```sql
SELECT id, vendor_name, amount, status
FROM invoices;
```

The test confirmed that invoice records were persisted with the expected values and approval status.
