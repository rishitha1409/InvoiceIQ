
package com.invoiceiq.backend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vendorName;
    private BigDecimal amount;
    private LocalDate invoiceDate;

    private Double vendorConfidence;
    private Double amountConfidence;
    private Double dateConfidence;

    private String status;
    private String uploadedFileName;
    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) status = "PENDING_REVIEW";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(LocalDate invoiceDate) { this.invoiceDate = invoiceDate; }

    public Double getVendorConfidence() { return vendorConfidence; }
    public void setVendorConfidence(Double vendorConfidence) { this.vendorConfidence = vendorConfidence; }

    public Double getAmountConfidence() { return amountConfidence; }
    public void setAmountConfidence(Double amountConfidence) { this.amountConfidence = amountConfidence; }

    public Double getDateConfidence() { return dateConfidence; }
    public void setDateConfidence(Double dateConfidence) { this.dateConfidence = dateConfidence; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getUploadedFileName() { return uploadedFileName; }
    public void setUploadedFileName(String uploadedFileName) { this.uploadedFileName = uploadedFileName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
