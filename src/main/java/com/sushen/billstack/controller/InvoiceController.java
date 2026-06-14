package com.sushen.billstack.controller;
import com.sushen.billstack.dto.InvoiceDTO;
import com.sushen.billstack.entity.Invoice;
import com.sushen.billstack.service.InvoiceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceController {

    private final InvoiceService invoiceService;

    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @PostMapping("/{tenantId}")
    public Invoice createInvoice(@PathVariable Long tenantId,
                                 @RequestBody Invoice invoice) {
        return invoiceService.createInvoice(tenantId, invoice);
    }

    @GetMapping("/{tenantId}")
    public List<InvoiceDTO> getInvoices(@PathVariable Long tenantId) {
        return invoiceService.getInvoiceDTOsByTenant(tenantId);
    }
    @PutMapping("/pay/{invoiceId}")
    public InvoiceDTO payInvoice(@PathVariable Long invoiceId) {
        return invoiceService.markInvoiceAsPaid(invoiceId);
    }
}