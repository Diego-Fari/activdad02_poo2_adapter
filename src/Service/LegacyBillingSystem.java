package Service;

public class LegacyBillingSystem {

    public int generateOldInvoice(String customerFullName, String customerDocId, float amount) {
        System.out.println("[LEGACY] Generando factura en sistema antiguo...");
        System.out.println("[LEGACY] Cliente: " + customerFullName);
        System.out.println("[LEGACY] Documento: " + customerDocId);
        System.out.println("[LEGACY] Monto: " + amount);
        return 1;
    }

    public String checkInvoiceStatus(int invoiceCode) {
        if (invoiceCode == 1) {
            return "OK_INVOICE_GENERATED";
        }
        return "ERROR_INVOICE_FAILED";
    }
}