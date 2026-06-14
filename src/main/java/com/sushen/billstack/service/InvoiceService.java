package com.sushen.billstack.service;
import com.sushen.billstack.dto.InvoiceDTO;
import com.sushen.billstack.entity.Invoice;
import com.sushen.billstack.entity.Tenant;
import com.sushen.billstack.repository.InvoiceRepository;
import com.sushen.billstack.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final TenantRepository tenantRepository;

    public InvoiceService(InvoiceRepository invoiceRepository,
                          TenantRepository tenantRepository) {
        this.invoiceRepository = invoiceRepository;
        this.tenantRepository = tenantRepository;
    }

    public Invoice createInvoice(Long tenantId, Invoice invoice) {
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new RuntimeException("Tenant not found"));

        invoice.setTenant(tenant);
        invoice.setStatus("PENDING");

        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getInvoicesByTenant(Long tenantId) {
        return invoiceRepository.findByTenantId(tenantId);
    }
    public List<InvoiceDTO> getInvoiceDTOsByTenant(Long tenantId) {
        return invoiceRepository.findByTenantId(tenantId).stream()
                .map(inv -> new InvoiceDTO(
                        inv.getId(),
                        inv.getAmount(),
                        inv.getStatus(),
                        inv.getCreatedAt(),
                        inv.getTenant().getId()
                ))
                .toList();
    }
    public InvoiceDTO markInvoiceAsPaid(Long invoiceId) {

        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        invoice.setStatus("PAID");

        Invoice saved = invoiceRepository.save(invoice);

        return new InvoiceDTO(
                saved.getId(),
                saved.getAmount(),
                saved.getStatus(),
                saved.getCreatedAt(),
                saved.getTenant().getId()
        );
    }

}