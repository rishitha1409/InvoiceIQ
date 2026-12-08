
package com.invoiceiq.backend.controller;

import com.invoiceiq.backend.entity.Invoice;
import com.invoiceiq.backend.repository.InvoiceRepository;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin(origins = "http://localhost:4200")
public class InvoiceController {

    private final InvoiceRepository repository;

    // Stores invoices that have experienced a simulated retry failure
    private final Set<Long> interruptedRetries =
            ConcurrentHashMap.newKeySet();

    public InvoiceController(InvoiceRepository repository) {
        this.repository = repository;
    }

    // Upload invoice and perform mock AI extraction
    @PostMapping(value = "/extract",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> extract(
            @RequestParam("file") MultipartFile file)
            throws InterruptedException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Please select a file."));
        }

        String name = file.getOriginalFilename() == null
                ? "invoice" : file.getOriginalFilename();

        String lower = name.toLowerCase();

        if (!(lower.endsWith(".pdf") ||
              lower.endsWith(".png") ||
              lower.endsWith(".jpg") ||
              lower.endsWith(".jpeg"))) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error",
                            "Only PDF, PNG, JPG or JPEG files are supported."));
        }

        Thread.sleep(3000);

        Invoice invoice = new Invoice();
        invoice.setVendorName("Northline Supplies");
        invoice.setAmount(new BigDecimal("12800.00"));
        invoice.setInvoiceDate(LocalDate.of(2026, 12, 4));

        invoice.setVendorConfidence(96.0);
        invoice.setAmountConfidence(74.0);
        invoice.setDateConfidence(94.0);

        invoice.setStatus("PENDING_REVIEW");
        invoice.setUploadedFileName(name);

        return ResponseEntity.ok(repository.save(invoice));
    }

    // Get all invoices
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return repository.findAll();
    }

    // Get invoice by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getInvoice(@PathVariable Long id) {
        Invoice invoice = repository.findById(id).orElse(null);

        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(invoice);
    }

    // Edit invoice details
    @PutMapping("/{id}")
    public ResponseEntity<?> updateInvoice(
            @PathVariable Long id,
            @RequestBody Invoice changes) {

        Invoice invoice = repository.findById(id).orElse(null);

        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }

        if ("APPROVED".equals(invoice.getStatus())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error",
                            "Approved invoices cannot be edited."));
        }

        invoice.setVendorName(changes.getVendorName());
        invoice.setAmount(changes.getAmount());
        invoice.setInvoiceDate(changes.getInvoiceDate());

        return ResponseEntity.ok(repository.save(invoice));
    }

    // Explicit approval action
    @PostMapping("/{id}/approve")
    public ResponseEntity<?> approveInvoice(@PathVariable Long id) {

        Invoice invoice = repository.findById(id).orElse(null);

        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }

        invoice.setStatus("APPROVED");

        return ResponseEntity.ok(repository.save(invoice));
    }

    // Retry mock extraction with one simulated temporary interruption
    @PostMapping("/{id}/retry")
    public ResponseEntity<?> retryInvoice(@PathVariable Long id)
            throws InterruptedException {

        Invoice invoice = repository.findById(id).orElse(null);

        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }

        Thread.sleep(2000);

        // First retry fails temporarily
        if (interruptedRetries.add(id)) {
            return ResponseEntity.status(503)
                    .body(Map.of(
                            "error",
                            "Temporary AI extraction interruption. Please retry."
                    ));
        }

        // Second retry succeeds
        invoice.setVendorConfidence(96.0);
        invoice.setAmountConfidence(88.0);
        invoice.setDateConfidence(94.0);

        return ResponseEntity.ok(repository.save(invoice));
    }
}
