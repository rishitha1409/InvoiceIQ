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

