
import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, HttpClientModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  invoices: any[] = [];
  selectedInvoice: any = null;
  loading = false;
  error = '';
  success = '';

  private api = 'http://localhost:8080/api/invoices';

  constructor(
    private http: HttpClient,
    private cdr: ChangeDetectorRef
  ) {
    this.loadInvoices();
  }

  loadInvoices() {
    this.http.get<any[]>(this.api).subscribe({
      next: data => {
        this.invoices = data;

        if (this.selectedInvoice) {
          this.selectedInvoice =
            data.find(i => i.id === this.selectedInvoice.id) || null;
        }

        this.cdr.markForCheck();
      },
      error: () => {
        this.error = 'Unable to connect to backend.';
        this.cdr.markForCheck();
      }
    });
  }

  uploadInvoice(event: Event) {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0];

    if (!file) return;

    this.loading = true;
    this.error = '';
    this.success = '';

    const form = new FormData();
    form.append('file', file);

    this.http.post<any>(this.api + '/extract', form).subscribe({
      next: invoice => {
        this.selectedInvoice = invoice;
        this.success = 'Invoice extracted successfully!';
        this.loading = false;
        this.loadInvoices();
        input.value = '';
        this.cdr.markForCheck();
      },
      error: err => {
        this.error = err.error?.error || 'Extraction failed. Please retry.';
        this.loading = false;
        this.cdr.markForCheck();
      }
    });
  }

  selectInvoice(invoice: any) {
    this.selectedInvoice = { ...invoice };
    this.error = '';
    this.success = '';
    this.cdr.markForCheck();
  }

  saveInvoice() {
    if (!this.selectedInvoice) return;

    this.http.put<any>(
      `${this.api}/${this.selectedInvoice.id}`,
      this.selectedInvoice
    ).subscribe({
      next: invoice => {
        this.selectedInvoice = invoice;
        this.success = 'Invoice changes saved.';
        this.loadInvoices();
        this.cdr.markForCheck();
      },
      error: () => {
        this.error = 'Unable to save changes.';
        this.cdr.markForCheck();
      }
    });
  }

  approveInvoice() {
    if (!this.selectedInvoice) return;

    this.http.post<any>(
      `${this.api}/${this.selectedInvoice.id}/approve`, {}
    ).subscribe({
      next: invoice => {
        this.selectedInvoice = invoice;
        this.success = 'Invoice approved successfully!';
        this.loadInvoices();
        this.cdr.markForCheck();
      },
      error: () => {
        this.error = 'Approval failed.';
        this.cdr.markForCheck();
      }
    });
  }

  retryInvoice() {
    if (!this.selectedInvoice) return;

    this.loading = true;
    this.error = '';

    this.http.post<any>(
      `${this.api}/${this.selectedInvoice.id}/retry`, {}
    ).subscribe({
      next: invoice => {
        this.selectedInvoice = invoice;
        this.success = 'Extraction retry completed.';
        this.loading = false;
        this.loadInvoices();
        this.cdr.markForCheck();
      },
      error: () => {
        this.error = 'Retry failed. Please try again.';
        this.loading = false;
        this.cdr.markForCheck();
      }
    });
  }

  get pendingCount() {
    return this.invoices.filter(i => i.status === 'PENDING_REVIEW').length;
  }

  get approvedCount() {
    return this.invoices.filter(i => i.status === 'APPROVED').length;
  }
}
