\# Engineering \& AI Log – InvoiceIQ



\## 1. Problem Understanding



The objective was to build an invoice processing application that supports automated extraction, confidence-based review and human approval.



A key design requirement was ensuring that extracted invoice information is not automatically approved without human verification.



\## 2. Technology Decisions



\- \*\*Angular:\*\* Selected for building a responsive and interactive frontend.

\- \*\*Java 21 and Spring Boot:\*\* Used to implement backend services and REST APIs.

\- \*\*MySQL:\*\* Selected for persistent storage of invoice records.

\- \*\*Spring Data JPA:\*\* Used to simplify database operations and entity management.



\## 3. Engineering Approach



The application was developed in the following stages:



1\. Set up the Java, Spring Boot and MySQL environment.

2\. Created the Angular frontend.

3\. Designed the Invoice entity and repository.

4\. Implemented REST APIs for uploading, retrieving, editing, approving and retrying invoices.

5\. Connected the frontend to the backend.

6\. Integrated MySQL persistence.

7\. Tested invoice editing, retry, approval and database storage.



\## 4. AI-Assisted Development



AI assistance was used during development to:

\- Understand Spring Boot and Angular project structure.

\- Generate and review initial code implementations.

\- Understand REST API integration and database connectivity.

\- Troubleshoot compilation and configuration errors.

\- Prepare project documentation.



Generated code was integrated and tested during development.



\## 5. Mock Extraction Decision



A predefined mock extraction mechanism was selected instead of integrating an external OCR or LLM service.



The extraction endpoint simulates processing using a three-second delay and returns predefined invoice fields with confidence scores.



This approach allowed the implementation to focus on the human-in-the-loop workflow, editable fields, retry functionality and approval process.



\*\*Important limitation:\*\* The current implementation does not perform actual OCR, document understanding or LLM-based extraction.



\## 6. Human-in-the-Loop Design



The application maintains a PENDING\_REVIEW status after extraction.



Users can:

\- Review extracted invoice fields.

\- Identify low-confidence values.

\- Edit incorrect information.

\- Save changes.

\- Retry the simulated extraction.

\- Explicitly approve an invoice.



Approval changes the invoice status to APPROVED and saves the updated record in MySQL.



\## 7. Testing and Validation



The following tests were performed:



| Test | Result |

|---|---|

| Invoice upload | Successful |

| Mock extraction | Successful |

| Confidence score display | Successful |

| Invoice editing | Successful |

| Saving changes | Successful |

| Retry extraction | Successful |

| Explicit approval | Successful |

| MySQL persistence | Verified |



\## 8. Current Limitations and Future Improvements



\- Replace predefined mock extraction with actual OCR or an LLM service.

\- Add invoice file storage and document preview.

\- Implement authentication and role-based access.

\- Add stronger input validation and error handling.

\- Introduce audit logs for invoice changes and approvals.

\- Improve retry and extraction failure simulation.



\## 9. Conclusion



InvoiceIQ demonstrates a full-stack human-in-the-loop invoice processing workflow using Angular, Spring Boot and MySQL. The implementation emphasizes confidence-based review, editable extracted data, explicit approval and persistent storage.

